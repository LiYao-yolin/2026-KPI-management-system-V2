-- kpi_intermediateテーブルの初期化データ (MiddleKpi_test_data.csv の id=0,1,2,3)
DELETE FROM kpi_intermediate;

-- id=0: 生産効率向上指標
INSERT INTO kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    0, '生産効率向上指標', '単位時間あたり生産量', '個/時間',
    0, 10, 15, 30,
    8, 12, 18, 25,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: エネルギー削減指標（データが不完全）
INSERT INTO kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    1, 'エネルギー削減指標', '月間電力消費量', 'kWh',
    NULL, NULL, NULL, NULL,
    NULL, NULL, NULL, NULL,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 未定（極端な数値データ）
INSERT INTO kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    2, '未定', '未定', '未定',
    0.0000000001, 1.0000000001, 1000000000.0000000001, 2000000000.0000000001,
    -0.0000000001, 0, 100000.0000000001, 3000000000.0000000001,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 研究開発進捗指標
INSERT INTO kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    3, '研究開発進捗指標', '研究フェーズ完了率', '%',
    0, 15.5, 25, 35,
    18.2, 22.8, 28.5, 32.1,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);