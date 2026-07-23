DROP SCHEMA dev_schema CASCADE;
CREATE SCHEMA dev_schema;

-- 技術領域テーブル作成 (TechDomain Entityに準拠)
CREATE TABLE IF NOT EXISTS dev_schema.tech_domain (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 大テーマカテゴリテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.major_theme_category (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 主担当部門テーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.theme_division (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- DITCメンバーテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.ditc_member (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- セグメントテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.segment (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 方針テーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.policy (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- ライフサイクルテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.life_cycle (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- テーマテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.themes (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    custom_id VARCHAR(10),
    domain_id INTEGER,
    theme_category_id INTEGER,
    name VARCHAR(30) NOT NULL,
    division_id INTEGER,
    responsible_id INTEGER,
    segment_id INTEGER,
    policy_id INTEGER,
    life_cycle_id INTEGER,
    overview VARCHAR(500),
    expected_outcome VARCHAR(500),
    fiscal_year INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (domain_id) REFERENCES dev_schema.tech_domain(id),
    FOREIGN KEY (theme_category_id) REFERENCES dev_schema.major_theme_category(id),
    FOREIGN KEY (division_id) REFERENCES dev_schema.theme_division(id),
    FOREIGN KEY (responsible_id) REFERENCES dev_schema.ditc_member(id),
    FOREIGN KEY (segment_id) REFERENCES dev_schema.segment(id),
    FOREIGN KEY (policy_id) REFERENCES dev_schema.policy(id),
    FOREIGN KEY (life_cycle_id) REFERENCES dev_schema.life_cycle(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_definition (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS dev_schema.outcome_kpi (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    theme_id INTEGER NOT NULL,
    kpi_definition_id INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (theme_id) REFERENCES dev_schema.themes(id),
    FOREIGN KEY (kpi_definition_id) REFERENCES dev_schema.kpi_definition(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_intermediate (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    outcome_kpi_id INTEGER NOT NULL,
    definition VARCHAR(200) NOT NULL,
    measurement_item VARCHAR(100) NOT NULL,
    unit VARCHAR(10) NOT NULL,
    baseline_value DECIMAL(20, 10),
    last_year_value DECIMAL(20, 10),
    first_half_target DECIMAL(20, 10),
    annual_target DECIMAL(20, 10),
    q1_result DECIMAL(20, 10),
    q2_result DECIMAL(20, 10),
    q3_result DECIMAL(20, 10),
    q4_result DECIMAL(20, 10),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_target (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    middle_kpi_id INTEGER NOT NULL,
    business_division VARCHAR(20),
    project VARCHAR(20),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (middle_kpi_id) REFERENCES dev_schema.kpi_intermediate(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.leading_kpi (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    theme_id INTEGER NOT NULL,
    definition VARCHAR(200) NOT NULL,
    measurement_item VARCHAR(100) NOT NULL,
    unit VARCHAR(10) NOT NULL,
    baseline_value DECIMAL(20, 10),
    last_year_value DECIMAL(20, 10),
    first_half_target DECIMAL(20, 10),
    annual_target DECIMAL(20, 10),
    q1_result DECIMAL(20, 10),
    q2_result DECIMAL(20, 10),
    q3_result DECIMAL(20, 10),
    q4_result DECIMAL(20, 10),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (theme_id) REFERENCES dev_schema.themes(id)
);

DELETE FROM dev_schema.leading_kpi;
DELETE FROM dev_schema.kpi_target;
DELETE FROM dev_schema.kpi_intermediate;
DELETE FROM dev_schema.outcome_kpi;
DELETE FROM dev_schema.tech_domain;
DELETE FROM dev_schema.kpi_definition;
DELETE FROM dev_schema.themes;
DELETE FROM dev_schema.major_theme_category;
DELETE FROM dev_schema.theme_division;
DELETE FROM dev_schema.ditc_member;
DELETE FROM dev_schema.segment;
DELETE FROM dev_schema.policy;
DELETE FROM dev_schema.life_cycle;

-- tech_domain テーブルの初期化
INSERT INTO dev_schema.tech_domain (name, start_year, end_year, created_at, updated_at) VALUES
('AI・機械学習', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('クラウドコンピューティング', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('データサイエンス', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- major_theme_category テーブルの初期化
INSERT INTO dev_schema.major_theme_category (name, start_year, end_year, created_at, updated_at) VALUES
('サステナビリティ', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('インフラ高度化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('パートナーシップ', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- theme_division テーブルの初期化
INSERT INTO dev_schema.theme_division (name, start_year, end_year, created_at, updated_at) VALUES
('システム事業部', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('研究開発本部', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('AI・IoT事業部', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ditc_member テーブルの初期化
INSERT INTO dev_schema.ditc_member (name, created_at, updated_at) VALUES
('田中太郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('佐藤花子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('山田次郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- segment テーブルの初期化
INSERT INTO dev_schema.segment (name, start_year, end_year, created_at, updated_at) VALUES
('ビル・施設', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('デジタルソリューション', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('リテール・印刷', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- policy テーブルの初期化
INSERT INTO dev_schema.policy (name, start_year, end_year, created_at, updated_at) VALUES
('グリーントランスフォ－メーション', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('人への投資の抜本強化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Society5.0の実現', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- life_cycle テーブルの初期化
INSERT INTO dev_schema.life_cycle (name, start_year, end_year, created_at, updated_at) VALUES
('研究', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('開発', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('運用', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- kpi_definition テーブルの初期化
INSERT INTO dev_schema.kpi_definition (name, start_year, end_year, created_at, updated_at) VALUES
('売上高', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('利益率', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('品質指標', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- id=1: AIスマートファクトリー実現
INSERT INTO dev_schema.themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    'THM001', 1, 1, 'AIスマートファクトリー実現', 1, 1,
    1, 1, 1, 
    'AIとIoTを活用したスマートファクトリーの構築により、製造業のDXを推進し、生産性向上と品質管理を実現する。',
    '生産効率20%向上、不良品率5%削減、コスト10%削減を実現する。',
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 持続可能エネルギーマネジメント
INSERT INTO dev_schema.themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    NULL, NULL, NULL, '持続可能エネルギーマネジメント', NULL, NULL,
    NULL, NULL, NULL, NULL, NULL,
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 次世代クラウドインフラストラクチャー
INSERT INTO dev_schema.themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    '1234567890', 2, 2, '次世代クラウドインフラストラクチャー', 2, 2,
    2, 2, 2,
    '従来のオンプレミス環境から次世代クラウドインフラストラクチャへの全面移行を通じて、企業のデジタルトランスフォーメーションを加速させる包括的なソリューションの開発と実装を行います。マイクロサービスアーキテクチャの採用により、各システムコンポーネントの独立性と拡張性を確保し、コンテナ化技術とKubernetes基盤を活用したオーケストレーションシステムを構築します。AI駆動による自動スケーリング機能、リアルタイム監視システム、セキュリティ強化機能を統合し、DevOpsプラクティスに基づく継続的インテグレーション・デプロイメントパイプラインを実現します。',
    'インフラストラクチャ運用コストの大幅削減40%以上を実現し、システム全体の可用性99.9%以上の達成により、ビジネス継続性を確保します。自動スケーリング機能によるピーク時の処理能力向上300%、開発チームの生産性向上50%、デプロイメント頻度の向上10倍、平均復旧時間MTTR短縮80%を実現し、企業のデジタル競争力強化に貢献します。さらに、CO2排出量削減30%による環境負荷軽減、新規サービスの市場投入期間短縮60%、顧客満足度向上20%を通じて、持続可能で革新的なビジネス基盤の構築を達成',
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=4: 量子コンピューティング研究基盤
INSERT INTO dev_schema.themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    'THM004', 3, 3, '量子コンピューティング研究基盤', 3, 3,
    3, 3, 3,
    '量子コンピューティング技術の実用化に向けた研究開発基盤の構築。',
    '次世代コンピューティング技術の確立。',
    2026,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 設備稼働率改善
INSERT INTO dev_schema.leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    1, '設備稼働率改善', '設備稼働時間', '時間',
    0, 240, 360, 480,
    280, 320, 380, 450,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 再生可能エネルギー利用率（データが不完全）
INSERT INTO dev_schema.leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    2, '再生可能エネルギー利用率', '太陽光発電使用率', '%',
    NULL, NULL, NULL, NULL,
    NULL, NULL, NULL, NULL,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: クラウドマイグレーション進捗（極端な数値データ）
INSERT INTO dev_schema.leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    3, 'クラウドマイグレーション進捗', '移行完了システム数', 'システム',
    0.0000000001, 1.0000000001, 100000000, 200000000,
    -0.0000000001, 0, 100000, 3000000000,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=4: 論文発表数
INSERT INTO dev_schema.leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    4, '論文発表数', '学術論文投稿数', '本',
    4, 8, 12, 16,
    10, 12, 14, 16,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: テーマID=1, 結果指標定義ID=1
INSERT INTO dev_schema.outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: テーマID=2, 結果指標定義ID=2
INSERT INTO dev_schema.outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: テーマID=3, 結果指標定義ID=1
INSERT INTO dev_schema.outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    3, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=4: テーマID=4, 結果指標定義ID=3
INSERT INTO dev_schema.outcome_kpi (
    theme_id, kpi_definition_id, created_at, updated_at
) VALUES (
    4, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 生産効率向上指標
INSERT INTO dev_schema.kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    1, '生産効率向上指標', '単位時間あたり生産量', '個/時間',
    0, 10, 15, 30,
    8, 12, 18, 25,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: エネルギー削減指標（データが不完全）
INSERT INTO dev_schema.kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    2, 'エネルギー削減指標', '月間電力消費量', 'kWh',
    NULL, NULL, NULL, NULL,
    NULL, NULL, NULL, NULL,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 未定（極端な数値データ）
INSERT INTO dev_schema.kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    3, '未定', '未定', '未定',
    0.0000000001, 1.0000000001, 1000000000.0000000001, 2000000000.0000000001,
    -0.0000000001, 0, 100000.0000000001, 3000000000.0000000001,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=4: 研究開発進捗指標
INSERT INTO dev_schema.kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES (
    4, '研究開発進捗指標', '研究フェーズ完了率', '%',
    0, 15.5, 25, 35,
    18.2, 22.8, 28.5, 32.1,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 製造システム事業部, 5Gスマートファクトリー
INSERT INTO dev_schema.kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    1, '製造システム事業部', '5Gスマートファクトリー', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 研究開発本部, バイオ素材研究PJ
INSERT INTO dev_schema.kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    2, '研究開発本部', 'バイオ素材研究PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 未定, 未定
INSERT INTO dev_schema.kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    3, '未定', '未定', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=4: 社会インフラ事業部, 衛星監視システム
INSERT INTO dev_schema.kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES (
    4, '社会インフラ事業部', '衛星監視システム', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);