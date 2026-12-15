# AI Usage Log

## 1. Viết unit test cho class `Vector2D`

- **Thời gian:** 21/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho class tiện ích `Vector2D` (`src/main/java/com/game/spaceshooter/infrastructure/utils/Vector2D.java`) để kiểm tra tính đúng đắn của các phép toán vector dùng trong game, đồng thời cấu hình Maven để chạy được test.
- **Prompt hoặc tóm tắt prompt:** "Viết unit test cho class Vector2D"
- **Kết quả:**
  - Thêm dependency `org.junit.jupiter:junit-jupiter:5.12.2` (scope `test`) và plugin `maven-surefire-plugin:3.5.2` vào `pom.xml`.
  - Tạo file `src/test/java/com/game/spaceshooter/infrastructure/utils/Vector2DTest.java` gồm 34 test case, chia theo nhóm `@Nested`:
    - Constructor & getter
    - `add(Vector2D)`, `add(double)`, `addInPlace` (kể cả cộng với chính nó, tham số `null`)
    - `subtract`
    - `multiply`, `multiplyInPlace` (hệ số 0, hệ số âm)
    - `length`, `squareLength`
    - `copy()`, `copy(Vector2D)` (kể cả `null` → `IllegalArgumentException`), `copy(double, double)`
    - `normalize`, `normalizeInPlace` (kể cả vector 0 – không sinh ra `NaN`)
    - `equals` (phản xạ, đối xứng, khác `x`/`y`, `null`, khác kiểu, `0.0` vs `-0.0`, `NaN`)
  - Tạo file `AI_USAGE.md` này.
- **Phần đã sử dụng:** Toàn bộ file `Vector2DTest.java` và phần cấu hình JUnit/Surefire trong `pom.xml`.
- **Chỉnh sửa của nhóm:** Không
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA, JDK 25.0.1): **34 test chạy, 0 failure, 0 error, 0 skipped**.
  - Đối chiếu từng test với mã nguồn `Vector2D` để đảm bảo test phản ánh đúng hành vi hiện tại (ví dụ: `equals` dùng `Double.compare` nên `0.0 ≠ -0.0` và `NaN == NaN`).

## 2. Viết unit test cho `ResourceLoader` và `ImageLoader`

- **Thời gian:** 21/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho phần nạp tài nguyên (`src/main/java/com/game/spaceshooter/infrastructure/utils/ResourceLoader.java`, `ImageLoader.java`) để kiểm tra việc mở tài nguyên trên classpath và cơ chế dùng ảnh dự phòng khi nạp lỗi.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover ResourceLoader"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/infrastructure/utils/ResourceLoaderTest.java` – 3 test case, chia theo nhóm `@Nested`:
        - **`ResourceLoader.open`:**
            - `open_relativePath_throws`: đường dẫn không bắt đầu bằng `/` (vd. `images/ship.png`) ném `ResourceLoadException`.
            - `open_missingResource_throwsResourceLoadException`: tài nguyên không tồn tại trên classpath ném `ResourceLoadException`.
        - **`ImageLoader.loadImage`:**
            - `loadImage_missing_returnsPlaceholderOfRequestedSize`: ảnh không tồn tại thì không ném lỗi mà trả về ảnh dự phòng khác `null`, kích thước 32×32, kiểu `TYPE_INT_ARGB`.
    - Thêm `src/test/resources/test-image.png` (ảnh PNG hợp lệ nhỏ) làm dữ liệu mẫu cho test nạp ảnh.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `ResourceLoaderTest.java` và `test-image.png`.
