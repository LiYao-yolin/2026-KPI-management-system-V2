-- kpi_targetテーブルの初期化データ (KpiTarget_test_data.csv の id=0,1,2,3)
DELETE FROM kpi_target;

-- id=0: 製造システム事業部, 5Gスマートファクトリー
INSERT INTO kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    0, '製造システム事業部', '5Gスマートファクトリー', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 研究開発本部, バイオ素材研究PJ
INSERT INTO kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    1, '研究開発本部', 'バイオ素材研究PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 未定, 未定
INSERT INTO kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    2, '未定', '未定', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 社会インフラ事業部, 衛星監視システム
INSERT INTO kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    3, '社会インフラ事業部', '衛星監視システム', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);