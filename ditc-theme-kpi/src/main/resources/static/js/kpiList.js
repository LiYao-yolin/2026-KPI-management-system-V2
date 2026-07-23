// kpiList.js: Dynamic sorting and grouping for KPI list
function redirectToYear() {
    var year = document.getElementById('yearSelect').value;
    window.location.href = '/themeKpi/kpiList/' + year;
}
document.addEventListener('DOMContentLoaded', function () {
    const sortFieldSelect = document.getElementById('sortFieldSelect');
    const kpiTableContainer = document.getElementById('kpiTableContainer');
    const kpiRows = Array.from(document.querySelectorAll('.kpi-row'));
    const tableHeaderHtml = `
        <table class="theme-entity-table">
            <thead>
                <tr>
                    <th>テーマ</th>
                    <th>結果指標</th>
                    <th>中間指標</th>
                    <th>先行指標</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
    `;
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
    function getRowCategory(row, field) {
        // Find the tile-field with the correct data-field
        const tile = row.querySelector(`.tile-field[data-field='${field}']`);
        return tile ? tile.getAttribute('data-value') : '';
    }
    function renderTables(groupedRows) {
        kpiTableContainer.innerHTML = '';
        Object.entries(groupedRows).forEach(([category, rows]) => {
            if (rows.length === 0) return;
            // Create table element
            const tableWrapper = document.createElement('div');
            tableWrapper.className = 'theme-table-group';
            // Add category label if not empty
            if (category !== '') {
                const label = document.createElement('h2');
                label.textContent = category;
                tableWrapper.appendChild(label);
            }
            // Create table and append rows
            const tempDiv = document.createElement('div');
            tempDiv.innerHTML = tableHeaderHtml;
            const table = tempDiv.firstElementChild;
            const tbody = table.querySelector('tbody');
            rows.forEach(row => tbody.appendChild(row.cloneNode(true)));
            tableWrapper.appendChild(table);
            kpiTableContainer.appendChild(tableWrapper);
        });
    }
    // --- Filtering state ---
    let activeFilters = [];
    const filterFieldSelect = document.getElementById('filterFieldSelect');
    const filterValueSelect = document.getElementById('filterValueSelect');
    const activeFiltersDiv = document.getElementById('activeFilters');
    // --- Update filter value options ---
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
    // --- Render active filter chips ---
    function renderActiveFilters() {
        activeFiltersDiv.innerHTML = '';
        activeFilters.forEach((filter, idx) => {
            const label = document.createElement('div');
            label.className = 'filter-chip';
            const keySpan = document.createElement('span');
            keySpan.className = 'filter-key';
            keySpan.textContent = filter.field;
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
                sortAndGroup();
                updateFilterValueOptions();
            };
            label.appendChild(closeBtn);
            activeFiltersDiv.appendChild(label);
        });
    }
    // --- Filtering logic ---
    function filterRows(rows) {
        if (activeFilters.length === 0) return rows;
        return rows.filter(row => {
            return activeFilters.every(filter => {
                const sameFieldFilters = activeFilters.filter(f => f.field === filter.field);
                if (filter.field === '結果指標') {
                    let raw = getRowCategory(row, '結果指標') || '';
                    raw = raw.trim();
                    if (raw.startsWith('[') && raw.endsWith(']')) {
                        raw = raw.slice(1, -1);
                    }
                    const kpis = raw ? raw.split(',').map(kpi => kpi.trim()).filter(kpi => kpi) : [];
                    return sameFieldFilters.some(f => kpis.includes(f.value));
                } else {
                    return sameFieldFilters.some(f => getRowCategory(row, f.field) === f.value);
                }
            });
        });
    }
    // --- Chart.js Pie Chart ---
    function renderPieChart(categoryCounts, sortField) {
        let chartContainer = document.getElementById('kpiChartContainer');
        if (!chartContainer) {
            chartContainer = document.createElement('div');
            chartContainer.id = 'kpiChartContainer';
            chartContainer.style.maxWidth = '350px';
            chartContainer.style.float = 'right';
            chartContainer.style.marginLeft = '24px';
            chartContainer.style.marginBottom = '12px';
            chartContainer.style.background = '#fff';
            chartContainer.style.borderRadius = '8px';
            chartContainer.style.boxShadow = '0 2px 8px rgba(0,0,0,0.07)';
            chartContainer.style.padding = '8px';
            // Try to insert before theme container if present
            const themeContainer = document.querySelector('.theme-container');
            if (themeContainer && themeContainer.parentNode) {
                themeContainer.parentNode.insertBefore(chartContainer, themeContainer);
            } else {
                kpiTableContainer.parentNode.insertBefore(chartContainer, kpiTableContainer);
            }
        }
        chartContainer.innerHTML = '<canvas id="kpiPieChart" width="300" height="300"></canvas>';
        // Load Chart.js if not present
        drawChart();
        
        function drawChart() {
            const ctx = document.getElementById('kpiPieChart').getContext('2d');
            if (window.kpiPieChartInstance) {
                window.kpiPieChartInstance.destroy();
            }
            // Use fieldToListMap for label order if available
            let labels = Object.keys(categoryCounts);
            if (fieldToListMap[sortField]) {
                // Sort labels according to master list order
                const masterList = fieldToListMap[sortField];
                labels = masterList.filter(l => categoryCounts.hasOwnProperty(l));
                // Add any missing labels at the end
                labels = labels.concat(Object.keys(categoryCounts).filter(l => !labels.includes(l)));
            }
            const dataArr = labels.map(l => categoryCounts[l]);
            const total = dataArr.reduce((a, b) => a + b, 0);
            window.kpiPieChartInstance = new Chart(ctx, {
                type: 'pie',
                data: {
                    labels: labels,
                    datasets: [{
                        data: dataArr,
                        backgroundColor: [
                            '#4caf50', '#2196f3', '#ff9800', '#e91e63', '#9c27b0', '#00bcd4', '#ffc107', '#8bc34a', '#f44336', '#607d8b', '#3f51b5', '#009688'
                        ],
                    }]
                },
                options: {
                    plugins: {
                        legend: { position: 'bottom' },
                        title: {
                            display: true,
                            text: `${sortField}の分布`
                        },
                        tooltip: {
                            callbacks: {
                                label: function(context) {
                                    const idx = context.dataIndex;
                                    const value = context.dataset.data[idx];
                                    const percent = total ? ((value / total) * 100).toFixed(1) : 0;
                                    return ` ${value} (${percent}%)`;
                                }
                            }
                        }
                    }
                }
            });
        }
    }
    // --- Modified sortAndGroup to include pie chart update ---
    function sortAndGroup() {
        const sortField = sortFieldSelect.value;
        let rows = kpiRows;
        rows = filterRows(rows);
        if (!sortField) {
            // Remove chart if present
            const chartContainer = document.getElementById('kpiChartContainer');
            if (chartContainer) chartContainer.remove();
            kpiTableContainer.innerHTML = tableHeaderHtml;
            const tbody = kpiTableContainer.querySelector('tbody');
            rows.forEach(row => tbody.appendChild(row.cloneNode(true)));
            return;
        }
        const masterList = fieldToListMap[sortField] || [];
        // Special handling for '結果指標' (multiple values per row)
        if (sortField === '結果指標') {
            const groups = {};
            masterList.forEach(kpi => {
                groups[kpi] = [];
            });
            rows.forEach(row => {
                let outcomeKpisRaw = getRowCategory(row, '結果指標') || '';
                outcomeKpisRaw = outcomeKpisRaw.trim();
                if (outcomeKpisRaw.startsWith('[') && outcomeKpisRaw.endsWith(']')) {
                    outcomeKpisRaw = outcomeKpisRaw.slice(1, -1);
                }
                const outcomeKpis = outcomeKpisRaw ? outcomeKpisRaw.split(',').map(kpi => kpi.trim()).filter(kpi => kpi) : [];
                masterList.forEach(kpi => {
                    if (outcomeKpis.includes(kpi)) {
                        groups[kpi].push(row.cloneNode(true));
                    }
                });
            });
            // Pie chart
            const categoryCounts = {};
            masterList.forEach(kpi => {
                categoryCounts[kpi] = groups[kpi].length;
            });
            renderPieChart(categoryCounts, sortFieldSelect.options[sortFieldSelect.selectedIndex].text);
            // Only show masterList groups
            const groupedRows = {};
            masterList.forEach(kpi => {
                groupedRows[kpi] = groups[kpi];
            });
            renderTables(groupedRows);
            return;
        }
        // --- Default grouping logic for other fields ---
        const grouped = {};
        masterList.forEach(key => {
            grouped[key] = [];
        });
        rows.forEach(row => {
            const category = masterList.includes(getRowCategory(row, sortField)) ? getRowCategory(row, sortField) : null;
            if (category) {
                grouped[category].push(row);
            }
        });
        // Pie chart
        const categoryCounts = {};
        masterList.forEach(key => {
            categoryCounts[key] = grouped[key].length;
        });
        renderPieChart(categoryCounts, sortFieldSelect.options[sortFieldSelect.selectedIndex].text);
        renderTables(grouped);
    }
    // --- Load Chart.js via CDN if not present ---
    if (!window.Chart) {
        const script = document.createElement('script');
        script.src = 'https://cdn.jsdelivr.net/npm/chart.js';
        script.onload = function() {
            sortAndGroup();
        };
        document.head.appendChild(script);
    }
    // --- Event handlers ---
    yearSelect.addEventListener('change', function() {
        redirectToYear();
    });
    sortFieldSelect.addEventListener('change', sortAndGroup);
    filterFieldSelect.addEventListener('change', updateFilterValueOptions);
    filterValueSelect.addEventListener('change', function () {
        const field = filterFieldSelect.value;
        const value = filterValueSelect.value;
        if (field && value) {
            activeFilters.push({ field, value });
            renderActiveFilters();
            sortAndGroup();
            filterFieldSelect.selectedIndex = 0;
            updateFilterValueOptions();
        }
    });
    // Initial render
    sortAndGroup();
    renderActiveFilters();
    updateFilterValueOptions();
});