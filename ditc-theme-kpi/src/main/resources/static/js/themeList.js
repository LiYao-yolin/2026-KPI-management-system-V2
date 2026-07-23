function redirectToYear() {
    var year = document.getElementById('yearSelect').value;
    window.location.href = '/themeKpi/themeList/' + year;
}
document.addEventListener('DOMContentLoaded', function () {
    // --- DOM Elements ---
    const sortFieldSelect = document.getElementById('sortFieldSelect');
    const filterFieldSelect = document.getElementById('filterFieldSelect');
    const filterValueSelect = document.getElementById('filterValueSelect');
    const activeFiltersDiv = document.getElementById('activeFilters');
    const themeTilesContainer = document.querySelector('.theme-tiles');
    // --- Parse all theme tiles into JS objects ---
    function getThemeTiles() {
        const tileLinks = Array.from(themeTilesContainer.querySelectorAll('.theme-tile-link'));
        return tileLinks.map(link => {
            const tile = link.querySelector('.theme-tile');
            const fields = {};
            tile.querySelectorAll('.tile-field').forEach(fieldDiv => {
                fields[fieldDiv.dataset.field] = fieldDiv.dataset.value;
            });
            return {
                link,
                title: tile.querySelector('.theme-title').textContent,
                fields,
            };
        });
    }
    const allTiles = getThemeTiles();
    const fieldToListMap = {
        大テーマ: themeMajorThemes,
        セグメント: themeSegments,
        技術領域: themeTechDomains,
        ライフサイクル: themeLifeCycles,
        主担当部門: themeDivisions,
        骨太の方針: themePolicies,
        テーマ責任者: themeDitcMembers,
        結果指標: themeOutcomeDefinitions
    };
    function updateFilterValueOptions() {
        const selectedField = filterFieldSelect.value;
        const optionsList = fieldToListMap[selectedField] || [];
        filterValueSelect.innerHTML = '';
        if (optionsList.length === 0) {
            filterValueSelect.disabled = true;
            filterValueSelect.hidden = true;
            return;
        }
        filterValueSelect.disabled = false;
        const defaultOption = document.createElement('option');
        defaultOption.value = '';
        defaultOption.textContent = '';
        defaultOption.selected = true;
        defaultOption.disabled = true;
        filterValueSelect.appendChild(defaultOption);
        optionsList.forEach(val => {
            const option = document.createElement('option');
            option.value = val;
            option.textContent = val;
            if (activeFilters.some(f => f.field === selectedField && f.value === val)) {
                option.disabled = true;
            }
            filterValueSelect.appendChild(option);
        });
        filterValueSelect.hidden = false;
    }
    // --- Filter state ---
    let activeFilters = [];
    // --- Render floating filter labels ---
    function renderActiveFilters() {
        activeFiltersDiv.innerHTML = '';
        activeFilters.forEach((filter, idx) => {
            const label = document.createElement('div');
            label.className = 'filter-chip';
            // Add key and value spans for styling
            const keySpan = document.createElement('span');
            keySpan.className = 'filter-key';
            keySpan.textContent = filter.field;
            const valueSpan = document.createElement('span');
            valueSpan.className = 'filter-value';
            valueSpan.textContent = filter.value;
            label.appendChild(keySpan);
            label.appendChild(valueSpan);
            // Remove button
            const closeBtn = document.createElement('button');
            closeBtn.className = 'filter-remove';
            closeBtn.textContent = '×';
            closeBtn.onclick = function () {
                activeFilters.splice(idx, 1);
                renderActiveFilters();
                renderTiles(); // Fix: re-render tiles after removing filter
            };
            label.appendChild(closeBtn);
            activeFiltersDiv.appendChild(label);
        });
    }
    // --- Filtering logic ---
    function filterTiles(tiles) {
        if (activeFilters.length === 0) return tiles;
        return tiles.filter(tile => {
            return activeFilters.every(filter => {
                const sameFieldFilters = activeFilters.filter(f => f.field === filter.field);
                if (filter.field === '結果指標') {
                    // Handle multiple 結果指標 per tile
                    let outcomeKpisRaw = tile.fields['結果指標'] || '';
                    outcomeKpisRaw = outcomeKpisRaw.trim();
                    if (outcomeKpisRaw.startsWith('[') && outcomeKpisRaw.endsWith(']')) {
                        outcomeKpisRaw = outcomeKpisRaw.slice(1, -1);
                    }
                    const outcomeKpis = outcomeKpisRaw ? outcomeKpisRaw.split(',').map(kpi => kpi.trim()).filter(kpi => kpi) : [];
                    // Match if any selected filter value is in the tile's outcomeKpis
                    return sameFieldFilters.some(f => outcomeKpis.includes(f.value));
                } else {
                    return sameFieldFilters.some(f => tile.fields[f.field] === f.value);
                }
            });
        });
    }
    // --- Sorting logic ---
    function groupTiles(tiles, sortField) {
        if (!sortField) return [{ label: null, tiles }];
        const masterList = fieldToListMap[sortField] || [];
        // Special handling for '結果指標' (multiple values per tile)
        if (sortField === '結果指標') {
            const groups = {};
            masterList.forEach(kpi => {
                groups[kpi] = [];
            });
            tiles.forEach(tile => {
                let outcomeKpisRaw = tile.fields['結果指標'] || '';
                outcomeKpisRaw = outcomeKpisRaw.trim();
                if (outcomeKpisRaw.startsWith('[') && outcomeKpisRaw.endsWith(']')) {
                    outcomeKpisRaw = outcomeKpisRaw.slice(1, -1);
                }
                const outcomeKpis = outcomeKpisRaw ? outcomeKpisRaw.split(',').map(kpi => kpi.trim()).filter(kpi => kpi) : [];
                masterList.forEach(kpi => {
                    if (outcomeKpis.includes(kpi)) {
                        if (!groups[kpi]) groups[kpi] = [];
                        groups[kpi].push({ ...tile, link: tile.link.cloneNode(true) });
                    }
                });
            });
            // Only return groups for masterList keys
            return masterList.map(label => ({ label, tiles: groups[label] || [] }));
        } else {
            // De-duplicate tiles by link (reference) in case they were duplicated for '結果指標'
            const seen = new Set();
            const dedupedTiles = tiles.filter(tile => {
                if (seen.has(tile.link)) return false;
                seen.add(tile.link);
                return true;
            });
            const groups = {};
            masterList.forEach(key => {
                groups[key] = [];
            });
            dedupedTiles.forEach(tile => {
                const key = masterList.includes(tile.fields[sortField]) ? tile.fields[sortField] : null;
                if (key) {
                    groups[key].push(tile);
                }
            });
            return masterList.map(label => ({ label, tiles: groups[label] || [] }));
        }
    }
    // --- Render tiles ---
    function renderTiles() {
        // Remove all tiles from DOM
        themeTilesContainer.innerHTML = '';
        // Filter
        const filteredTiles = filterTiles(allTiles);
        // Sort/group
        const sortField = sortFieldSelect.value;
        const groups = groupTiles(filteredTiles, sortField);
        // Track which tiles have been rendered to avoid duplicate DOM nodes
        const renderedLinks = new Set();
        // Render
        groups.forEach(group => {
            if (group.label !== null) {
                const labelDiv = document.createElement('div');
                labelDiv.className = 'tile-group-label';
                labelDiv.textContent = `${sortField}: ${group.label}`;
                themeTilesContainer.appendChild(labelDiv);
            }
            group.tiles.forEach(tile => {
                if (!renderedLinks.has(tile.link)) {
                    themeTilesContainer.appendChild(tile.link);
                    renderedLinks.add(tile.link);
                }
            });
        });
        // Update filterValueSelect options in case tiles changed
        updateFilterValueOptions();
    }
    yearSelect.addEventListener('change', function() {
        redirectToYear();
    });
    // --- Event handlers ---
    sortFieldSelect.addEventListener('change', function () {
        renderTiles();
    });
    filterFieldSelect.addEventListener('change', function () {
        updateFilterValueOptions();
    });
    filterValueSelect.addEventListener('change', function () {
        const field = filterFieldSelect.value;
        const value = filterValueSelect.value;
        if (field && value) {
            activeFilters.push({ field, value });
            renderActiveFilters();
            renderTiles();
            // Reset filter inputs
            filterFieldSelect.selectedIndex = 0;
            updateFilterValueOptions();
        }
    });
    // --- Initial render ---
    renderTiles();
    renderActiveFilters();
    updateFilterValueOptions();
});