-- テーマテーブルの初期化データ (Theme_test_data.csv の id=0,1,1,3)
DELETE FROM themes;

-- id=0: AIスマートファクトリー実現
INSERT INTO themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    'THM001', 0, 0, 'AIスマートファクトリー実現', 0, 0,
    0, 0, 0, 
    'AIとIoTを活用したスマートファクトリーの構築により、製造業のDXを推進し、生産性向上と品質管理を実現する。',
    '生産効率20%向上、不良品率5%削減、コスト10%削減を実現する。',
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=1: 持続可能エネルギーマネジメント
INSERT INTO themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    NULL, NULL, NULL, '持続可能エネルギーマネジメント', NULL, NULL,
    NULL, NULL, NULL, NULL, NULL,
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=2: 次世代クラウドインフラストラクチャー
INSERT INTO themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    '1234567890', 1, 1, '次世代クラウドインフラストラクチャー', 1, 1,
    1, 1, 1,
    '従来のオンプレミス環境から次世代クラウドインフラストラクチャへの全面移行を通じて、企業のデジタルトランスフォーメーションを加速させる包括的なソリューションの開発と実装を行います。マイクロサービスアーキテクチャの採用により、各システムコンポーネントの独立性と拡張性を確保し、コンテナ化技術とKubernetes基盤を活用したオーケストレーションシステムを構築します。AI駆動による自動スケーリング機能、リアルタイム監視システム、セキュリティ強化機能を統合し、DevOpsプラクティスに基づく継続的インテグレーション・デプロイメントパイプラインを実現します。',
    'インフラストラクチャ運用コストの大幅削減40%以上を実現し、システム全体の可用性99.9%以上の達成により、ビジネス継続性を確保します。自動スケーリング機能によるピーク時の処理能力向上300%、開発チームの生産性向上50%、デプロイメント頻度の向上10倍、平均復旧時間MTTR短縮80%を実現し、企業のデジタル競争力強化に貢献します。さらに、CO2排出量削減30%による環境負荷軽減、新規サービスの市場投入期間短縮60%、顧客満足度向上20%を通じて、持続可能で革新的なビジネス基盤の構築を達成',
    2025,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- id=3: 量子コンピューティング研究基盤
INSERT INTO themes (
    custom_id, domain_id, theme_category_id, name, division_id, responsible_id,
    segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year,
    created_at, updated_at
) VALUES (
    'THM004', 2, 2, '量子コンピューティング研究基盤', 2, 2,
    2, 2, 2,
    '量子コンピューティング技術の実用化に向けた研究開発基盤の構築。',
    '次世代コンピューティング技術の確立。',
    2026,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);
