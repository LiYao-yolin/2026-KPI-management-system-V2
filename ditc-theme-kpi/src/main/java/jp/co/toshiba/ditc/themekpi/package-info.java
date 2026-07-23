/**
 * テーマKPI管理デモシステムパッケージ（用語の統一についての記載を含む）
 * 
 * <p>このパッケージは、DITCのテーマKPI管理デモシステムを構成するクラス群を含む。</p>
 * 
 * <h2>本システムの用語の統一規則</h2>
 * <p>
 *      本システムにおける用語は、以下のように統一される。<br>
 *      入れ子の親子関係は各データが持つ情報の包含関係を示している。<br>
 *      括弧内には、用語の英語表記を示す。
 * </p>
 * 
 * <ul>
 *      <li>
 *          テーマKPI（theme KPI）: <br>
 *          テーマが持つすべての情報を指す（指標を含む）。<br><br>
 * 
 *          <ul>
 *              <li>
 *                  テーマ、テーマ基本情報（theme）: <br>
 *                  テーマ登録画面に表示される情報を持つ（{@link jp.co.toshiba.ditc.themekpi.entity.Theme}クラスを参照）。<br><br>
 *              </li>
 *              <li>KPI、指標（KPI）: <br><br>
 *                  <ul>
 *                      <li>
 *                          結果指標（outcome KPI）: <br>
 *                          結果指標に関するすべての情報を持つ（{@link jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi}クラスを参照）。<br><br>
 *                      </li>
 *                      <li>
 *                          中間指標（middle KPI）: <br>
 *                          中間指標に関するすべての情報を持つ（{@link jp.co.toshiba.ditc.themekpi.entity.MiddleKpi}クラスを参照）。<br><br>
 *                          <ul>
 *                              <li>
 *                                  中間指標部分情報（middle KPI info）: <br>
 *                                  中間指標を抜粋したもの。実績値以外の属性を保持する（{@link jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto}クラスの結果指標定義以外の属性を持つ）。<br><br>
 *                              </li>
 *                              <li>
 *                                  中間指標実績値（middle KPI result）: <br>
 *                                  中間指標を抜粋したもの。実績値を保持する（{@link jp.co.toshiba.ditc.themekpi.dto.KpiResultDto}クラスを参照）。<br><br>
 *                              </li>
 *                          </ul>
 *                      </li>
 *                      <li>
 *                          先行指標（leading KPI）: <br>
 *                          先行指標に関するすべての情報を持つ（{@link jp.co.toshiba.ditc.themekpi.entity.LeadingKpi}クラスを参照）。<br><br>
 *                          <ul>
 *                              <li>
 *                                  先行指標部分情報（leading KPI info）: <br>
 *                                  先行指標を抜粋したもの。実績値以外の属性を保持する（{@link jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto}クラスを参照）。<br><br>
 *                              </li>
 *                              <li>
 *                                  先行指標実績値（leading KPI result）: <br>
 *                                  先行指標を抜粋したもの。実績値を保持する（{@link jp.co.toshiba.ditc.themekpi.dto.KpiResultDto}クラスを参照）。<br><br>
 *                              </li>
 *                          </ul>
 *                      </li>
 *                  </ul>
 *              </li>
 *              <li>
 *                  テーマKPI詳細（theme KPI details）： <br>
 *                  テーマKPIの詳細情報を指す。テーマKPI詳細画面用にテーマKPIの情報を整えたもの（{@link jp.co.toshiba.ditc.themekpi.dto.ThemeKpiDetailsDto}クラスを参照）。<br><br>
 *              </li>
 *              <li>
 *                  テーマ一覧用情報（theme list item）: <br>
 *                  テーマ一覧用にテーマを抜粋したもの（{@link jp.co.toshiba.ditc.themekpi.dto.ThemeListItemDto}クラスを参照）。<br><br>
 *              </li>
 *              <li>
 *                  指標一覧用情報（KPI list item）: <br>
 *                  指標一覧用に指標を抜粋したもの（{@link jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto}クラスを参照）。<br><br>
 *              </li>
 *          </ul>
 *      </li>
 * </ul>
 * 
 * <p>上記の用語は、クラス名、変数名、メソッド名、ドキュメント等に一貫して使用される。</p>
 * 
 * <h2>主要な機能</h2>
 * <ul>
 *      <li>テーマの登録、更新、削除</li>
 *      <li>指標の登録、更新、削除</li>
 *      <li>指標実績値の更新</li>
 *      <li>テーマKPI詳細の表示</li>
 *      <li>テーマ一覧、指標一覧の表示</li>
 * </ul>
 * 
 * <h2>パッケージ構成</h2>
 * <ul>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.controller controller} - コントローラクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.dto dto} - DTOクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.entity entity} - データベースエンティティクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.repository repository} - データアクセス層のリポジトリクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.service service} - ビジネスロジック層のサービスクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.util util} - ユーティリティクラス</li>
 *      <li>{@link jp.co.toshiba.ditc.themekpi.exception exception} - 例外クラス</li>
 * </ul>
 */
package jp.co.toshiba.ditc.themekpi;
