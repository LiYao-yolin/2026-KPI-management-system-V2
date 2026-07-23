-- outcome_kpiテーブルの初期化データ (OutcomeKpi_test_data.csv の id=0,1,2,3)
DELETE FROM outcome_kpi;

-- id=0: テーマID=0, 結果指標定義ID=0
INSERT INTO outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    0, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: テーマID=1, 結果指標定義ID=1
INSERT INTO outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: テーマID=2, 結果指標定義ID=0
INSERT INTO outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    2, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: テーマID=3, 結果指標定義ID=2
INSERT INTO outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    3, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);