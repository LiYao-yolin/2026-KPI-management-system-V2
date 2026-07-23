-- leading_kpiテーブルの初期化データ (LeadingKpi_test_data.csv の id=0,1,2,3)
DELETE FROM leading_kpi;

-- id=0: 設備稼働率改善
INSERT INTO leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    0, '設備稼働率改善', '設備稼働時間', '時間',
    0, 240, 360, 480,
    280, 320, 380, 450,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 再生可能エネルギー利用率（データが不完全）
INSERT INTO leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    1, '再生可能エネルギー利用率', '太陽光発電使用率', '%',
    NULL, NULL, NULL, NULL,
    NULL, NULL, NULL, NULL,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: クラウドマイグレーション進捗（極端な数値データ）
INSERT INTO leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    2, 'クラウドマイグレーション進捗', '移行完了システム数', 'システム',
    0.0000000001, 1.0000000001, 100000000, 200000000,
    -0.0000000001, 0, 100000, 3000000000,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 論文発表数
INSERT INTO leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    3, '論文発表数', '学術論文投稿数', '本',
    4, 8, 12, 16,
    10, 12, 14, 16,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);