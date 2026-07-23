/*
 必須フィールドの入力チェックと保存ボタンの有効化/無効化
*/
function validateAllRequired() {
    const criteriaList = document.getElementById('criteriaList');
    const errorMsg = document.getElementById('errorMsg');
    const saveBtn = document.getElementById('saveBtn');
    const divisionInput = document.querySelector('input[name="middleBusinessProject[0][0]"]');
    const projectInput = document.querySelector('input[name="middleBusinessProject[0][1]"]');
    const canSave = (divisionInput && divisionInput.value.trim()) || (projectInput && projectInput.value.trim()) || (criteriaList && criteriaList.children.length > 0);
    if (canSave) {
        if (errorMsg) errorMsg.style.display = 'none';
        if (saveBtn) saveBtn.disabled = false;
    } else {
        if (errorMsg) errorMsg.style.display = 'inline';
        if (saveBtn) saveBtn.disabled = true;
    }
}


/*
 必須入力項目の赤枠ハイライト処理
*/
function validateMiddleIndicator() {
    const ids = [
        'middleKpiDefinition',
        'leadingKpiDefinition',
        'indicatorSelect',
        'measurementItem',
        'unit',
    ];
    ids.forEach(function (id) {
        const el = document.getElementById(id);
        if (!el) return;
        if (el.tagName === 'SELECT') {
            if (!el.value) {
                el.classList.add('error');
            } else {
                el.classList.remove('error');
            }
        } else {
            if (!el.value.trim()) {
                el.classList.add('error');
            } else {
                el.classList.remove('error');
            }
        }
    });

    // criteriaList validation for first row
    const criteriaList = document.getElementById('criteriaList');
    const divisionInput = document.querySelector('input[name="middleBusinessProject[0][0]"]');
    const projectInput = document.querySelector('input[name="middleBusinessProject[0][1]"]');
    if (divisionInput && projectInput) {
        if (!divisionInput.value.trim() && !projectInput.value.trim() && (!criteriaList || criteriaList.children.length === 0)) {
            divisionInput.classList.add('error');
            projectInput.classList.add('error');
        } else {
            divisionInput.classList.remove('error');
            projectInput.classList.remove('error');
        }
    }
}

/*
 クリアボタン：入力内容を初期状態にリセット
*/
function handleClear() {
    var form = document.getElementById('outcomeMiddleKpiForm') || document.getElementById('leadingKpiForm') || document.getElementById('ResultForm');
    if (form) {
        var textInputs = form.querySelectorAll('input[type="text"], input[type="number"]');
        textInputs.forEach(function (input) {
            input.value = '';
            input.classList.remove('error');
        });
    }
    // selectをクリア
    const indicatorSelect = document.getElementById('indicatorSelect');
    if (indicatorSelect) {
        indicatorSelect.value = '';
        indicatorSelect.classList.remove('error');
    }
    // 動的行をクリア
    const criteriaList = document.getElementById('criteriaList');
    if (criteriaList) {
        criteriaList.innerHTML = '';
    }
    // エラーメッセージをクリア
    const errorMsg = document.getElementById('errorMsg');
    if (errorMsg) {
        errorMsg.style.display = 'none';
    }
    // 保存ボタンを無効にする
    const saveBtn = document.getElementById('saveBtn');
    if (saveBtn) {
        saveBtn.disabled = true;
    }
    validateMiddleIndicator();
    validateAllRequired();
}

function addCriteria() {
    const divisionInput = document.getElementById('division-input');
    const projectInput = document.getElementById('project-input');
    const division = divisionInput ? divisionInput.value.trim() : '';
    const project = projectInput ? projectInput.value.trim() : '';
    if (division === '' && project === '') {
        alert('事業部またはプロジェクトのいずれかを入力してください。');
        divisionInput && divisionInput.classList.add('error');
        projectInput && projectInput.classList.add('error');
        return;
    }
    const criteriaList = document.getElementById('criteriaList');
    if (!criteriaList) return;
    // Add a new criteria row with the values from the input fields above
    const group = document.getElementById('criteria-template').content.cloneNode(true);
    const divisionField = group.querySelector('.division-input');
    const projectField = group.querySelector('.project-input');
    divisionField.value = division;
    projectField.value = project;
    criteriaList.appendChild(group);
    // 清空输入框
    if (divisionInput) divisionInput.value = '';
    if (projectInput) projectInput.value = '';

    divisionInput && divisionInput.classList.remove('error');
    projectInput && projectInput.classList.remove('error');
    updateCriteriaFields();
    validateMiddleIndicator && validateMiddleIndicator();
}

// criteriaList行のname再採番
function updateCriteriaFields() {
    setCriteriaNameAttributes();
    validateCriteriaInput();
    // 保存ボタン/エラー表示も更新
    if (typeof validateAllRequired === 'function') validateAllRequired();
}

function setCriteriaNameAttributes() {
    const criteriaList = document.getElementById('criteriaList');
    const rows = criteriaList ? Array.from(criteriaList.children) : [];
    rows.forEach((row, idx) => {
        const inputs = row.querySelectorAll('input');
        if (inputs.length >= 2) {
            inputs[0].setAttribute('name', `middleBusinessProject[${idx}][0]`);
            inputs[1].setAttribute('name', `middleBusinessProject[${idx}][1]`);
        }
    });
    const divisionInput = document.getElementById('division-input');
    const projectInput = document.getElementById('project-input');
    divisionInput.setAttribute('name', `middleBusinessProject[${rows.length}][0]`);
    projectInput.setAttribute('name', `middleBusinessProject[${rows.length}][1]`);
}