- **Chỉnh sửa của nhóm:** Sửa `package`/`import` từ `com.game.shooting2DGame` sang `com.game.spaceshooter` cho đúng package của repo (PR #7).
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `ResourceLoaderTest` **3 test**; toàn bộ repo **83 test, 0 failure, 0 error, 0 skipped**.
    - Khi chạy test `loadImage_missing_returnsPlaceholderOfRequestedSize`, log in ra cảnh báo kèm stack trace từ `ResourceLoader.warn` – đây là hành vi mong muốn (ghi log rồi dùng ảnh dự phòng), không phải lỗi test.
    - Lưu ý phát hiện khi viết test:
        - Test chưa cover `ResourceLoader.warn`, `FontLoader` và trường hợp nạp ảnh thành công (`test-image.png` đã có nhưng chưa được test nào dùng).
        - `ResourceLoaderTest` còn import thừa (`java.io.InputStream` và 3 lớp cùng package).
        - Logger trong `ResourceLoader` đặt tên `logger` thay vì `LOGGER` như quy ước đặt tên hằng của project.
        - `ImageLoader.loadImage` lưu cả ảnh dự phòng vào cache, nên nếu lần đầu nạp lỗi thì các lần sau vẫn nhận ảnh dự phòng.

## 3. Viết unit test cho `KeyBoardInputs` và `MouseInputs`

- **Thời gian:** 22/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho 2 lớp xử lý input bàn phím và chuột (`src/main/java/com/game/spaceshooter/presentation/input/KeyBoardInputs.java`, `MouseInputs.java`)
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover keyboard và mouse input"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/presentation/input/KeyBoardInputsTest.java` – 9 test case:
    - Trạng thái ban đầu không có phím nào được giữ.
    - `keyPressedThenReleased_updatesState` (nhấn rồi thả cập nhật đúng trạng thái).
    - Nhiều phím được theo dõi độc lập; nhấn trùng một phím 2 lần thì 1 lần thả là đủ; thả phím chưa nhấn không ảnh hưởng.
    - `keyTyped` không làm thay đổi trạng thái.
    - `clearKeyPressed_removesAllKeys` và có thể nhấn lại phím sau khi xóa.
    - Truy cập đồng thời từ 2 luồng (một luồng ghi như EDT, một luồng đọc như game loop) không ném exception – kiểm tra vai trò của `lock`.
  - Tạo `src/test/java/com/game/spaceshooter/presentation/input/MouseInputsTest.java` – 13 test case:
    - Trạng thái ban đầu: vị trí `(0, 0)`, chưa nhấn.
    - `mousePressed_recordsButton` (ghi nhận đúng nút trái/phải), nhấn không làm đổi vị trí, `mouseReleased` xóa trạng thái nhấn.
    - `mouseMoved_updatesPosition`, di chuột không làm thành trạng thái nhấn.
    - `mouseDragged_setsPressed` (kéo chuột vừa cập nhật vị trí vừa coi như đang nhấn).
    - `setMousePos` lấy đúng tọa độ của sự kiện.
    - `getMousePos` trả về bản sao (sửa bản sao không ảnh hưởng bên trong); `copyMousePosTo` chép đúng vào vector đích và vector đích độc lập với các lần cập nhật sau.
    - `mouseClicked`, `mouseEntered`, `mouseExited` không làm thay đổi trạng thái.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ 2 file `KeyBoardInputsTest.java` và `MouseInputsTest.java`.
- **Chỉnh sửa của nhóm:** Không
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `KeyBoardInputsTest` **9 test**, `MouseInputsTest` **13 test**, cùng 34 test cũ của `Vector2DTest` – **0 failure, 0 error, 0 skipped**.
  - Sự kiện `KeyEvent`/`MouseEvent` được tạo với nguồn là một `JPanel` (component nhẹ) nên test chạy được cả ở môi trường không có màn hình (headless).

## 4. Viết unit test cho `StateManager`

- **Thời gian:** 22/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `StateManager` (`src/main/java/com/game/spaceshooter/presentation/state/StateManager.java`) – lớp quản lý chuyển màn hình theo mẫu State, lưu điểm và kỷ lục
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover StateManager"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/presentation/state/StateManagerTest.java` – 24 test case, chia theo nhóm `@Nested`. Test dùng `FakeFactory` (cài đặt `StateFactory`) và `FakeState` (cài đặt `State`, đếm số lần `update`, ghi lại `deltaTime` và thứ tự `render`) viết ngay trong file test, nên không phụ thuộc vào các màn hình thật (`Menu`, `Playing`, … chưa tồn tại).
    - **Khởi tạo:** tạo đúng 1 màn cho mỗi giá trị `GameState`; truyền chính `StateManager` cho factory; màn khởi đầu là `MENU`; factory `null` ném `NullPointerException`.
    - **`update` / `changeState`:** `update` chuyển đúng `deltaTime` cho màn hiện tại; `changeState_switchesCurrentState`; chuyển qua lại dùng lại đúng đối tượng cũ (không tạo mới); chuyển lần lượt sang mọi màn.
    - **`render`:** màn thường chỉ vẽ chính nó; màn có `rendersOnTopOfGameplay() == true` (`PAUSED`, `GAME_OVER`) vẽ `PLAYING` trước rồi vẽ đè lên.
    - **`resetGame`:** tạo `Playing` mới, không tạo lại các màn khác, không đổi màn hiện tại; sau khi reset thì `changeState(PLAYING)` và màn overlay đều dùng đối tượng `Playing` mới.
    - **Điểm và kỷ lục:** giá trị ban đầu bằng 0; `setGameOverData_negative_throws` (và giữ nguyên giá trị cũ khi ném lỗi); điểm 0 hợp lệ; `record_keepsHighestScore` (kỷ lục chỉ tăng, điểm thì luôn là trận gần nhất); `resetGame` không xóa kỷ lục.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `StateManagerTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `StateManagerTest` **24 test**; toàn bộ repo **80 test, 0 failure, 0 error, 0 skipped**.
  - `StateManager` không có getter cho `currentState`, nên test kiểm tra màn hiện tại một cách gián tiếp qua số lần `update`/`render` của `FakeState`.

## 5. Viết unit test cho `DynamicEntity` và `LinearMovement`

- **Thời gian:** 24/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp trừu tượng `DynamicEntity` (`src/main/java/com/game/spaceshooter/domain/entity/DynamicEntity.java`) – lớp cha của mọi đối tượng chuyển động – và chiến lược di chuyển thẳng `LinearMovement` (`src/main/java/com/game/spaceshooter/domain/movement/LinearMovement.java`)
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover DynamicEntity và LinearMovement"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/domain/entity/DynamicEntityTest.java` – 42 test case, chia theo nhóm `@Nested`. Vì `DynamicEntity` là lớp trừu tượng nên test dùng lớp con `TestEntity` viết ngay trong file test; thêm `LimitedEntity` (override `getSpeedLimit`) và `RecordingMovement` (cài đặt `MovementBehavior`, ghi lại entity và `deltaTime` được truyền vào).
    - **Constructor:** lưu đúng vị trí, kích thước; ban đầu đứng yên (tốc độ 0, góc 0, hướng `(0, 0)`); hình chữ nhật va chạm (`bound`) căn giữa theo vị trí; `constructor_nonPositiveSize_throws`.
    - **Vị trí & bound:** `getPosition`/`getBound` trả về bản sao; `setPosition` chép giá trị (không giữ tham chiếu), `null` ném `NullPointerException`; `setPosition` không tự cập nhật `bound`; `setBoundPos` căn giữa `bound` theo tọa độ màn hình và không đổi vị trí thế giới.
    - **Hướng:** `setDirection` chép giá trị, `getDirection` trả về bản sao, `null` ném `IllegalArgumentException`.
    - **Tốc độ:** `setSpeed` bị giới hạn bởi `maxSpeed`, giá trị âm bị từ chối và giữ nguyên giá trị cũ; `maxSpeed` mặc định là 0; hạ `maxSpeed` thì tốc độ hiện tại bị hạ theo; `accelerate_capsAtSpeedLimit`; `dragged_stopsAtZero`; lớp con override `getSpeedLimit` thì giới hạn mới được áp dụng.
    - **Chiến lược di chuyển:** `move` gọi đúng `MovementBehavior` với chính entity và `deltaTime`; đổi chiến lược thì chỉ chiến lược mới được gọi; `setMovement(null)` bị chặn; `deltaTime` âm bị chặn trước khi gọi chiến lược.
    - **Xoay:** góc 0 hướng lên `(0, -1)`, góc `π/2` hướng sang phải; xoay theo tỉ lệ `rotateSpeed × deltaTime`; luôn xoay theo đường ngắn nhất (qua mốc `2π`); chênh lệch nhỏ hơn `ROTATION_THRESHOLD` thì gán thẳng góc đích; `rotateSpeed = 0` thì không xoay; giá trị âm bị chặn.
  - Tạo `src/test/java/com/game/spaceshooter/domain/movement/LinearMovementTest.java` – 10 test case:
    - `move_followsDirectionAndSpeed` (quãng đường = tốc độ × `deltaTime` theo hướng).
    - Hướng chưa chuẩn hóa (`(3, 4)`) vẫn đi đúng tốc độ; đi chéo đúng độ dài quãng đường.
    - Hướng `(0, 0)`, tốc độ 0, `deltaTime` 0 thì đứng yên.
    - Nhiều bước nhỏ cộng dồn đúng (120 bước × 1/120 giây).
    - Không thay đổi hướng và tốc độ của entity.
    - Một đối tượng `LinearMovement` dùng chung cho nhiều entity mà không ảnh hưởng lẫn nhau (không giữ trạng thái).
    - Tích hợp: `DynamicEntity.move` dùng `LinearMovement` làm chiến lược.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ 2 file `DynamicEntityTest.java` và `LinearMovementTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `DynamicEntityTest` **42 test**, `LinearMovementTest` **10 test**; toàn bộ repo **135 test, 0 failure, 0 error, 0 skipped**.

## 6. Viết unit test cho `CollisionUtils`

- **Thời gian:** 24/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp tiện ích `CollisionUtils` (`src/main/java/com/game/spaceshooter/infrastructure/utils/CollisionUtils.java`) – kiểm tra va chạm giữa hai hình (`Shape`) theo 2 bước: lọc nhanh bằng hình chữ nhật bao, sau đó kiểm tra chính xác bằng phần giao `Area`
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover CollisionUtils"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/infrastructure/utils/CollisionUtilsTest.java` – 18 test case, chia theo nhóm `@Nested`. Mỗi trường hợp được kiểm tra theo cả hai chiều `intersects(a, b)` và `intersects(b, a)` để đảm bảo kết quả đối xứng.
    - **Hình chữ nhật:** chồng lên nhau → `true`; tách rời → `false`; chỉ chạm cạnh → `false`; chồng 1 pixel → `true`; hình nằm trọn trong hình kia → `true`; cùng một hình → `true`; tọa độ âm.
    - **Kiểm tra chính xác:** hai hình tròn có hình chữ nhật bao chạm nhau nhưng thực tế không chạm → `false`; hai hình tròn chồng nhau → `true`; hình vuông xoay 45° với hình nằm ở góc hình bao → `false`, ở tâm → `true`; hai hình chữ nhật cùng bị xoay; tam giác (`Polygon`) với hình chữ nhật.
    - **Trường hợp biên:** hình chữ nhật kích thước 0 → `false`; đoạn thẳng (`Line2D`, không có diện tích) cắt qua hình chữ nhật → `false`; không làm thay đổi hình đầu vào; tham số `null` ném `NullPointerException`; constructor là `private` (lớp tiện ích không tạo đối tượng).
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `CollisionUtilsTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `CollisionUtilsTest` **18 test**; toàn bộ repo **153 test, 0 failure, 0 error, 0 skipped**.
  - Các test "hình bao chạm nhưng hình thật không chạm" có thêm `assertTrue` kiểm tra hình bao thực sự giao nhau, để chắc chắn test đi qua được bước kiểm tra chính xác bằng `Area` chứ không dừng ở bước lọc nhanh.

## 7. Viết unit test cho các loại đạn (`Projectile`, `Plasma`, `NormalBullet`, `HomingBullet`)

- **Thời gian:** 24/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp trừu tượng `Projectile` (`src/main/java/com/game/spaceshooter/domain/projectiles/Projectile.java`) – lớp cha của mọi loại đạn, cài đặt `Poolable` để tái sử dụng qua pool – và 3 loại đạn cụ thể `Plasma`, `NormalBullet` (bay thẳng bằng `LinearMovement`), `HomingBullet` (đuổi theo mục tiêu bằng `MoveToTarget`)
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover các quy tắc của đạn (Projectile, Plasma, NormalBullet, HomingBullet)"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/domain/projectiles/ProjectileTest.java` – 31 test case, chia theo nhóm `@Nested`. Test dùng `TestProjectile` (lớp con tối thiểu của `Projectile` để kiểm tra constructor) và `FakeTarget` (cài đặt `Damageable`, cộng dồn sát thương nhận được, có thể di chuyển hoặc "chết" giữa chừng) viết ngay trong file test.
    - **Lớp cơ sở `Projectile`:** sát thương âm hoặc loại đạn `null` bị từ chối, sát thương 0 hợp lệ; đạn mới chưa hoạt động và chủ sở hữu là `NONE`; `owner_isStored`, `setOwner(null)` bị từ chối và giữ nguyên chủ cũ; `setActive`; `onHit_damagesTarget` (gây đúng lượng sát thương, mỗi lần trúng gây thêm một lần), `onHit` không tự tắt đạn, `onHit(null)` bị từ chối; `update` di chuyển theo chiến lược; `onRelease_resetsStateAndInactive` (vị trí, hướng, góc về 0, tốc độ về mức tối đa, chủ về `NONE`, không hoạt động) nhưng giữ nguyên sát thương và loại đạn; `setTarget` không ảnh hưởng đạn bay thẳng.
    - **`Plasma` & `NormalBullet`:** thông số mặc định (loại, sát thương, kích thước, tốc độ); bay thẳng đúng quãng đường theo hướng; tốc độ không vượt mức mặc định; mỗi viên có vị trí riêng.
    - **`HomingBullet`:** thông số mặc định; chưa có mục tiêu thì đứng yên nhưng vẫn hoạt động; mục tiêu còn sống thì bay về phía mục tiêu; mục tiêu ở bên cạnh thì quay dần (không quay ngay lập tức); luôn bám theo vị trí **hiện tại** của mục tiêu; mục tiêu đã chết (hoặc chết giữa chừng) thì dừng lại và tự tắt (`isActive() == false`) để được thu hồi về pool; `setTarget(null)` thì dừng; `onRelease` xóa mục tiêu và đặt lại trạng thái; `onHit` gây đúng sát thương.
  - Tên các test chính: `onHit_damagesTarget`, `onRelease_resetsStateAndInactive`, `owner_isStored`.
- **Phần đã sử dụng:** Toàn bộ file `ProjectileTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `ProjectileTest` **31 test**; toàn bộ repo **204 test, 0 failure, 0 error, 0 skipped**.
  - Các giá trị kỳ vọng được tính tay từ mã nguồn, ví dụ `HomingBullet` có góc ban đầu 0 nên hướng lên `(0, -1)`, tốc độ 260 → sau 0,1 giây đi được 26 đơn vị về phía mục tiêu ở ngay phía trên.


## 8. Viết unit test cho `ObjectPool`

- **Thời gian:** 24/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `ObjectPool` (`src/main/java/com/game/spaceshooter/infrastructure/pool/ObjectPool.java`) – pool generic dùng để tái sử dụng các đối tượng `Poolable` – nhằm kiểm tra việc tạo sẵn, lấy ra, trả về và tái sử dụng đối tượng.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover ObjectPool"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/infrastructure/pool/ObjectPoolTest.java` – 8 test case. Test dùng `TestObject` (cài đặt `Poolable`, đếm số lần `onRelease` và tự tắt `active` trong `onRelease`) và `CountingFactory` (cài đặt `Supplier`, đếm số đối tượng đã tạo) viết ngay trong file test:
        - **Khởi tạo:** `factory` `null` và kích thước âm ném `IllegalArgumentException` (kích thước âm thì không tạo đối tượng nào); constructor tạo sẵn đúng số đối tượng ban đầu và các lần `acquire` sau đó không tạo thêm.
        - `acquire_emptyPool_createsNew`: pool rỗng thì mỗi lần `acquire` tạo một đối tượng mới, khác nhau.
        - `acquire_setsActive`: đối tượng lấy ra luôn ở trạng thái `active`.
        - `release_thenAcquire_reusesSameInstance`: trả về rồi lấy lại nhận đúng đối tượng cũ, không gọi `factory` thêm.
        - `release_callsOnReleaseAndDeactivates`: `release` gọi `onRelease` đúng 1 lần và đối tượng không còn `active`.
        - `release_beyondInitialSize_isKept`: pool khởi tạo 1 đối tượng nhưng trả về 3 thì cả 3 đều được giữ lại và lấy ra dùng lại được.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `ObjectPoolTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `ObjectPoolTest` **8 test**; toàn bộ repo **161 test, 0 failure, 0 error, 0 skipped**.

## 9. Viết unit test cho `MoveToTarget` và `OrbitMovement`

- **Thời gian:** 24/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho hai chiến lược di chuyển của kẻ địch (`src/main/java/com/game/spaceshooter/domain/movement/MoveToTarget.java`, `OrbitMovement.java`) – cài đặt `MovementBehavior` – nhằm kiểm tra việc tăng tốc khi ở xa mục tiêu, giảm tốc khi ở gần, xoay hướng và kiểm tra tham số.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover MoveToTarget và OrbitMovement"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/domain/movement/MovementTest.java` – 12 test case, chia theo nhóm `@Nested`. Test dùng `TestEntity` (kế thừa `DynamicEntity`, đặt sẵn tốc độ tối đa 1000 và tốc độ xoay tùy chọn) viết ngay trong file test:
        - **`MoveToTarget`:**
            - `moveToTarget_negativeParams_throws`: `moveRadius`, `acceleration`, `drag` âm đều ném `IllegalArgumentException`.
            - `moveToTarget_noTarget_doesNothing`: chưa có mục tiêu thì không đổi vị trí và tốc độ.
            - `moveToTarget_movesTowardTarget`: ở ngoài bán kính thì tăng tốc thêm `acceleration` và tiến về phía mục tiêu.
            - `moveToTarget_withinRadius_appliesDrag`: ở trong bán kính thì giảm tốc đi `drag` và trôi tiếp với tốc độ còn lại.
            - `moveToTarget_turnsTowardTarget`: góc hiện tại xoay dần về phía mục tiêu theo tốc độ xoay của thực thể.
            - `moveToTarget_followsUpdatedTarget`: mục tiêu được đọc lại qua `Supplier` ở mỗi lần `move`, nên mục tiêu đổi vị trí thì hướng đi đổi theo.
        - **`OrbitMovement`:**
            - `orbitMovement_negativeParams_throws`: tham số âm ném `IllegalArgumentException`.
            - `orbitMovement_noTarget_doesNothing`: chưa có mục tiêu thì không đổi vị trí, tốc độ, góc.
            - `orbitMovement_rotatesByRotationSpeed`: góc quay tăng đúng `EnemyConfig.ROTATION_SPEED × deltaTime` và hướng được cập nhật theo góc đó.
            - `orbitMovement_angleStaysWithinFullCircle`: góc quay luôn được lấy dư trong khoảng `[0, 2π)`.
            - `orbitMovement_outsideRadius_movesTowardTarget`: ở ngoài bán kính thì tăng tốc và tiến thẳng về mục tiêu.
            - `orbitMovement_withinRadius_appliesDragAndStays`: ở trong bán kính thì chỉ giảm tốc, vị trí không đổi.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `MovementTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `MovementTest` **12 test**; toàn bộ repo **173 test, 0 failure, 0 error, 0 skipped**.
    - Các giá trị mong đợi được tính tay từ công thức trong mã nguồn (vd. ở ngoài bán kính: tốc độ = `acceleration`, quãng đường = tốc độ × `deltaTime`).

## 10. Viết unit test cho các loại súng (`Weapon`, `PlasmaGun`, `RifleAssault`, `SmartGun`)

- **Thời gian:** 26/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp trừu tượng `Weapon` (`src/main/java/com/game/spaceshooter/domain/weapon/Weapon.java`) – lớp cha của mọi loại súng, quản lý thời gian hồi chiêu theo tốc độ bắn (Template Method: `fire` kiểm tra hồi chiêu rồi gọi `createProjectile`) – và 3 loại súng cụ thể `PlasmaGun`, `RifleAssault`, `SmartGun` lấy đạn qua port `ProjectileFactory`
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover thời gian hồi chiêu của súng (Weapon, PlasmaGun, RifleAssault, SmartGun)"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/domain/weapon/WeaponTest.java` – 22 test case, chia theo nhóm `@Nested`. Test dùng `TestWeapon` (lớp con tối thiểu của `Weapon`, đếm số lần `createProjectile` được gọi) và `FakeProjectileFactory` (cài đặt `ProjectileFactory`, ghi lại các loại đạn được yêu cầu và trả về đạn thật `Plasma`/`NormalBullet`/`HomingBullet`) viết ngay trong file test.
    - **Constructor:** `constructor_nonPositiveFireRate_throws` (tốc độ bắn 0 hoặc âm); `fireInterval = 1 / fireRate`; súng mới tạo phải chờ hết một chu kỳ hồi chiêu mới bắn được.
    - **`update`:** giảm hồi chiêu đúng bằng `deltaTime`; không xuống dưới 0; `deltaTime = 0` không đổi; `update_negativeDelta_throws` và giữ nguyên hồi chiêu.
    - **`fire`:** `fire_duringCooldown_returnsNull` (không tạo đạn) và không đặt lại hồi chiêu; `fire_afterCooldown_returnsProjectile` (đạn đặt đúng vị trí người chơi và hướng ngắm) rồi bắt đầu hồi chiêu lại; giữ cò liên tục 100 bước × 0,03 giây với tốc độ 4 phát/giây bắn đúng 11 phát (thời gian dư không được cộng dồn sang lần sau); `fire_nullArgs_throws` và không tiêu hao lượt bắn.
    - **Súng cụ thể:** `ProjectileFactory` `null` bị từ chối; tốc độ bắn của từng súng (7, 6, 0,4 phát/giây); `PlasmaGun` → `PLASMA`, `RifleAssault` → `NORMAL_BULLET`, `SmartGun` → `HOMING_BULLET`; `createProjectile` đặt vị trí/hướng bằng bản sao (sửa vector gốc sau đó không ảnh hưởng đạn); đang hồi chiêu thì không gọi factory.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `WeaponTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `WeaponTest` **22 test**; toàn bộ repo **226 test, 0 failure, 0 error, 0 skipped**.
  - Test giữ cò chọn bước 0,03 giây để tránh sai số dấu phẩy động: sau 8 bước hồi chiêu còn 0,25 − 0,24 = 0,01 > 0, bước thứ 9 mới bắn được, nên 100 bước cho đúng ⌊100 / 9⌋ = 11 phát.

## 11. Viết unit test cho `Player`

- **Thời gian:** 26/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `Player` (`src/main/java/com/game/spaceshooter/domain/entity/Player.java`) – tàu của người chơi: máu và nhận sát thương (cài đặt `Damageable`), điểm, bắn bằng `PlasmaGun`, và cơ chế tăng tốc (boost) với 3 trạng thái `PlayerState` (`NORMAL` → `BOOSTING` → `BOOST_DECAY` → `NORMAL`) cùng thời gian hồi boost
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover các quy tắc của người chơi (máu, sát thương, bắn, boost)"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/domain/entity/PlayerTest.java` – 48 test case, chia theo nhóm `@Nested`. Test dùng `FakeProjectileFactory` (cài đặt `ProjectileFactory`, ghi lại loại đạn được yêu cầu) và `RecordingListener` (cài đặt `GameEventListener`, đếm số lần mỗi sự kiện) viết ngay trong file test.
    - **Constructor:** thông số mặc định (vị trí, kích thước, máu tối đa, điểm 0, tốc độ 0, trạng thái `NORMAL`); boost được ngay từ đầu; `ProjectileFactory` hoặc `GameEventListener` `null` bị từ chối; `getPos` trả về bản sao.
    - **Máu & sát thương:** `takeDamage_negative_throws` (không trừ máu, không báo sự kiện); `takeDamage_reducesHealth`, cộng dồn nhiều lần; nhận đúng bằng lượng máu còn lại thì chết; `takeDamage_overHealth_clampsToZeroAndDies`; `takeDamage_notifiesListener` (chỉ gọi `onPlayerDamaged`, không gọi sự kiện khác).
    - **Điểm:** cộng dồn; cộng 0 hợp lệ; điểm âm bị từ chối và giữ nguyên điểm cũ.
    - **Bắn:** súng mới phải chờ hồi chiêu (1/7 giây) mới bắn được; `shoot_setsOwnerPlayer`; đạn là `PLASMA`; đạn xuất hiện ở mũi tàu (cách tâm `SPRITE_SIZE / 2` theo hướng bắn, kể cả khi hướng chưa chuẩn hóa); góc đạn bằng góc nhìn `viewAngle`; bắn 2 lần liền nhau thì lần 2 trả về `null`; `shoot` tự nó không gọi `onPlayerShot` (việc báo sự kiện để cho controller); hướng `null` bị từ chối.
    - **Trạng thái `NORMAL`:** tốc độ tối đa là `MAX_SPEED`; di chuyển theo hướng × tốc độ; góc hiện tại bám theo `viewAngle` nhưng không đổi hướng di chuyển; `deltaTime` âm và `setState(null)` bị từ chối.
    - **Boost:** `startBoost_setsBoostingAndCooldown`; đang boost thì tốc độ lên `BOOST_SPEED` (giới hạn tốc độ cũng thành `BOOST_SPEED`), bay theo góc hiện tại, xoay dần về góc đích với tốc độ `ROTATION_SPEED` và bỏ qua `viewAngle`; chưa hết `BOOST_DURATION` thì vẫn `BOOSTING`; `boost_afterDuration_switchesToDecay`, và giảm tốc bắt đầu ngay trong cùng lượt `update` đó; `BOOST_DECAY` giảm tốc theo `DECAY_RATE`, không xuống dưới `MAX_SPEED`, về tới `MAX_SPEED` thì trở lại `NORMAL` và giới hạn tốc độ trở lại `MAX_SPEED`; `setState(NORMAL)` khi đang boost thì tốc độ bị hạ ngay; thời gian hồi boost giảm theo `update`; `shouldBoost_duringCooldown_false` (kể cả khi đã về `NORMAL`); hết hồi thì boost lại được; `startBoost` tự nó không gọi `onPlayerBoosted`.
  - Tên các test chính: `takeDamage_negative_throws`, `takeDamage_reducesHealth`, `takeDamage_overHealth_clampsToZeroAndDies`, `takeDamage_notifiesListener`, `startBoost_setsBoostingAndCooldown`, `boost_afterDuration_switchesToDecay`, `shouldBoost_duringCooldown_false`, `shoot_setsOwnerPlayer`.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `PlayerTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `PlayerTest` **48 test**; toàn bộ repo **274 test, 0 failure, 0 error, 0 skipped**.
  - Ban đầu test `boost_afterDuration_switchesToDecay` kỳ vọng tốc độ vẫn là `BOOST_SPEED` ngay sau khi chuyển trạng thái, nhưng `Player.update` kiểm tra `BOOSTING` rồi `BOOST_DECAY` bằng hai câu `if` liên tiếp nên giảm tốc chạy luôn trong cùng lượt. Test đã được sửa theo đúng hành vi của mã nguồn (tách thành test `boost_switchingToDecay_startsDecayInSameUpdate`: sau `update(0.4)` tốc độ là 1000 − 1000 × 0,4 = 600).

## 12. Viết unit test cho `Camera` và `PlayerController`

- **Thời gian:** 26/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `Camera` (`src/main/java/com/game/spaceshooter/application/model/Camera.java`) – camera bám theo người chơi có vùng chết (dead zone) và nội suy mượt – và lớp `PlayerController` (`src/main/java/com/game/spaceshooter/application/controller/PlayerController.java`) – chuyển input (di chuyển, ngắm, bắn, boost) thành hành động của `Player`, đưa đạn mới vào qua port `ProjectileSpawner`
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover Camera và PlayerController"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/application/model/CameraTest.java` – 19 test case, chia theo nhóm `@Nested`:
    - **Khởi tạo:** camera bắt đầu ở `(0, 0)`; `getCameraPos` trả về bản sao.
    - **`getScreenPos`:** ở gốc tọa độ thì tọa độ màn hình bằng tọa độ thế giới; `getScreenPos_subtractsCameraPosition`; không sửa vector đầu vào; `null` ném `NullPointerException`.
    - **Vùng chết:** `followPlayer_insideDeadZone_doesNotMove`; người chơi ở giữa màn hình hoặc nằm đúng trên mép vùng chết thì camera đứng yên (so sánh `>`); chỉ lệch ngang thì chỉ dịch `x`, chỉ lệch dọc thì chỉ dịch `y`; lệch trái/trên thì dịch âm; khi đã bắt kịp (người chơi nằm trên mép vùng chết) thì không dịch thêm.
    - **Nội suy:** mỗi lần dịch một phần `CAMERA_SPEED × deltaTime` quãng đường tới đích; `deltaTime` lớn thì hệ số bị giới hạn ở 1 (không vượt quá đích); `deltaTime = 0` thì đứng yên; 600 bước × 1/120 giây hội tụ về mép vùng chết và không vượt quá; không làm thay đổi vị trí người chơi; người chơi `null` ném `NullPointerException`.
  - Tạo `src/test/java/com/game/spaceshooter/application/controller/PlayerControllerTest.java` – 29 test case, chia theo nhóm `@Nested`. Test dùng `Player` và `Camera` thật, cùng `RecordingSpawner` (cài đặt `ProjectileSpawner`, ghi lại đạn được thêm) và `RecordingListener` (cài đặt `GameEventListener`, đếm số lần mỗi sự kiện) viết ngay trong file test.
    - **Constructor:** `ProjectileSpawner` hoặc `GameEventListener` `null` ném `NullPointerException`.
    - **Ngắm & bound:** ngắm sang phải/lên/xuống cho `viewAngle` lần lượt `π/2`, `0`, `π`; `bound` của người chơi đặt theo tọa độ màn hình; khi camera đã dịch thì hướng ngắm tính theo tọa độ màn hình chứ không theo tọa độ thế giới, và vị trí thế giới không đổi.
    - **Di chuyển (`NORMAL`):** có input thì đặt hướng đúng bằng input (không chuẩn hóa) và tăng tốc thêm `ACCELERATION`; tăng tốc cộng dồn và dừng ở `MAX_SPEED`; `noInput_appliesDrag` (giảm `DRAG`, giữ hướng cũ); lực cản dừng ở 0; chỉ ngắm thì không đổi hướng di chuyển.
    - **Bắn:** `shooting_addsProjectileAndNotifies` (thêm đúng 1 viên `PLASMA` chủ là `PLAYER`, gọi `onPlayerShot`); đạn xuất hiện ở mũi tàu, bay theo hướng ngắm, góc bằng `viewAngle`; `bound` của đạn đặt theo tọa độ màn hình; đang hồi chiêu thì không thêm đạn, không báo sự kiện; bắn 2 lần liền chỉ lần đầu thành công; không bấm bắn thì không có đạn; vừa di chuyển vừa bắn thì cả hai đều có hiệu lực.
    - **Boost:** `boostRequested_startsBoost` (trạng thái `BOOSTING`, hồi boost = `BOOST_COOLDOWN`, gọi `onPlayerBoosted`); góc đích là `viewAngle` (tàu quay dần về hướng ngắm); đang hồi boost thì vẫn ở `NORMAL` và di chuyển bình thường; khi đang `BOOSTING` thì bỏ qua input di chuyển và boost nhưng góc đích bám theo hướng ngắm mới; khi `BOOST_DECAY` có input thì góc đích là hướng di chuyển, controller không đưa về `NORMAL` và không tăng tốc/không cản; không có input thì giữ góc đích cũ; hết giảm tốc thì controller điều khiển bình thường trở lại.
  - Tên các test chính: `getScreenPos_subtractsCameraPosition`, `followPlayer_insideDeadZone_doesNotMove`, `shooting_addsProjectileAndNotifies`, `boostRequested_startsBoost`, `noInput_appliesDrag`.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ 2 file `CameraTest.java` và `PlayerControllerTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA, JDK 25.0.1): `CameraTest` **19 test**, `PlayerControllerTest` **29 test**; toàn bộ repo **322 test, 0 failure, 0 error, 0 skipped**.
  - Giá trị kỳ vọng tính tay từ mã nguồn, ví dụ màn hình 1488 × 768 nên tâm là `(744, 384)`, nửa vùng chết ngang là 150: người chơi ở `x = 744 + 150 + 100` thì đích của camera là `x = 100`, với `deltaTime = 0,1` camera dịch `100 × 3 × 0,1 = 30`.

## 13. Viết unit test cho `Enemy` và các loại kẻ địch

- **Thời gian:** 26/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp trừu tượng `Enemy` (`src/main/java/com/game/spaceshooter/domain/entity/Enemy.java`) và 4 lớp con `Drone`, `BasicEnemy`, `OrbitEnemy`, `Boss` nhằm kiểm tra các quy tắc về máu, sát thương, điểm, bắn đạn, di chuyển theo mục tiêu và reset khi trả về pool.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover Enemy, Drone, BasicEnemy, OrbitEnemy và Boss"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/domain/entity/EnemyTest.java` – 26 test case, chia theo nhóm `@Nested`. Test dùng `RecordingFactory` (cài đặt `ProjectileFactory`, ghi lại loại đạn được xin và trả về `HomingBullet`/`NormalBullet` thật), `TestEnemy` (kế thừa `Enemy` để thử constructor với tham số tùy ý) và `FixedTarget` (cài đặt `Damageable`, đứng yên tại một vị trí) viết ngay trong file test:
        - **Constructor:**
            - `constructor_invalidArguments_throws`: máu tối đa bằng 0, damage âm, điểm âm, `type` `null` đều ném `IllegalArgumentException`.
            - `constructor_zeroDamageAndScore_allowed`: damage và điểm bằng 0 vẫn hợp lệ.
            - `constructor_startsWithFullHealthAndInactive`: quái mới tạo có máu đầy, chưa chết, chưa `active`.
        - **Các loại quái:**
            - `drone_usesDroneConfig`, `basicEnemy_usesBasicConfig`, `orbitEnemy_usesOrbitConfig`, `boss_usesBossConfig`: mỗi loại có đúng `EnemyType`, máu, damage, điểm lấy từ `EnemyConfig`.
            - `speed_isCappedByTypeMaxSpeed`: tốc độ của mỗi loại bị giới hạn bởi `*_MAX_SPEED` tương ứng.
            - `armedEnemies_nullFactory_throws`: `BasicEnemy`, `OrbitEnemy`, `Boss` nhận `ProjectileFactory` `null` thì ném `IllegalArgumentException` (do súng kiểm tra).
        - **Máu:**
            - `takeDamage_reducesHealth`: trừ đúng lượng máu, chưa chết.
            - `takeDamage_overkill_clampsToZeroAndDies`: sát thương vượt máu thì máu về 0, không âm, và quái chết.
            - `takeDamage_exactHealth_dies`: sát thương bằng đúng máu thì chết.
            - `takeDamage_negative_throws`: sát thương âm ném lỗi và máu không đổi.
        - **Bắn:**
            - `shoot_drone_hasNoWeapon_returnsNull`: `Drone` không có súng nên luôn trả về `null`.
            - `shoot_duringCooldown_returnsNull`: súng đang hồi thì không bắn và không xin đạn từ factory.
            - `shoot_afterCooldown_spawnsEnemyProjectileAtNose`: hết hồi thì đạn có chủ là `ENEMY`, cùng góc với quái, xuất hiện ở mũi tàu (vị trí + hướng × nửa chiều cao) và bay theo hướng của quái.
            - `shoot_weaponDecidesProjectileType`: `BasicEnemy` xin `HOMING_BULLET`, `OrbitEnemy` và `Boss` xin `NORMAL_BULLET`.
            - `shoot_twiceInARow_secondIsOnCooldown`: bắn liên tiếp thì phát thứ hai bị chặn bởi thời gian hồi.
        - **Cập nhật / di chuyển:**
            - `update_negativeDeltaTime_throws`: `deltaTime` âm ném lỗi.
            - `update_withoutTarget_staysInPlace`: chưa có mục tiêu thì đứng yên.
            - `update_withTarget_movesTowardTarget`: có mục tiêu thì tăng tốc và tiến về phía mục tiêu.
            - `setTarget_null_stopsFollowing`: bỏ mục tiêu thì không di chuyển nữa.
            - `getPos_matchesPosition`: `getPos` (của `Damageable`) trả về đúng vị trí hiện tại.
        - **Pool:**
            - `setActive_togglesState`: bật/tắt cờ `active`.
            - `onRelease_resetsStateForReuse`: trả về pool thì hồi đầy máu, tắt `active`, đưa vị trí, hướng, góc về 0.
            - `onRelease_clearsTarget`: sau khi trả về pool, quái không còn đuổi theo mục tiêu cũ.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `EnemyTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `EnemyTest` **26 test**; toàn bộ repo **252 test, 0 failure, 0 error, 0 skipped**.

## 14. Viết unit test cho `Effect`, `ExplosionEffect` và `DeathEffect`

- **Thời gian:** 26/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp trừu tượng `Effect` (`src/main/java/com/game/spaceshooter/domain/effect/Effect.java`) và 2 lớp con `ExplosionEffect`, `DeathEffect` nhằm kiểm tra việc chuyển khung hoạt ảnh, tự tắt khi chạy hết khung, reset khi trả về pool và kiểm tra tham số.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover Effect, ExplosionEffect và DeathEffect"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/domain/effect/EffectTest.java` – 15 test case, chia theo nhóm `@Nested`. Test dùng `TestEffect` (kế thừa `Effect` để thử constructor với tham số tùy ý; mặc định `aniSpeed = 2`, `totalFrame = 3`) viết ngay trong file test:
        - **Constructor:**
            - `constructor_invalidArguments_throws`: chiều rộng bằng 0, chiều cao âm, `aniSpeed` bằng 0, `totalFrame` bằng 0, `type` `null` đều ném `IllegalArgumentException`.
            - `constructor_startsInactiveAtFirstFrame`: hiệu ứng mới tạo chưa `active`, ở khung 0, đúng kích thước, loại và vị trí truyền vào.
            - `explosionEffect_hasExplosionSizeAndType`: `ExplosionEffect` có kích thước 60×60, loại `BULLET_EXPLOSION`.
            - `deathEffect_hasDeathSizeAndType`: `DeathEffect` có kích thước 85×85, loại `DEATH`.
        - **Hoạt ảnh:**
            - `updateAnimation_beforeAniSpeed_staysOnFrame`: chưa đủ `aniSpeed` lần cập nhật thì vẫn ở khung 0.
            - `updateAnimation_reachAniSpeed_advancesFrame`: mỗi `aniSpeed` lần cập nhật thì sang khung tiếp theo.
            - `updateAnimation_beforeLastFrameEnds_staysActive`: còn thiếu 1 lần cập nhật nữa mới hết khung cuối thì hiệu ứng vẫn `active`, đang ở khung cuối.
            - `updateAnimation_lastFrame_deactivates`: chạy hết `aniSpeed × totalFrame` lần cập nhật thì hiệu ứng tắt và khung quay về 0.
        - **Pool:**
            - `setActive_togglesState`: bật/tắt cờ `active`.
            - `onRelease_resetsAnimation`: trả về pool thì tắt `active`, khung về 0 và bộ đếm `aniTick` cũng về 0 (bật lại và cập nhật `aniSpeed - 1` lần vẫn ở khung 0).
        - **Vị trí và loại:**
            - `setPosition_copiesValue`: `setPosition` chép giá trị, sửa vector truyền vào sau đó không làm đổi vị trí của hiệu ứng.
            - `getPosition_returnsCopy`: sửa vector do `getPosition` trả về không làm đổi vị trí bên trong.
            - `setPosition_null_throws`: vị trí `null` ném `IllegalArgumentException`.
            - `setEffectType_changesType`: đổi được loại hiệu ứng.
            - `setEffectType_null_throws`: loại `null` ném `IllegalArgumentException` và loại cũ giữ nguyên.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `EffectTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `EffectTest` **15 test**; toàn bộ repo **315 test, 0 failure, 0 error, 0 skipped**.

## 15. Viết unit test cho `ProjectileManager`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `ProjectileManager` (`src/main/java/com/game/spaceshooter/application/manager/ProjectileManager.java`) – quản lý toàn bộ đạn đang bay: cập nhật vị trí, xử lý đạn trúng kẻ địch/người chơi, đạn của hai phe triệt tiêu nhau, đạn bay ra ngoài màn hình, và trả đạn đã dùng về pool
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover ProjectileManager"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/application/manager/ProjectileManagerTest.java` – 33 test case, chia theo nhóm `@Nested`. Test dùng `Player`, `Camera`, các loại đạn và `BasicEnemy` thật, cùng `FakePool` (cài đặt `GameObjectPool`, ghi lại đạn được trả về và chủ sở hữu của đạn lúc trả), `FakeCollisionQuery` (cài đặt `CollisionQuery`, ghi lại các hình được hỏi và trả về kẻ địch cấu hình sẵn) và `RecordingListener` (cài đặt `GameEventListener`, ghi lại đạn trong `onProjectileHit` cùng trạng thái của nó lúc được báo) viết ngay trong file test.
    - **Cơ bản:** `GameObjectPool`, `CollisionQuery`, `GameEventListener` `null` ném `NullPointerException`; ban đầu không có đạn; `addActiveProjectile` thêm đúng thứ tự; `snapshot` trả về bản sao; `update` khi không có đạn không làm gì.
    - **Cập nhật vị trí:** đạn di chuyển theo hướng × tốc độ; `bound` của đạn đặt theo tọa độ màn hình (kể cả khi camera đã dịch); đạn của người chơi hỏi `CollisionQuery` bằng chính `bound` của nó; đạn của kẻ địch không hỏi `CollisionQuery`.
    - **Trúng mục tiêu:** `playerBullet_hitsEnemy_damagesAndDeactivates` (kẻ địch mất đúng lượng máu bằng sát thương, đạn bị tắt, rời danh sách và về pool); sự kiện `onProjectileHit` được gọi khi đạn đã tắt nhưng vẫn còn chủ sở hữu; không trúng ai thì đạn vẫn bay; đạn người chơi bay qua người chơi không gây sát thương; tích hợp với `EnemyRoster` thật (chỉ kẻ địch chồng lên đạn bị trúng); `enemyBullet_hitsPlayer` (người chơi mất máu, nhận `onPlayerDamaged`, đạn về pool); đạn địch trượt thì vẫn bay; khi camera đã dịch, va chạm vẫn đúng vì cả hai `bound` đều ở tọa độ màn hình; mỗi viên chỉ trúng một lần.
    - **Đạn va đạn:** `oppositeBullets_cancelEachOther` (cả hai bị tắt, về pool, mỗi viên báo một sự kiện); đạn cùng phe chồng nhau không triệt tiêu; khác phe nhưng không chồng nhau thì vẫn bay; một viên chỉ triệt tiêu được một viên đối phương.
    - **Thu hồi:** `outOfScreen_releasedToPool` (không tính là trúng, không báo sự kiện); kiểm tra cả 4 phía; đạn nằm đúng trên mép vùng biên (1000 đơn vị ngoài màn hình) vẫn được giữ; vùng biên tính theo vị trí camera; đạn đang bay ra khỏi biên trong lượt `update` bị thu hồi; đạn tự tắt (như `HomingBullet` mất mục tiêu) được thu hồi mà không báo trúng; chủ sở hữu được đặt về `NONE` trước khi trả về pool; xóa nhiều viên cùng lúc vẫn giữ đúng các viên còn lại; một viên chỉ bị trả về pool một lần.
  - Tên các test chính: `playerBullet_hitsEnemy_damagesAndDeactivates`, `enemyBullet_hitsPlayer`, `oppositeBullets_cancelEachOther`, `outOfScreen_releasedToPool`.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `ProjectileManagerTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA, JDK 25.0.1): `ProjectileManagerTest` **33 test**; toàn bộ repo **443 test, 0 failure, 0 error, 0 skipped**.
  - Ban đầu test `outOfScreen_isRelativeToCamera` được viết với kỳ vọng ngược (nhầm viên nào bị giữ, viên nào bị thu hồi). Đã sửa theo đúng cách tính trong mã nguồn: camera dịch sang phải 100 thì biên trái là `100 − 1000 = −900`, nên viên ở `x = −950` bị thu hồi còn viên ở `x = −850` được giữ.

## 16. Viết unit test cho `GameplaySession`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `GameplaySession` (`src/main/java/com/game/spaceshooter/application/core/GameplaySession.java`) – lớp ghép toàn bộ phần mô phỏng của một màn chơi (người chơi, controller, kẻ địch, đạn, hiệu ứng, camera) và cập nhật chúng theo đúng thứ tự trong mỗi lượt
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover GameplaySession"
- **Kết quả:**
  - Tạo `src/test/java/com/game/spaceshooter/application/core/GameplaySessionTest.java` – 22 test case, chia theo nhóm `@Nested`. Test dùng các lớp thật (`PoolManager`, `Camera`, `EffectManager`) và `RecordingListener` (cài đặt `GameEventListener`, đếm số lần mỗi sự kiện) viết ngay trong file test.
    - **Constructor:** `Camera` hoặc `EffectManager` `null` ném `NullPointerException`; pool hoặc bộ lắng nghe `null` ném `IllegalArgumentException` (do `Player`/`PlasmaGun` kiểm tra); người chơi bắt đầu ở giữa màn hình, đủ máu, điểm 0, trạng thái `NORMAL`; `getPlayer` luôn trả về cùng một đối tượng; ban đầu không có kẻ địch, đạn, hiệu ứng; các hàm `get...` trả về bản sao.
    - **Người chơi:** input di chuyển được áp dụng và người chơi di chuyển ngay trong cùng lượt (controller chạy trước `player.update`); hướng ngắm đặt đúng `viewAngle`; yêu cầu boost thì chuyển sang `BOOSTING`, tốc độ lên `BOOST_SPEED`, gọi `onPlayerBoosted`; camera bám theo người chơi khi ra khỏi vùng chết và đứng yên khi còn trong vùng chết.
    - **Bắn:** súng chưa hồi xong thì không có đạn; hồi xong thì có một viên `PLASMA` của người chơi và gọi `onPlayerShot`; đạn được di chuyển ngay trong lượt vừa bắn; đạn bay ra khỏi biên thì bị thu hồi.
    - **Kẻ địch:** chưa hết `WAVE_DELAY` thì không sinh kẻ địch; hết thời gian chờ thì sinh kẻ địch đầu tiên ở ngoài vùng nhìn thấy; đạn người chơi trúng kẻ địch thật do đợt (wave) sinh ra ngay trong cùng lượt (vì `bound` của kẻ địch được cập nhật trước khi kiểm tra va chạm đạn) và kẻ địch mất đúng sát thương của `Plasma`.
    - **Hiệu ứng:** mỗi lượt `update` làm hiệu ứng chạy tiếp; hiệu ứng nổ chạy hết 16 khung × 3 lượt thì bị xóa khỏi danh sách.
  - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `GameplaySessionTest.java`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
  - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA, JDK 25.0.1): `GameplaySessionTest` **22 test**; toàn bộ repo **498 test, 0 failure, 0 error, 0 skipped**.
  - `WaveManager` chọn loại kẻ địch và vị trí sinh ngẫu nhiên, nên `GameplaySessionTest` được chạy lặp lại thêm 15 lần để chắc chắn kết quả ổn định (không lỗi lần nào). Test đạn trúng kẻ địch đặt kẻ địch cách người chơi 110 đơn vị để đạn trúng ngay trong một lượt với mọi loại kẻ địch (rộng 30–60), và chỉ kiểm tra đạn của người chơi đã bị thu hồi, vì kẻ địch loại quay vòng (bắn bằng `RifleAssault`) có thể đã bắn đạn ngay khi xuất hiện.

## 17. Viết unit test cho `PoolManager`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `PoolManager` (`src/main/java/com/game/spaceshooter/infrastructure/pool/PoolManager.java`) – lớp quản lý các `ObjectPool` riêng cho từng loại kẻ địch, đạn và hiệu ứng – nhằm kiểm tra việc lấy đúng loại đối tượng, gán loại hiệu ứng, trả về pool và tính độc lập giữa các `PoolManager`.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover PoolManager"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/infrastructure/pool/PoolManagerTest.java` – 13 test case, chia theo nhóm `@Nested`:
        - **Lấy đối tượng (`acquire`):**
            - `acquire_eachEnemyType_returnsMatchingClass`: mỗi `EnemyType` trả về đúng lớp (`BasicEnemy`, `OrbitEnemy`, `Drone`, `Boss`).
            - `acquire_eachProjectileType_returnsMatchingClass`: mỗi `ProjectileType` trả về đúng lớp (`Plasma`, `HomingBullet`, `NormalBullet`).
            - `acquire_eachEffectType_returnsMatchingClass`: `BULLET_EXPLOSION` và `PLASMA_EXPLOSION` trả về `ExplosionEffect`, `DEATH` trả về `DeathEffect`.
            - `acquire_effect_setsEffectType`: hiệu ứng lấy ra được gán đúng loại đã yêu cầu (cùng lớp `ExplosionEffect` nhưng phân biệt `PLASMA_EXPLOSION` và `BULLET_EXPLOSION`).
            - `acquire_returnsActiveObjects`: kẻ địch, đạn, hiệu ứng lấy ra đều ở trạng thái `active`.
            - `acquire_twice_returnsDifferentInstances`: lấy hai lần liên tiếp nhận hai đối tượng khác nhau.
            - `acquire_nullType_throws`: truyền loại `null` vào cả ba hàm `acquire` đều ném `NullPointerException` (do `Map.of` không nhận khóa `null`).
            - `acquire_bossBeyondPreallocated_createsNew`: pool `Boss` chỉ tạo sẵn 1 đối tượng, lấy lần thứ hai vẫn nhận được `Boss` mới.
        - **Trả về pool (`release`):**
            - `release_enemy_deactivatesAndResets`: trả kẻ địch về pool thì tắt `active` và hồi đầy máu.
            - `release_thenAcquire_reusesSameEnemy`: trả `Boss` về rồi lấy lại nhận đúng đối tượng cũ.
            - `release_projectile_deactivates`: trả đạn về pool thì đạn không còn `active`.
            - `release_effect_deactivatesAndResetsAnimation`: trả hiệu ứng về pool thì tắt `active` và khung hoạt ảnh về 0.
        - `poolsAreIsolatedBetweenManagers`: hai `PoolManager` khác nhau không dùng chung đối tượng; đối tượng trả về pool của manager này chỉ được manager đó lấy lại.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `PoolManagerTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `PoolManagerTest` **13 test**; toàn bộ repo **376 test, 0 failure, 0 error, 0 skipped**.

## 18. Viết unit test cho `EnemyRoster`, `WaveManager` và `EnemyManager`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho 3 lớp quản lý kẻ địch trong `src/main/java/com/game/spaceshooter/application/manager/`: `EnemyRoster` (danh sách kẻ địch đang hoạt động, cài đặt `CollisionQuery`), `WaveManager` (quy tắc wave, thời gian sinh quái, wave boss) và `EnemyManager` (cập nhật, va chạm với người chơi, tính điểm, bắn đạn, trả quái về pool).
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover EnemyRoster, WaveManager và EnemyManager"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/application/manager/EnemyRosterTest.java` – 6 test case:
        - `checkCollided_returnsHitEnemy`: trả về đúng kẻ địch có vùng va chạm giao với hình truyền vào.
        - `checkCollided_noHit_returnsNull`, `checkCollided_emptyRoster_returnsNull`: không có kẻ địch nào bị trúng thì trả về `null`.
        - `remove_excludesEnemy`: kẻ địch đã xóa không còn trong danh sách và không còn bị phát hiện va chạm.
        - `snapshot_keepsInsertionOrder`: bản sao giữ đúng thứ tự thêm vào.
        - `snapshot_isIndependentCopy`: sửa danh sách bản sao không làm đổi danh sách bên trong.
    - Tạo `src/test/java/com/game/spaceshooter/application/manager/WaveManagerTest.java` – 15 test case, dùng `PoolManager` thật, `Camera` ở gốc tọa độ và một danh sách nhận kẻ địch được sinh ra:
        - `constructor_nullArguments_throw`: thiếu nơi nhận kẻ địch hoặc pool thì ném `NullPointerException`.
        - `update_negativeDelta_throws`: `deltaTime` âm ném `IllegalArgumentException`.
        - **Bắt đầu wave:**
            - `beforeWaveDelay_noWaveStarted`: chưa đủ `WAVE_DELAY` thì chưa có wave, chưa sinh quái.
            - `afterWaveDelay_firstWaveStartsAndSpawnsImmediately`: đủ `WAVE_DELAY` thì vào wave 1 và sinh ngay con quái đầu tiên.
            - `firstWave_hasSevenEnemies`: wave 1 sinh đúng 7 quái (`BASE_ENEMIES + 1 × ENEMIES_PER_LEVEL`) rồi dừng.
            - `nextWave_hasTwoMoreEnemies`: wave 2 sinh 9 quái, nhiều hơn wave trước 2 con.
        - **Sinh quái:**
            - `spawn_respectsTwoSecondInterval`: sau con đầu tiên, qua 1,5 giây chưa sinh thêm, đủ 2 giây (`SPAWN_INTERVAL`) mới sinh con tiếp theo.
            - `spawnedEnemy_isActiveAndOutsideScreen`: quái sinh ra ở trạng thái `active` và nằm ngoài vùng màn hình của camera.
        - **Wave boss:**
            - `firstTwoWaves_areNotBossWaves`: wave 1 và 2 không phải wave boss.
            - `thirdWave_isBossWave_firstEnemyIsBoss`: wave 3 (`BOSS_INTERVAL`) là wave boss và con đầu tiên sinh ra là `BOSS`.
            - `bossWave_hasOnlyOneBoss`: wave boss chỉ có đúng 1 boss.
        - **Kết thúc wave:**
            - `wave_endsOnlyWhenAllDefeated`: còn 1 quái chưa bị hạ thì wave chưa kết thúc dù chờ lâu; hạ nốt thì sau `WAVE_DELAY` sang wave 2.
            - `wave_allDefeatedBeforeAllSpawned_doesNotEnd`: hạ hết số quái đã sinh nhưng chưa sinh đủ thì wave chưa kết thúc.
            - `enemyOnDefeated_neverExceedsSpawned`: số quái bị hạ không vượt quá số quái đã sinh, nên gọi thừa `enemyOnDefeated` không làm wave kết thúc sớm.
            - `enemyOnDefeated_beforeAnyWave_isIgnored`: gọi `enemyOnDefeated` khi chưa có wave thì không ảnh hưởng gì.
    - Tạo `src/test/java/com/game/spaceshooter/application/manager/EnemyManagerTest.java` – 13 test case. Test dùng `RecordingPool` (kế thừa `PoolManager`, ghi lại kẻ địch được trả về pool), `RecordingSpawner` (cài đặt `ProjectileSpawner`, ghi lại đạn được thêm) và `RecordingListener` (cài đặt `GameEventListener`, đếm số lần người chơi bị trúng và ghi lại vị trí quái bị hạ) viết ngay trong file test; người chơi đứng ở gốc tọa độ:
        - `constructor_nullArguments_throw`: thiếu `EnemyRoster`, `ProjectileSpawner`, `GameEventListener` hoặc pool thì ném `NullPointerException`.
        - **Danh sách kẻ địch:**
            - `addActiveEnemy_addsToRosterAndTargetsPlayer`: thêm quái thì quái có trong danh sách và tiến về phía người chơi.
            - `update_afterWaveDelay_spawnsWaveEnemyIntoRoster`: sau `WAVE_DELAY`, quái do `WaveManager` sinh ra được đưa vào danh sách.
            - `update_setsEnemyBoundToScreenPosition`: vùng va chạm của quái được đặt theo tọa độ màn hình từ camera.
            - `aliveEnemyFarFromPlayer_staysActive`: quái còn sống, ở xa người chơi thì vẫn trong danh sách, không bị trả về pool, người chơi không mất máu.
        - **Va chạm và tiêu diệt:**
            - `collisionWithPlayer_killsEnemyDamagesPlayerAddsScore`: quái chạm người chơi thì quái chết, người chơi mất máu bằng damage của quái, được cộng điểm, sự kiện quái bị hạ được báo, quái được trả về pool.
            - `deadEnemy_releasedToPool`: quái hết máu thì bị xóa khỏi danh sách, trả về pool và được reset máu.
            - `deadEnemy_notifiesListenerAndAddsScoreWithoutDamagingPlayer`: quái chết ở xa thì báo sự kiện kèm vị trí quái, cộng điểm, người chơi không mất máu.
            - `inactiveEnemy_releasedWithoutScore`: quái bị tắt `active` (không phải do chết) thì vẫn được trả về pool nhưng không cộng điểm, không báo sự kiện.
        - **Bắn đạn:**
            - `enemyShot_addedToProjectileSpawner`: `OrbitEnemy` hết thời gian hồi súng thì đạn (chủ là `ENEMY`, đang `active`) được thêm vào `ProjectileSpawner`.
            - `enemyShot_boundSetToScreenPosition`: vùng va chạm của đạn được đặt theo tọa độ màn hình.
            - `weaponOnCooldown_noProjectile`: súng đang hồi thì không có đạn.
            - `unarmedEnemy_neverShoots`: `Drone` không có súng nên không bao giờ bắn.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ 3 file `EnemyRosterTest.java`, `WaveManagerTest.java`, `EnemyManagerTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `EnemyRosterTest` **6 test**, `WaveManagerTest` **15 test**, `EnemyManagerTest` **13 test**; toàn bộ repo **410 test, 0 failure, 0 error, 0 skipped**.
    - Do `WaveManager` chọn loại quái và vị trí sinh ngẫu nhiên, 3 lớp test được chạy lặp lại 5 lần và đều qua; các test chỉ kiểm tra những gì không phụ thuộc vào kết quả ngẫu nhiên.

## 19. Viết unit test cho `EffectManager`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `EffectManager` (`src/main/java/com/game/spaceshooter/application/manager/EffectManager.java`) – lớp quản lý các hiệu ứng đang chạy, cài đặt `EffectSpawner` – nhằm kiểm tra việc sinh hiệu ứng từ pool, cập nhật hoạt ảnh và trả hiệu ứng đã chạy xong về pool.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover EffectManager"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/application/manager/EffectManagerTest.java` – 12 test case, chia theo nhóm `@Nested`. Test dùng `RecordingPool` (kế thừa `PoolManager`, ghi lại hiệu ứng được trả về pool) viết ngay trong file test:
        - `constructor_nullPool_throws`: thiếu pool thì ném `NullPointerException`.
        - **Sinh hiệu ứng:**
            - `spawn_addsActiveEffect`: sinh hiệu ứng thì hiệu ứng có trong danh sách, đang `active`, đúng loại và đúng vị trí.
            - `spawn_usesClassOfRequestedType`: `PLASMA_EXPLOSION` dùng `ExplosionEffect` nhưng giữ đúng loại `PLASMA_EXPLOSION`; `DEATH` dùng `DeathEffect`.
            - `spawn_copiesPosition`: sửa vector vị trí truyền vào sau khi sinh không làm đổi vị trí của hiệu ứng.
            - `addActiveEffect_addsGivenEffect`: thêm trực tiếp một hiệu ứng thì hiệu ứng đó có trong danh sách.
            - `snapshot_isIndependentCopy`: sửa danh sách bản sao không làm đổi danh sách bên trong.
        - **Cập nhật:**
            - `update_advancesAnimation`: sau 3 lần cập nhật, `ExplosionEffect` sang khung thứ 2.
            - `unfinishedAnimation_staysInList`: chưa chạy hết hoạt ảnh thì hiệu ứng vẫn còn, chưa trả về pool.
            - `finishedAnimation_releasedToPool`: chạy hết 16 khung (48 lần cập nhật) thì hiệu ứng bị xóa khỏi danh sách, trả về pool và không còn `active`.
            - `update_removesOnlyFinishedEffects`: hiệu ứng nổ chạy xong bị xóa, hiệu ứng chết (chạy lâu hơn) vẫn còn.
            - `update_severalFinishInSameFrame_allReleased`: nhiều hiệu ứng kết thúc cùng một lần cập nhật đều được trả về pool, không bỏ sót con nào khi xóa khỏi danh sách.
            - `update_inactiveEffect_releasedWithoutWaitingForAnimation`: hiệu ứng bị tắt `active` từ trước thì được trả về pool ngay ở lần cập nhật tiếp theo.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `EffectManagerTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `EffectManagerTest` **12 test**; toàn bộ repo **422 test, 0 failure, 0 error, 0 skipped**.

## 20. Viết unit test cho `Sound` và `SoundManager`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho phần âm thanh trong `src/main/java/com/game/spaceshooter/infrastructure/sound/`: `Sound` (pool các `Clip` của một file âm thanh, có chỉnh âm lượng) và `SoundManager` (singleton cài đặt `AudioService`, quản lý toàn bộ nhạc nền và hiệu ứng âm thanh) nhằm kiểm tra việc kiểm tra tham số, cơ chế bỏ qua khi nạp lỗi, việc lưu và giới hạn âm lượng, và tính duy nhất của singleton.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover Sound và SoundManager"; sau đó: "Thêm getter, đồng thời sửa test, thêm ResourceLoader.warn"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/infrastructure/sound/SoundTest.java` – 8 test case. Test dùng `RecordingHandler` (kế thừa `java.util.logging.Handler`, ghi lại các bản ghi log) viết ngay trong file test:
        - `constructor_nonPositivePoolSize_throws`: số clip bằng 0 hoặc âm ném `IllegalArgumentException`.
        - `missingFile_doesNotThrowAndPlayIsNoop`: file không tồn tại thì không ném lỗi, không nạp được clip nào (`getClipCount() == 0`), các hàm `play`, `loop`, `stop`, `reset`, `setVolume` đều chạy an toàn và không làm gì.
        - `missingFile_warnsThroughResourceLoader`: lỗi nạp file được ghi log đúng 1 lần (dừng nạp sau lỗi đầu tiên) qua logger của `ResourceLoader`, mức `WARNING`, nội dung có đường dẫn file và cách xử lý dự phòng `sound will be muted`, kèm ngoại lệ `ResourceLoadException`.
        - `relativePath_loadsNothing`: đường dẫn không bắt đầu bằng `/` thì không nạp được clip nào và không ném lỗi.
        - `existingFile_loadsOneClipPerPoolSlot`: với file có thật (`/sound/Boost.wav`) và pool 3, nạp đủ 3 clip. Test này tự bỏ qua (`assumeTrue`) nếu máy chạy test không có thiết bị âm thanh.
        - `existingFile_operationsDoNotThrow`: với file có thật, các thao tác phát, lặp, dừng, reset không ném lỗi.
        - `play_moreTimesThanPoolSize_doesNotThrow`: phát nhiều lần hơn số clip trong pool thì quay vòng lại clip đầu, không lỗi.
        - `setVolume_outOfRange_isClampedWithoutThrowing`: âm lượng ngoài khoảng `[0, 1]` được giới hạn lại, không ném lỗi.
    - Tạo `src/test/java/com/game/spaceshooter/infrastructure/sound/SoundManagerTest.java` – 13 test case, chia theo nhóm `@Nested`. Vì `SoundManager` là singleton dùng chung cho cả lần chạy test, sau mỗi test đều reset âm thanh và đặt lại âm lượng mặc định (`@AfterEach`):
        - **Singleton:**
            - `getInstance_returnsSameInstance`: gọi `getInstance` nhiều lần luôn nhận cùng một đối tượng.
            - `getInstance_fromManyThreads_returnsSameInstance`: 8 luồng gọi `getInstance` cùng lúc vẫn chỉ có một đối tượng duy nhất.
            - `implementsAudioService`: `SoundManager` dùng được như `AudioService`.
        - **Âm lượng:**
            - `volumes_startAtDefault`: âm lượng hiệu ứng và nhạc nền ban đầu bằng `DEFAULT_SFX_VOLUME`, `DEFAULT_BGM_VOLUME`.
            - `setSfxVolume_storesValue`, `setBgmVolume_storesValue`: đặt âm lượng thì getter trả về đúng giá trị đã đặt.
            - `setSfxVolume_outOfRange_isClamped`, `setBgmVolume_outOfRange_isClamped`: giá trị lớn hơn 1 được giới hạn về 1, nhỏ hơn 0 được giới hạn về 0.
            - `sfxAndBgmVolumes_areIndependent`: đổi âm lượng hiệu ứng không ảnh hưởng âm lượng nhạc nền và ngược lại.
            - `updateAllVolumes_keepsStoredValues`: áp lại âm lượng cho toàn bộ âm thanh không lỗi và không làm đổi giá trị đã lưu.
        - **Phát âm thanh:**
            - `unknownSoundName_isIgnored`: phát hoặc dừng âm thanh có tên không tồn tại thì chỉ ghi log, không ném lỗi.
            - `playKnownSounds_thenStop_doesNotThrow`: phát một hiệu ứng và một nhạc nền có thật (âm lượng 0) rồi dừng lại không lỗi.
            - `resetAll_doesNotThrow`: reset toàn bộ âm thanh không lỗi.
    - Sửa mã nguồn chính theo yêu cầu để test kiểm tra được giá trị thực:
        - `Sound`: thêm getter `getClipCount()` trả về số clip đã nạp; lỗi nạp file chuyển sang ghi log qua `ResourceLoader.warn(path, e, "sound will be muted")` theo quy ước chung của project.
        - `SoundManager`: thêm getter `getSfxVolume()`, `getBgmVolume()`.
- **Phần đã sử dụng:** Toàn bộ 2 file `SoundTest.java`, `SoundManagerTest.java` và các thay đổi trong `Sound.java`, `SoundManager.java` nêu trên.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `SoundTest` **8 test**, `SoundManagerTest` **13 test**; toàn bộ repo **476 test, 0 failure, 0 error, 0 skipped**.
    - Khi chạy, log in ra 3 cảnh báo `Cannot load resource ...; sound will be muted` cho các đường dẫn sai cố ý trong test – đây là hành vi mong muốn, không phải lỗi test. Các file `.wav` thật đều nạp được.
    - Lưu ý phát hiện khi viết test: test phụ thuộc vào thiết bị âm thanh của máy chạy test; nếu máy không có thiết bị âm thanh, `Sound` sẽ bỏ qua (ghi log), test `existingFile_loadsOneClipPerPoolSlot` được đánh dấu bỏ qua và các test còn lại vẫn qua.

## 21. Viết unit test cho `Button` và `Slider`

- **Thời gian:** 27/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho 2 widget giao diện trong `src/main/java/com/game/spaceshooter/presentation/ui/`: `Button` (nút bấm có ảnh thường/khi rê chuột, nhận click khi nhấn và thả chuột bên trong nút) và `Slider` (thanh trượt chỉnh giá trị theo vị trí chuột, dùng cho âm lượng) nhằm kiểm tra logic nhận click và việc tính, giới hạn phần trăm của thanh trượt.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover Button và Slider"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/presentation/ui/ButtonTest.java` – 10 test case, chia theo nhóm `@Nested`. Test dùng `MouseInputs` thật và giả lập sự kiện chuột (`MouseEvent` di chuyển, kéo, nhấn, thả) trên một `JPanel`; nút đặt tại `(100, 100)`, kích thước 200×60:
        - **Nhận click:**
            - `pressAndReleaseInside_isClicked`: nhấn rồi thả chuột bên trong nút thì nút được click; lúc mới nhấn thì chưa tính là click.
            - `click_lastsOnlyOneUpdate`: trạng thái click chỉ kéo dài đúng 1 lần cập nhật.
            - `holdingPress_notClickedUntilRelease`: giữ chuột qua nhiều lần cập nhật mà chưa thả thì chưa click.
            - `releaseOutside_notClicked`: nhấn trong nút nhưng kéo ra ngoài rồi thả thì không click.
            - `pressOutsideReleaseInside_notClicked`: nhấn ngoài nút rồi kéo vào trong thả thì không click.
            - `hoverWithoutPress_notClicked`: chỉ rê chuột lên nút thì không click.
            - `secondClick_afterFirst_isClickedAgain`: click lần hai sau lần một vẫn được nhận.
            - `resetButton_cancelsPendingClick`: gọi `resetButton` khi đang nhấn thì lần thả chuột sau đó không tính là click.
        - **Vẽ:**
            - `render_normalAndHovered_doesNotThrow`: vẽ nút ở trạng thái thường và khi rê chuột không lỗi.
            - `missingImage_usesFallbackAndRenders`: tên ảnh không tồn tại thì dùng ảnh dự phòng của `ImageLoader`, khởi tạo và vẽ không lỗi.
    - Tạo `src/test/java/com/game/spaceshooter/presentation/ui/SliderTest.java` – 8 test case; thanh trượt đặt tại `(100, 100)`, kích thước 480×70, các giá trị mong đợi được tính tay từ công thức trong mã nguồn (núm trượt chạy trong khoảng `x + 3` đến `x + width - 13`):
        - `initialPercent_isHalf`: ban đầu thanh trượt ở giữa (50%).
        - `pressOnSlider_updatesPercent`: nhấn chuột tại 1/4 khoảng trượt thì giá trị là 25%.
        - `pressBeyondEnd_clampsPercent`: nhấn sát mép phải/trái của thanh (ngoài khoảng trượt của núm) thì giá trị bị giới hạn ở 100%/0%.
        - `dragAcrossSlider_followsMouse`: kéo chuột dọc thanh thì giá trị đổi theo vị trí chuột.
        - `moveWithoutPress_doesNotChangePercent`: chỉ di chuyển chuột (không nhấn) thì giá trị không đổi.
        - `pressOutsideSlider_doesNotChangePercent`: nhấn chuột bên ngoài thanh trượt thì giá trị không đổi.
        - `releaseThenMove_keepsLastPercent`: thả chuột rồi di chuyển tiếp thì giữ nguyên giá trị cuối cùng.
        - `render_atAnyKnobPosition_doesNotThrow`: vẽ thanh trượt ở giữa, đầu và cuối khoảng trượt không lỗi.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ 2 file `ButtonTest.java`, `SliderTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `ButtonTest` **10 test**, `SliderTest` **8 test**; toàn bộ repo **494 test, 0 failure, 0 error, 0 skipped**.
    - Khi chạy, log in ra 2 cảnh báo `Cannot load resource /button/DoesNotExist_BTN1.png`, `..._BTN2.png; using placeholder image` cho tên ảnh sai cố ý trong test – đây là hành vi mong muốn, không phải lỗi test.

## 22. Cấu hình đóng gói JAR và ZIP cho Windows

- **Thời gian:** 28/11/2026, 20:28 (UTC+7)
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** OpenAI Codex (GPT-6)
- **Mục đích:** Cho phép chạy game từ mã nguồn sau khi đóng gói bằng Maven và phân phối bản Windows x64 có sẵn Java runtime.
- **Prompt hoặc tóm tắt prompt:** Cấu hình hai cách chạy game. Sau khi clone, chạy `mvn package` rồi `java -jar target/Shooting2DGame-1.0-SNAPSHOT.jar`. Với bản Windows dựng sẵn, giải nén ZIP và mở file EXE.
- **Kết quả:**
  - Cập nhật `pom.xml` để Maven tạo `target/Shooting2DGame-1.0-SNAPSHOT.jar` với `Main-Class` là `com.game.spaceshooter.Main`.
  - Thêm `scripts/package-windows.ps1` dùng `jpackage` để tạo `target/Shooting2DGame-windows.zip`. Bản giải nén chứa `Shooting2DGame.exe` cùng hai thư mục `app` và `runtime`, nên máy người chơi không cần cài Java.
- **Phần đã sử dụng:** Cấu hình JAR trong `pom.xml` và script đóng gói Windows `scripts/package-windows.ps1`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:** Cả lệnh `java -jar` và EXE sau khi giải nén đều mở được cửa sổ game trên Windows. Khi chạy EXE với `JAVA_HOME` để trống và `PATH` không có Java, tiến trình nạp `jvm.dll` từ thư mục `runtime` đi kèm.

## 23. Viết unit test cho `GameFlowController`

- **Thời gian:** 28/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Claude Code (CLI) – mô hình Claude Opus 5.5 (`claude-opus-5-5`)
- **Mục đích:** Viết unit test cho lớp `GameFlowController` (`src/main/java/com/game/spaceshooter/presentation/controller/GameFlowController.java`) – lớp điều phối việc chuyển màn hình (menu, chơi, tạm dừng, game over) cùng nhạc/âm thanh đi kèm – nhằm kiểm tra mỗi thao tác chuyển đúng màn hình, tạo ván mới khi cần và gọi đúng các lệnh âm thanh theo đúng thứ tự.
- **Prompt hoặc tóm tắt prompt:** "Tạo unit test cover GameFlowController"
- **Kết quả:**
    - Tạo `src/test/java/com/game/spaceshooter/presentation/controller/GameFlowControllerTest.java` – 13 test case, chia theo nhóm `@Nested`. Test dùng `StateManager` thật cùng các lớp giả viết ngay trong file test: `FakeState` (cài đặt `State`, đếm số lần được cập nhật để biết màn hình nào đang hiện), `FakeFactory` (cài đặt `StateFactory`, ghi lại các state đã tạo theo từng `GameState`) và `RecordingAudio` (cài đặt `AudioService`, ghi lại các lệnh âm thanh theo thứ tự gọi):
        - `constructor_nullArguments_throw`: thiếu `StateManager` hoặc `AudioService` thì ném `NullPointerException`.
        - `playMenuMusic_playsMenuBgm`: phát nhạc nền menu.
        - **Bắt đầu / chơi lại:**
            - `startNewGame_switchesToPlayingAndPlaysBgm`: chuyển sang màn chơi mới, dừng nhạc menu rồi phát nhạc nền khi chơi.
            - `startNewGame_createsFreshPlayingState`: bắt đầu ván mới thì tạo một màn chơi mới thay cho màn cũ.
            - `restartGame_createsFreshPlayingStateAndRestartsMusic`: chơi lại thì tạo màn chơi mới, chuyển sang màn đó, reset toàn bộ âm thanh rồi phát lại nhạc nền khi chơi.
        - **Tạm dừng / tiếp tục:**
            - `pauseGame_stopsSfx`: tạm dừng thì chuyển sang màn tạm dừng và dừng toàn bộ hiệu ứng âm thanh.
            - `resumeGame_returnsToSamePlayingStateAndRefreshesVolumes`: tiếp tục thì quay về đúng màn chơi cũ (không tạo ván mới), phát nhạc nền và áp lại âm lượng.
            - `applyVolumes_forwardsToAudio`: chỉnh âm lượng thì chuyển đúng giá trị hiệu ứng và nhạc nền sang `AudioService`.
        - **Menu / game over:**
            - `returnToMenu_switchesToMenuAndPlaysMenuMusic`: về menu thì chuyển sang màn menu, reset âm thanh rồi phát nhạc menu.
            - `showGameOver_storesScore`: chuyển sang màn game over và lưu điểm, kỷ lục.
            - `showGameOver_lowerScore_keepsRecord`: ván sau điểm thấp hơn thì điểm được cập nhật nhưng kỷ lục giữ nguyên.
            - `showGameOver_doesNotTouchAudio`: hiện màn game over không gọi lệnh âm thanh nào.
            - `showGameOver_negativeScore_throws`: điểm âm ném `IllegalArgumentException`.
    - Hàm `exitGame` (gọi `System.exit`) không được test vì sẽ tắt luôn tiến trình chạy test.
    - Không sửa mã nguồn chính.
- **Phần đã sử dụng:** Toàn bộ file `GameFlowControllerTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:**
    - Chạy `mvn test` (Maven đi kèm IntelliJ IDEA): `GameFlowControllerTest` **13 test**; toàn bộ repo **529 test, 0 failure, 0 error, 0 skipped**.
    - Lưu ý phát hiện khi viết test: `StateManager` không có hàm lấy màn hình hiện tại, nên test phải xác định màn hình đang hiện bằng cách gọi `update` rồi xem `FakeState` nào được cập nhật.

## 24. Thêm hiệu ứng chuyển cảnh `SpaceWarpTransition`

- **Thời gian:** 28/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Codex (GPT-6)
- **Mục đích:** Thêm hiệu ứng chuyển cảnh khi bắt đầu ván mới.
- **Prompt hoặc tóm tắt prompt:** Khi người chơi bắt đầu ván mới, cho các vệt sao tỏa ra từ giữa màn hình và di chuyển nhanh dần. Sau đó, màn hình chớp trắng rồi từ từ hiện ra cảnh chơi.
- **Kết quả:** Tạo `src/main/java/com/game/spaceshooter/presentation/render/SpaceWarpTransition.java`. Lớp cập nhật vị trí các vệt sao theo thời gian, vẽ quầng sáng và chớp trắng, đồng thời cung cấp thời điểm hiện lại màn chơi và độ mờ của lớp chớp phủ HUD.
- **Phần đã sử dụng:** Toàn bộ file `SpaceWarpTransition.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:** `mvn -B -o test` biên dịch thành công và chạy **529 test, 0 failure, 0 error, 0 skipped**. Chưa kiểm tra trực quan hiệu ứng trong game.

## 25. Viết unit test cho `GameplayFeedbackAdapter`

- **Thời gian:** 28/11/2026
- **Người sử dụng:** Ngô Trường Phúc
- **Công cụ/mô hình:** Codex (GPT-6)
- **Mục đích:** Kiểm tra âm thanh khi người chơi bắn và phản hồi khi kẻ địch bị tiêu diệt.
- **Prompt hoặc tóm tắt prompt:** Viết unit test cho sự kiện người chơi bắn và kẻ địch bị tiêu diệt trong `GameplayFeedbackAdapter`.
- **Kết quả:** Tạo `src/test/java/com/game/spaceshooter/presentation/feedback/GameplayFeedbackAdapterTest.java` với 2 ca kiểm thử. Test ghi lại tên âm thanh và loại, vị trí hiệu ứng qua các cài đặt giả của `AudioService` và `EffectSpawner`.
    - `onPlayerShot_playsSfx` kiểm tra yêu cầu phát đúng `SFX_PLASMA`.
    - `onEnemyDefeated_spawnsDeathEffectAndPlaysSfx` kiểm tra hiệu ứng `DEATH` tại tọa độ `(100, 200)` và yêu cầu phát `SFX_EXPLOSION`.
- **Phần đã sử dụng:** Toàn bộ file `GameplayFeedbackAdapterTest.java`.
- **Chỉnh sửa của nhóm:** _(điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:** `mvn -B -o test` chạy thành công **2 test mới** và **531 test toàn repo**, với 0 failure, 0 error và 0 skipped.

## 26. Tách `GameEngine` khỏi tầng `presentation`

- **Thời gian:** 29/11/2026
- **Người sử dụng:** Quang Hien
- **Công cụ/mô hình:** OpenAI Codex (GPT-6)
- **Mục đích:** Giữ `GameEngine` tập trung vào việc điều phối vòng lặp theo nhịp UPS và FPS, đồng thời đưa việc lắp ráp giao diện về `Main`.
- **Prompt hoặc tóm tắt prompt:** `GameEngine` trong `application.core` trực tiếp tạo `GamePanel`, `GameWindow` và `StateManager`. `GamePanel` lại gọi `GameEngine` để lấy `StateManager`, còn các màn hình đi qua engine để lấy input. Hãy tách vòng phụ thuộc này mà vẫn giữ cách cập nhật game và vẽ giao diện Swing hiện tại.
- **Kết quả:**
  - Thêm `FrameUpdater` và `FrameRenderer` trong `application.port`. `GameEngine` nhận hai port qua constructor để cập nhật trạng thái và yêu cầu vẽ lại.
  - Đưa việc lắp ráp vào `Main` trên luồng giao diện Swing. `Main` nối `StateManager::update` và `GamePanel::repaint` với engine, gọi `start()` sau khi tạo cửa sổ và nối thao tác đóng cửa sổ với `stop()`.
  - `GamePanel` vẽ qua `StateManager`. `DefaultStateFactory` truyền các đối tượng bàn phím và chuột trực tiếp cho các màn hình cần dùng.
- **Phần đã sử dụng:** Hai port mới và phần lắp ráp trong `Main`, `GameEngine`, `GamePanel`, `GameWindow`, `DefaultStateFactory`, `Playing`, `Menu`, `PausedOverlay` và `GameOver`.
- **Chỉnh sửa của nhóm:** _(nhóm điền nếu có chỉnh sửa thêm sau khi review)_
- **Kiểm chứng:** `mvn -o test` đạt 531/531 ca. Kiểm tra headless xác nhận vẽ được các màn hình và vòng lặp gọi update, yêu cầu repaint rồi dừng khi gọi `stop()`. Cửa sổ thật chưa được kiểm tra.
