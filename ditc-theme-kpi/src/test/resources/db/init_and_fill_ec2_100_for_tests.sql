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

-- tech_domain テーブルの初期化
INSERT INTO dev_schema.tech_domain (name, start_year, end_year, created_at, updated_at) VALUES
('AI・機械学習', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('クラウドコンピューティング', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('データサイエンス', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('IoT・センサー技術', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('ブロックチェーン', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('サイバーセキュリティ', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('量子コンピューティング', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('5G・6G通信', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('AR・VR・MR', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('エッジコンピューティング', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- major_theme_category テーブルの初期化
INSERT INTO dev_schema.major_theme_category (name, start_year, end_year, created_at, updated_at) VALUES
('サステナビリティ', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('インフラ高度化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('パートナーシップ', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('デジタル変革', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('技術革新', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('人材育成', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('社会課題解決', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('グローバル展開', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('品質向上', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('コスト最適化', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- theme_division テーブルの初期化
INSERT INTO dev_schema.theme_division (name, start_year, end_year, created_at, updated_at) VALUES
('CPT', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('CCoE', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('SSI', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('DET', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('CT', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('PFT', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('SET', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('SPI', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('OSPO', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ditc_member テーブルの初期化
INSERT INTO dev_schema.ditc_member (name, created_at, updated_at) VALUES
('田中太郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('佐藤花子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('山田次郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('鈴木一郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('高橋美咲', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('伊藤健司', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('渡辺由美', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('中村隆志', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('小林恵子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('加藤雄大', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- segment テーブルの初期化
INSERT INTO dev_schema.segment (name, start_year, end_year, created_at, updated_at) VALUES
('ビル・施設', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('デジタルソリューション', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('リテール・印刷', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('自動車・輸送機器', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('電力・エネルギー', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('医療・ヘルスケア', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('製造業', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('通信・情報サービス', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('金融・保険', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('公共・行政', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- policy テーブルの初期化
INSERT INTO dev_schema.policy (name, start_year, end_year, created_at, updated_at) VALUES
('グリーントランスフォ－メーション', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('人への投資の抜本強化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Society5.0の実現', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('デジタル田園都市国家構想', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('経済安全保障の確保', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('カーボンニュートラル実現', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('新しい資本主義の実現', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('科学技術・イノベーション政策', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('全世代型社会保障', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('働き方改革の推進', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- life_cycle テーブルの初期化
INSERT INTO dev_schema.life_cycle (name, start_year, end_year, created_at, updated_at) VALUES
('研究', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('開発', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('運用', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('実証', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('商用化', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('最適化', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('維持管理', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('更新・改良', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('廃止・移行', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('評価・分析', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- kpi_definition テーブルの初期化
INSERT INTO dev_schema.kpi_definition (name, start_year, end_year, created_at, updated_at) VALUES
('売上高', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('利益率', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('品質指標', 2020, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('顧客満足度', 2019, 2027, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('生産性向上度', 2023, 2029, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('コスト削減率', 2018, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('イノベーション度', 2024, 2035, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('環境負荷削減度', 2020, 2032, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('従業員満足度', 2021, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('市場シェア', 2022, 2030, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 40 more themes for dev_schema.themes, fiscal_year=2025, random attribute IDs 1-10
INSERT INTO dev_schema.themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('THM005', 2, 3, 'スマートエネルギー管理', 4, 5, 6, 7, 8, 'エネルギー消費の最適化と再生可能エネルギーの導入を推進。', 'エネルギーコスト15%削減、CO2排出量10%削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM006', 3, 4, 'AI医療診断支援', 5, 6, 7, 8, 9, 'AIを活用した医療診断支援システムの開発。', '診断精度20%向上、医療現場の効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM007', 4, 5, 'IoT農業プラットフォーム', 6, 7, 8, 9, 10, 'IoT技術による農業の効率化と収穫量向上。', '収穫量25%増加、作業時間20%短縮。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM008', 5, 6, 'ブロックチェーン物流管理', 7, 8, 9, 10, 1, '物流管理にブロックチェーン技術を導入。', 'トレーサビリティ向上、物流コスト10%削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM009', 6, 7, '量子暗号通信基盤', 8, 9, 10, 1, 2, '量子暗号技術による安全な通信基盤の構築。', '通信セキュリティ強化、データ漏洩ゼロ。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM010', 7, 8, '5Gスマートシティ', 9, 10, 1, 2, 3, '5G技術を活用したスマートシティの実現。', '都市インフラの効率化、住民満足度向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM011', 8, 9, 'AR教育プラットフォーム', 3, 1, 2, 3, 4, 'AR技術による教育体験の向上。', '学習効果30%向上、教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM012', 9, 10, 'エッジAI監視システム', 1, 2, 3, 4, 5, 'エッジAIによるリアルタイム監視システムの開発。', '監視精度向上、運用コスト15%削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM013', 10, 1, 'クラウド製造管理', 2, 3, 4, 5, 6, 'クラウド技術を活用した製造管理システム。', '生産性20%向上、管理コスト10%削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM014', 1, 2, 'AI人材育成プログラム', 3, 4, 5, 6, 7, 'AI人材育成のための教育プログラム開発。', 'AI人材数30%増加、教育効果向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM015', 2, 3, 'IoTヘルスケアデバイス', 4, 5, 6, 7, 8, 'IoTデバイスによる健康管理の効率化。', '健康データ取得率向上、医療費削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM016', 3, 4, 'ブロックチェーン金融サービス', 5, 6, 7, 8, 9, '金融サービスにブロックチェーン技術を導入。', '取引安全性向上、手数料10%削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM017', 4, 5, '量子AI研究開発', 6, 7, 8, 9, 10, '量子技術とAIの融合による新技術開発。', '研究成果数増加、技術特許取得。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM018', 5, 6, '5G遠隔医療', 7, 8, 9, 10, 1, '5G技術を活用した遠隔医療システム。', '医療アクセス向上、診療効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM019', 6, 7, 'AR観光ガイド', 8, 9, 10, 1, 2, 'AR技術による観光ガイドサービスの提供。', '観光満足度向上、利用者数増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM020', 7, 8, 'エッジIoT農業', 9, 10, 1, 2, 3, 'エッジIoT技術による農業の効率化。', '収穫量増加、作業効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM021', 8, 9, 'クラウド物流最適化', 5, 1, 2, 3, 4, 'クラウド技術による物流最適化システム。', '物流コスト削減、配送効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM022', 9, 10, 'AI教育支援', 1, 2, 3, 4, 5, 'AIによる教育支援システムの開発。', '学習効果向上、教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM023', 10, 1, 'IoT製造ライン監視', 2, 3, 4, 5, 6, 'IoT技術による製造ライン監視システム。', '監視精度向上、生産性向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM024', 1, 2, 'ブロックチェーン医療記録', 3, 4, 5, 6, 7, '医療記録管理にブロックチェーン技術を導入。', '記録安全性向上、管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM025', 2, 3, '量子セキュリティ基盤', 4, 5, 6, 7, 8, '量子技術によるセキュリティ基盤の構築。', 'セキュリティ強化、データ漏洩防止。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM026', 3, 4, '5Gスマート農業', 5, 6, 7, 8, 9, '5G技術を活用したスマート農業システム。', '収穫量増加、農業効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM027', 4, 5, 'AR医療トレーニング', 6, 7, 8, 9, 10, 'AR技術による医療トレーニングシステム。', 'トレーニング効果向上、医療技術向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM028', 5, 6, 'エッジAI製造管理', 7, 8, 9, 10, 1, 'エッジAIによる製造管理システムの開発。', '生産性向上、管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM029', 6, 7, 'クラウド教育プラットフォーム', 8, 9, 10, 1, 2, 'クラウド技術による教育プラットフォームの構築。', '学習効果向上、教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM030', 7, 8, 'AI物流最適化', 9, 10, 1, 2, 3, 'AI技術による物流最適化システム。', '物流コスト削減、配送効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM031', 8, 9, 'IoT健康管理', 6, 1, 2, 3, 4, 'IoT技術による健康管理システムの開発。', '健康データ取得率向上、医療費削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM032', 9, 10, 'ブロックチェーン教育記録', 1, 2, 3, 4, 5, '教育記録管理にブロックチェーン技術を導入。', '記録安全性向上、管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM033', 10, 1, '量子AI医療診断', 2, 3, 4, 5, 6, '量子技術とAIによる医療診断支援システム。', '診断精度向上、医療現場の効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM034', 1, 2, '5G遠隔教育', 3, 4, 5, 6, 7, '5G技術を活用した遠隔教育システム。', '教育アクセス向上、学習効果向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM035', 2, 3, 'AR観光体験', 4, 5, 6, 7, 8, 'AR技術による観光体験サービスの提供。', '観光満足度向上、利用者数増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM036', 3, 4, 'エッジIoT医療', 5, 6, 7, 8, 9, 'エッジIoT技術による医療システムの開発。', '医療効率化、健康データ取得率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM037', 4, 5, 'クラウド農業管理', 6, 7, 8, 9, 10, 'クラウド技術による農業管理システムの構築。', '収穫量増加、管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM038', 5, 6, 'AI教育プラットフォーム', 7, 8, 9, 10, 1, 'AI技術による教育プラットフォームの開発。', '学習効果向上、教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM039', 6, 7, 'IoT物流監視', 8, 9, 10, 1, 2, 'IoT技術による物流監視システムの開発。', '監視精度向上、物流コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM040', 7, 8, 'ブロックチェーン健康管理', 9, 10, 1, 2, 3, '健康管理にブロックチェーン技術を導入。', '健康データ安全性向上、医療費削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM041', 8, 9, '量子AI農業', 1, 1, 2, 3, 4, '量子技術とAIによる農業効率化。', '収穫量増加、作業効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM042', 9, 10, '5G医療アクセス', 1, 2, 3, 4, 5, '5G技術を活用した医療アクセス向上システム。', '医療アクセス向上、診療効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM043', 10, 1, 'AR教育体験', 2, 3, 4, 5, 6, 'AR技術による教育体験サービスの提供。', '学習効果向上、教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM044', 1, 2, 'エッジAI観光ガイド', 3, 4, 5, 6, 7, 'エッジAIによる観光ガイドサービスの開発。', '観光満足度向上、利用者数増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM045', 1, 2, 'AI画像診断強化', 3, 4, 5, 6, 7, 'AIによる医療画像診断の精度向上。', '診断精度10%向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM046', 2, 3, 'IoTスマート農業', 4, 5, 6, 7, 8, 'IoT技術で農業の自動化を推進。', '作業効率20%向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM047', 3, 4, 'ブロックチェーン金融', 5, 6, 7, 8, 9, '金融取引にブロックチェーンを導入。', '取引安全性強化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM048', 4, 5, '量子AI研究', 6, 7, 8, 9, 10, '量子技術とAIの融合研究。', '新技術特許取得。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM049', 5, 6, '5G遠隔医療', 7, 8, 9, 10, 1, '5Gで遠隔医療サービスを拡充。', '医療アクセス向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM050', 6, 7, 'AR観光体験', 8, 9, 10, 1, 2, 'AR技術で観光体験を強化。', '観光満足度向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM051', 7, 8, 'エッジAI監視', 9, 10, 1, 2, 3, 'エッジAIによる監視システム開発。', '監視精度向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM052', 8, 9, 'クラウド物流管理', 9, 1, 2, 3, 4, 'クラウドで物流管理を最適化。', '物流コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM053', 9, 10, 'AI教育支援', 1, 2, 3, 4, 5, 'AIによる教育支援システム。', '学習効果向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM054', 10, 1, 'IoT製造ライン監視', 2, 3, 4, 5, 6, 'IoTで製造ライン監視を強化。', '生産性向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM055', 1, 2, 'ブロックチェーン医療記録', 3, 4, 5, 6, 7, '医療記録管理にブロックチェーン導入。', '記録安全性向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM056', 2, 3, '量子セキュリティ基盤', 4, 5, 6, 7, 8, '量子技術でセキュリティ基盤構築。', 'データ漏洩防止。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM057', 3, 4, '5Gスマート農業', 5, 6, 7, 8, 9, '5Gでスマート農業を推進。', '収穫量増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM058', 4, 5, 'AR医療トレーニング', 6, 7, 8, 9, 10, 'ARで医療トレーニングを強化。', '医療技術向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM059', 5, 6, 'エッジAI製造管理', 7, 8, 9, 10, 1, 'エッジAIで製造管理を最適化。', '管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM060', 6, 7, 'クラウド教育プラットフォーム', 8, 9, 10, 1, 2, 'クラウドで教育プラットフォーム構築。', '教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM061', 7, 8, 'AI物流最適化', 9, 10, 1, 2, 3, 'AIで物流最適化システム開発。', '配送効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM062', 8, 9, 'IoT健康管理', 9, 1, 2, 3, 4, 'IoTで健康管理システム開発。', '健康データ取得率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM063', 9, 10, 'ブロックチェーン教育記録', 1, 2, 3, 4, 5, '教育記録管理にブロックチェーン導入。', '管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM064', 10, 1, '量子AI医療診断', 2, 3, 4, 5, 6, '量子技術とAIで医療診断支援。', '診断精度向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM065', 1, 2, '5G遠隔教育', 3, 4, 5, 6, 7, '5Gで遠隔教育システム開発。', '教育アクセス向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM066', 2, 3, 'AR観光体験', 4, 5, 6, 7, 8, 'AR技術で観光体験サービス提供。', '利用者数増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM067', 3, 4, 'エッジIoT医療', 5, 6, 7, 8, 9, 'エッジIoTで医療システム開発。', '健康データ取得率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM068', 4, 5, 'クラウド農業管理', 6, 7, 8, 9, 10, 'クラウドで農業管理システム構築。', '収穫量増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM069', 5, 6, 'AI教育プラットフォーム', 7, 8, 9, 10, 1, 'AIで教育プラットフォーム開発。', '教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM070', 6, 7, 'IoT物流監視', 8, 9, 10, 1, 2, 'IoTで物流監視システム開発。', '物流コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM071', 7, 8, 'ブロックチェーン健康管理', 9, 10, 1, 2, 3, '健康管理にブロックチェーン導入。', '医療費削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM072', 8, 9, '量子AI農業', 3, 1, 2, 3, 4, '量子技術とAIで農業効率化。', '作業効率向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM073', 9, 10, '5G医療アクセス', 1, 2, 3, 4, 5, '5Gで医療アクセス向上。', '診療効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM074', 10, 1, 'AR教育体験', 2, 3, 4, 5, 6, 'AR技術で教育体験サービス提供。', '教育コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM075', 1, 2, 'エッジAI観光ガイド', 3, 4, 5, 6, 7, 'エッジAIで観光ガイドサービス開発。', '利用者数増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM076', 2, 3, 'スマートエネルギー管理', 4, 5, 6, 7, 8, 'エネルギー消費最適化推進。', 'CO2排出量削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM077', 3, 4, 'AI医療診断支援', 5, 6, 7, 8, 9, 'AIで医療診断支援システム開発。', '医療現場効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM078', 4, 5, 'IoT農業プラットフォーム', 6, 7, 8, 9, 10, 'IoTで農業効率化。', '収穫量増加。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM079', 5, 6, 'ブロックチェーン物流管理', 7, 8, 9, 10, 1, '物流管理にブロックチェーン導入。', '物流コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM080', 6, 7, '量子暗号通信基盤', 8, 9, 10, 1, 2, '量子暗号通信基盤構築。', '通信セキュリティ強化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM081', 7, 8, '5Gスマートシティ', 9, 10, 1, 2, 3, '5Gでスマートシティ実現。', '住民満足度向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM082', 8, 9, 'AR教育プラットフォーム', 2, 1, 2, 3, 4, 'ARで教育体験向上。', '学習効果向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM083', 9, 10, 'エッジAI監視システム', 1, 2, 3, 4, 5, 'エッジAIで監視システム開発。', '運用コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('THM084', 10, 1, 'クラウド製造管理', 2, 3, 4, 5, 6, 'クラウドで製造管理システム開発。', '管理コスト削減。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Regenerated leading_kpi values for theme_id distribution (most themes have one, some have two, some have none)
INSERT INTO dev_schema.leading_kpi (
    theme_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES
-- Themes 1-10: each has one KPI
(1, 'AI人材育成率', '育成率', '%', 50, 55, 60, 65, 56, 61, 63, 64, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(2, 'IoTデバイス稼働率', '稼働率', '%', 80, 82, 85, 88, 83, 86, 87, 89, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(3, 'クラウド利用率', '利用率', '%', 70, 75, 80, 85, 76, 81, 84, 84, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(4, 'ブロックチェーン取引速度', '取引速度', '秒', 10, 9, 8, 7, 9, 8, 7, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(5, 'エネルギーコスト削減率', '削減率', '%', 15, 16, 17, 18, 16, 17, 18, 17, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(60, 'AI診断件数', '診断件数', '件', 500, 600, 700, 800, 620, 720, 780, 810, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(7, '量子暗号通信速度', '通信速度', 'Gbps', 1.2, 1.3, 1.4, 1.5, 1.3, 1.4, 1.5, 1.4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(8, '5G通信安定性', '安定性', '%', 98, 98.5, 99, 99.5, 98.6, 99.1, 99.3, 99.7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(9, 'AR教育満足度', '満足度', '%', 80, 82, 85, 88, 83, 86, 87, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(10, 'エッジAI監視件数', '監視件数', '件', 300, 350, 400, 450, 360, 410, 430, 460, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual

-- Themes 11-20: each has one KPI, theme 12 and 15 have two
(11, 'クラウド製造効率', '効率', '%', 60, 65, 70, 75, 66, 71, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(12, 'AI人材増加率', '増加率', '%', 10, 12, 15, 20, 13, 16, 18, 21, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(12, 'AI診断精度', '診断精度', '%', 85, 88, 90, 92, 89, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(13, 'IoT健康データ精度', '精度', '%', 85, 87, 90, 92, 88, 91, 93, 94, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(14, 'ブロックチェーン教育記録精度', '精度', '%', 90, 92, 94, 96, 93, 95, 97, 95, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(15, '量子AI診断速度', '診断速度', '秒', 5, 4.5, 4, 3.5, 4.4, 4.1, 3.8, 3.5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(15, 'AI人材育成数', '育成人数', '人', 100, 120, 150, 200, 130, 160, 180, 190, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(16, '5G遠隔教育利用者数', '利用者数', '人', 1000, 1200, 1500, 2000, 1300, 1600, 1800, 2100, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(17, 'AR観光体験満足度', '満足度', '%', 75, 78, 80, 85, 79, 82, 84, 83, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(18, 'エッジAI製造管理効率', '効率', '%', 65, 68, 72, 75, 69, 73, 74, 76, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(19, 'クラウド教育プラットフォーム利用率', '利用率', '%', 60, 65, 70, 75, 66, 71, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(20, 'AI物流最適化率', '最適化率', '%', 20, 22, 25, 30, 23, 26, 28, 32, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual

-- Themes 21-40: each has one KPI, theme 22, 27, 31, 36 have two
(21, 'IoT健康管理件数', '管理件数', '件', 400, 450, 500, 550, 460, 510, 530, 540, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(22, 'ブロックチェーン教育記録件数', '記録件数', '件', 600, 650, 700, 750, 660, 710, 740, 760, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(22, 'IoT健康データ取得率', '取得率', '%', 80, 82, 85, 88, 83, 86, 87, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(23, '量子AI農業効率', '効率', '%', 70, 72, 75, 78, 73, 76, 77, 79, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(24, '5G医療アクセス件数', 'アクセス件数', '件', 800, 850, 900, 950, 860, 910, 940, 940, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(25, 'AR教育体験効果', '効果', '%', 60, 65, 70, 75, 66, 71, 74, 76, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(26, 'エッジAI観光ガイド利用率', '利用率', '%', 55, 60, 65, 70, 61, 66, 68, 69, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(27, 'スマートエネルギー消費率', '消費率', '%', 30, 32, 35, 38, 33, 36, 37, 39, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(27, '5G遠隔教育アクセス数', 'アクセス数', '回', 2000, 2200, 2500, 3000, 2300, 2600, 2900, 2990, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(28, 'AI医療診断件数', '診断件数', '件', 700, 750, 800, 850, 760, 810, 830, 860, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(29, 'IoT農業収穫量', '収穫量', 'kg', 6000, 6200, 6400, 6600, 6300, 6500, 6700, 6500, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(29, 'エッジAI監視精度', '監視精度', '%', 90, 92, 94, 96, 93, 95, 97, 98, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(30, 'ブロックチェーン物流件数', '物流件数', '件', 1200, 1300, 1400, 1500, 1320, 1420, 1480, 1490, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(31, '量子暗号通信成功率', '成功率', '%', 99.6, 99.7, 99.8, 99.9, 99.7, 99.8, 99.9, 100, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(31, 'IoT健康管理精度', '管理精度', '%', 85, 87, 90, 92, 88, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(32, '5Gスマートシティ満足度', '満足度', '%', 85, 87, 90, 92, 88, 91, 93, 94, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(33, 'AR教育プラットフォーム利用者数', '利用者数', '人', 500, 600, 700, 800, 620, 720, 780, 790, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(34, 'エッジAI監視精度', '精度', '%', 92, 93, 94, 95, 93, 94, 95, 96, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(35, 'クラウド製造管理件数', '管理件数', '件', 300, 350, 400, 450, 360, 410, 430, 440, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(36, 'AI人材育成数', '育成人数', '人', 120, 140, 160, 180, 150, 170, 175, 185, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(36, 'AR観光満足度', '満足度', '%', 75, 78, 80, 85, 79, 82, 84, 83, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(37, 'IoTヘルスケアデータ取得率', '取得率', '%', 82, 84, 86, 88, 85, 87, 88, 89, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(38, 'ブロックチェーン金融取引数', '取引数', '件', 900, 950, 1000, 1050, 960, 1010, 1040, 1040, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(38, 'ブロックチェーン教育記録数', '記録数', '件', 500, 600, 700, 800, 620, 720, 780, 810, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(39, '量子AI研究成果数', '成果数', '件', 10, 12, 15, 18, 13, 16, 17, 17, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual
(39, '5G都市インフラ稼働率', '稼働率', '%', 95, 96, 97, 98, 96, 97, 98, 99, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(40, '5G遠隔医療利用者数', '利用者数', '人', 800, 900, 1000, 1100, 920, 1020, 1080, 1120, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 >= annual
(40, 'エッジAI観光ガイド利用者数', '利用者数', '人', 300, 350, 400, 500, 360, 410, 480, 490, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- q4 < annual

-- Themes 41-80: each has one KPI, themes 45, 52, 60, 65, 70, 75 have two, themes 50, 55, 62, 68, 73 have none
(41, 'AR観光ガイド満足度', '満足度', '%', 78, 80, 82, 85, 81, 83, 84, 86, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(42, 'エッジIoT農業効率', '効率', '%', 68, 70, 72, 75, 71, 73, 74, 76, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(43, 'クラウド物流最適化率', '最適化率', '%', 72, 74, 76, 78, 75, 77, 78, 79, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(44, 'AI教育支援効果', '効果', '%', 65, 68, 70, 73, 69, 71, 72, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(45, 'IoT製造ライン監視精度', '精度', '%', 88, 89, 90, 91, 89, 90, 91, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(45, 'IoT物流監視精度', '精度', '%', 90, 91, 92, 93, 91, 92, 93, 94, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(46, 'ブロックチェーン医療記録件数', '記録件数', '件', 400, 450, 500, 550, 460, 510, 530, 560, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(47, '量子セキュリティ強化率', '強化率', '%', 95, 96, 97, 98, 96, 97, 98, 99, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(48, '5Gスマート農業収穫量', '収穫量', 'kg', 7000, 7200, 7400, 7600, 7300, 7500, 7700, 7800, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(49, 'AR医療トレーニング効果', '効果', '%', 80, 82, 84, 86, 83, 85, 86, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
-- 50: no KPI
(51, 'クラウド教育プラットフォーム満足度', '満足度', '%', 90, 92, 94, 96, 93, 95, 97, 98, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(52, 'AI物流最適化件数', '件数', '件', 600, 650, 700, 750, 660, 710, 740, 760, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(52, 'AI教育プラットフォーム効果', '効果', '%', 68, 70, 72, 74, 71, 73, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(53, 'IoT健康管理精度', '精度', '%', 87, 88, 89, 90, 88, 89, 90, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(54, 'ブロックチェーン教育記録精度', '精度', '%', 93, 94, 95, 96, 94, 95, 96, 97, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
-- 55: no KPI
(56, '5G遠隔教育アクセス数', 'アクセス数', '回', 2500, 2700, 2900, 3100, 2750, 2950, 3050, 3150, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(57, 'AR観光体験利用者数', '利用者数', '人', 400, 450, 500, 550, 460, 510, 530, 560, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(58, 'エッジIoT医療効率', '効率', '%', 75, 77, 79, 81, 78, 80, 81, 82, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(59, 'クラウド農業管理収穫量', '収穫量', 'kg', 8000, 8200, 8400, 8600, 8300, 8500, 8700, 8800, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 'AI教育プラットフォーム効果', '効果', '%', 68, 70, 72, 74, 71, 73, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 'IoT健康管理精度', '精度', '%', 87, 88, 89, 90, 88, 89, 90, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(61, 'IoT物流監視精度', '精度', '%', 90, 91, 92, 93, 91, 92, 93, 94, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
-- 62: no KPI
(63, '量子AI農業効率', '効率', '%', 73, 75, 77, 79, 76, 78, 79, 80, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(64, '5G医療アクセス満足度', '満足度', '%', 88, 90, 92, 94, 91, 93, 94, 95, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(65, 'AR教育体験利用率', '利用率', '%', 80, 82, 84, 86, 83, 85, 86, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(65, 'AR教育体験効果', '効果', '%', 60, 65, 70, 75, 66, 71, 74, 76, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(66, 'エッジAI観光ガイド利用者数', '利用者数', '人', 320, 370, 420, 470, 380, 430, 460, 480, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(67, 'スマートエネルギー消費率', '消費率', '%', 32, 34, 36, 38, 35, 37, 38, 39, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
-- 68: no KPI
(69, 'IoT農業収穫量', '収穫量', 'kg', 5200, 5400, 5600, 5800, 5500, 5700, 5900, 6000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 'ブロックチェーン物流管理精度', '精度', '%', 95, 96, 97, 98, 96, 97, 98, 99, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 'ブロックチェーン健康管理件数', '件数', '件', 350, 400, 450, 500, 410, 460, 480, 510, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(71, '量子暗号通信成功率', '成功率', '%', 99.7, 99.8, 99.9, 100, 99.8, 99.9, 100, 100, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(72, '5Gスマートシティ利用者数', '利用者数', '人', 900, 950, 1000, 1050, 960, 1010, 1040, 1060, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(73, 'AR教育プラットフォーム効果', '効果', '%', 85, 87, 89, 91, 88, 90, 91, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(73, 'AR観光体験利用者数', '利用者数', '人', 400, 450, 500, 550, 460, 510, 530, 560, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(74, 'エッジAI監視件数', '監視件数', '件', 320, 370, 420, 470, 380, 430, 460, 480, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(75, 'クラウド製造管理効率', '効率', '%', 62, 67, 72, 77, 68, 73, 76, 78, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(75, 'AI人材育成率', '育成率', '%', 52, 57, 62, 67, 58, 63, 65, 68, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(76, 'IoT健康データ取得率', '取得率', '%', 83, 85, 87, 89, 86, 88, 89, 90, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(77, 'ブロックチェーン教育記録数', '記録数', '件', 520, 620, 720, 820, 640, 740, 800, 830, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(78, '量子AI診断精度', '精度', '%', 93, 94, 95, 96, 94, 95, 96, 97, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(79, '5G遠隔教育アクセス数', 'アクセス数', '回', 2200, 2400, 2600, 2800, 2450, 2650, 2750, 2850, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(80, 'クラウド教育プラットフォーム満足度', '満足度', '%', 90, 92, 94, 96, 93, 95, 97, 98, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 80 outcome_kpi (theme_id random, most themes have one, some have two, some have none)
INSERT INTO dev_schema.outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES
(23, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(28, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(33, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(77, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(74, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(44, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(78, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(34, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(56, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(74, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(22, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(80, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(14, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(37, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(13, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(35, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(38, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(43, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(62, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(68, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(59, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(27, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(79, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(21, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(18, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(20, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(72, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(53, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(54, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(41, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(46, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(71, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(16, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(66, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(31, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(36, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(30, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(73, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(26, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(57, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(23, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(52, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(25, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(55, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(17, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(47, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(64, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(32, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(20, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(76, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(58, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(63, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(29, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(40, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(61, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(48, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(50, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(39, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(55, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(45, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(69, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(19, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(51, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(42, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 80 kpi_intermediate (outcome_kpi_id 1-80, half q4_result < annual_target, half q4_result >= annual_target)
INSERT INTO dev_schema.kpi_intermediate (
    outcome_kpi_id, definition, measurement_item, unit,
    baseline_value, last_year_value, first_half_target, annual_target,
    q1_result, q2_result, q3_result, q4_result,
    created_at, updated_at
) VALUES
-- q4_result < annual_target (1-40)
(20, 'エッジAI製造管理効率', '効率', '%', 65, 68, 72, 75, 69, 73, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(63, 'IoT健康管理件数', '管理件数', '件', 400, 450, 500, 550, 460, 510, 530, 550, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, '量子暗号通信速度', '通信速度', 'Gbps', 1.2, 1.3, 1.4, 1.5, 1.3, 1.4, 1.5, 1.4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'ブロックチェーン取引速度', '取引速度', '秒', 10, 9, 8, 7, 9, 8, 7, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(47, '量子暗号通信速度', '通信速度', 'Gbps', 1.2, 1.3, 1.4, 1.5, 1.3, 1.4, 1.5, 1.5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(66, '量子AI農業効率', '効率', '%', 70, 72, 75, 78, 73, 76, 77, 78, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(48, '5G通信安定性', '安定性', '%', 98, 98.5, 99, 99.5, 98.6, 99.1, 99.3, 99.5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(31, 'AI医療診断件数', '診断件数', '件', 700, 750, 800, 850, 760, 810, 830, 840, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(45, 'エネルギーコスト削減率', '削減率', '%', 15, 16, 17, 18, 16, 17, 18, 18, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(74, 'ブロックチェーン物流件数', '物流件数', '件', 1200, 1300, 1400, 1500, 1320, 1420, 1480, 1500, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(51, 'クラウド製造効率', '効率', '%', 60, 65, 70, 75, 66, 71, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(55, 'ブロックチェーン教育記録精度', '精度', '%', 90, 92, 94, 96, 93, 95, 97, 96, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(34, 'ブロックチェーン物流件数', '物流件数', '件', 1200, 1300, 1400, 1500, 1320, 1420, 1480, 1490, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(61, 'クラウド教育プラットフォーム利用率', '利用率', '%', 60, 65, 70, 75, 66, 71, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(53, 'AI診断精度', '診断精度', '%', 85, 88, 90, 92, 89, 91, 93, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(24, 'ブロックチェーン教育記録件数', '記録件数', '件', 600, 650, 700, 750, 660, 710, 740, 749, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(56, '量子AI診断速度', '診断速度', '秒', 5, 4.5, 4, 3.5, 4.4, 4.1, 3.8, 3.5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'IoTデバイス稼働率', '稼働率', '%', 80, 82, 85, 88, 83, 86, 87, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(77, '5Gスマートシティ満足度', '満足度', '%', 85, 87, 90, 92, 88, 91, 93, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, 'クラウド製造効率', '効率', '%', 60, 65, 70, 75, 66, 71, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(21, 'クラウド教育プラットフォーム利用率', '利用率', '%', 60, 65, 70, 75, 66, 71, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(32, 'IoT農業収穫量', '収穫量', 'kg', 6000, 6200, 6400, 6600, 6300, 6500, 6700, 6500, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(35, '量子暗号通信成功率', '成功率', '%', 99.6, 99.7, 99.8, 99.9, 99.7, 99.8, 99.9, 99.8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(50, 'エッジAI監視件数', '監視件数', '件', 300, 350, 400, 450, 360, 410, 430, 450, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'エネルギーコスト削減率', '削減率', '%', 15, 16, 17, 18, 16, 17, 18, 17, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(29, 'エッジAI観光ガイド利用率', '利用率', '%', 55, 60, 65, 70, 61, 66, 68, 69, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, '5G通信安定性', '安定性', '%', 98, 98.5, 99, 99.5, 98.6, 99.1, 99.3, 99.4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(79, 'エッジAI監視精度', '精度', '%', 92, 93, 94, 95, 93, 94, 95, 95, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(25, 'IoT健康データ取得率', '取得率', '%', 80, 82, 85, 88, 83, 86, 87, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(78, 'AR教育プラットフォーム利用者数', '利用者数', '人', 500, 600, 700, 800, 620, 720, 780, 800, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(36, 'IoT健康管理精度', '管理精度', '%', 85, 87, 90, 92, 88, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(38, 'AR教育プラットフォーム利用者数', '利用者数', '人', 500, 600, 700, 800, 620, 720, 780, 790, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(49, 'AR教育満足度', '満足度', '%', 80, 82, 85, 88, 83, 86, 87, 88, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(68, 'AR教育体験効果', '効果', '%', 60, 65, 70, 75, 66, 71, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(67, '5G医療アクセス件数', 'アクセス件数', '件', 800, 850, 900, 950, 860, 910, 940, 950, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(59, 'AR観光体験満足度', '満足度', '%', 75, 78, 80, 85, 79, 82, 84, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(1, 'AI人材育成率', '育成率', '%', 50, 55, 60, 65, 56, 61, 63, 64, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(76, 'IoT健康管理精度', '管理精度', '%', 85, 87, 90, 92, 88, 91, 93, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'クラウド利用率', '利用率', '%', 70, 75, 80, 85, 76, 81, 84, 84, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'AR教育満足度', '満足度', '%', 80, 82, 85, 88, 83, 86, 87, 87, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(39, 'エッジAI監視精度', '精度', '%', 92, 93, 94, 95, 93, 94, 95, 94, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(64, 'ブロックチェーン教育記録件数', '記録件数', '件', 600, 650, 700, 750, 660, 710, 740, 750, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(23, 'IoT健康管理件数', '管理件数', '件', 400, 450, 500, 550, 460, 510, 530, 540, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(16, '量子AI診断速度', '診断速度', '秒', 5, 4.5, 4, 3.5, 4.4, 4.1, 3.8, 3.4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 'スマートエネルギー消費率', '消費率', '%', 30, 32, 35, 38, 33, 36, 37, 38, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(73, 'エッジAI監視精度', '監視精度', '%', 90, 92, 94, 96, 93, 95, 97, 96, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(41, 'AI人材育成率', '育成率', '%', 50, 55, 60, 65, 56, 61, 63, 65, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(75, '量子暗号通信成功率', '成功率', '%', 99.6, 99.7, 99.8, 99.9, 99.7, 99.8, 99.9, 99.9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(72, 'IoT農業収穫量', '収穫量', 'kg', 6000, 6200, 6400, 6600, 6300, 6500, 6700, 6600, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 'AI診断件数', '診断件数', '件', 500, 600, 700, 800, 620, 720, 780, 790, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(43, 'クラウド利用率', '利用率', '%', 70, 75, 80, 85, 76, 81, 84, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(22, 'AI物流最適化率', '最適化率', '%', 20, 22, 25, 30, 23, 26, 28, 29, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(52, 'AI人材増加率', '増加率', '%', 10, 12, 15, 20, 13, 16, 18, 20, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(62, 'AI物流最適化率', '最適化率', '%', 20, 22, 25, 30, 23, 26, 28, 30, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(58, '5G遠隔教育利用者数', '利用者数', '人', 1000, 1200, 1500, 2000, 1300, 1600, 1800, 2000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(17, 'AI人材育成数', '育成人数', '人', 100, 120, 150, 200, 130, 160, 180, 190, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, 'AI人材増加率', '増加率', '%', 10, 12, 15, 20, 13, 16, 18, 19, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(54, 'IoT健康データ精度', '精度', '%', 85, 87, 90, 92, 88, 91, 93, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(14, 'IoT健康データ精度', '精度', '%', 85, 87, 90, 92, 88, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 'エッジAI製造管理効率', '効率', '%', 65, 68, 72, 75, 69, 73, 74, 75, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(65, 'IoT健康データ取得率', '取得率', '%', 80, 82, 85, 88, 83, 86, 87, 88, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(42, 'IoTデバイス稼働率', '稼働率', '%', 80, 82, 85, 88, 83, 86, 87, 89, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(44, 'ブロックチェーン取引速度', '取引速度', '秒', 10, 9, 8, 7, 9, 8, 7, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(46, 'AI診断件数', '診断件数', '件', 500, 600, 700, 800, 620, 720, 780, 800, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(27, '5G医療アクセス件数', 'アクセス件数', '件', 800, 850, 900, 950, 860, 910, 940, 940, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(30, 'スマートエネルギー消費率', '消費率', '%', 30, 32, 35, 38, 33, 36, 37, 37, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(33, 'エッジAI監視精度', '監視精度', '%', 90, 92, 94, 96, 93, 95, 97, 95, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(40, 'クラウド製造管理件数', '管理件数', '件', 300, 350, 400, 450, 360, 410, 430, 440, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(26, '量子AI農業効率', '効率', '%', 70, 72, 75, 78, 73, 76, 77, 77, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(19, 'AR観光体験満足度', '満足度', '%', 75, 78, 80, 85, 79, 82, 84, 83, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(69, 'エッジAI観光ガイド利用率', '利用率', '%', 55, 60, 65, 70, 61, 66, 68, 70, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(15, 'ブロックチェーン教育記録精度', '精度', '%', 90, 92, 94, 96, 93, 95, 97, 95, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'エッジAI監視件数', '監視件数', '件', 300, 350, 400, 450, 360, 410, 430, 440, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(18, '5G遠隔教育利用者数', '利用者数', '人', 1000, 1200, 1500, 2000, 1300, 1600, 1800, 1900, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(57, 'AI人材育成数', '育成人数', '人', 100, 120, 150, 200, 130, 160, 180, 200, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(80, 'クラウド製造管理件数', '管理件数', '件', 300, 350, 400, 450, 360, 410, 430, 450, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(13, 'AI診断精度', '診断精度', '%', 85, 88, 90, 92, 89, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(71, 'AI医療診断件数', '診断件数', '件', 700, 750, 800, 850, 760, 810, 830, 850, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(28, 'AR教育体験効果', '効果', '%', 60, 65, 70, 75, 66, 71, 74, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(37, '5Gスマートシティ満足度', '満足度', '%', 85, 87, 90, 92, 88, 91, 93, 91, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 80 kpi_target (middle_kpi_id 1-80)
INSERT INTO dev_schema.kpi_target (
    middle_kpi_id, business_division, project, created_at, updated_at
) VALUES
(1, '製造システム事業部', '5Gスマートファクトリー', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, '研究開発本部', 'バイオ素材研究PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'AI・IoT事業部', 'AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'デジタルサービス事業部', 'クラウド物流PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, '社会インフラ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'エネルギー事業部', 'AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'ヘルスケア事業部', '量子暗号PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, 'モビリティ事業部', '5G通信PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'セキュリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'コンサルティング事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, '製造システム事業部', 'クラウド製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, '研究開発本部', 'AI人材育成PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(13, 'AI・IoT事業部', 'AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(14, 'デジタルサービス事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(15, '社会インフラ事業部', 'ブロックチェーン教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(16, 'エネルギー事業部', '量子AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(17, 'ヘルスケア事業部', 'AI人材育成PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(18, 'モビリティ事業部', '5G遠隔教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(19, 'セキュリティ事業部', 'AR観光PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(20, 'コンサルティング事業部', 'エッジAI製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(21, '製造システム事業部', 'クラウド教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(22, '研究開発本部', 'AI物流PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(23, 'AI・IoT事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(24, 'デジタルサービス事業部', 'ブロックチェーン教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(25, '社会インフラ事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(26, 'エネルギー事業部', '量子AI農業PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(27, 'ヘルスケア事業部', '5G医療PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(28, 'モビリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(29, 'セキュリティ事業部', 'エッジAI観光PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(30, 'コンサルティング事業部', 'スマートエネルギーPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(31, '製造システム事業部', 'AI医療PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(32, '研究開発本部', 'IoT農業PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(33, 'AI・IoT事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(34, 'デジタルサービス事業部', 'ブロックチェーン物流PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(35, '社会インフラ事業部', '量子暗号PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(36, 'エネルギー事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(37, 'ヘルスケア事業部', '5GスマートシティPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(38, 'モビリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(39, 'セキュリティ事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(40, 'コンサルティング事業部', 'クラウド製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(41, '製造システム事業部', 'AI人材育成PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(42, '研究開発本部', 'IoTデバイスPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(43, 'AI・IoT事業部', 'クラウド利用PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(44, 'デジタルサービス事業部', 'ブロックチェーン取引PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(45, '社会インフラ事業部', 'エネルギーコストPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(46, 'エネルギー事業部', 'AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(47, 'ヘルスケア事業部', '量子暗号PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(48, 'モビリティ事業部', '5G通信PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(49, 'セキュリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(50, 'コンサルティング事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(51, '製造システム事業部', 'クラウド製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(52, '研究開発本部', 'AI人材育成PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(53, 'AI・IoT事業部', 'AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(54, 'デジタルサービス事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(55, '社会インフラ事業部', 'ブロックチェーン教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(56, 'エネルギー事業部', '量子AI診断PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(57, 'ヘルスケア事業部', 'AI人材育成PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(58, 'モビリティ事業部', '5G遠隔教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(59, 'セキュリティ事業部', 'AR観光PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(60, 'コンサルティング事業部', 'エッジAI製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(61, '製造システム事業部', 'クラウド教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(62, '研究開発本部', 'AI物流PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(63, 'AI・IoT事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(64, 'デジタルサービス事業部', 'ブロックチェーン教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(65, '社会インフラ事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(66, 'エネルギー事業部', '量子AI農業PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(67, 'ヘルスケア事業部', '5G医療PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(68, 'モビリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(69, 'セキュリティ事業部', 'エッジAI観光PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(70, 'コンサルティング事業部', 'スマートエネルギーPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(71, '製造システム事業部', 'AI医療PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(72, '研究開発本部', 'IoT農業PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(73, 'AI・IoT事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(74, 'デジタルサービス事業部', 'ブロックチェーン物流PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(75, '社会インフラ事業部', '量子暗号PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(76, 'エネルギー事業部', 'IoT健康PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(77, 'ヘルスケア事業部', '5GスマートシティPJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(78, 'モビリティ事業部', 'AR教育PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(79, 'セキュリティ事業部', 'エッジAI監視PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(80, 'コンサルティング事業部', 'クラウド製造PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);