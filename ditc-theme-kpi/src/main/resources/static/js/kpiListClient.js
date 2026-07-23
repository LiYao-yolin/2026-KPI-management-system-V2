// kpiListClient.js
// Client-side sorting and multi-filtering for KPI table view

document.addEventListener('DOMContentLoaded', function () {
    // --- DOM Elements ---
    const sortFieldSelect = document.getElementById('sortFieldSelect');
    const filterFieldSelect = document.getElementById('filterFieldSelect');
    const filterValueSelect = document.getElementById('filterValueSelect');
    const activeFiltersDiv = document.getElementById('activeFilters');
    const tableContainer = document.querySelector('.theme-list-container');
    const kpiTable = document.querySelector('table.theme-entity-table');
    const tableBody = kpiTable.querySelector('tbody');

    // --- Parse all table rows into JS objects ---
    function getThemeRows() {
        const rows = Array.from(tableBody.querySelectorAll('tr'));
        return rows.map(row => {
            const themeId = row.querySelector('span[th\\:text]')?.textContent.trim() || '';
            const themeName = row.querySelector('div strong + span')?.textContent.trim() || '';
            const resultIndicator = row.children[1]?.textContent.trim() || '';
            const middleKpi = row.children[2]?.textContent.trim() || '';
            const leadingKpi = row.children[3]?.textContent.trim() || '';
            // For filtering/sorting, get all data attributes if needed
            return {
                row,
                themeId,
                themeName,
                resultIndicator,
                middleKpi,
                leadingKpi,
                // Add more fields if needed for sorting/filtering
                majorTheme: row.getAttribute('data-majorTheme') || '',
                segment: row.getAttribute('data-segment') || '',
                technologyArea: row.getAttribute('data-technologyArea') || '',
                lifecycle: row.getAttribute('data-lifecycle') || '',
                mainDepartment: row.getAttribute('data-mainDepartment') || '',
                themeOwner: row.getAttribute('data-themeOwner') || '',
            };
        });
    }

    // --- Dynamically populate filterValueSelect based on selected filterField ---
    function updateFilterValueOptions() {
        const field = filterFieldSelect.value;
        filterValueSelect.innerHTML = '';
        if (!field) return;
        const allRows = getThemeRows();
        const values = Array.from(new Set(allRows.map(r => r[field]).filter(v => v)));
        values.forEach(v => {
            const opt = document.createElement('option');
            opt.value = v;
            opt.textContent = v;
            filterValueSelect.appendChild(opt);
        });
    }
    filterFieldSelect.addEventListener('change', updateFilterValueOptions);

    // --- Filter state ---
    let activeFilters = [];

    // --- Render floating filter labels ---
    function renderActiveFilters() {
        activeFiltersDiv.innerHTML = '';
        activeFilters.forEach((filter, idx) => {
            const label = document.createElement('div');
            label.className = 'filter-chip';
            const keySpan = document.createElement('span');
            keySpan.className = 'filter-key';
            keySpan.textContent = getFieldLabel(filter.field);
            const valueSpan = document.createElement('span');
            valueSpan.className = 'filter-value';
            valueSpan.textContent = filter.value;
            label.appendChild(keySpan);
            label.appendChild(valueSpan);
            const closeBtn = document.createElement('button');
            closeBtn.className = 'filter-remove';
            closeBtn.textContent = '×';
            closeBtn.onclick = function () {
                activeFilters.splice(idx, 1);
                renderActiveFilters();
                renderTables();
            };
            label.appendChild(closeBtn);
            activeFiltersDiv.appendChild(label);
        });
    }

    // --- Filtering logic ---
    function filterRows(rows) {
        if (!activeFilters.length) return rows;
        return rows.filter(rowObj => {
            return activeFilters.every(f => rowObj[f.field] === f.value);
        });
    }

    // --- Sorting/grouping logic ---
    function groupRows(rows, sortField) {
        if (!sortField) return [{ label: null, rows }];
        const groups = {};
        rows.forEach(rowObj => {
            const key = rowObj[sortField] || '未分類';
            if (!groups[key]) groups[key] = [];
            groups[key].push(rowObj);
        });
        return Object.entries(groups).map(([label, rows]) => ({ label, rows }));
    }

    // --- Render tables ---
    function renderTables() {
        // Remove all tables from DOM
        const oldTables = tableContainer.querySelectorAll('.kpi-group-table, .tile-group-label');
        oldTables.forEach(e => e.remove());
        // Get filtered/sorted rows
        const allRows = getThemeRows();
        const filteredRows = filterRows(allRows);
        const sortField = sortFieldSelect.value;
        const groups = groupRows(filteredRows, sortField);
        // Hide original table
        kpiTable.style.display = 'none';
        // Render each group as a table
        groups.forEach(group => {
            if (group.label !== null) {
                const labelDiv = document.createElement('div');
                labelDiv.className = 'tile-group-label';
                labelDiv.textContent = `${getFieldLabel(sortField)}: ${group.label}`;
                tableContainer.appendChild(labelDiv);
            }
            const newTable = kpiTable.cloneNode(true);
            newTable.classList.add('kpi-group-table');
            // Remove all rows except header
            const newTbody = newTable.querySelector('tbody');
            newTbody.innerHTML = '';
            group.rows.forEach(rowObj => {
                newTbody.appendChild(rowObj.row.cloneNode(true));
            });
            tableContainer.appendChild(newTable);
        });
        // If no sort, show original table
        if (!sortField) {
            kpiTable.style.display = '';
        }
        updateFilterValueOptions();
    }

    // --- Utility: get field label in Japanese ---
    function getFieldLabel(field) {
        switch (field) {
            case 'majorTheme': return '大テーマ';
            case 'segment': return 'セグメント';
            case 'technologyArea': return '技術領域';
            case 'lifecycle': return 'ライフサイクル';
            case 'mainDepartment': return '主担当部門';
            case 'themeOwner': return 'テーマ責任者';
            case 'resultIndicator': return '結果指標';
            default: return field;
        }
    }

    // --- Event handlers ---
    sortFieldSelect.addEventListener('change', renderTables);
    filterValueSelect.addEventListener('change', function () {
        const field = filterFieldSelect.value;
        const value = filterValueSelect.value;
        if (field && value) {
            activeFilters.push({ field, value });
            renderActiveFilters();
            renderTables();
            filterFieldSelect.selectedIndex = 0;
            updateFilterValueOptions();
        }
    });

    // --- Initial render ---
    renderTables();
    renderActiveFilters();
    updateFilterValueOptions();
});