function removeCriteria(btn) {
    const group = btn.closest('.input-box');
    if (group) {
        group.remove();
        updateCriteriaFields();
        validateMiddleIndicator && validateMiddleIndicator();
    }
}

function valdateCriteriaInput() {
    const divisionInput = document.getElementById('division-input');
    const projectInput = document.getElementById('project-input');
    if (!divisionInput.value.trim() && !projectInput.value.trim()) {
        divisionInput.classList.add('error');
        projectInput.classList.add('error');
    } else {
        divisionInput.classList.remove('error');
        projectInput.classList.remove('error');
    }
}

window.addEventListener('DOMContentLoaded', function () {
    // ページ初期化検証
    validateMiddleIndicator();
    validateAllRequired();

    // outcomeMiddleKpiInput.html
    function preventIfInvalidOutcomeMiddleKpi(e) {
        const indicatorSelect = document.getElementById('indicatorSelect');
        if (indicatorSelect && !indicatorSelect.value) {
            e.preventDefault();
            alert('指標定義（結果指標）を選択してください。');
            indicatorSelect.focus();
            return false;
        }
        const middleKpiDefinition = document.getElementById('middleKpiDefinition');
        if (middleKpiDefinition && !middleKpiDefinition.value.trim()) {
            e.preventDefault();
            alert('指標定義（中間指標）を入力してください。');
            middleKpiDefinition.focus();
            return false;
        }
        const divisionInput = document.querySelector('input[name="middleBusinessProject[0][0]"]');
        const projectInput = document.querySelector('input[name="middleBusinessProject[0][1]"]');
        const criteriaList = document.getElementById('criteriaList');
        if (!((divisionInput && divisionInput.value.trim()) || (projectInput && projectInput.value.trim()) || (criteriaList && criteriaList.children.length > 0))) {
            e.preventDefault();
            alert('評価対象事業部・プロジェクトを入力、または追加行を作成してください。');
            if (divisionInput) divisionInput.focus();
            return false;
        }
        const measurementItem = document.getElementById('measurementItem');
        if (measurementItem && !measurementItem.value.trim()) {
            e.preventDefault();
            alert('計測項目を入力してください。');
            measurementItem.focus();
            return false;
        }
        const unit = document.getElementById('unit');
        if (unit && !unit.value.trim()) {
            e.preventDefault();
            alert('単位を入力してください。');
            unit.focus();
            return false;
        }
        return true;
    }

    // leadingKpiInput.html 
    function preventIfInvalidLeadingKpi(e) {
        const leadingKpiDefinition = document.getElementById('leadingKpiDefinition');
        if (leadingKpiDefinition && !leadingKpiDefinition.value.trim()) {
            e.preventDefault();
            alert('指標定義（リーディングKPI）を入力してください。');
            leadingKpiDefinition.focus();
            return false;
        }
        const measurementItem = document.getElementById('measurementItem');
        if (measurementItem && !measurementItem.value.trim()) {
            e.preventDefault();
            alert('計測項目を入力してください。');
            measurementItem.focus();
            return false;
        }
        const unit = document.getElementById('unit');
        if (unit && !unit.value.trim()) {
            e.preventDefault();
            alert('単位を入力してください。');
            unit.focus();
            return false;
        }
        return true;
    }

    // 表フォーム送信ボタンのイベントバインディング
    var form = document.getElementById('outcomeMiddleKpiForm');
    var leadingForm = document.getElementById('leadingKpiForm');
    if (form) {
        var submitBtns = form.querySelectorAll('button[type="submit"]');
        submitBtns.forEach(function (btn) {
            btn.addEventListener('click', preventIfInvalidOutcomeMiddleKpi);
        });
    } else if (leadingForm) {
        var submitBtns2 = leadingForm.querySelectorAll('button[type="submit"]');
        submitBtns2.forEach(function (btn) {
            btn.addEventListener('click', preventIfInvalidLeadingKpi);
        });
    }

    // 入力フィールドイベントバインディング
    var middleKpiDefinition = document.getElementById('middleKpiDefinition');
    var indicatorSelect = document.getElementById('indicatorSelect');
    var unit = document.getElementById('unit');
    var measurementItem = document.getElementById('measurementItem');
    var division = document.querySelector('input[name="middleBusinessProject[0][0]"]');
    var project = document.querySelector('input[name="middleBusinessProject[0][1]"]');

    if (middleKpiDefinition) {
        middleKpiDefinition.addEventListener('input', validateMiddleIndicator);
    }
    if (indicatorSelect) {
        indicatorSelect.addEventListener('change', validateMiddleIndicator);
    }
    if (unit) {
        unit.addEventListener('input', validateMiddleIndicator);
    }
    if (measurementItem) {
        measurementItem.addEventListener('input', validateMiddleIndicator);
    }
    if (division) {
        division.addEventListener('input', validateMiddleIndicator);
        division.addEventListener('input', validateAllRequired);
    }
    if (project) {
        project.addEventListener('input', validateMiddleIndicator);
        project.addEventListener('input', validateAllRequired);
    }

    setCriteriaNameAttributes();
});

window.addCriteria = addCriteria;
