# Hướng dẫn cấu hình anyLEARN cho team admin

Tài liệu này giải thích các chức năng cần team admin nhập hoặc cấu hình, hệ thống dùng dữ liệu đó như thế nào, và cách cập nhật.
Mỗi khi thêm chức năng có liên quan đến cài đặt hoặc dữ liệu cần nhập, tài liệu này phải được cập nhật cùng lúc (xem mục cuối).

Cập nhật lần cuối: 26/10/2026.

## Mục lục

1. [Bức tranh chung: dữ liệu nào làm nên tìm kiếm](#1-bức-tranh-chung)
2. [Đối tác: loại đối tác, hợp đồng, địa chỉ](#2-đối-tác)
3. [Khóa học: những thông tin để khách tìm thấy](#3-khóa-học)
4. [Tags](#4-tags)
5. [Tìm kiếm của khách hoạt động thế nào](#5-tìm-kiếm-của-khách)
6. [Trang chủ cá nhân hóa](#6-trang-chủ)
7. [Bộ sưu tập](#7-bộ-sưu-tập)
7b. [Trang đối tác, theo dõi, thử điều mới](#7b-trang-đối-tác-theo-dõi-và-thử-điều-mới-cho-con)
7c. [Đánh giá của phụ huynh](#7c-đánh-giá-của-phụ-huynh)
7d. [Lộ trình và gợi ý khóa học](#7d-lộ-trình-và-gợi-ý-khóa-học)
7e. [Gợi ý khóa học bằng AI](#7e-gợi-ý-khóa-học-bằng-ai)
8. [Cấu hình vận hành](#8-cấu-hình-vận-hành)
9. [Nhu cầu của khách: nhờ tìm khóa, báo giá rẻ hơn, xu hướng tìm kiếm](#9-nhu-cầu-của-khách)
10. [Thông báo cho team và thanh toán](#10-thông-báo-và-thanh-toán)
11. [Việc cần làm khi triển khai (dành cho người cài đặt)](#11-triển-khai)
12. [Gặp sự cố thì xem đâu](#12-sự-cố-thường-gặp)
13. [Cách cập nhật tài liệu này](#13-cách-cập-nhật-tài-liệu-này)

---

## 1. Bức tranh chung

Khách tìm khóa học bằng ô tìm kiếm và các chip lọc: độ tuổi của bé, gần nhà, khung giờ, học thử, giảm giá, giá, tag kỹ năng.
Mỗi bộ lọc chỉ chạy đúng khi khóa học có dữ liệu tương ứng. Khóa thiếu dữ liệu vẫn hiện nhưng không lọt vào bộ lọc đó.

| Khách muốn | Hệ thống cần biết | Nhập ở đâu |
|---|---|---|
| Khóa hợp tuổi bé | Độ tuổi nhỏ nhất / lớn nhất của khóa | Khóa học > tab Tổng quan > Độ tuổi |
| Gần nhà | Địa chỉ có tọa độ của cơ sở dạy | Thành viên > Cơ sở / Địa chỉ (hoặc tab Lịch học của khóa) |
| Cuối tuần, tối trong tuần | Giờ học của từng ca | Khóa học > Lịch học > Ca học |
| Học thử | Khóa có học thử | Khóa học > tab Lịch học > Yêu cầu & Điều kiện > Có học thử |
| Đang giảm giá | Học phí gốc lớn hơn học phí bán | Khóa học > tab Tổng quan > Học phí |
| Lọc theo loại trường, trung tâm... | Loại đối tác | Thành viên > đối tác > Loại đối tác |
| Lọc theo kỹ năng | Tags của khóa | Khóa học > tab Nội dung > Phân loại |
| Giá mỗi buổi | Chu kỳ thanh toán + lịch học | Khóa học > tab Lịch học > Thời gian & ca học |

Trang **Thiếu thuộc tính** (nút ở đầu trang Khóa học) liệt kê các khóa còn thiếu dữ liệu ở trên, kèm tên đối tác và số điện thoại để liên hệ bổ sung.
Nên xử lý trang này đều đặn: đó là cách nhanh nhất để tìm kiếm trả kết quả tốt hơn.

---

## 2. Đối tác

### 2.1 Loại đối tác

Thành viên > chọn đối tác > **Loại đối tác**: Trường học, Trung tâm, Câu lạc bộ, Gia sư, Chuyên gia, hoặc **App / bán mã code**.

- Khách lọc được theo loại. Khóa học dùng loại của đối tác sở hữu, không phải nhập lại cho từng khóa.
- **App / bán mã code**: dành cho đối tác chỉ bán mã hoặc sản phẩm online. Hệ thống không yêu cầu địa chỉ cho khóa của họ.

### 2.2 Ký hợp đồng

Công tắc **Ký HĐ** trong danh sách thành viên bật lên nghĩa là hợp đồng ở trạng thái "đã duyệt" (99). Đây là dấu để khách và team biết đối tác đã ký.
Nút này chỉ đổi trạng thái, không tạo hợp đồng.

### 2.3 Địa chỉ cơ sở

Địa chỉ nằm ở Thành viên > chọn người > **Cơ sở / Địa chỉ** > **Quản lý**. Cột "Địa chỉ" ở danh sách thành viên cho biết đã có hay chưa
(bộ lọc: Tất cả / Có địa chỉ / Chưa có địa chỉ). Đối tác có nhiều cơ sở thì một cơ sở là **hội sở** (mặc định).

**Thêm địa chỉ:** bấm **+ Thêm địa chỉ**, bấm **Tìm tự động**.
- Ô địa chỉ có chữ: tìm theo chữ đó. Để trống: tìm theo địa chỉ ghi trong hợp đồng, nếu không có thì tìm theo tên đối tác.
- Một kết quả: điền thẳng vào form. Nhiều kết quả: hiện danh sách có link bản đồ, tick cơ sở cần lưu và chọn một hội sở.
- Không có kết quả: nhập tay địa chỉ và tọa độ.
- Địa chỉ phải nằm trong Việt Nam. Tọa độ ngoài Việt Nam bị từ chối.

**Nhập hàng loạt từ hợp đồng:** trang Thành viên có nút **Nhập địa chỉ từ hợp đồng**.
- Chỉ chạy cho đối tác đã có hợp đồng ký (10) hoặc duyệt (99), có địa chỉ trong hợp đồng và chưa có địa chỉ nào.
- Ô "số lượng" cho phép chạy thử một ít trước; để trống là chạy hết. Có nút Dừng.
- Hệ thống chỉ tự lưu khi Google trả đúng một kết quả khớp số nhà và tên đường. Còn lại hiện "Cần xem lại" hoặc "Không tìm thấy", bấm "Xử lý tay" để mở popup địa chỉ.
- Mỗi dòng đã lưu có nút **Hoàn tác**. Chạy lại an toàn: đối tác đã có địa chỉ tự rời khỏi danh sách.
- Danh sách và bộ lọc đang mở trên trang Thành viên được dùng làm phạm vi chạy.

Ghi nhớ: địa chỉ phục vụ "Gần tôi" nên **cần có tọa độ**. Địa chỉ nhập tay mà không có tọa độ sẽ không lọt vào tìm theo khoảng cách.

---

## 3. Khóa học

### 3.0 Khóa nào được hiện cho khách

Một khóa chỉ hiện cho khách (tìm kiếm, trang chủ, danh mục, bộ sưu tập, trang đối tác, khóa liên quan, "Thử điều mới") khi **đủ cả bốn điều kiện**:
1. Khóa đang **Hiển thị** (cột Platform) và **Đã duyệt** (cột Đối tác duyệt).
2. Đối tác sở hữu khóa có trạng thái **hoạt động**.
3. Đối tác đã **Ký HĐ** (công tắc Ký HĐ ở trang Thành viên, tương ứng hợp đồng ở trạng thái đã duyệt).

Thiếu một điều kiện thì khóa biến khỏi mọi danh sách; mở link trực tiếp cũng báo "Trang không tồn tại". Ngoại lệ: admin, chính đối tác đó và người đã mua khóa vẫn mở được trang khóa. Bật hoặc tắt công tắc Ký HĐ, hoặc đổi trạng thái đối tác, thì các khóa của đối tác được cập nhật lại trong tìm kiếm trong vài phút (không cần bấm "Cập nhật chỉ mục ngay"). **Trước khi triển khai bản này, kiểm tra công tắc Ký HĐ của các đối tác chính, nếu không toàn bộ khóa của họ sẽ biến mất.**

Xem nhanh ngay trên danh sách **Khóa học**:
- Cột **FE**: con mắt xanh = khóa đang hiện cho khách; con mắt gạch đỏ = chưa hiện, rê chuột để xem lý do (có thể nhiều lý do cùng lúc).
- Cột **Đối tác**, trước tên: chấm **xanh** = đối tác đang hoạt động, chấm **đỏ** = chưa kích hoạt. Icon **hợp đồng** xanh = đã ký (đã duyệt), **cam** = hợp đồng đã ký nhưng chưa duyệt (khóa vẫn chưa hiện), **xám** = chưa ký. Sửa hai việc này ở trang **Thành viên** (trạng thái và công tắc Ký HĐ).

### 3.1 Hình thức học và địa chỉ bắt buộc

Hình thức: Học tại trường, Học online, Mã code, Ngoại khóa, Video, Mầm non.

Khi lưu khóa học, hệ thống **bắt buộc có địa chỉ** trừ khi hình thức là Online, Mã code hoặc Video, hoặc đối tác là loại "App / bán mã code".
- Khóa **chưa có ca học**: chọn một hoặc nhiều địa chỉ ở khối "Địa chỉ học" (tab Lịch học). Đối tác chỉ có một địa chỉ thì tự áp dụng.
- Khóa **có ca học**: địa chỉ được chọn riêng cho từng ca. Tạo ca với nhiều địa chỉ được tick sẽ sinh một ca cho mỗi địa chỉ.
- Đối tác chưa có địa chỉ: có dòng cảnh báo đỏ, bấm vào để mở popup thêm địa chỉ.
- Thu hộ học phí vẫn cần địa chỉ học.

### 3.2 Tab Lịch học: thời gian và ca học

- Ngày bắt đầu / kết thúc, cờ **Liên tục**, **Chu kỳ thanh toán** (số lượng + đơn vị: buổi, ngày, tuần, tháng, năm).
- **Ca học**: mỗi ca có thứ trong tuần, giờ, địa chỉ, link Zoom nếu học online. Khung giờ "sáng/chiều/tối, trong tuần/cuối tuần" mà khách lọc được suy ra từ giờ của các ca. Ca không có giờ thì khóa không lọt vào lọc khung giờ.
- **Loại lịch** khi tạo ca mới mặc định là **Linh hoạt** (tab đầu tiên): phụ huynh tự chọn ngày khai giảng khi thêm vào giỏ (3 buổi học gần nhất của ca, hoặc một ngày tự chọn, lớp sẽ khai giảng vào buổi học đầu tiên từ ngày đó) và được đổi lại 1 lần trong Tài khoản > Lịch học trước ngày khai giảng. Ca linh hoạt nên ghi đủ các thứ có lớp để hệ thống gợi ý đúng ngày. Chọn "Lớp cố định" khi lớp có ngày khai giảng chung.
- **Giá mỗi buổi** = học phí chia cho số buổi suy ra từ chu kỳ. Chu kỳ tính bằng tuần hoặc tháng cần ca học có ghi các thứ trong tuần mới tính được.

### 3.3 Học phí và giảm giá

- **Học phí bán**: giá khách trả. **Học phí gốc**: giá niêm yết. Gốc lớn hơn bán thì khóa được gắn "Giảm giá" và lọt bộ lọc "Đang giảm giá".

### 3.4 Độ tuổi

Nhập tuổi nhỏ nhất và lớn nhất. Không nhập thì hệ thống hiểu là không giới hạn: khóa luôn hiện cho mọi bé, nhưng không được gợi ý riêng cho tuổi nào (và hiện ở trang Thiếu thuộc tính).
Bé chỉ có năm sinh được tính theo hai tuổi có thể; khóa hiện nếu một trong hai tuổi nằm trong giới hạn.

### 3.5 Index tìm kiếm tự cập nhật thế nào

Sửa một khóa, lịch, hoặc tag thì khóa đó tự cập nhật trong tìm kiếm. Toàn bộ cũng chạy lại lúc 5 giờ sáng hằng ngày.
Sau khi sửa **hàng loạt** ngoài giao diện sửa từng khóa (nhập địa chỉ hàng loạt, đổi loại đối tác nhiều người, sửa trực tiếp trong cơ sở dữ liệu) hãy bấm **Cài đặt > Cấu hình vận hành > Cập nhật chỉ mục ngay** (mục 8).

---

## 4. Tags

Trang **Tags** (nút ở đầu trang Khóa học). Tag là danh mục kỹ năng/chủ đề có kiểm soát, **chỉ admin tạo**, khách và đối tác không tự thêm.

- **Nhóm**: mỗi tag thuộc một nhóm (thể thao, ngoại ngữ...). Nhóm "Chưa phân loại" là tag mới chưa được xếp, nên rà và xếp nhóm đều đặn.
- Tên tag không phân biệt hoa thường và dấu: tạo "Bóng đá" khi đã có "bong da" sẽ trả về tag cũ.
- **Gộp tag**: dùng khi hai tag là một ("Tiếng Anh", "English"). Tag bị gộp bị xóa, các khóa chuyển sang tag đích và tìm kiếm của các khóa đó tự cập nhật.
- **Ẩn** tag: khách không thấy nữa nhưng dữ liệu còn.
- Gắn tag cho khóa: Khóa học > tab Nội dung > Phân loại > Tags.
- Khách thấy các tag đang dùng (nhiều khóa nhất trước) trong bộ lọc "Kỹ năng" và gợi ý ở ô tìm kiếm.

---

## 5. Tìm kiếm của khách

### 5.1 Chip và bộ lọc

- **Chip người học**: tài khoản có bé thấy `Tất cả | tên bé | Tôi`. Chọn bé thì mọi danh sách lọc theo tuổi bé và nhớ lựa chọn cho lần sau. Cần bé có ngày sinh (bé chỉ có năm sinh vẫn được).
- **Thanh chip nhanh**: Lọc (số bộ lọc đang bật), Gần tôi, Khung giờ, Học thử, Giảm giá, Online, Giá. Trên máy tính thêm Quận.
- Bộ lọc đầy đủ (nút Lọc): lĩnh vực, hình thức, độ tuổi, khu vực, quận, khung giờ, loại đối tác, học phí tối đa, khai giảng, kỹ năng.
- Kết quả có thẻ hiển thị khoảng cách (khi dùng Gần tôi), khung giờ, "Học thử", "Giảm giá".
- Mọi lựa chọn nằm trên địa chỉ trang web, nên khách và team gửi link tìm kiếm cho nhau được.

### 5.2 "Gần tôi" hoạt động thế nào

1. Xin vị trí của trình duyệt.
2. Khách từ chối hoặc không có vị trí: dùng địa chỉ nhà đã lưu trong tài khoản (Thành viên > Cơ sở / Địa chỉ của chính khách).
3. Vẫn không có: nhắc khách chọn quận.

Khóa hiện nếu **một trong các cơ sở** nằm trong bán kính. Bán kính do bạn đặt ở **Cấu hình vận hành > Bán kính "Gần tôi"** (mặc định 10 km, từ 1 đến 100).
Khách chỉ gửi tọa độ làm tròn khoảng 100 m, không gửi vị trí chính xác.

**Xem bản đồ:** khi đang lọc Gần tôi, cạnh số kết quả có nút **Xem bản đồ**. Bấm vào mở **trang bản đồ toàn màn hình** (nút ‹ để quay lại kết quả) với vị trí khách ở giữa, vòng tròn đúng bán kính trên, và **các trường** (logo, tên và số sao trung bình nếu trường đã có đánh giá) (tài khoản có vai trò *school*, đang hoạt động, đã Ký HĐ) có ít nhất một cơ sở trong vòng tròn. Bản đồ mở sẵn ở mức phóng gần hơn nên mép vòng tròn có thể nằm ngoài màn hình. Bấm vào một trường hiện thẻ nhỏ: ảnh, tên, sao, giới thiệu ngắn (lấy từ phần giới thiệu của đối tác, cắt 140 ký tự) và nút **Tìm hiểu thêm** mở trang đối tác ở tab mới. Trường không hiện trên bản đồ khi cơ sở chưa có tọa độ. Bản đồ là **Google Maps**, cần khóa riêng cho trình duyệt (`NEXT_PUBLIC_GOOGLE_MAPS_KEY`, do người phụ trách kỹ thuật cài lúc triển khai; chưa có khóa thì nút Xem bản đồ không hiện). Khi bản đồ có nhiều trường gần nhau, tên bị trùng sẽ ẩn bớt, phóng to để thấy đủ.

**Tối đa 2 khóa mỗi đối tác:** trong kết quả tìm kiếm khóa học, mỗi đối tác chỉ hiện tối đa 2 khóa (khóa xếp trên cùng theo cách sắp xếp đang chọn), để đối tác lớn không chiếm hết trang. Xem hết khóa của một đối tác ở trang đối tác. Con số này đặt bằng cấu hình `app.search.max-per-partner` của máy chủ (mặc định 2, đặt 0 để tắt). Số kết quả được tính sau khi giới hạn, và chỉ xét 300 kết quả đầu của lượt tìm.

### 5.3 Sắp xếp

Phổ biến nhất (mặc định), mới nhất, giá thấp/cao, khai giảng sớm nhất, giá mỗi buổi thấp nhất, và Gần nhất (chỉ khi dùng Gần tôi).
"Phổ biến" dựa trên điểm phổ biến hệ thống tự tính hằng ngày, cộng **Điểm ưu tiên** ở tab Tổng quan của khóa (dùng để đẩy khóa lên).

---

## 6. Trang chủ

Trang chủ có các khối: tìm kiếm + chip, **Dành cho {tên bé}**, **Đang hot gần bạn**, **Top khóa học được đánh giá cao**, **Bộ sưu tập**, **Chuyên gia và đối tác nổi bật**, nhờ tìm giúp, bài viết.

- **Dành cho {bé}**: khóa phổ biến nhất hợp tuổi bé đang chọn. Khách chưa đăng nhập: dùng độ tuổi khách đã khai; chưa khai thì hiện "Khóa học được quan tâm nhiều".
- **Đang hot gần bạn**: chỉ hiện với tài khoản có **địa chỉ nhà đã lưu có tọa độ** (dùng bán kính "Gần tôi").
- **Top khóa học được đánh giá cao**: các khóa có điểm đánh giá trung bình cao nhất trong các đánh giá viết gần đây (chỉ tính đánh giá đang hiện). Khoảng thời gian chỉnh ở Cài đặt > Vận hành (mục 8); tiêu đề tự đổi: từ 30 ngày trở xuống "trong tháng", đến 90 ngày "trong quý", dài hơn thì không ghi thời gian.
- **Không lặp khóa giữa các khối**: khối phía dưới bỏ các khóa đã hiện ở khối phía trên (Dành cho > Đang hot gần bạn > Top đánh giá cao). Khối nào còn dưới 4 khóa mới thì tự ẩn. "Hot" tính theo điểm ưu tiên (điểm ưu tiên admin cho khóa/đối tác, đánh dấu Hot, lượt xem, giỏ hàng, yêu thích, đánh giá), nên muốn đẩy một khóa lên thì tăng điểm ưu tiên.
- **Bộ sưu tập**: xem mục 7. Không có bộ nào đang bật thì khối ẩn.
- **Chuyên gia và đối tác nổi bật**: tự động lấy 4 trường và 4 giáo viên được tìm nhiều nhất trong số đối tác **đã ký hợp đồng** (công tắc Ký HĐ bật, mục 2.2), bấm vào mở trang đối tác (mục 7b). Muốn đưa ai lên cao hơn thì tăng điểm ưu tiên của họ.
- Khối **Thử điều mới cho con** là một thẻ nổi bật giải thích ngắn: chọn theo tuổi bé, ưu tiên gần nhà (cần địa chỉ nhà trong tài khoản), mỗi ngày một danh sách mới. Bấm "Khám phá hôm nay" để mở danh sách (mục 7b).
- Khối nào không có dữ liệu thì tự ẩn, không để lại chỗ trống.

---

## 7. Bộ sưu tập

Trang **Bộ sưu tập** (nút ở đầu trang Khóa học, cạnh Tags): danh sách khóa do biên tập chọn, ví dụ "Chuẩn bị vào lớp 6", "Hè không màn hình", "Cuối tuần cả nhà".

**Tạo bộ sưu tập**
1. Bấm **Tạo bộ sưu tập**. Nhập tên, mô tả ngắn, ảnh bìa. Đường dẫn tự tạo từ tên (có thể sửa; chỉ gồm chữ thường không dấu, số, dấu gạch ngang).
2. **Hiển thị từ ngày - đến ngày**: để trống là luôn hiện. Đặt khoảng ngày cho bộ theo mùa. Đây là ngày cụ thể, nên bộ mùa hè năm sau cần sửa lại ngày.
3. **Thứ tự**: số nhỏ hiện trước trên trang chủ.
4. Thêm khóa học, có hai cách dùng chung một danh sách kết quả có checkbox:
   - **Tìm**: gõ từ khóa rồi bấm Tìm.
   - **Gợi ý theo bộ lọc**: mở khối bộ lọc (độ tuổi, khu vực, hình thức, loại đối tác, kỹ năng, khung giờ, học phí tối đa, có học thử, đang giảm giá) rồi bấm Gợi ý. Có thể kết hợp từ khóa và bộ lọc.
   - Tick các khóa cần thêm, bấm **Thêm N khóa đã chọn**. Khóa đã có trong bộ hiện nhãn "Đã thêm" và không tick được. Có nút chọn tất cả trang đang xem.
5. Sắp xếp thứ tự khóa bằng mũi tên, bỏ khóa bằng nút ✕. Bấm **Lưu**.

**Lưu ý**
- Khóa đang tắt hoặc đối tác đang bị khóa tự biến khỏi bộ sưu tập, không cần gỡ tay.
- Bộ không còn khóa nào đang mở thì không hiện cho khách dù đang bật.
- Danh sách chỉ lưu những khóa tồn tại.
- Đường dẫn của khách là `/collections/{đường-dẫn}`.

---

## 7b. Trang đối tác, "Theo dõi" và "Thử điều mới cho con"

**Trang đối tác** (`/partner/{mã}`): khách bấm tên trường hoặc chuyên gia ở thẻ khóa học, kết quả tìm kiếm, trang chi tiết khóa hoặc khối "Chuyên gia và đối tác nổi bật" sẽ vào trang này.
Trang hiển thị: ảnh đại diện, ảnh bìa, tên, chức danh, loại đối tác, số khóa đang mở, số người theo dõi, phần giới thiệu, các khóa đang mở và các cơ sở kèm link bản đồ.

Dữ liệu nhập ở **Thành viên > chọn đối tác**:
- Ảnh đại diện, ảnh bìa, tên, **Chức danh**, **Giới thiệu ngắn**, **Giới thiệu đầy đủ** (nội dung có định dạng), **Loại đối tác**.
- Cơ sở: mục "Cơ sở / Địa chỉ" (mục 2.3). Chỉ cơ sở đang hiện mới được công bố.
- Phần "Khóa đang mở" tự lấy các khóa đang bật của đối tác, phổ biến trước.
- Đối tác thiếu ảnh hoặc giới thiệu thì trang vẫn hiện nhưng trống và kém hấp dẫn: nên bổ sung cho các đối tác chính.

**Theo dõi:** thành viên đã đăng nhập bấm **Theo dõi**. Khi admin bật một khóa mới của đối tác đó (đổi khóa từ tắt sang bật, hoặc bấm Duyệt), người theo dõi nhận thông báo trong app và trên điện thoại: "{Đối tác} vừa mở khóa mới".
- Mỗi khóa chỉ báo **một lần**, kể cả khi tắt rồi bật lại.
- Khóa đang bật sẵn từ trước không báo. Chỉ khóa chuyển từ tắt sang bật mới báo.
- Tạo khóa mới ở trạng thái tắt, soạn xong mới bật: người theo dõi chỉ nhận thông báo lúc bật.

**Thử điều mới cho con** (`/discover`, thẻ ở cuối các khối cá nhân của trang chủ): danh sách khóa hợp tuổi bé đang chọn, ưu tiên khóa gần nhà (nếu tài khoản có địa chỉ nhà), sắp theo thứ tự ngẫu nhiên.
- Vị trí chỉ dùng để **xếp thứ tự**, không loại khóa nào: khóa xa vẫn xuất hiện, chỉ ở các trang sau. Bán kính "Gần tôi" không áp dụng cho danh sách này.
- Cùng một bé xem trong cùng một ngày sẽ thấy cùng một danh sách; qua ngày đổi danh sách mới. Bé khác nhau có danh sách khác nhau.
- Danh sách lấy từ 200 khóa khớp tuổi (gần nhà trước, nếu không có vị trí thì phổ biến trước), chia thành từng nhóm 24 khóa theo thứ tự đó, rồi xáo ngẫu nhiên trong từng nhóm. Nên 24 khóa đầu luôn là các khóa gần nhà, nhưng thứ tự mỗi ngày một khác. Không có thao tác cấu hình riêng.
- Muốn khóa xuất hiện: nhập độ tuổi đúng và bật khóa. Cơ sở có tọa độ giúp khóa được xếp lên theo khoảng cách; khóa online hoặc không có tọa độ xếp sau cùng.

---

## 7c. Đánh giá của phụ huynh

**Ai đánh giá được:** chỉ tài khoản đã có đơn **đã giao** (đã thanh toán và kích hoạt) của khóa đó. Mỗi đánh giá hiện nhãn **"Đã học tại anyLEARN"**. Mỗi người một đánh giá cho mỗi khóa và có thể sửa lại. Đánh giá do admin thêm tay (tab Đánh giá của khóa) không có nhãn này.

**Phụ huynh nhập gì:** số sao (bắt buộc), điểm 1 đến 5 cho từng tiêu chí (Giáo viên, Cơ sở vật chất, Tiến bộ của con, Đúng giá trị; không bắt buộc), nội dung (có các cụm gợi ý bấm để thêm nhanh) và tối đa 4 ảnh.
Trang khóa học hiện: điểm trung bình, số đánh giá, tỉ lệ từng mức sao, điểm trung bình từng tiêu chí, ảnh từ phụ huynh; có bộ lọc "Có ảnh" và theo số sao. Trang đối tác tổng hợp đánh giá của mọi khóa của đối tác đó.

**Đối tác trả lời ngay tại trang khóa học:** đối tác đăng nhập vào trang web (tài khoản chính của họ, không phải trang admin) và mở khóa của mình, sẽ thấy nút **Trả lời** dưới mỗi đánh giá; có thể sửa hoặc xóa câu trả lời. Phụ huynh nhận thông báo "{Đối tác} đã trả lời đánh giá của bạn". Đối tác chỉ trả lời được khóa do chính họ sở hữu (admin trả lời được mọi khóa) và **không xóa hay ẩn được đánh giá**.

**Admin kiểm duyệt:** có hai nơi. Trong từng khóa: Khóa học > chọn khóa > tab **Đánh giá**. Cho mọi khóa: trang **Khóa học**, nút **Xem tất cả đánh giá** (có bộ lọc Đang hiện / Đã ẩn / Đã ẩn và người viết đã sửa lại, và ô tìm theo khóa, người viết, nội dung). Cột "Xác thực" cho biết đã học thật hay chưa. Ảnh phụ huynh gửi hiện thành ảnh nhỏ ngay dưới nội dung; bấm vào để xem lớn và lướt qua các ảnh.
- **Ẩn đánh giá:** tắt công tắc **Hiện**, hệ thống bắt buộc nhập **lý do** (ví dụ "nội dung chưa nói về khóa học"). Đánh giá biến khỏi trang khóa học, khỏi điểm trung bình của khóa và của đối tác. Người viết nhận thông báo kèm lý do; khi họ mở trang khóa, đánh giá của họ hiện **mờ**, kèm dòng "Đánh giá đang bị ẩn với lý do: …" và nút **Chỉnh sửa đánh giá**. Ẩn **không** thu hồi anyPoint.
- **Người viết sửa lại:** admin nhận thông báo "{tên} đã chỉnh sửa đánh giá bị ẩn", dòng đó có nhãn cam "Người viết đã sửa lại, chờ xem" và nút **Xem tất cả đánh giá** hiện số đỏ. Admin xem lại và bật công tắc **Hiện** để mở lên (người viết nhận thông báo "đã được hiển thị"). Chưa đạt thì để nguyên hoặc ẩn lại với lý do mới.
- **Xóa đánh giá:** xóa hẳn và **thu hồi anyPoint** đã thưởng (xem bên dưới).

**Cần cấu hình:** ảnh đánh giá được lưu trên kho ảnh của hệ thống (biến `AWS_S3_BUCKET`, `AWS_ACCESS_KEY`... mục 11). Chưa cấu hình thì phụ huynh vẫn viết đánh giá được nhưng không tải ảnh lên được.

**Nhắc viết đánh giá:** hệ thống mỗi giờ quét các đơn đã giao và gửi thông báo (trong app và push) cho người mua chưa đánh giá khóa đó, hai lần: khi bé học được **nửa khóa** và khi **khóa kết thúc**. Khóa không có ngày kết thúc được tính là kết thúc sau 30 ngày kể từ ngày bắt đầu. Mỗi mốc chỉ gửi một lần; không gửi cho khóa đã kết thúc quá 14 ngày (để lần chạy đầu không nhắn hàng loạt đơn cũ). Tắt/bật ở Cài đặt > Vận hành > Đánh giá khóa học.

**Thưởng anyPoint khi đánh giá:** đánh giá có nhận xét từ **50 ký tự** được thưởng anyPoint, có ít nhất một ảnh được thưởng thêm (số anyPoint chỉnh ở Cài đặt > Vận hành, mặc định 20 và 20; nhập 0 để tắt). Mỗi đánh giá chỉ thưởng một lần: sửa lại không nhận thêm, chỉ thêm ảnh sau đó thì nhận phần thưởng ảnh. Phụ huynh thấy dòng "+X anyPoint" ngay trong form và nhận thông báo; lịch sử anyPoint ghi "Thưởng viết đánh giá". **Admin xóa đánh giá thì anyPoint đã thưởng bị thu hồi** (ghi "Thu hồi anyPoint thưởng đánh giá"); nếu phụ huynh đã tiêu bớt thì chỉ thu phần còn lại, số dư không âm. Chỉ ẩn thì không thu hồi. Giao dịch nằm ở trang anyPoints với loại `review_reward` và `review_reward_revoke`.

**Đối tác báo cáo đánh giá:** đối tác đăng nhập, mở trang khóa của mình, bấm **Báo cáo** dưới một đánh giá và nhập lý do (ít nhất 10 ký tự, ví dụ "người này chưa từng học ở trung tâm"). Đối tác không tự ẩn hay xóa được. Admin (và các thành viên nhận thông báo) nhận thông báo "{đối tác} báo cáo một đánh giá"; số đỏ trên nút **Xem tất cả đánh giá** cộng cả đánh giá đã sửa lại và đánh giá bị báo cáo. Vào **Tất cả đánh giá**, chọn bộ lọc **Đối tác báo cáo, chờ xem**: mỗi dòng hiện lý do. Chọn **Giữ đánh giá** (báo cáo đóng, đánh giá vẫn hiện) hoặc tắt công tắc **Hiện** để ẩn kèm lý do (báo cáo tự đóng). Mỗi đối tác báo cáo một đánh giá một lần; người viết không biết ai báo cáo.

**Chưa có:** lọc đánh giá theo tuổi của bé.

---

## 7d. Lộ trình và gợi ý khóa học

Phụ huynh thấy tối đa **một thẻ gợi ý mỗi ngày** ở trang Hôm nay của từng bé, và gợi ý cho các bé còn lại ở trang đơn hàng thành công. Mọi gợi ý đều có **lý do** hiển thị ("Bin đang học Tiếng Anh 2, bước tiếp theo của lộ trình Tiếng Anh là Tiếng Anh 3") và nút **Không quan tâm** (ẩn khóa đó cho bé trong số ngày đặt ở mục 8, mặc định 30). Không gợi ý khóa bé đã mua, khóa không hợp tuổi, khóa trùng giờ với lịch đang học.

**Lộ trình** (nút **Lộ trình** ở đầu trang Khóa học, cạnh Tags): admin tạo chuỗi các **bước** có thứ tự, ví dụ "Bóng đá U13 → U15 → U17". Tên, mô tả, ảnh, rồi tìm khóa bằng khung "tìm khóa + tick" như Bộ sưu tập. Ô "Khóa đã chọn sẽ được" quyết định cách thêm: thành **một bước mới có nhiều khóa** (các khóa là lựa chọn thay thế nhau, ví dụ cùng một trình độ của nhiều đối tác), thành **các bước riêng**, hoặc **thêm vào một bước đã có**. Sắp xếp bước bằng mũi tên, mỗi bước có ghi chú. Cần ít nhất 2 bước. Bé có **một khóa bất kỳ** của bước là coi như đã qua bước đó. Khi gợi ý bước kế tiếp, hệ thống chọn khóa liên quan nhất trong bước đó: ưu tiên khóa của cùng đối tác với khóa bé đã học ở bước trước, rồi đến thứ tự trong bước; khóa không hợp tuổi hoặc trùng lịch bị loại. Bé học (hoặc đã học) một bước sẽ được gợi ý bước kế tiếp mà bé chưa có; khi gói sắp hết buổi, tin nhắc gia hạn cũng nêu bước tiếp theo. Tiến độ của bé không phải nhập: bước nào bé có đơn hoặc lớp thì tính là đã có. Tắt công tắc "Đang dùng" để lộ trình ngừng gợi ý. Khách xem trọn lộ trình ở trang `/pathway/<đường dẫn>` (mỗi bước là một hàng cuộn ngang các khóa, khóa liên quan khóa bé đã học ở bước trước nằm bên trái; bước bé đã qua thu gọn chỉ còn khóa bé đã học kèm nút xem các khóa khác cùng bước; bước bị nhảy cóc có thẻ "Bạn đã bỏ qua bước này" và nút "Đặt lại từ bước này", sau đó gợi ý quay về bước đó cho tới khi bé có khóa của bước), mở từ thẻ gợi ý "Xem toàn bộ lộ trình" và từ khối "Lộ trình học" trên trang khóa học.

**5 loại gợi ý** (tắt/bật ở Cài đặt > Vận hành > Gợi ý khóa học):

| Loại | Gợi ý khi nào |
|---|---|
| Lộ trình | Bé có một bước của lộ trình |
| Anh chị em | Một bé trong tài khoản học ở đối tác nào thì các bé còn lại (hợp tuổi, không trùng giờ) được gợi ý khóa khác của đối tác đó. Cần nhập ngày sinh của bé |
| Khung giờ trống | Bé có một ngày trong tuần chưa có lớp nào, có lớp vào ngày đó gần khu vực bé đang học (hoặc học online) |
| Theo mùa | Khóa trong Bộ sưu tập đang trong thời gian hiển thị |
| Sở thích của bé | Bé có trả lời khảo sát sở thích khi thêm bé (cờ vua, vẽ, bơi...) |

Thứ tự ưu tiên: Lộ trình, Anh chị em, Khung giờ trống, Theo mùa, Sở thích. Cùng một khóa chỉ hiện theo lý do mạnh nhất.

**Hiệu quả**: cuối trang Lộ trình có bảng 30 ngày gần nhất theo từng loại: lượt xem, lượt bấm, tỷ lệ bấm, số bé bấm rồi đặt khóa đó trong 30 ngày. Loại nào kém thì bỏ chọn ở Cài đặt > Vận hành.

Lưu ý: khóa chỉ được gợi ý khi đang bật và đối tác đã ký hợp đồng (cùng quy tắc với trang khách thấy). Nên nhập sẵn vài lộ trình thật, nếu không đợt đầu chỉ có gợi ý anh chị em, khung giờ trống và theo mùa.

---

## 7e. Gợi ý khóa học bằng AI

**Khách thấy gì.** Khối "Thử điều mới cho {bé}" ở trang chủ dùng thẳng AI khi tính năng đang bật (thêm dòng thứ tư "Gợi ý từ AI"; tắt AI thì khối quay về danh sách theo luật như cũ). Trang /today có thẻ "Gợi ý khóa học bằng AI". Bấm "Khám phá hôm nay", nếu người học (bản thân hoặc một bé) chưa làm khảo sát sở thích thì hiện popup ba câu hỏi (có nút Bỏ qua, bỏ qua cũng được ghi nhận, không hỏi lại). Sau đó mở trang riêng với thanh tiến trình và các câu vui, rồi hiện một lưới khóa học, mỗi khóa có một dòng lý do. Cuối trang có 👍/👎 kèm lý do nhanh và nút "Tìm kiếm thêm" dẫn sang trang tìm kiếm. Khách chưa đăng nhập vẫn làm được khảo sát (lưu trên trình duyệt) và được yêu cầu đăng nhập để nhận gợi ý; câu trả lời tự chuyển vào tài khoản khi đăng nhập, đăng ký hoặc khi bé được tạo từ thông tin khách đã nhập.

**Cách hoạt động (để biết vì sao tiết kiệm).** Hệ thống lọc trước bằng luật của mục 7d (đúng tuổi, không trùng lịch, chưa mua, khóa đang hiện cho khách) và thêm khóa theo sở thích, điều phụ huynh muốn bé học, khóa phổ biến cùng tuổi. Chỉ số khóa đã chọn (mặc định 50) được gửi cho AI, mỗi khóa một dòng ngắn (tên, hình thức, tuổi, giá, tag, mô tả ngắn) cùng hồ sơ người học. AI trả về các khóa hợp nhất kèm lý do. Kết quả được lưu theo từng người học theo ngày: **mỗi người học chỉ gọi AI một lần mỗi ngày**; tài khoản nhiều bé thì mỗi bé một lần. AI đang tắt hoặc không gọi được (mạng, hết hạn mức) thì khách thấy gợi ý theo luật và lần sau thử gọi lại. Nếu AI đã trả lời nhưng không dùng được thì danh sách theo luật được lưu cho cả ngày (vẫn tính một lần gọi và có token), trang Gợi ý AI ghi số lần này là "lỗi, dùng luật". Mỗi đối tác tối đa 4 khóa trong số khóa gửi cho AI.

**Cài đặt** (Cài đặt > Vận hành > Gợi ý khóa học bằng AI):
- Bật gợi ý bằng AI: tắt thì thẻ gợi ý biến mất khỏi trang chủ và /today.
- Số khóa gửi cho AI (10 đến 100, mặc định 50): nhiều thì chọn kỹ hơn nhưng tốn token hơn.
- Số khóa AI trả về (4 đến 24, mặc định 12, không lớn hơn số khóa gửi): chọn số chia hết cho 2, 3, 4 như 12 để lưới đủ hàng trên mọi màn hình. Thay đổi áp dụng cho các lần gợi ý mới, danh sách đã lưu trong ngày giữ nguyên.

**Số liệu.** Menu Khóa học > **Gợi ý AI**: số lần gọi AI (kèm số lần lỗi phải dùng luật), số người học, token gửi và nhận, lượt mở danh sách, lượt xem khóa (chỉ tính khi khách bấm vào khóa từ danh sách), tỷ lệ danh sách có bấm xem khóa, số bé đặt khóa trong 30 ngày sau khi bấm, số 👍 và 👎, lý do bị chê nhiều nhất và danh sách phản hồi kèm góp ý.

**Phản hồi cải thiện gợi ý thế nào.** Với mỗi bé, 3 phản hồi gần nhất (khóa đã gợi ý, thích hay chưa hài lòng, lý do, góp ý) và 3 lý do bị chê nhiều nhất của toàn hệ thống trong 30 ngày được đưa vào lần gợi ý sau để AI tránh lặp lại. Không cần huấn luyện lại gì.

**Theo dõi token của mọi tính năng AI.** Menu Khóa học > **Dùng AI (token)**: tổng số lần gọi, lỗi, token gửi đi và nhận về của tất cả tính năng dùng Anthropic (gợi ý khóa học, so sánh khóa học, quiz viết câu hỏi và chấm đáp án), chia theo tính năng, theo mô hình và theo ngày (7, 30 hoặc 90 ngày), kèm 10 lỗi gần nhất. Mỗi bảng và thẻ tổng có thêm **chi phí ước tính (USD)**, tính theo giá niêm yết của Anthropic cho từng mô hình (bảng "Theo mô hình" ghi giá gửi đi và nhận về trên 1 triệu token), chưa tính giảm giá cache hay phụ phí prompt dài. **Chọn mô hình cho từng tính năng:** khối "Mô hình cho từng tính năng" ngay trên các bảng, mỗi tính năng một danh sách chọn (kèm giá mỗi 1 triệu token), bấm Lưu là áp dụng từ lần gọi kế tiếp, không cần deploy; tính năng chưa chọn dùng mô hình mặc định của máy chủ. Giá nằm trong `AiPricing`, cùng danh sách mô hình được phép chọn; khi đổi mô hình hoặc Anthropic đổi giá thì cần cập nhật ở đó, mô hình chưa có giá được tính $0 và trang có cảnh báo. Số liệu chỉ có từ lúc bản này được triển khai; trang Gợi ý AI vẫn giữ số cũ của riêng nó.

**AI cho đối tác (11 On Field).** Cùng trang, khối "AI cho đối tác (11 On Field)": 11 On Field không có khóa AI riêng mà gọi qua AnyLearn, bằng chung khóa đối tác đang dùng để gửi OTP qua ZNS (`ZNS_PARTNER_API_KEY`). Các lần gọi đó hiện trong các bảng với tên "11 On Field: AI viết câu hỏi" và "11 On Field: AI kiểm đáp án", và chọn mô hình ở khối "Mô hình cho từng tính năng" như mọi tính năng khác. Khối này cho xem số token 11 On Field đã dùng hôm nay và đặt **trần token mỗi ngày** (mặc định 1.000.000, tối đa 100.000.000): chạm trần thì các lần gọi sau bị từ chối đến hết ngày, đặt 0 là tắt hẳn. Nếu khóa đối tác bị lộ, trần này là chốt chặn chi phí; đổi khóa thì phải đổi ở cả hai máy chủ (AnyLearn `ZNS_PARTNER_API_KEY`, 11 On Field `ZNS_RELAY_API_KEY`).

**Cần có.** Khóa API của Anthropic đặt ở biến `ANTHROPIC_API_KEY` trên máy chủ (mục 11). Không có thì trang Gợi ý AI báo "chưa có khóa" và thẻ gợi ý ẩn.

---

## 8. Cấu hình vận hành

Menu **Cài đặt (bánh răng) > Vận hành > Cấu hình tìm kiếm & đơn hàng**. Thay đổi có hiệu lực ngay.

| Mục | Ý nghĩa | Mặc định |
|---|---|---|
| Bán kính "Gần tôi" (km) | Khóa có cơ sở trong bán kính này mới hiện khi khách bấm Gần tôi; cũng dùng cho khối "Đang hot gần bạn" | 10 km (từ 1 đến 100) |
| Nhắc thanh toán sau (giờ) | Các mốc nhắc đơn chưa thanh toán, cách nhau dấu phẩy. Mốc đầu: thông báo trong app và push. Từ mốc 2: thêm email | 2, 24 |
| Tự hủy đơn quá hạn | Bật/tắt việc tự hủy đơn chưa thanh toán | Bật |
| Hủy đơn sau (giờ) | Đơn chưa thanh toán bị hủy sau thời gian này kể từ lúc đặt. Điểm anyPoint đã dùng được hoàn lại | 72 giờ |
| Thưởng khi viết đánh giá (anyPoint) | Cho đánh giá có nhận xét từ 50 ký tự, mỗi đánh giá một lần. 0 = tắt | 20 |
| Tính đánh giá cao trong (ngày) | Khoảng thời gian lấy đánh giá cho khối "Top khóa học được đánh giá cao" trên trang chủ (7 đến 3650) | 90 ngày |
| Thưởng thêm khi có ảnh (anyPoint) | Cộng thêm khi đánh giá có ít nhất một ảnh. 0 = tắt | 20 |
| Nhắc phụ huynh viết đánh giá | Nhắc khi học nửa khóa và khi hết khóa (mục 7c) | Bật |
| Vòng đời học viên | Xem bảng riêng bên dưới | |
| Gợi ý khóa học | Bật/tắt từng loại gợi ý; số ngày không nhắc lại sau "Không quan tâm" (mục 7d) | Bật cả 5 loại, 30 ngày |
| Cập nhật chỉ mục ngay | Chạy lại toàn bộ chỉ mục tìm kiếm, gồm cả khóa học và danh sách trường / chuyên gia (mất vài phút) | |

### Vòng đời học viên: nhắc lịch, gia hạn, hậu mãi

Cùng trang cài đặt, thẻ **Vòng đời học viên**. Mọi tin gửi **cả trong app (kèm push) và email**, tôn trọng công tắc thông báo của từng người (Tài khoản > Thông báo). Email sửa nội dung ở **Cài đặt Emails** (4 mẫu mới: "Sắp khai giảng", "Bé vắng học liên tiếp", "Khảo sát giữa khóa", "Gia hạn khóa học / nhắc học phí"; mẫu "Xác nhận đơn hàng" có thêm thông tin lớp).

| Mục | Ý nghĩa | Mặc định |
|---|---|---|
| Bật nhắc tự động | Tắt thì không gửi nhắc khai giảng, vắng học, khảo sát (nhắc gia hạn và học phí vẫn chạy) | Bật |
| Giờ gửi tin | Chỉ gửi trong khoảng giờ này; tin đến hạn ban đêm gửi vào sáng hôm sau | 8 đến 21 giờ |
| Nhắc trước khai giảng (ngày) | Các mốc, cách nhau dấu phẩy. Tin kèm giờ tập trung, địa điểm, link học online, đồ mang theo lấy từ lớp (Khóa học > Lịch học) | 3, 1 |
| Bật báo vắng học | Công tắc của tin "bé vắng học liên tiếp". **Mặc định tắt** vì nhiều lớp chưa ghi điểm danh đủ; bật khi phụ huynh và admin đã điểm danh đều | Tắt |
| Báo khi vắng liên tiếp (buổi) | Phụ huynh nhận tin hỏi thăm kèm cách xin nghỉ / đổi lịch; admin nhận thông báo để gọi. Chỉ áp dụng lớp có điểm danh; buổi đã duyệt nghỉ không tính là vắng; chỉ báo khi lần vắng gần nhất trong 14 ngày | 2 |
| Khảo sát giữa khóa (%) | Hỏi phụ huynh chấm 1 đến 5 sao khi bé học được tỷ lệ này của số buổi. Câu hỏi hiện đầu trang Hôm nay đến khi trả lời | 50% |
| Điểm bị coi là thấp | Từ mức này trở xuống, admin nhận thông báo kèm ghi chú của phụ huynh | 2 sao |
| Nhắc gia hạn gói khi còn (buổi) | Gói mua theo số buổi | 3 buổi |
| Nhắc gia hạn trước ngày kết thúc (ngày) | Khóa tính theo thời gian | 14 ngày |
| Nhắc học phí trước hạn (ngày) | Các mốc, cách nhau dấu phẩy. Quá hạn có một nhắc nhẹ nhàng riêng ("chưa nhận được học phí") | 7, 1 |
| Thưởng anyPoint khi điểm danh đủ | Tặng một lần cho tài khoản phụ huynh khi bé có mặt đủ mọi buổi của khóa (khóa đã kết thúc hết số buổi đã mua); buổi xin nghỉ được duyệt không tính là có mặt. 0 = tắt | 0 |
| Tặng anyPoint khi gia hạn sớm | Tặng khi phụ huynh bấm Gia hạn lúc gói / kỳ cũ còn hiệu lực và đơn được thanh toán; mỗi lần gia hạn một lần. 0 = tắt | 0 |

**Điểm danh**: phụ huynh bấm "Đã đến lớp" cho buổi hôm nay trên trang Hôm nay, hoặc cho buổi quá khứ (120 ngày gần nhất) bằng cách bấm vào buổi học trong **Tài khoản > Lịch học** rồi "Đánh dấu đã đến lớp". Trang Hôm nay của phụ huynh có khối **Buổi chưa điểm danh** (3 buổi gần nhất trong 30 ngày chưa ai điểm danh, nút "Điểm danh bù"), và trong Lịch học các buổi đó có nhãn "Chưa điểm danh". Admin điểm danh (và bỏ điểm danh) ở menu **Theo dõi lịch học**, cột **Điểm danh** của từng buổi đã diễn ra. Điểm danh là căn cứ của báo vắng học và thưởng đủ buổi, nên nên kiểm tra lại khi bật thưởng.

Lưu ý: nút **Gia hạn** ở trang Hôm nay thêm đúng khóa, đúng bé, đúng lớp vào giỏ rồi mở trang thanh toán; nếu lớp đã đóng đăng ký thì mở trang chọn lại. Khoản tặng hiện trong lịch sử anyPoint của khách là "Thưởng gia hạn sớm". Danh sách mẫu ZNS cần đăng ký: `docs/zns-templates.md`.

Đơn bị hủy do quá hạn mà khách vẫn chuyển khoản: tiền được ghi lại ở mục cần kiểm tra và admin nhận thông báo để xử lý, không mất tiền.
Khách có đơn của cùng khóa và cùng bé đã thanh toán ở đơn khác thì không bị nhắc.

---

## 9. Nhu cầu của khách

- **Nhờ tìm khóa học** (thanh trên cùng, bên trái chuông: "Nhờ tìm"): khách điền "Nhờ anyLEARN tìm giúp" khi không thấy khóa cần. Trạng thái: mới, đang liên hệ, đã có khóa phù hợp, chưa có đối tác, đã đóng. Chọn "đã có khóa phù hợp" phải nhập mã khóa; khách có tài khoản sẽ được báo kèm link. Mỗi số điện thoại gửi tối đa 3 yêu cầu mỗi ngày.
- **Rẻ hơn** (thanh trên cùng, bên trái chuông; trước đây là "Báo giá rẻ hơn"): khách báo giá thấp hơn ở nơi khác. Các trạng thái: mới, đang kiểm tra, đã xử lý (khách có tài khoản được cảm ơn), từ chối. Đây là cam kết "giá bằng hoặc rẻ hơn tại trường".
- **Xu hướng nhu cầu** (Nội dung & phân tích): từ khóa được tìm nhiều, từ khóa tìm không ra kết quả (xuất CSV để tìm đối tác mới), nhu cầu theo độ tuổi, khu vực, lĩnh vực; lĩnh vực nhiều lượt xem mà ít đơn.

Mỗi lần khách tìm (chỉ trang kết quả đầu) được ghi lại theo trình duyệt, kèm bộ lọc và số kết quả. Tìm lại cùng từ khóa trong vòng 10 giây được tính là một lần tìm đã chỉnh bộ lọc.

---

## 10. Thông báo và thanh toán

- **Người nhận thông báo admin** (Cài đặt > Thông báo): ngoài các tài khoản admin, thêm thành viên nhận thông báo đơn mới, chuyển khoản, yêu cầu của khách. Họ bật thông báo ở Tài khoản > Thông báo để nhận trên điện thoại; họ không vào được trang admin.
- **Tài khoản ngân hàng** (Cài đặt > Thanh toán): tài khoản nhận tiền hiện trong mã QR ở trang đơn hàng. Chọn ngân hàng thì mã BIN tự điền. Nội dung chuyển khoản dạng `ALQR{mã đơn}` do hệ thống tạo, không sửa.
- **Kiểm toán anyPoint**: kiểm tra số dư điểm của thành viên.
- Luôn viết **anyPoint** (không viết "điểm"); giá trị quy đổi ghi "~120.000đ".
- **Hoạt động (đăng ký học thử, test đầu vào, tham quan):** menu Quản lý thành viên > Hoạt động. Mỗi dòng chờ duyệt có hai nút **Duyệt** và **Từ chối**; bấm nút nào cũng mở hộp để nhập nội dung gửi khách qua thông báo. Duyệt: ghi thêm giờ, địa điểm, đồ cần mang (không bắt buộc). Từ chối: **bắt buộc** nhập lý do. Nếu người đăng ký là bé thì thông báo gửi cho phụ huynh. Nội dung đã gửi hiện lại dưới trạng thái của dòng đó.
- **Duyệt / hủy một đơn:** ở trang **Đơn hàng**, bấm vào đơn để mở chi tiết; đơn còn ở trạng thái Mới hoặc Chờ thanh toán có nút **Duyệt đơn** (chuyển sang Hoàn thành, cộng anyPoint, gửi thông báo cho khách) và **Hủy đơn** ở góc trên. Muốn xử lý nhiều đơn cùng lúc thì tích chọn trong bảng rồi dùng nút phía trên bảng như trước.
- **Số đỏ trên menu và thanh trên cùng:** các mục **Đơn hàng** (đơn khách đã bấm thanh toán, đang chờ), **anyPoints** (nạp/rút đang chờ duyệt), **Hoạt động** (đăng ký chưa duyệt), **Nghỉ / đổi lịch** (yêu cầu chờ xử lý), **Nhờ tìm** (thanh trên cùng) (mọi yêu cầu chưa ở trạng thái "Đã đóng", gồm mới, đang liên hệ, đã có khóa phù hợp, chưa có đối tác) và **Rẻ hơn** (thanh trên cùng) (mọi báo cáo chưa ở trạng thái cuối "Đã chỉnh giá" hoặc "Không đúng", gồm mới và đang kiểm tra) hiện số bản ghi chưa xử lý xong; số tự cập nhật mỗi phút và mỗi khi chuyển trang. Hết việc thì số biến mất.
- **anyPoint khách nhìn thấy:** trang khóa học, giỏ hàng và đơn hàng hiện "+X anyPoint" (tính bằng đúng cách tính lúc tạo đơn, chỉnh ở cấu hình hoa hồng của khóa); ở bước thanh toán khách bật "Dùng anyPoint"; trang Tài khoản > anyPoint và `/info/anypoint` giải thích cách nhận và dùng. Mỗi khóa mỗi khác nên chữ chung không ghi số cụ thể.
- **Đơn chờ thanh toán:** khách thấy thẻ "Đơn đang chờ thanh toán" ở `/today` và Tài khoản; đặt trùng khóa và bé thì được hỏi. Thời gian nhắc và tự hủy chỉnh ở mục 8. Số liệu đơn chờ, được nhắc, trả tiền sau nhắc, hết hạn nằm ở trang tổng quan.
- **Cài app và thông báo đẩy:** website cài được như app (Android hiện nút cài, iPhone có hướng dẫn thêm vào màn hình chính). Thông báo đẩy cần `VAPID_*` (mục 11); khách bật ở Tài khoản > Thông báo.
- **Khách chưa đăng nhập:** được hỏi "Tìm cho ai?" (lưu tên và năm sinh của bé trên máy), khi đăng ký thì bé được tạo trong tài khoản. Thanh toán bắt buộc có ngày sinh đầy đủ của bé.
- **Email tự động và nội dung email:** menu **Cài đặt > Cài đặt Emails** liệt kê các mẫu; chọn một mẫu để sửa, bấm **Lưu template**, rồi **Gửi thử cho tôi** (gửi bản đã lưu với dữ liệu mẫu tới email của tài khoản admin đang đăng nhập; tài khoản cần có email). **Xóa về mặc định** trả mẫu về bản gốc. Biến dạng `{{tênBiến}}` được thay bằng dữ liệu thật, danh sách biến hiện ngay trên trang. Tiêu đề email do hệ thống đặt. Tên người gửi hiện là **anyLEARN**.
  - Gửi cho khách: **Xác nhận đơn hàng** (khi đơn được duyệt thanh toán), **Nhắc thanh toán** (từ mốc nhắc thứ 2), **Đơn hàng đã hủy** (hủy tay hoặc quá hạn), **Nhắc lịch học** (8 giờ sáng ngày trước buổi học), **Chào mừng đăng ký** (khi đăng ký có điền email). Khách tắt email theo nhóm ở Tài khoản > Thông báo; xác nhận đơn và đơn hủy thì luôn gửi.
  - Gửi cho đội anyLEARN (tài khoản admin và thành viên trong "Người nhận thông báo admin", cộng các địa chỉ ở biến `ADMIN_EMAIL_RECIPIENTS`): đơn mới cần duyệt, đơn đã thanh toán, chuyển khoản lệch hoặc không khớp đơn, đăng ký và hủy đăng ký hoạt động. Mẫu **Thông báo cho đội anyLEARN** dùng chung cho đa số loại này.
  - Người nhận phải có email trong hồ sơ; không có thì hệ thống bỏ qua.
- **Lời hứa anyLEARN:** nội dung nằm ở `anylearn_v2/src/config/promise.ts` (nhờ lập trình viên sửa); trang `/info/why-anylearn`.

---

## 11. Triển khai

Dành cho người cài đặt hệ thống; team admin chỉ cần biết để nhờ khi cần.

- Backup cơ sở dữ liệu trước khi cập nhật phiên bản có thay đổi cấu trúc dữ liệu.
- Biến môi trường (xem `deployment/env/backend.env.example`):
  - `GOOGLE_MAPS_API_KEY`: bật nút Tìm tự động ở địa chỉ. Bật Places API (New) trên Google Cloud. Không có key thì chỉ nhập tay được.
  - `ANTHROPIC_API_KEY`: khóa API Anthropic cho gợi ý khóa học bằng AI (mục 7e). Không có thì tính năng tự ẩn.
  - `SEPAY_API_KEY`: webhook nhận tiền chuyển khoản.
  - `VAPID_PUBLIC_KEY`, `VAPID_PRIVATE_KEY`: thông báo đẩy trên điện thoại. Tạo một lần và không đổi.
  - `JWT_EXPIRATION_MS`: thời gian đăng nhập (mặc định 30 ngày).
  - `AWS_S3_BUCKET`, `AWS_ACCESS_KEY`, `AWS_SECRET_KEY`, `AWS_CDN_URL`: kho ảnh (ảnh đại diện, ảnh đánh giá).
- Sau mỗi lần cập nhật phiên bản có thêm thuộc tính tìm kiếm: bấm **Cập nhật chỉ mục ngay** (mục 8) một lần.
- Các bảng cũ của portal PHP đã đổi tên thành `*_old`; xóa tay khi chắc chắn không còn dùng.

---

## 12. Sự cố thường gặp

| Hiện tượng | Nguyên nhân thường gặp | Cách xử lý |
|---|---|---|
| Khóa không hiện khi lọc "Gần tôi" | Cơ sở chưa có tọa độ, hoặc xa hơn bán kính | Thêm địa chỉ bằng Tìm tự động; xem trang Thiếu thuộc tính; kiểm tra bán kính |
| Khóa không hiện khi lọc độ tuổi | Chưa nhập độ tuổi: khóa không giới hạn vẫn hiện nhưng không nổi bật cho tuổi nào; nhập sai khoảng tuổi thì bị loại | Sửa độ tuổi ở tab Tổng quan |
| Khóa không hiện khi lọc khung giờ | Ca học chưa có giờ | Nhập giờ cho ca |
| Bộ lọc tìm kiếm không đổi sau khi sửa hàng loạt | Chỉ mục chưa cập nhật | Bấm Cập nhật chỉ mục ngay |
| Không lưu được khóa, báo thiếu địa chỉ | Hình thức cần địa chỉ mà đối tác chưa có | Thêm địa chỉ cho đối tác (bấm dòng cảnh báo đỏ) hoặc đổi loại đối tác sang "App / bán mã code" nếu đúng bản chất |
| Nút Tìm tự động không có kết quả | Chưa có key Google hoặc địa chỉ quá chung chung | Nhờ người cài đặt kiểm tra key; nhập thêm số nhà và tên đường |
| Khách bị đăng xuất | Đăng nhập hết hạn (30 ngày không dùng) | Đăng nhập lại |
| Phụ huynh không nhận nhắc khai giảng / vắng / khảo sát | Đang tắt "Bật nhắc tự động", ngoài giờ gửi, người đó tắt công tắc thông báo, hoặc lớp chưa nhập lịch | Kiểm tra mục 8 (Vòng đời học viên) và lịch của lớp |
| Không có nhắc vắng học cho một lớp | Công tắc "Bật báo vắng học" đang tắt, hoặc lớp không có điểm danh nào (không đo được) | Điểm danh ít nhất một buổi, hoặc bật nút "Vào lớp" cho lớp online |
| Bé học đủ buổi nhưng phụ huynh không nhận anyPoint điểm danh | Đặt 0, còn buổi chưa điểm danh (kể cả buổi xin nghỉ được duyệt), khóa chưa hết số buổi đã mua, hoặc đã nhận cho khóa đó | Mở Theo dõi lịch học, điểm danh các buổi còn thiếu; kiểm tra mục 8 |
| Phụ huynh không nhận anyPoint gia hạn sớm | Đặt 0, đơn chưa thanh toán, đã nhận cho lần gia hạn đó, hoặc gói cũ đã hết khi bấm Gia hạn | Kiểm tra mục 8 và lịch sử anyPoint của khách |
| Phụ huynh không thấy thẻ gợi ý | Chưa có khóa nào hợp (tuổi, giờ, đã mua), bé chưa nhập ngày sinh (loại Anh chị em), loại gợi ý đang tắt, hoặc đã bấm Không quan tâm | Kiểm tra mục 7d; bé cần có ngày sinh; tạo lộ trình cho khóa đang học |
| Thẻ "Gợi ý khóa học bằng AI" không hiện | Công tắc AI đang tắt, hoặc máy chủ chưa có `ANTHROPIC_API_KEY` | Bật ở Cài đặt > Vận hành, nhờ người cài đặt thêm khóa (mục 11) |
| Gợi ý AI hiện lý do kiểu luật, không có 👍/👎 | AI lỗi hoặc quá thời gian nên hệ thống trả gợi ý theo luật (không lưu) | Xem trang Gợi ý AI và nhật ký máy chủ; người dùng thử lại sau |
| Phụ huynh không viết được đánh giá | Tài khoản chưa có đơn đã giao của khóa đó | Kiểm tra đơn ở mục Đơn hàng; đơn chưa thanh toán chưa được tính |
| Không tải được ảnh đánh giá | Chưa cấu hình kho ảnh (AWS) | Nhờ người cài đặt (mục 11) |
| Đối tác không thấy nút Trả lời | Không đăng nhập bằng tài khoản sở hữu khóa | Đăng nhập đúng tài khoản đối tác, mở khóa của họ |
| Người theo dõi không nhận thông báo khóa mới | Khóa đã báo một lần, hoặc khóa đã bật sẵn từ trước | Chỉ khóa chuyển từ tắt sang bật mới báo; tạo khóa ở trạng thái tắt rồi bật khi sẵn sàng |
| "Thử điều mới" trống | Không có khóa nào khớp tuổi và khu vực | Kiểm tra độ tuổi và tọa độ cơ sở của khóa |
| Danh sách trường / chuyên gia (trang anySCHOOL, anyPROFESSOR, khối đối tác nổi bật) thiếu người | Chỉ đối tác đã bật **Ký HĐ** mới được liệt kê; hoặc danh sách chưa cập nhật sau khi bật Ký HĐ hàng loạt | Bật Ký HĐ cho đối tác (Thành viên), rồi bấm Cập nhật chỉ mục ngay |
| Bộ sưu tập không hiện trên trang chủ | Đang tắt, ngoài khoảng ngày, hoặc không còn khóa nào đang mở | Kiểm tra công tắc Hiện, khoảng ngày và danh sách khóa |
| Khách không thấy "Trả góp 0%" | Tổng đơn dưới mức "Từ đơn" của phương thức (mặc định 3.000.000đ), hoặc đang tắt | Vào Cài đặt > Thanh toán > Phương thức thanh toán, kiểm tra công tắc và hai ô số tiền |

---

## 13. Cách cập nhật tài liệu này

Quy tắc: **thêm hoặc đổi chức năng có phần cài đặt, nhập dữ liệu, hoặc ảnh hưởng đến kết quả hiển thị thì cập nhật tài liệu này trong cùng lần làm.**

Mỗi chức năng viết theo cùng khung:
1. Chức năng làm gì cho khách (một hai câu).
2. Dữ liệu hệ thống cần và nhập ở đâu (đường dẫn menu, tên ô đúng như trên màn hình).
3. Hệ thống dùng dữ liệu đó thế nào (luật, ngưỡng, giá trị mặc định).
4. Cần làm gì sau khi đổi (ví dụ cập nhật chỉ mục).
5. Lỗi thường gặp: dòng mới trong mục 12.

Ghi chú cho người làm phần mềm: file này nằm ở `docs/huong-dan-admin.md`; `CLAUDE.md` ở gốc dự án ghi quy tắc cập nhật.

### Nhập đơn hàng bằng tay (Đơn hàng > "Nhập đơn tay")

Dùng khi tiền thu ngoài web (tại trường, sự kiện, qua điện thoại). Một lần lưu được nhiều đơn: bấm **Thêm đơn** để thêm khung mới.

- **Số điện thoại người mua**: gõ xong (Enter hoặc bấm ra ngoài) hệ thống kiểm tra. Đã có tài khoản thì hiện tên; chưa có thì hiện ô **Họ và tên** (bắt buộc) và **Email** (không bắt buộc), lưu đơn sẽ tạo tài khoản thành viên với **mật khẩu tạm 6 số** và gửi ZNS "Tài khoản đã được tạo" (chỉ có tên và số điện thoại, không có mật khẩu: khách dùng "Quên mật khẩu" để tự đặt; cần nhập mã mẫu ở Cài đặt > Mẫu Zalo ZNS). Màn hình kết quả vẫn hiện mật khẩu tạm một lần nếu admin muốn báo khách. Số của tài khoản con không dùng được, nhập số phụ huynh.
- **Người học là con**: tick thì chọn bé đã có của tài khoản, hoặc "+ Thêm bé mới" (tên, ngày sinh, "Chỉ biết năm sinh"). Bé mới trùng tên với bé đã có thì dùng lại bé đó.
- **Chọn khóa học**: tìm và tick nhiều khóa như trang Bộ sưu tập. Khóa có lớp thì chọn **Lớp** (lớp linh hoạt thì chọn thêm ngày khai giảng). Nhập tay không chặn theo độ tuổi, hạn đăng ký hay số chỗ: admin tự chịu trách nhiệm.
- **Hình thức** (Chuyển khoản, Tiền mặt, Thẻ, Khác), **Đã thu tiền / Chờ thanh toán**, **Số tiền** đã thu (trống = tổng giá khóa, ưu đãi gia đình vẫn tự áp), **Ghi chú**.
  - **Đã thu tiền**: đơn được duyệt ngay như đơn khách tự trả: ghi danh vào lớp, ZNS "Xác nhận đăng ký thành công", email, anyPoint, phần góp anyLEARN Foundation, thưởng đơn đầu, voucher theo sự kiện.
  - **Chờ thanh toán**: đơn nằm ở trạng thái Chờ thanh toán, có nhắc thanh toán và tự hủy sau thời hạn như đơn thường; nhận tiền thì bấm **Duyệt đơn**.
- Hoa hồng đối tác và phần góp quỹ tính trên giá khóa, không theo số tiền nhập tay.
- Mỗi đơn lưu riêng: đơn lỗi ở lại form kèm lý do, đơn thành công hiện trong khung xanh. Danh sách đơn có nhãn **Nhập tay**, mở đơn để xem ai nhập và ghi chú.

### Khóa chưa có địa chỉ vẫn tìm được bằng "Gần tôi"

Khóa không có địa chỉ riêng (không địa chỉ khóa, không địa chỉ ở các lớp) sẽ được tìm theo **hội sở của đối tác** (không có hội sở thì lấy địa chỉ đầu tiên có tọa độ). Địa chỉ của khóa/lớp luôn được ưu tiên. Đối tác cần có ít nhất một địa chỉ có tọa độ. Sau khi cập nhật hệ thống, bấm **Cài đặt > Vận hành > Lập lại chỉ mục** một lần. Khóa vẫn được cảnh báo "Thiếu thuộc tính" cho đến khi gắn địa chỉ riêng.

### Phương thức thanh toán bật tắt được

Khách thấy danh sách các cách thanh toán ở trang thanh toán và khi thử lại thanh toán đơn. Danh sách này không còn cố định trong code.

- **Nhập ở đâu:** menu người dùng góc phải > "Cài đặt" > nhóm "Thanh toán" > "Phương thức thanh toán". Mỗi dòng có công tắc **Bật**, **Tên hiện cho khách** (để trống = tên mặc định), **Từ đơn** và **Đến đơn** (đồng).
- **Luật:** phương thức chỉ hiện khi đang bật và tổng tiền các khóa trong giỏ (trước khi trừ mã giảm giá và anyPoint) nằm trong khoảng Từ đơn – Đến đơn; "Đến đơn" = 0 là không giới hạn. Mặc định: Trả góp 0% từ 3.000.000đ; MoMo từ 1.000đ đến 50.000.000đ; còn lại không giới hạn. Phải bật ít nhất một phương thức.
- **Tắt rồi thì sao:** khách không chọn được, và hệ thống từ chối cả khi ai đó cố gửi phương thức đã tắt. Đơn cũ đã chọn phương thức đó vẫn xử lý bình thường.
- **Sau khi đổi:** có hiệu lực ngay, không cần làm gì thêm.

### Chat lớp và kiểm duyệt

Phụ huynh cùng một lớp (có bé đăng ký cùng một khóa học, kể cả khác ca) trao đổi trong **Nhóm lớp** ở tab "Cộng đồng" trên app. Phụ huynh chỉ thấy tên hiển thị tự chọn (ví dụ "Mẹ Bin"), không thấy số điện thoại hay email. Tài khoản của bé không vào chat.

- **Mỗi khóa học một nhóm**, tự tạo khi có người đăng ký (đã thanh toán) và mở tab Cộng đồng; khóa không chia ca vẫn có nhóm. Tên phụ huynh trong nhóm được hệ thống thêm lớp đang học, ví dụ "Mẹ Bin · Thứ 2 18:00", và phụ huynh được báo điều này khi vào nhóm. Đối tác của khóa học tự là người kiểm duyệt (ghim tin, ẩn tin, gửi thông báo cả lớp). Hết khóa, thành viên còn đọc được số ngày đặt trong Cài đặt rồi tự rời nhóm.
- **Xử lý báo cáo:** menu "Quản lý thành viên" > "Chat lớp" > tab "Báo cáo tin nhắn" (số đỏ ở menu là báo cáo chờ xử lý). Các nút: Ẩn tin; Ẩn tin + khóa 7 ngày; Ẩn tin + khóa chat (khóa người gửi ở mọi nhóm); Bỏ qua (không vi phạm). Tin bị ẩn hiện "Tin nhắn này đã bị ẩn" cho mọi người.
- **Thêm giáo viên / người hỗ trợ:** tab "Nhóm lớp" > Quản lý > nhập **ID người dùng**, chọn "Kiểm duyệt (giáo viên)" để người đó nhắn, ghim, ẩn tin, gửi thông báo cả lớp. Cũng ở đây: cho thành viên rời nhóm, khóa/mở khóa chat, ẩn tin cũ, khóa cả nhóm (mọi người chỉ đọc, giáo viên vẫn nhắn được).
- **Tab "Người bị khóa chat"** để mở khóa. **Tab "Cài đặt":** bật/tắt chat toàn hệ thống, đối tác có tự là người kiểm duyệt không, số tin tối đa mỗi phút (mặc định 20), số ngày còn đọc được sau khi hết khóa (mặc định 30), danh sách từ cấm (tin chứa từ cấm không gửi được), và nội quy hiện khi vào nhóm lần đầu.
- Nội quy mặc định: chỉ chủ đề học, tôn trọng nhau không đả kích, không tôn giáo, chính trị, không quảng cáo/chèo kéo, không chia sẻ số điện thoại, địa chỉ, ảnh trẻ. Câu chữ điều khoản sử dụng cho phần cộng đồng cần chủ sản phẩm duyệt.
- Có hiệu lực ngay, không cần lập lại chỉ mục. Chưa có: gửi ảnh, tắt tiếng từng nhóm, gộp thông báo tin mới.

### Hạn dùng anyPoint

Điểm của thành viên mua khóa học có hạn dùng; điểm của đối tác không bao giờ hết hạn. Khách đọc giải thích ở trang `/info/anypoint-expiry` và thấy dòng "X anyPoint dùng được đến hết ngày …" dưới số dư ở Tài khoản > anyPoint.

- **Nhập ở đâu:** Cài đặt > Vận hành > nhóm "Hạn dùng anyPoint": công tắc **Bật hạn dùng**, **Hạn dùng (tháng)** (mặc định 12), **Bắt đầu tính hạn từ ngày** (mặc định 01/01/2027).
- **Luật:** mỗi lần nhận điểm là một phần riêng, hết hạn sau số tháng kể từ ngày nhận; điểm nhận trước ngày bắt đầu cũng tính từ ngày bắt đầu. Với mặc định, sớm nhất đến 01/01/2028 mới có điểm bị xóa (dùng được đến hết 31/12/2027). Khi thanh toán, hệ thống dùng phần điểm sắp hết hạn trước. Điểm đơn bị hủy hoàn lại được tính là phần mới.
- **Hằng ngày lúc 00:10:** điểm quá hạn bị xóa (xuất hiện dòng "anyPoint hết hạn" trong lịch sử, thành viên nhận thông báo); thành viên được nhắc trước 30 ngày và 7 ngày (thông báo trong app + push, tắt được ở Tài khoản > Thông báo > "Nhắc anyPoint sắp hết hạn").
- **Sau khi đổi:** có hiệu lực ngay cho cả điểm đang có (đổi số tháng hoặc ngày bắt đầu là đổi hạn của mọi phần điểm). Tắt công tắc thì ngừng xóa và ngừng nhắc, điểm không bị mất. Điểm đã bị xóa không tự khôi phục: cần cộng bù tay.

### Lượt mở trang khóa học theo người dùng

Hệ thống ghi mỗi người đã đăng nhập mở khóa nào, gộp theo ngày (một dòng cho mỗi người, khóa và ngày), giữ 60 ngày rồi tự xóa. Gợi ý AI dùng 5 khóa vừa xem trong 30 ngày làm một tín hiệu. Không có gì phải nhập hay cấu hình.


### Hạng thành viên và ưu đãi gia đình

Menu "Cài đặt" (đáy menu trái) > nhóm "Vận hành" > "Hạng & ưu đãi gia đình".

- **Hạng thành viên:** Thành viên, Bạc, Vàng, Kim cương theo tổng tiền các đơn đã hoàn tất trong 12 tháng gần nhất. Chỉ tài khoản thành viên (không phải đối tác). Mặc định: Bạc từ 3.000.000đ, Vàng từ 10.000.000đ, Kim cương từ 30.000.000đ. Hạng tự tính lại mỗi đêm và mỗi khi một đơn của người đó được thanh toán; nút "Tính lại ngay" để tính cho mọi người.
- **Quyền lợi hiện có:** hệ số nhân anyPoint khi mua (mặc định Bạc x1,2, Vàng x1,5, Kim cương x2). Hệ số chỉ áp cho phần anyPoint người mua tự nhận, không đổi điểm của đối tác hay người giới thiệu. **Hệ số làm tăng chi phí anyPoint**; đặt bằng 1 để không thưởng thêm. Trang khóa học vẫn hiện điểm cơ bản, giỏ hàng và đơn hiện điểm đã nhân. Phụ huynh thấy hạng, thanh tiến độ và "Còn X đ nữa lên hạng Y" ở đầu Tài khoản và trang anyPoint; trong nhóm chat lớp, hạng Bạc/Vàng/Kim cương hiện bên cạnh tên.
- **Ưu đãi gia đình:** bé thứ 2 trở lên của cùng tài khoản được giảm % (mặc định 5%) khi đăng ký trong số ngày cài đặt (mặc định 30) kể từ lúc bé khác đăng ký, hoặc cùng một giỏ hàng. Bé đầu tiên không được giảm; đơn bị hủy không tính. Giỏ hàng hiện dòng "Ưu đãi gia đình", số tiền chuyển khoản trên đơn là số đã giảm. Đặt 0% hoặc tắt công tắc để dừng.
- **Phụ huynh thấy ở đâu:** trang "Ưu đãi của tôi" (Tài khoản > Ưu đãi của tôi) gom anyPoint, hạng, ưu đãi gia đình và mã giới thiệu. Thẻ gợi ý khóa học cho bé hiện nhãn "Giảm X% ưu đãi gia đình" khi anh/chị của bé vừa đăng ký trong thời hạn. Đổi % hay số ngày ở trang này thì các nơi trên đổi theo. Voucher chưa nằm trong trang này.
- **Chưa có:** giảm theo từng đối tác, ưu tiên giữ chỗ, voucher sinh nhật, hỗ trợ ưu tiên.
- Thay đổi ngưỡng có hiệu lực với lần tính lại tiếp theo (bấm "Tính lại ngay" để áp dụng luôn).

### So sánh khóa học

Không có trang riêng trong admin. Phụ huynh bấm "So sánh" trên khóa học (tối đa 3 khóa) rồi mở bảng `/compare`.

- **Số liệu lấy từ dữ liệu bạn nhập:** học phí, số buổi (từ "chu kỳ" của khóa), lịch của các ca, độ tuổi, có học thử không, địa chỉ cơ sở (để tính khoảng cách), anyPoint. Khóa thiếu thông tin nào thì bảng ghi "Chưa có thông tin", nên nhập đủ các trường này sẽ giúp khóa được so sánh đầy đủ (xem trang "Thiếu thuộc tính").
- **Không chấm điểm, không xếp hạng.** Chỉ tô đậm giá trị tốt nhất của từng hàng (rẻ nhất, gần nhất) khi có khác biệt rõ.
- **AI đọc mô tả:** phần "Ý chính trong mô tả khóa học" do AI rút ra từ mô tả khóa (phù hợp với ai, cách học, đã bao gồm, cần chuẩn bị, kết quả mong đợi), chỉ ghi lại điều mô tả nêu, mục không nêu thì trống. **Mô tả viết rõ các ý này thì bảng đầy đủ hơn.** Sửa mô tả thì AI đọc lại ở lần xem tiếp theo (mỗi khóa tốn một lần gọi AI cho tới khi mô tả đổi).
- Dùng chung công tắc "Gợi ý AI" ở Cài đặt > Vận hành và khóa `ANTHROPIC_API_KEY`: tắt thì không đọc thêm khóa mới (các khóa đã đọc vẫn hiện).
- **Cảnh báo khác lĩnh vực:** nếu một khóa không chung danh mục hoặc tag nào với các khóa còn lại, bảng so sánh ghi chú "khác lĩnh vực". Vì vậy cần gán đúng danh mục và tag cho khóa; khóa chưa có danh mục và tag thì không bị cảnh báo.

### Tải ảnh lên (khóa học, bài viết, avatar)

- Có thể chọn ảnh gốc từ máy ảnh hoặc điện thoại, **tối đa 10MB mỗi ảnh**. Hệ thống tự thu nhỏ về cạnh dài tối đa 1080px (avatar 720px) và nén trước khi lưu, nên ảnh hiển thị nhanh hơn và không cần nén trước.
- Ảnh đã nhỏ và nhẹ (dưới khoảng 400KB), ảnh GIF và ảnh định dạng webp được giữ nguyên. Ảnh PNG có nền trong suốt vẫn là PNG.
- Ảnh quá lớn (trên 10MB hoặc trên 60 triệu điểm ảnh) bị từ chối kèm thông báo.

### Link giới thiệu (/ref)

- Mỗi thành viên có link `https://anylearn.vn/ref/{số điện thoại}` (xem ở "Ưu đãi của tôi"). Người đăng ký qua link được ghi nhận người giới thiệu (cột người giới thiệu của thành viên), nên hoa hồng giới thiệu hiện có áp dụng cho các đơn của họ. Mã sai thì vẫn đăng ký bình thường, chỉ không có người giới thiệu.
- Nếu link có thêm `?game=...` (dùng cho Vui học) thì sau khi đăng ký người mới được đưa tới trò chơi đó; link không có thì tới trang giới thiệu anyLEARN (`/info`).

### Vui học: Sự kiện game và Điểm danh & quà

Menu "Vui học" có trang "Vui học"; "Tiền game", "Điểm danh & quà", "Sticker" và "Kho câu hỏi" mở bằng các nút ở góc phải trên của trang đó. Menu "Vui học" hiện số đỏ khi có gói quà sticker đang chờ bạn duyệt.

- **Sự kiện game**: danh sách mọi việc xảy ra trong các game (mở quà điểm danh, đăng ký qua link giới thiệu, và các game sau này), mới nhất ở trên, lọc theo game. Phía trên là số người chơi, số sự kiện, tiền game (Leo Xu) đã phát và số lượt đăng ký từ link giới thiệu trong ngày. Trang tự làm mới mỗi 30 giây.
- **Điểm danh & quà**: mỗi thành viên mở một quà mỗi ngày trên trang Vui học. Nhập số Leo Xu (tiền game, không phải anyPoint) cho từng ngày 1 đến 7 của chuỗi (ngày 7 là quà lớn; sau ngày 7 quay lại ngày 1). Bỏ một ngày thì chuỗi bắt đầu lại từ ngày 1. **Leo Xu phát ra là tiền game, không quy ra tiền thật**, vì vậy có "Trần phát ra mỗi ngày" (0 = không giới hạn): khi chạm trần, người mở quà sau đó vẫn giữ chuỗi nhưng hôm đó không nhận Leo Xu. Trang hiện chi phí ước tính mỗi ngày để so với trần. Công tắc ở đầu trang tắt hẳn quà điểm danh. Thay đổi có hiệu lực ngay với lượt mở tiếp theo.

### Vui học: Kho câu hỏi (quiz leo rank)

Menu "Giải trí" > "Vui học" > nút "Kho câu hỏi" ở góc phải trên. Đây là kho câu hỏi cho quiz leo rank (trò chơi đã mở cho thành viên ở Vui học > Leo rank; kho cần đủ câu ở mọi chủ đề và mức khó mà các rank dùng).

- **Bảng số câu**: mỗi dòng là một chủ đề, mỗi cột là một mức độ khó (Rất dễ, Dễ, Vừa, Khó, Rất khó). Mỗi ô cho biết số câu đang dùng so với mục tiêu, số chờ duyệt, tỉ lệ trả lời đúng và tỉ lệ AI viết trùng trong 30 ngày. **Ô nào cũng cần đủ câu** vì mỗi rank lấy câu ở nhiều mức khác nhau. 300 mỗi ô là mục tiêu để AI bù tới, không phải trần, bạn đổi con số này ở phần Cấu hình.
- **Chủ đề**: bảng "Chủ đề" cho thêm, đổi tên, sắp thứ tự, ẩn chủ đề. Ô "Mô tả cho AI" nói chủ đề gồm những gì (ví dụ "lịch sử Việt Nam và thế giới: nhân vật, sự kiện, triều đại"), AI viết câu hỏi theo đúng mô tả đó, nên viết cụ thể. Ẩn một chủ đề thì không tạo thêm và không ra câu mới, câu cũ vẫn giữ. Mới đầu có 8 chủ đề: Nuôi dạy con, Tiếng Anh, Âm nhạc, Mỹ thuật, Khoa học, Lịch sử, Địa lý, Xã hội & đời sống.
- **Tỉ lệ độ khó theo rank**: mỗi rank bốc câu theo tỉ lệ riêng. Mặc định Đồng 100% Rất dễ; Bạc 80% Rất dễ và 20% Dễ; Vàng 30/50/20% (Rất dễ/Dễ/Vừa); lên cao dần tới Huyền thoại 10% Vừa, 30% Khó, 60% Rất khó. Sửa các ô rồi bấm "Lưu tỉ lệ"; mỗi dòng phải cộng đúng 100%. Rank nào dùng mức nào thì mức đó cần có câu.
- **Tạo thêm**: nút ở cuối mỗi dòng nhờ AI viết một lượt cho ô đó; nút "Đề xuất AI tạo thêm" ở trên cùng tạo cho các ô đang thiếu nhiều nhất. Mỗi lượt tốn tiền gọi AI. AI tự loại câu trùng với kho, rồi tự trả lời lại từng câu: câu AI chọn **khớp** đáp án đã viết có nhãn "AI chấm khớp", câu **lệch** bị ẩn sẵn, câu AI không chắc chờ bạn xem.
- **Cấu hình**: "Tự tạo mỗi đêm" (mặc định tắt vì tốn tiền; bật thì 2h20 sáng hệ thống tự bù cho ô thiếu nhất, tối đa số lần gọi đã đặt), mục tiêu mỗi ô, số câu mỗi lần gọi, và "Câu AI chấm khớp vào dùng ngay, không cần duyệt" (bật thì câu AI chấm khớp vào game luôn, không qua bạn; nên để tắt cho tới khi bạn duyệt tay vài chục câu mỗi ô và thấy chất lượng ổn).
- **Duyệt và quản lý**: mặc định hiện câu "Chờ duyệt". Đọc câu và đáp án (đáp án đúng màu xanh), bấm "Duyệt" hoặc tick nhiều câu rồi duyệt hàng loạt, "Ẩn" câu sai hoặc dở, "Sửa" để chỉnh chữ hay đổi đáp án đúng (câu sau khi sửa cần duyệt lại). Lọc theo trạng thái, chủ đề, độ khó, từ khóa hoặc "Chỉ câu bị báo lỗi".
- **Báo lỗi**: người chơi sẽ có nút báo câu sai; câu bị 3 người báo tự ẩn cho tới khi bạn xem lại (duyệt lại sẽ xóa các báo lỗi).
- Cần khóa `ANTHROPIC_API_KEY` và công tắc "Gợi ý AI" bật (dùng chung với gợi ý khóa học); thiếu thì trang báo màu vàng và không tạo được câu mới.

### Vui học: Leo rank (game quiz)

Thành viên vào Vui học > Leo rank: bấm "Sẵn sàng" để nhận một câu hỏi từ Kho câu hỏi, có 20 giây trả lời. Đúng thì +1 sao, sai thì -1 sao; đủ sao thì thanh đầy (ví dụ 5/5), trả lời đúng thêm một câu nữa mới lên hạng và vào hạng mới với 1 sao (Đồng 5 sao, Bạc 6, Vàng 7, Bạch kim 8, Kim cương 10, Thông thái 12, Siêu phàm 15, Huyền thoại không giới hạn). Thưởng lên hạng (xu, khiên, sticker) chỉ nhận một lần cho mỗi hạng, rớt xuống rồi lên lại không nhận nữa. Mất hết sao thì chưa rớt hạng ngay (hết bảo hộ), sai thêm lần nữa mới rớt xuống hạng dưới với số sao tối đa trừ 1 (ví dụ Bạc 1 sao: sai xuống 0 sao, sai tiếp về Đồng 4 sao). Đáp án được chấm trên máy chủ, rời màn hình hoặc hết giờ tính là sai.

**Bảng xếp hạng và tổng kết.** Trong Leo rank có nút "Bảng xếp hạng": Cùng hạng (theo sao), Tuần này và Tháng này (theo số sao tăng ròng trong kỳ, đúng cộng, sai trừ, dùng Khiên thì không tính), Mọi thời (theo hạng rồi sao). Tên trên bảng chỉ là hai từ cuối của tên thành viên, không có điện thoại hay email, và thành viên có thể tự bấm "Ẩn tôi khỏi bảng". Câu bị gắn cờ không được cộng vào bảng tuần và tháng.

Vào menu "Vui học" > "Vui học" > nút "Quiz Leo rank" (số đỏ ở "Vui học" là số câu bị gắn cờ trong 14 ngày) để:
- **Tổng quan**: số người chơi, phân bố hạng, tỉ lệ đúng theo chủ đề 30 ngày.
- **Bảng xếp hạng**: xem bảng như người chơi thấy.
- **Tổng kết & thưởng**: top 3 mỗi tuần (thứ Hai 00:05) và mỗi tháng (ngày 1, 00:10) nhận vật phẩm ngẫu nhiên, tháng thêm một sticker, thông báo cho người trúng. Tự động khi bật "Tự động tổng kết", hoặc bấm "Trao thưởng" cho một kỳ đã kết thúc (mỗi kỳ chỉ trao một lần, người bị ẩn hoặc bị chặn không nhận).
- **Gắn cờ**: câu trả lời đúng dưới 1,5 giây hoặc rời trang. "Bỏ cờ" khi thấy bình thường, "Chặn BXH" để người đó không lên bảng và không nhận thưởng. Hệ thống không tự cấm ai.
- **Cấu hình**: bật tắt game, số sao mỗi hạng, giây trả lời, xu thưởng lên hạng, tỉ lệ rơi, giá và tỉ trọng từng vật phẩm, thưởng top 3 (ví dụ 3,2,1 là hạng nhất nhận 3 vật phẩm). Lưu xong có hiệu lực từ câu kế tiếp, không cần khởi động lại.

- **Vật phẩm**: Sao may mắn x2/x3, Khiên bảo hộ, Chọn chủ đề (dùng trước câu); 50:50, Hỏi cộng đồng, Thêm 15 giây, Đổi câu (dùng trong câu, mỗi loại một lần mỗi câu). Nhận từ hộp quà khởi động mỗi ngày (luôn 1 món trước câu và 1 món trong câu), rơi ngẫu nhiên sau mỗi câu (khoảng 12%, tăng dần nếu lâu không rơi, đúng liên tiếp 3, 6, 9... câu thì chắc chắn rơi, tối đa 8 món rơi mỗi ngày), thưởng lên hạng (1 Khiên), hoặc **mua bằng Leo Xu** (giá 15 đến 60, tối đa 5 món mỗi ngày). Kho mỗi loại có trần (Sao x3 tối đa 3, Khiên 5, loại khác 10).
- **Thưởng lên hạng**: 20 Leo Xu, 1 Khiên và 1 sticker ngẫu nhiên. Không cộng tiền theo từng câu. Mọi thưởng và giá đều bằng Leo Xu, không phải anyPoint; mua vật phẩm và thưởng hiện trong "Tiền game" với nguồn "quiz_item" và "quiz_rank".
- **Câu không lặp**: một người không gặp lại câu đã làm trong 30 ngày; hết câu mới thì game nới độ khó, cuối cùng mới lặp lại câu cũ, nên kho cạn sẽ không làm game dừng nhưng người chơi thấy câu cũ.
- **Cài đặt (chưa có trang riêng, trang cấu hình sẽ có ở giai đoạn 5)**: mọi con số là dòng `quiz/...` trong bảng `configurations` và đã có mặc định, không cần nhập gì: `quiz/game_enabled` (0 = tắt game), `quiz/seconds` (20), `quiz/extra_seconds` (15), `quiz/rank_stars` (danh sách 7 số, ví dụ `5,6,7,8,10,12,15`), `quiz/rank_reward_coins` (20), `quiz/drop_base` (12), `quiz/drop_pity_step` (4), `quiz/drop_pity_max` (12), `quiz/drop_wrong_bonus` (8), `quiz/drop_daily_cap` (8), `quiz/streak_every` (3), `quiz/buy_daily_cap` (5), `quiz/price_{mult2|mult3|shield|topic|fifty|community|time|swap}`, `quiz/weight_{...}` (tỉ lệ rơi từng loại), `quiz/no_repeat_days` (30). Tỉ lệ độ khó theo rank vẫn chỉnh ở Kho câu hỏi. Công tắc `fun/enabled` tắt cả Vui học.
- Chưa có: bảng xếp hạng, tổng kết tuần/tháng, danh sách người bị gắn cờ trong admin (hệ thống đã ghi cờ khi trả lời quá nhanh hoặc rời màn hình, sẽ hiện ở giai đoạn 5).

### Vui học: Sticker

Menu "Giải trí" > "Vui học" > nút "Sticker". Người chơi sưu tầm sticker trên trang Vui học > Sticker: nhận khi điểm danh, nhận gói quà khi được bạn mời, và đổi với bạn bè.

- **Bộ sưu tập**: sticker được chia thành nhiều bộ (ví dụ "Leo ham học", "Leo vui chơi"), mỗi bộ có số sticker tùy bạn (12 hoặc nhiều hơn). Ở đầu tab "Bộ sticker" có khung "Bộ sưu tập": thêm bộ (tên, mô tả, hình hoặc emoji, thứ tự), sửa, xóa (chỉ xóa được bộ không còn sticker). Mỗi bộ có **thưởng đủ bộ riêng** (Leo Xu); để trống thì dùng mức mặc định ở tab Cấu hình, 0 là không thưởng. Người chơi nhận thưởng một lần cho mỗi bộ. Tắt một bộ thì sticker của bộ không rơi nữa và không tính vào thưởng, ai đã có vẫn giữ và vẫn đổi được. Khi thêm hoặc sửa sticker phải chọn bộ; bảng sticker lọc được theo bộ. Trên trang Sticker của người chơi, các bộ hiện thành thẻ chuyển qua lại kèm tiến độ từng bộ; chỉ có một bộ thì không hiện thẻ. Đổi sticker vẫn theo luật cùng độ hiếm, và đổi được giữa các bộ với nhau.
- **Bộ sticker**: mỗi sticker có tên, nội dung ngắn, hình (PNG vuông nền trong, tải lên) hoặc emoji khi chưa có hình, độ hiếm (Thường, Hiếm, Siêu hiếm), tỉ lệ rơi (trọng số, cột "Tỉ lệ rơi" cho thấy phần trăm thật trong các sticker đang dùng) và công tắc "Đang dùng". Có sẵn 12 sticker mẫu dùng emoji; hãy thay bằng hình thật. Tắt một sticker thì không rơi nữa nhưng ai đã có vẫn giữ. Thêm sticker mới làm bộ dài ra, người đã đủ bộ phải sưu tầm thêm.
- **Cách sticker rơi**: quà điểm danh ngày 7 của chuỗi luôn có 1 sticker (tắt được trong Cấu hình); ngày thường có sticker theo tỉ lệ phần trăm bạn đặt. Gói quà cho người được mời không bao giờ có sticker Siêu hiếm.
- **Luật đổi** (người chơi thấy trên trang Sticker): chỉ đổi 1 lấy 1, **cùng độ hiếm**, sticker mình trùng lấy sticker mình thiếu. Hai người chỉ đổi với nhau 1 lần trong 30 ngày, mỗi người tối đa 3 lần mỗi tuần và 10 người khác nhau mỗi tháng. Bên nhận phải bấm đồng ý. Sticker nhận từ gói quà bị khóa đổi 7 ngày. Mọi con số sửa được ở tab Cấu hình.
- **Gói quà 3 sticker**: người đăng ký qua link giới thiệu nhận 1 sticker thường ngay, và 2 sticker nữa (tối đa 1 hiếm, tỉ lệ đặt ở Cấu hình) sau khi điểm danh ngày thứ 2. Người mời nhận 1 sticker khi người mới đủ điều kiện (tài khoản từ 3 ngày và điểm danh đủ 3 ngày, sửa được), tối đa 10 lượt mỗi tháng. Thưởng đủ bộ (mặc định 200 Leo Xu cho bộ không đặt mức riêng, 0 = tắt) trao một lần cho mỗi người, mỗi bộ, người đó phải đủ điều kiện, và sticker còn đang bị khóa không tính vào đủ bộ.
- **Chống nhiều tài khoản**: ứng dụng gửi một mã ngẫu nhiên của trình duyệt. Hệ thống cộng điểm rủi ro khi nhiều tài khoản chung thiết bị, chung IP trong 24 giờ, cùng người mời đăng ký sát nhau, hoặc chỉ đổi với đúng một người rồi bỏ đi. **Hệ thống không tự khóa ai.** Điểm từ ngưỡng (mặc định 50) thì gói quà đợt 2 vào tab "Chờ duyệt & rủi ro": bạn xem rồi bấm Duyệt hoặc Hủy. Ở tab Thành viên bạn có thể Khóa (người đó không đổi được và quà luôn phải duyệt), Bỏ qua cảnh báo, hoặc Về tự động.
- **Chợ đổi sticker (tab "Chợ đổi")**: người chơi đăng tin "Mình có a, b, c, cần x" ở Vui học > Sticker > Chợ đổi sticker (tối đa 3 sticker trùng cùng độ hiếm với sticker cần, sticker cần phải là sticker họ chưa có). **Sticker đã rao bị khóa**: không đổi, không đưa vào lời mời khác, không đăng thêm tin khác cho tới khi gỡ tin, tin hết hạn hoặc có người đổi. Người khác bấm "Đổi", chọn một trong các sticker còn thiếu và đưa sticker họ trùng mà người đăng cần; hệ thống kiểm lại mọi luật đổi (đủ điều kiện, giới hạn tuần, cặp, tháng) như khi nhận lời mời, rồi đổi ngay và báo cho người đăng. Chợ không dùng xu. Tab liệt kê mọi tin (lọc theo trạng thái Đang rao / Đã đổi / Đã gỡ / Hết hạn) kèm nút **Gỡ** để mở khóa sticker khi cần (ví dụ tin của tài khoản bị nghi gian lận). Lượt đổi qua chợ cũng hiện ở tab "Giao dịch đổi" và hủy được ở đó. Ở tab Cấu hình chỉnh "số tin mở tối đa mỗi người" (mặc định 3) và "tin hết hạn sau" (mặc định 7 ngày).
- **Album người chơi**: sticker chưa sưu tầm hiện dấu "?" (ẩn hình và tên), sticker đã có hiện to hơn với hiệu ứng độ hiếm rộng hơn. Ảnh Leo đã được tách nền: dùng thư mục `assets/sticker_leo_set_1/transparent/` khi tải hình sticker lên (ảnh gốc có nền trắng).
- **Thành viên**: tìm theo tên hoặc số điện thoại để xem album, tặng thêm hoặc thu hồi một bản. **Giao dịch đổi** liệt kê mọi lượt đổi và nút Hủy trả lại sticker cho hai bên (không hủy được nếu một người đã không còn sticker vừa nhận); phía trên cảnh báo các cặp đổi nhiều lần. Mọi việc ghi vào "Vui học" (game Sticker).

### Vui học: Tiền game (Leo Xu)

Menu "Giải trí" > "Vui học" > nút "Tiền game". Các game dùng **một đồng tiền riêng, mặc định tên "Leo Xu"**, không phải anyPoint: nó không đụng ví anyPoint, không tạo giao dịch ví và không gửi thông báo anyPoint. Lý do là anyPoint gắn với tiền thật nên thưởng game bằng anyPoint dễ làm lệch cân đối tài chính và vướng pháp lý. **Không đổi Leo Xu sang anyPoint, voucher hay quà có giá trị thật** (Nghị định 147/2024/NĐ-CP Điều 57; Điều khoản sử dụng mục 6 ghi rõ Leo Xu không có giá trị tiền tệ).

- **Tên đồng tiền**: đổi ở ô "Tên đồng tiền" (tối đa 20 ký tự); hiện ngay ở mọi màn hình của game. Số dư không đổi khi đổi tên.
- **Số liệu**: Leo Xu đang lưu hành, số người đang giữ, phát ra hôm nay và 7 ngày qua, chia theo nguồn (điểm danh, đủ bộ sticker, admin điều chỉnh), 10 người giữ nhiều nhất.
- **Điều chỉnh một thành viên**: tìm theo tên hoặc số điện thoại, nhập số dương để cộng hoặc số âm để trừ và **bắt buộc ghi lý do** (lưu vào lịch sử và Sự kiện game). Mỗi lần tối đa 1.000.000; không trừ quá số dư.
- **Lịch sử**: mọi lần cộng trừ đều có một dòng (ai, bao nhiêu, nguồn, số dư sau đó), xem chung hoặc theo từng thành viên.
- Mức thưởng điểm danh và thưởng đủ bộ sticker (đơn vị Leo Xu) chỉnh ở "Điểm danh & quà" và "Sticker" > Cấu hình.

### Vui học: Banner thành tích

Menu "Giải trí" > "Vui học" > nút "Banner thành tích". Khi người chơi **lên hạng Leo rank lần đầu, đạt mốc chuỗi điểm danh, đứng top 3 tuần hoặc tháng, hoặc đủ một bộ sticker**, hệ thống tạo một banner (ảnh dọc có mã QR) và gửi thông báo "Bạn có banner thành tích". Họ bấm vào để chia sẻ qua Zalo, Messenger, lưu ảnh hoặc chép liên kết; người nhận mở trang chia sẻ và bấm "Cùng chơi" để đăng ký qua link giới thiệu của người đó.

- **Cấu hình**: công tắc chung, công tắc riêng từng loại và các mốc chuỗi điểm danh (mặc định 7, 14, 30, 60, 100 ngày). Mỗi người chỉ có một banner cho mỗi thành tích (ví dụ mỗi hạng một lần).
- **Hiệu quả**: banner đã tạo, lượt bấm chia sẻ, lượt mở trang chia sẻ, số người đăng ký đến từ banner và số người đã chơi sau khi đăng ký. Bảng "Banner gần đây" cho thấy từng banner.
- Tên trên banner chỉ gồm hai từ cuối của tên người chơi, không có số điện thoại. Banner dùng địa chỉ trang web trong biến `NEXT_PUBLIC_SITE_URL` (mặc định https://anylearn.vn) cho mã QR.
- Người dùng có thể tắt thông báo banner ở "Tài khoản > Thông báo > Vui học".

### Vui học: ví Leo Xu và sticker (cập nhật)

- Trang Vui học chỉ hiện số dư Leo Xu; bấm vào thẻ ví để xem **lịch sử có phân trang** (20 dòng một trang).
- Sticker rơi (điểm danh, lên hạng, tổng kết) **chọn bộ đều nhau trước**, rồi mới chọn sticker trong bộ theo tỉ lệ rơi, nên nhiều bộ vẫn được phát đều.
- Nếu bạn sửa trực tiếp bảng cấp sticker trong cơ sở dữ liệu, album của người chơi tự cân lại số bản khi họ mở trang Sticker. Nút đổi chỉ hiện khi người chơi có **sticker trùng**.

### Vui học: Khám phá

Menu "Giải trí" > "Khám phá" (số đỏ = bình luận bị báo cáo chờ xử lý). Muốn có bài mẫu để thử, chạy `scripts/seed_explore_demo.sql` (chỉ dữ liệu thử). Người chơi vào Vui học > Khám phá để lướt từng bài toàn màn hình, thích, bình luận, chia sẻ; nút ✕ trên cùng để quay về.

- **Bài viết**: bấm "+ Bài mới". Có 3 loại: **bài viết** (chỉ chữ), **hình ảnh** (tải hình lên hoặc dán đường dẫn https) và **clip** (dán đường dẫn YouTube hoặc file mp4; hình đại diện không bắt buộc). Có thể **gắn một khóa học** (nhập mã khóa học) để người xem bấm "Xem khóa học". Bài mới ở **Nháp**; chọn **Đang hiện** để người chơi thấy, **Ẩn** để gỡ mà không xóa. **Ghim** đưa bài lên đầu. Bài xếp theo ghim rồi mới nhất.
- **Số liệu** trên đầu trang và từng dòng: lượt xem (mỗi người một lần mỗi lần mở), thích, chia sẻ, bình luận.
- **Bình luận**: mặc định xem tab "Bị báo cáo" (kèm lý do). **Ẩn** bình luận sẽ đóng các báo cáo của nó; **Giữ lại** đóng báo cáo và giữ bình luận; **Khóa bình luận người này** chặn người đó viết tiếp (mở khóa cùng nút đó). Người viết chỉ hiện hai từ cuối của tên.
- **Cấu hình**: bật / tắt cả Khám phá, bật / tắt riêng bình luận, số bình luận tối đa mỗi phút (mặc định 5) và danh sách từ bị chặn (không phân biệt dấu, hoa thường).
- Liên kết chia sẻ một bài mở trình lướt đúng bài đó, người nhận cần đăng nhập.

### Vui học: mở dần từng game và theo dõi sức khỏe

Menu "Giải trí" > "Vui học", kéo xuống hai khối cuối trang.

- **Mở dần từng game**: mỗi game (Điểm danh, Quiz Leo rank, Sticker, Khám phá) có 3 chế độ: **Mở cho mọi người**, **Chỉ nhóm thử** (chỉ các số điện thoại trong danh sách bên dưới và admin dùng được, người khác không thấy game trên trang Vui học và các lệnh gọi bị từ chối) và **Đóng** (chỉ admin). Nên mở theo thứ tự: nhóm thử vài chục người, xem "Sức khỏe game" vài ngày, rồi mở cho mọi người. Công tắc bật tắt riêng của từng game vẫn còn ở trang cấu hình của game đó.
- **Trần Leo Xu mỗi ngày**: số Leo Xu tối đa một người nhận được từ game trong một ngày (điểm danh, thưởng lên hạng, đủ bộ sticker...), 0 là không giới hạn. Phần vượt trần không được cộng. Điều chỉnh tay của admin không bị cắt. Dùng khi nghi có người cày hoặc dùng nhiều tài khoản.
- **Sức khỏe game, 7 ngày qua**: Leo Xu phát ra và đã tiêu (theo nguồn), số người chơi từng game, tỉ lệ trả lời đúng của quiz, tỉ lệ vật phẩm rơi trên mỗi câu đúng, số câu bị gắn cờ và người bị gắn cờ nhiều nhất, tài khoản rủi ro và gói quà chờ duyệt, số người chạm trần hôm nay. Cách đọc để chỉnh: tỉ lệ đúng quá cao (trên 80%) thì tăng độ khó ở "Kho câu hỏi" > tỉ lệ độ khó mỗi hạng; Leo Xu phát ra nhiều hơn nhiều lần so với tiêu thì giảm thưởng hoặc thêm vật phẩm bán trong shop; vật phẩm rơi quá nhiều thì giảm tỉ lệ rơi ở Cấu hình quiz.

### Vui học: nhiệm vụ tuần, vật phẩm điểm danh, thưởng chia sẻ và mời bạn, video Khám phá (plan 15)

- **Nhiệm vụ tuần** (menu "Giải trí" > "Vui học", khối "Nhiệm vụ tuần" nằm dưới bảng sự kiện): 6 nhiệm vụ cố định (điểm danh 5 ngày, trả lời đúng 20 câu Leo rank, tập luyện 10 câu, xem 5 bài Khám phá, đổi hoặc bán 1 sticker trùng, chia sẻ 1 thành tích). Mỗi nhiệm vụ chỉnh được **mục tiêu**, **thưởng Leo Xu** và công tắc **bật**. Làm xong **đủ số nhiệm vụ** (mặc định 5) thì người chơi nhận thêm **1 sticker miễn phí** của tuần. Tuần tính từ thứ Hai 00:00 đến Chủ nhật (giờ Việt Nam). Tiến độ đếm từ nhật ký sự kiện game, người chơi bấm "Nhận" cho từng nhiệm vụ, mỗi nhiệm vụ một lần mỗi tuần. Đổi số giữa tuần có hiệu lực ngay, phần đã nhận không bị thu lại. Nhiệm vụ đi theo chế độ mở của game **Điểm danh** ("Mở dần từng game"). Dòng "Tối đa mỗi người mỗi tuần" cho biết ngân sách Leo Xu lớn nhất của nhiệm vụ (chưa tính sticker).
- **Vật phẩm điểm danh** ("Điểm danh & quà" > "Ngày tặng vật phẩm Leo rank"): mặc định ngày **3 và 5** của chuỗi, mở quà điểm danh xong người chơi nhận thêm 1 vật phẩm Leo rank ngẫu nhiên (theo tỉ trọng rơi, không vượt trần mỗi loại). Nhập `0` để tắt.
- **Thưởng chia sẻ** ("Banner thành tích"): chia sẻ một banner **lần đầu** được 10 Leo Xu (mỗi banner một lần), tối đa 2 lần được thưởng mỗi ngày. Hai số chỉnh ở cùng trang (đặt 0 để tắt).
- **Thưởng mời bạn** ("Sticker" > Cấu hình > "Leo Xu người mời nhận thêm"): cùng lúc người mời nhận sticker (khi bạn được mời đủ điều kiện, trong trần mỗi tháng) họ nhận thêm 50 Leo Xu. Đặt 0 để tắt.
- **Video Khám phá bằng Bunny Stream**: khi server có 3 biến `BUNNY_STREAM_LIBRARY_ID`, `BUNNY_STREAM_API_KEY`, `BUNNY_STREAM_CDN_HOST`, form bài loại **Clip** có nút **Tải video lên**. Điền tiêu đề rồi chọn file: bài được lưu ngay ở trạng thái **Nháp** và video bắt đầu tải, thanh tiến trình hiện ngay trong form (form vẫn mở để bạn điền tiếp mô tả, khóa học...). Nếu bạn đóng form hoặc sang trang admin khác, video vẫn **tiếp tục tải ở nền** (đừng đóng tab): tiến trình hiện ở thẻ phía trên bảng Khám phá và khung góc phải dưới, có nút Hủy tải, cột Trạng thái của bài hiện phần trăm. Tải xong, link `.m3u8` và hình đại diện tự gắn vào bài và có thông báo; những gì bạn sửa trong bài lúc đó (tiêu đề, mô tả...) được giữ nguyên. File đi thẳng từ trình duyệt lên Bunny, không qua server; Bunny cần vài phút để xử lý trước khi phát được, nên để bài ở Nháp ít phút rồi mới chọn Đang hiện. Chưa cấu hình ba biến này thì nút không hiện và bạn vẫn dán link YouTube hoặc mp4 như cũ. Cách tạo tài khoản: tạo một "Video Library" trên Bunny, lấy Library ID, API key của thư viện và host của pull zone (dạng `vz-xxxx.b-cdn.net`).
- **Leo trong Leo rank**: Leo nhỏ có bong bóng thoại ở sảnh (gần lên hạng, sắp hết năng lượng, có hộp quà, đang tập luyện) và ở màn hình kết quả (đúng, sai, chuỗi đúng 3 câu trở lên, lên hạng, mất sao, khiên cứu, rớt hạng). Lời thoại nằm trong code, không chỉnh ở back office.

### Vui học: Cửa hàng Leo Xu, năng lượng và gói tập luyện (kế hoạch 15, phần A)

Menu "Giải trí" > "Vui học" > nút "Cửa hàng Leo Xu". Người chơi thấy trang **Cửa hàng Leo Xu** (thẻ ví trên trang Vui học) với 3 tab: **Mua**, **Bán**, **Lịch sử** (sổ Leo Xu, link cũ `/fun/coins` tự chuyển về đây). Trong Leo rank có cửa hàng nhỏ (vật phẩm và gói tập luyện), trang Sticker có lối tắt mua rương. Mọi nơi dùng **một danh mục**, nên đổi giá ở đây là các chỗ khớp ngay.

- **Món bán**: 8 vật phẩm Leo rank (giá vẫn là giá ở trang Quiz Leo rank, hai trang sửa cùng một số), **gói tập luyện** (mặc định 10 câu; theo cấp độ Rất dễ đến Rất khó giá 5, 7, 9, 12, 15; theo chủ đề mọi cấp 10; chủ đề + cấp tính theo giá cấp), **nạp năng lượng** (+10 năng lượng, 10 Leo Xu, tối đa 3 lần mỗi ngày, không vượt mức tối đa), **rương sticker thường** (30, 1 sticker theo tỉ lệ rơi, tối đa 3 mỗi ngày) và **rương hiếm** (90, chắc chắn hiếm hoặc siêu hiếm, tối đa 1 mỗi ngày).
- **Bán lại cho Leo**: sticker trùng (thường 3, hiếm 10, siêu hiếm 30; chỉ bản trùng không bị khóa, luôn giữ lại 1 bản; tối đa 10 lần mỗi ngày) và vật phẩm Leo rank (30% giá mua, làm tròn xuống, tối thiểu 1, tối đa 5 lần mỗi ngày). Giá bán thấp hơn giá mua nhiều nên không có cách kiếm lời bằng mua rồi bán.
- **Mọi giá, giới hạn mỗi ngày và công tắc từng món** sửa ở trang này (giá trị 0 ở công tắc là ngừng bán món đó; công tắc "Cửa hàng" tắt cả trang). Giới hạn 0 nghĩa là hôm nay không ai mua được món đó.
- **Năng lượng** (khối "Năng lượng" của trang): tối đa 30, hồi 1 mỗi 5 phút, mỗi câu **leo rank** tốn 1 (đổi câu bằng vật phẩm không tốn thêm). Hết năng lượng người chơi thấy "Hết năng lượng, hồi 1 sau mm:ss" và có thể nạp bằng Leo Xu. Tập luyện không tốn năng lượng.
- **Gói tập luyện**: người chơi mua gói rồi vào Leo rank, mục "Gói tập luyện của tôi", chọn chủ đề (gói theo cấp độ chọn được nhiều chủ đề, các gói khác một chủ đề) và bấm Lưu để dùng; nút "Sẵn sàng" đổi thành "Tập luyện". Mỗi câu phát ra trừ 1 lượt. Câu tập luyện **không tính sao, không rơi vật phẩm, không vào bảng xếp hạng, không dùng vật phẩm** và hiện đáp án đúng sau khi trả lời. Số câu mỗi gói sửa ở "Số câu của một gói tập luyện". Gói cần có câu hỏi trong Kho câu hỏi; chủ đề hoặc cấp chưa có câu hỏi thì hệ thống nới sang cấp gần nhất (chủ đề thì không đổi).
- Cách đọc để chỉnh: xem "Sức khỏe game" (Leo Xu phát ra / đã tiêu theo nguồn: nguồn mới là Mua gói tập luyện, Nạp năng lượng, Mua rương sticker, Bán cho Leo). Tiêu quá ít thì giảm giá hoặc thêm món; người chơi tiêu hết liên tục thì tăng giá nạp năng lượng hoặc giảm giới hạn mỗi ngày.
- Sự kiện mới trong "Sự kiện game": `buy_pack`, `buy_energy`, `sell_item` (Leo rank), `practice` (mỗi câu tập luyện), `chest` và `sell` (sticker).

### Cài đặt Bunny Stream để tải video lên Khám phá (làm một lần)

Bunny Stream là dịch vụ lưu và phát video. Khi cài xong, form bài loại **Clip** có nút **Tải video lên**. Chưa cài thì vẫn đăng clip bằng cách dán link YouTube hoặc link mp4.

1. Vào bunny.net, đăng ký tài khoản và nạp một ít tiền (vài USD là đủ để thử).
2. Menu **Stream** > **Add Video Library**. Đặt tên (ví dụ `anylearn`), chọn vùng lưu gần Việt Nam (Singapore), bấm Add.
3. Mở library vừa tạo, tab **API**. Copy ba giá trị:
   - **Library ID**: dãy số ở đầu trang hoặc trong đường dẫn.
   - **API Key**: khóa của riêng library này (không phải khóa tài khoản).
   - **CDN Hostname**: ở tab Delivery, dạng `vz-xxxxxxxx-xxx.b-cdn.net`.
4. Trên GitHub, vào repo > Settings > Secrets and variables > Actions, tạo 3 secret: `BUNNY_STREAM_LIBRARY_ID`, `BUNNY_STREAM_API_KEY`, `BUNNY_STREAM_CDN_HOST` với ba giá trị trên.
5. Chạy deploy lại. Sau khi deploy, mở Khám phá > **+ Đăng clip**: nút Tải video lên đã hiện.
6. Tải thử một video ngắn, chờ vài phút cho Bunny xử lý, rồi chuyển bài sang Đang hiện.

Nếu nút vẫn không hiện: kiểm tra đủ cả 3 secret và không có ô nào để trống.

### Khám phá: creator đăng bài, duyệt bài, tags và gắn khóa học (plan 16)

**Creator là ai.** Thành viên được admin cho phép đăng bài Khám phá từ app (Vui học > ô tìm Khám phá > nút **Bài đăng của tôi**). Có hai loại:
- **Creator**: mỗi bài mới, và mỗi lần sửa bài, đều chờ admin duyệt rồi mới hiện.
- **S-creator**: tự đăng, bài hiện ngay. Admin vẫn ẩn được bất cứ lúc nào.

**Thêm / đổi / gỡ creator.** Trang Khám phá > tab **Creator**: gõ tên, số điện thoại hoặc email vào ô "Thêm creator", chọn loại, bấm **+ Thêm**. Người được thêm nhận thông báo. Trong bảng bên dưới đổi loại bằng ô chọn, bấm **Gỡ** để thu quyền (bài đã đăng vẫn giữ nguyên, chỉ admin sửa hoặc xóa được nữa).

**Duyệt bài.** Có bài chờ duyệt thì menu "Khám phá" có số đỏ, và mọi người trong danh sách "Người nhận thông báo admin" nhận thông báo. Tab **Bài viết**: bài chờ duyệt nằm đầu danh sách, cột **Người đăng** ghi tên creator (bài của anyLEARN ghi "anyLEARN"), bộ lọc "Người đăng" để xem riêng bài của creator. Với bài của creator, cột Trạng thái có nút:
- **Duyệt** (bài hiện ngay), **Từ chối** (bắt buộc ghi lý do, creator đọc lý do để sửa rồi gửi lại).
- Bài đang hiện: **Ẩn** (lý do tùy chọn). Bài admin đã ẩn thì creator không tự hiện lại được, bấm "Hiện" bên phía creator là gửi duyệt lại.
- Bài đang ẩn: **Hiện lại**.
Mỗi thao tác này, sửa bài trong form, hay xóa bài của creator đều gửi thông báo cho creator.

**Tags.** Bài Khám phá dùng **chung từ điển tag với khóa học** (trang Tags). Form bài có ô Tags: chọn tag có sẵn, hoặc gõ tên mới rồi bấm "+ Tạo tag" (chỉ admin tạo được, creator chỉ chọn). Tag giúp người xem tìm bài, và giúp hệ thống đưa bài hợp với người đã mua hoặc thích khóa học cùng tag lên trước. Mỗi bài tối đa 8 tag.

**Gắn khóa học.** Ô "Gắn khóa học" giờ là ô tìm: gõ tên khóa học (ít nhất 2 chữ), chọn trong danh sách, khóa học hiện thành một dòng nhỏ có nút × để bỏ. Không cần nhớ mã khóa học nữa.

**Người xem thấy gì.** Trang Vui học có ô tìm bài Khám phá (tìm theo tiêu đề, mô tả và tên tag) và lưới bài 3 cột, mỗi lần 12 bài, kéo xuống tự tải thêm. Không gõ gì thì lưới xếp theo gợi ý: **bài người đó chưa xem lên trước** (bài đã xem xuống cuối), trong các bài chưa xem thì bài có tag hợp với họ (tag của bài họ đã thích, của khóa học họ đã mua, đang trong giỏ hoặc đã thích) đứng đầu, rồi đến bài mới và bài được nhiều người thích, bình luận, chia sẻ. Bài ghim chỉ đứng đầu với người chưa xem nó. Bấm một ô là mở trình xem toàn màn hình từ bài đó và lướt tiếp trong cùng danh sách.

**Tìm kiếm.** Bài đang hiện được đưa vào Meilisearch (index `explore_posts`) mỗi lần lưu hoặc đổi trạng thái, và dựng lại lúc 5:20 sáng hằng ngày. Sau lần deploy đầu tiên có tính năng này, bấm nút dựng lại chỉ mục ở Cài đặt > Vận hành (`POST /admin/reindex`) một lần để các bài cũ vào chỉ mục. Meilisearch lỗi thì ô tìm vẫn chạy (tìm chậm hơn trong database).

**Xóa bài xóa luôn file.** Xóa một bài (admin hoặc creator) sẽ xóa video của bài trên Bunny và hình, ảnh bìa trên S3 (chỉ file trong thư mục `explore/` của anyLEARN; link YouTube hay link ngoài không bị đụng tới). Đổi hình, ảnh bìa hoặc tải video mới cho bài cũng xóa file cũ. Một file mà bài khác còn dùng thì được giữ lại.

### Danh sách bài Khám phá: lọc, công tắc Hiện/Nháp, hình nhỏ

Trang Khám phá > tab **Bài viết**: phía trên bảng có ô tìm theo tiêu đề và hai bộ lọc Loại bài, Trạng thái (kèm số bài đang lọc). Mỗi dòng có hình nhỏ để nhận ra nội dung (ảnh của bài ảnh, hình đại diện của clip, hình YouTube hoặc ô "Aa" với bài viết chữ). Cột **Trạng thái** là công tắc: bật = Đang hiện, tắt = Nháp, bấm là đổi ngay, không cần mở form. Bài loại ảnh hoặc clip chưa có hình hoặc clip thì không bật Hiện được (hệ thống báo lỗi). Bài đang ở trạng thái Ẩn hiện thêm nhãn đỏ "Ẩn"; bật công tắc sẽ chuyển nó sang Đang hiện. Danh sách lấy tối đa 300 bài mới nhất.

### Khóa học video: chương, bài học, học thử, tải video (plan 17)

**Tạo khóa học video.** Tạo khóa học như thường, ở ô **Hình thức** chọn **video** (không cần địa chỉ hay lớp). Lưu xong, trang khóa học có thêm tab **Nội dung video**.

**Tab Nội dung video.**
- **Thêm chương** (tên, mô tả ngắn), rồi trong từng chương bấm **Thêm bài vào chương này**. Dùng mũi tên để đổi thứ tự chương và bài; mũi tên ở đầu hoặc cuối chương đẩy bài sang chương kế bên. "Bài 1, 2, 3…" đánh số liên tục qua cả khóa.
- Mỗi bài có: tiêu đề, mô tả, **loại** (Video tải lên Bunny / Link ngoài như YouTube / Bài đọc chữ), ảnh bìa (bỏ trống thì Bunny tự cắt từ video), tài liệu kèm (tên + link).
- **Xem thử miễn phí**: công tắc ngay trên dòng bài. Bật thì ai cũng xem bài đó, kể cả khách chưa đăng nhập, nút "Học thử" hiện ở trang khóa học. Tắt thì chỉ người đã đăng ký xem. Có hiệu lực ngay, không cần tải lại video. Công tắc **Hiện** để ẩn một bài hoặc cả chương khỏi người học (tiến độ vẫn giữ).
- Khóa mới chỉ nên cho xem thử 1 đến 2 bài đầu. Bài loại **Link ngoài** ai có link đều xem được, chỉ dùng cho bài xem thử.

**Tải video.** Trong form bài (loại Video) chọn file rồi Lưu. Video chạy thẳng từ trình duyệt lên Bunny, có khung "Đang tải video lên" ở góc phải, đổi trang khác vẫn chạy nhưng **đừng đóng tab**. Tải xong Bunny cần vài phút xử lý: dòng bài hiện "Bunny đang xử lý" rồi "Sẵn sàng" (trang tự hỏi lại 20 giây một lần, hoặc bấm nút làm mới); thời lượng tự điền. Bài chưa "Sẵn sàng" thì người học chưa mở được. Chọn file mới trong form bài là thay video (video cũ trên Bunny bị xóa). Xóa bài cũng xóa video trên Bunny và tiến độ học của bài.

**Người học thấy gì.** Trang khóa học có khối **Nội dung khóa học** (các chương, bài, thời lượng, nhãn Học thử, ổ khóa ở bài trả phí). Người đã đăng ký: nút đổi thành **Học tiếp: Bài N** với thanh tiến độ, xem **trọn đời**. Trang học `/learn/…` nhớ chỗ dừng từng bé riêng (phụ huynh mua cho 2 bé thì mỗi bé một tiến độ). Mục **Khóa học video** trong Tài khoản và thẻ "Tự học video" ở trang Hôm nay liệt kê các khóa đang học. Học viên đặt **lịch tự học** (ngày trong tuần + giờ) và được nhắc đúng giờ nếu hôm đó chưa học; bỏ dở lâu ngày được nhắc nhẹ 1 lần. Học được 80% và khi xong 100% thì nhận thông báo và gợi ý khóa tiếp theo (bước kế của lộ trình, cùng đơn vị dạy, cùng tag): nên gán **tag** và đưa khóa vào **lộ trình** để gợi ý đúng.

**Bài xong khi nào.** Xem tới 90% thời lượng **và** thời gian xem thật đạt 70% (tua nhanh tới cuối không tính là xong). Bài đọc và link ngoài: học viên bấm "Đánh dấu đã học". Hai con số này, hạn của link phát (4 giờ), mốc gợi ý (80%) và nhắc học nằm ở nút **Cài đặt chung** của tab Nội dung video.

**Thiết lập Bunny cho video trả phí (một lần).** Video bán tiền dùng **thư viện Bunny riêng, có khóa link**, để lộ link cũng không xem được lâu:
1. Bunny > Stream > **Add Video Library**, đặt tên (ví dụ `anylearn-courses`), vùng Singapore.
2. Mở library, vào **Security** (hoặc pull zone của library) và bật **Token Authentication**; copy **Security Key**.
3. Lấy Library ID, API Key, CDN Hostname như hướng dẫn Khám phá ở trên.
4. GitHub > Settings > Secrets > Actions, tạo 4 secret: `BUNNY_COURSE_LIBRARY_ID`, `BUNNY_COURSE_API_KEY`, `BUNNY_COURSE_CDN_HOST`, `BUNNY_COURSE_TOKEN_KEY` (Security Key ở bước 2), rồi deploy lại.
Chưa tạo thì khóa video dùng tạm thư viện Khám phá **không khóa link**; tab Nội dung video báo cảnh báo vàng cho tới khi cấu hình xong.

### Đấu trường Leo: trận đố vui mỗi tối (plan 18)

**Đây là gì.** Mỗi ngày đến giờ đã đặt (mặc định 20:00), mọi người chơi cùng trả lời **cùng một bộ 20 câu, cùng thứ tự**, rút từ Kho câu hỏi chia đều theo cấp độ và chủ đề. Đúng được 1 điểm; bằng điểm thì ai có tổng thời gian trả lời đúng ít hơn xếp trên. Hệ thống tự chạy hoàn toàn: tự tạo trận, tự gửi nhắc, tự chuyển màn, tự trao thưởng sau khi kết thúc, không cần ai canh. Người chơi thấy banner ngay dưới hàng lối tắt ở trang **Vui học**.

**Menu Giải trí > Đấu trường Leo** có 5 tab:
- **Theo dõi hôm nay**: trận hôm nay (giờ, trạng thái), số người bấm "Nhắc tôi", số người đang trong phòng, số người đã trả lời, bảng xếp hạng tạm thời.
- **Cấu hình**: mọi con số, đổi xong bấm Lưu (áp dụng cho trận chưa bắt đầu; trận hôm nay đã chốt câu hỏi thì giữ nguyên nhịp). Gồm: bật/tắt, giờ bắt đầu và các ngày chạy, mở phòng trước bao nhiêu phút, số câu, thời gian đếm ngược / trả lời / xem đáp án, khoảng cách giữa hai câu, chủ đề và cấp độ được dùng, kênh nhắc (chuông + push, email, ZNS) và nội dung nhắc, quà, ngưỡng gắn cờ. Hệ thống từ chối cấu hình khi khoảng cách giữa hai câu ngắn hơn tổng đếm ngược + trả lời + xem đáp án + 10 giây.
- **Câu hỏi hôm nay**: xem 20 câu đã chọn, **đổi một câu** (nhập mã câu khác) hoặc **bốc lại** cả bộ khi trận chưa bắt đầu. Có thể **Hủy trận** hôm nay.
- **Lịch sử**: các trận trước, số người chơi, người thắng, nút **Trao thưởng** nếu có trận chưa được trả quà (bình thường tự chạy).
- **Gắn cờ**: người trả lời đúng nhanh bất thường hoặc rời trang lúc đang trả lời. Bấm **Bỏ cờ** nếu thấy bình thường, hoặc **Loại** để người đó không nhận quà. Số cờ chưa xử lý hiện đỏ trên menu.

**Bật/tắt và mở dần.** Công tắc **Bật Đấu trường Leo** ở đầu trang. Tắt thì banner biến mất và không có trận mới. Có thể mở thử cho nhóm nhỏ ở "Vui học > Mở dần từng game" (game mới tên **arena**).

**Nhắc tôi.** Chỉ người đã bấm "Nhắc tôi" mới nhận nhắc, vào đúng số phút đã cấu hình trước giờ bắt đầu, mỗi trận một lần. Chọn kênh: chuông + thông báo đẩy (mặc định), email, ZNS. ZNS chỉ chạy khi đã có **mã mẫu ZNS** được Zalo duyệt (mẫu "Nhắc Đấu trường Leo" trong `docs/zns-templates.md`); chưa có thì để trống. Nút **Gửi thử** gửi nhắc mẫu cho chính bạn. Người đã tắt chủ đề "Vui học" trong Tài khoản > Thông báo sẽ không nhận nhắc.

**Quà (Leo Xu, không phải anyPoint).** Top 1, 2, 3 nhận 300 / 200 / 100 Leo Xu và 1 sticker ngẫu nhiên, nếu đạt tối thiểu 3 điểm; top 3 còn nhận banner thành tích để chia sẻ. Mọi người khác trả lời được ít nhất 1 câu nhận **20 Leo Xu thưởng tham gia** (đặt 0 để tắt). Người bị gắn cờ không nhận quà top 3 (trừ khi bật "Vẫn trao quà cho người bị gắn cờ"). Mỗi người chỉ nhận một lần cho mỗi trận. Muốn trận có thêm kinh phí hãy xem **Vui học > Tiền game** để theo dõi lượng Leo Xu phát ra (nguồn "Đấu trường").

**Cần nhớ.** Kho câu hỏi cần đủ câu ở các cấp độ và chủ đề đang bật; thiếu thì hệ thống lấy cấp độ gần nhất rồi mới lặp lại câu cũ. Câu đã ra không dùng lại trong 90 ngày (cấu hình được). Người vào muộn vẫn chơi các câu còn lại nhưng điểm các câu đã qua là 0.

### Đấu trường riêng

Tab "Đấu trường riêng" trong trang Đấu trường Leo. Tạo với tên và giờ dự kiến (chỉ để hiển thị), có thể chỉnh số câu (3 đến 50) và số giây mỗi câu. Quản lý câu hỏi như đấu trường tự động. Khi tạo, banner **màu tím** hiện ngay phía trên banner xanh và người chơi vào phòng chờ được. Bấm "Bắt đầu" bất cứ lúc nào: đồng hồ đếm ngược 1 phút rồi đấu như bình thường. Bảng xếp hạng chỉ có người chơi của đấu trường này, và **không tự trao quà**. Bấm "Đóng đấu trường" thì banner biến mất và mọi người trong phòng bị đưa về trang Vui học. Cùng lúc chỉ có một đấu trường riêng. Cuối mỗi đấu trường (tự động hay riêng) người chơi thấy popup chúc mừng top 3 kèm pháo hoa.

Công tắc ở đầu trang Đấu trường Leo ("Bật chức năng") tắt hoặc bật cả đấu trường tự động lẫn đấu trường riêng. Công tắc trong tab Cấu hình chỉ áp dụng cho đấu trường tự động; tắt nó thì đấu trường riêng vẫn chạy bình thường.

Nhiệm vụ tuần có thêm "Tham gia Đấu trường Leo" (mặc định 3 trận, thưởng 30 Leo Xu). Tính là tham gia khi người chơi trả lời ít nhất một câu của trận, cả đấu trường tự động lẫn đấu trường riêng. Số trận và thưởng chỉnh ở trang Vui học, mục nhiệm vụ tuần.

### Marketing: Google, link chia sẻ, nguồn khách, người duyệt, t2m, trang đích (plan 19)

**Google đọc trang thế nào.** Trang `https://anylearn.vn/sitemap.xml` tự liệt kê mọi khóa đang hiện, đối tác đang hoạt động, bài viết, bộ sưu tập, lộ trình, bài Khám phá đã đăng và trang đích đang bật; cập nhật mỗi giờ, không cần làm gì. Việc làm một lần: thêm trang web vào **Google Search Console** và **Bing Webmaster Tools**, rồi nộp địa chỉ sitemap trên. Các trang cá nhân (tài khoản, giỏ hàng, đơn hàng, Hôm nay, học video...) đã được chặn để Google không đọc.

**Link Khám phá chia sẻ ra ngoài.** Mỗi bài có link công khai dạng `/fun/explore/{số}/{tên-bài}`: người chưa đăng nhập xem được đúng bài đó, muốn xem tiếp, thích hoặc bình luận thì phải đăng nhập / đăng ký. Chỉ chạy khi Khám phá đang mở cho **tất cả** ở "Vui học > Mở dần từng game"; đang mở cho nhóm thử thì link báo không tồn tại. Link cũ dạng `?p=` tự chuyển sang link mới.

**Nguồn khách** (menu Nội dung & phân tích). Mỗi link đăng ra ngoài nên gắn tham số UTM, ví dụ `?utm_source=facebook&utm_medium=social&utm_campaign=ra-mat-v2&utm_content=explore-12`. Trang này đếm: lượt vào có UTM, tài khoản mới, số tài khoản đã mua và doanh thu, theo kênh, chiến dịch, nội dung và từng ngày (7 / 30 / 90 ngày). Một tài khoản giữ **link UTM đầu tiên** của trình duyệt trong 30 ngày trước khi đăng ký. Không có UTM là "trực tiếp"; chỉ có mã giới thiệu là "giới thiệu". Đặt tên chiến dịch không dấu, gạch nối, dùng giống nhau cho cả đợt.

**Người duyệt nội dung** (Cài đặt > "Người duyệt nội dung"). Chọn một thành viên và cho quyền "Duyệt nội dung": người đó đăng nhập trang admin bằng tài khoản của mình nhưng chỉ thấy **Khám phá** (duyệt / ẩn bài, bình luận, chặn bình luận, hàng đợi social). Họ không thấy đơn hàng, thành viên, cài đặt, khóa API hay danh sách creator. Bỏ quyền thì họ không vào trang admin được nữa.

**t2m (tool làm video) và tài khoản "anyLEARN Studio".** Làm một lần:
1. Tạo một tài khoản thành viên tên "anyLEARN Studio".
2. Khám phá > tab **Creator**: thêm tài khoản này ở cấp **creator** (không phải S-creator) để mọi bài nó gửi đều chờ duyệt.
3. Khám phá > tab **Khóa API (t2m)**: "+ Tạo khóa", chọn tài khoản trên. Khóa chỉ hiện **một lần**: chép ngay vào cấu hình t2m trên máy (không gửi qua chat, không dán vào tài liệu). Mất hoặc lộ khóa thì bấm **Thu hồi** và tạo khóa mới.
Bài do t2m gửi có nhãn **t2m** ở cột "Người đăng"; bộ lọc người đăng có mục "Tool t2m". Khóa này chỉ gửi được bài Khám phá và đề xuất bài social, không làm được việc gì khác.

**Hàng đợi social** (Khám phá > tab "Hàng đợi social"). Danh sách bài sẽ đăng lên Facebook, Zalo, TikTok, YouTube, Instagram: chọn bài Khám phá, kênh, nội dung chữ, giờ dự kiến; hệ thống tự tạo link có UTM. Hệ thống **chưa tự đăng**: người phụ trách đăng tay rồi bấm "Đã đăng" (dán link bài đã đăng) hoặc "Bỏ qua". t2m cũng có thể đề xuất vào hàng đợi. Số bài đang chờ hiện trên menu.

**Trang đích** (menu Nội dung & phân tích). Trang dạng "Bơi cho trẻ 5 tuổi tại Quận 7, TP.HCM" (địa chỉ `/hoc/boi/5-tuoi/quan-7`) để người tìm trên Google vào thẳng danh sách khóa phù hợp. Mỗi đêm (5:40) hệ thống tìm mọi tổ hợp **tag × tuổi (3 đến 15) × quận ở TP.HCM** có ít nhất **3 khóa đang hiện**; trang mới thêm vào ở trạng thái **tắt**. Việc của admin:
- Bấm công tắc "Hiện" từng trang, hoặc "Bật tất cả trang đủ khóa". Trang thiếu khóa không bật được, trang đang bật mà tụt dưới 3 khóa thì tự ẩn khỏi khách và Google.
- Cột "Lượt tìm môn" là số lượt tìm có tên tag trong 90 ngày: ưu tiên bật và viết giới thiệu cho trang có số này cao.
- Nút "Giới thiệu": viết đoạn giới thiệu, hoặc "AI viết bản nháp" rồi **đọc lại** (số liệu, lời hứa) và bấm "Lưu và duyệt". Chưa duyệt thì trang dùng đoạn mặc định có số khóa. AI chỉ được nói "giá bằng hoặc rẻ hơn tại trường" và "đăng ký mà lớp không mở thì được hoàn tiền".
- Trang đích dựa vào **tag** và **địa chỉ** của khóa: khóa thiếu tag, thiếu tuổi hoặc thiếu địa chỉ (xem "Thiếu thuộc tính") sẽ không vào trang nào. "Kiểm tra lại ngay" chạy lại việc tìm tổ hợp sau khi sửa dữ liệu (cần tìm kiếm đã cập nhật).

### Tin Zalo ZNS gửi khách (Cài đặt > "Mẫu Zalo ZNS")

Bốn mẫu ZNS đã được Zalo duyệt và **tự gửi** tới số điện thoại của tài khoản (phụ huynh), mỗi tin một lần:
- **Xác nhận đăng ký thành công** (659722): ngay khi đơn được thanh toán (SePay hoặc admin duyệt).
- **Nhắc thanh toán** (659976): đơn chưa thanh toán tới mốc nhắc thứ 2 (mặc định 24 giờ, xem "Cấu hình tìm kiếm & đơn hàng"), chỉ trong 8h-21h; tin kèm nội dung chuyển khoản `ALQR<số đơn>` và hạn giữ chỗ (giờ + ngày).
- **Lớp học sắp khai giảng** (659979): mốc nhắc gần nhất trước buổi đầu (mặc định 1 ngày trước), chỉ với khóa mua qua đơn hàng.
- **Khảo sát giữa khóa** (659981): khi học được nửa số buổi.

Trên trang: bật / tắt từng mẫu, đổi mã mẫu khi Zalo duyệt mẫu mới (để trống = mã đã duyệt), nút **Gửi thử dữ liệu mẫu** (chế độ development của Zalo, gửi tới số bạn nhập, để trống là số thử mặc định 0395359198; số nhận phải là người thử / quản trị của OA) để kiểm tra tên tham số, và **Nhật ký gửi** (đã gửi, lỗi kèm lý do Zalo trả về). Mỗi tin gửi thật đều tính phí Zalo. Khách tắt kênh Zalo ở Tài khoản > Thông báo thì không nhận nhắc lịch, khảo sát, nhắc thanh toán; tin xác nhận đơn luôn gửi. Nếu Zalo báo hết hạn token, vào Cài đặt > "Kết nối Zalo OA" để kết nối lại.

### Tài khoản tự đăng ký (chặn bot)

Khách tự đăng ký trên web giờ được kiểm tra: chỉ nhận **số di động Việt Nam** (03, 05, 07, 08, 09, đủ 10 số; gõ +84 cũng được), họ tên thật (tên một chữ dài toàn chữ hoa thường lẫn lộn như "FOBGDAdlCASpcaOT" bị từ chối), email đúng dạng nếu có, mật khẩu từ 6 ký tự. Không giới hạn số tài khoản theo mạng, để sự kiện có nhiều người đăng ký cùng lúc vẫn chạy bình thường.
- Tài khoản mới có role **member** (Thành viên) và có **Ngày tạo**. Tài khoản đăng ký trước đây mang role "user" và nhiều tài khoản thiếu ngày tạo: ngày tạo đã được điền lại cho những tài khoản có ghi nhận "Nguồn khách". Tài khoản cũ đã được đổi sang member, **trừ tài khoản nghi là bot**: những tài khoản này giữ role "user", lọc role user ở trang Thành viên là ra danh sách để khóa.
- Danh sách tài khoản nghi là bot (số không phải di động Việt Nam, tên ngẫu nhiên): nhờ kỹ thuật chạy `scripts/suspect_bot_signups.sql` (chỉ đọc). Không tự xóa: khóa tài khoản (Trạng thái) nếu cần.

### Voucher và ví voucher (menu Đơn hàng > "Voucher")

Khách có **Ví voucher** (Tài khoản > Ví voucher): voucher được tặng, voucher tự bấm "Lưu" và mã tự nhập đều nằm ở đây. Ở trang thanh toán, hệ thống chọn sẵn voucher giảm nhiều nhất dùng được cho giỏ hàng; khách đổi voucher khác hoặc nhập mã. Số tiền giảm **được trừ thật vào số tiền đơn** (số tiền chuyển khoản và mã QR đã là số sau giảm). Đơn bị hủy (tay hoặc quá hạn) thì voucher trả lại ví và anyPoint trả lại tài khoản.

- **Tab "Bộ voucher"** ("Tạo bộ voucher"):
  - **Kiểu giảm**: **Số tiền cố định** (ví dụ 50.000đ) hoặc **Theo phần trăm** (ví dụ 10%, tính trên tiền các khóa được áp dụng, làm tròn xuống; ô **Giảm tối đa** chặn số tiền giảm, để trống = không giới hạn). Voucher % hiện "-10%" trên vé và dòng "Tối đa 200K" dưới vé.
  - **Tên hiển thị cho khách**, **Số tiền giảm** (hoặc **Phần trăm giảm**), **Đơn tối thiểu** (tính trên các khóa được áp dụng, trống = không cần), **Hạn dùng sau khi nhận** (số ngày voucher còn trong ví; trống = theo hạn của mã).
  - **Cách tạo mã**: *Mã động* = tiền tố + ký tự tự sinh, mỗi người nhận một mã riêng, "Tổng số mã tối đa" = 0 là không giới hạn; *Mã tĩnh* = một mã cố định cho nhiều người (ví dụ `HOCVUI`), thêm mã ở nút **Mã** với số lượt và ngày hết hạn.
  - **Điều kiện**: chọn **đối tác** để voucher chỉ dùng cho khóa của đối tác đó (voucher của đối tác, hiện trên trang đối tác); chọn **khóa học** bằng ô tìm khóa giống Bộ sưu tập / Lộ trình (không chọn khóa = mọi khóa). Voucher chỉ giảm tối đa bằng tiền các khóa được áp dụng trong giỏ.
  - **Bộ voucher từ hệ thống cũ**: bộ nào có nhãn đỏ "Loại cũ" thì khách chưa dùng được khi thanh toán (báo "Mã này thuộc loại voucher cũ…"). Bấm **Sửa**, chọn kiểu giảm, kiểm tra ô Giảm, bấm **Lưu**: bộ dùng được ngay.
  - **Cho khách tự lưu** + **Hiện ở đâu**: trang chủ, tìm kiếm, trang khóa học (chỉ voucher dùng được cho khóa đó), trang đối tác, Vui học, trang hạng thành viên / ví. Không chọn nơi nào = mọi nơi. Mỗi người lưu một lần mỗi bộ.
  - Công tắc **Bật**: tắt thì không phát, không lưu và không dùng được nữa (kể cả voucher đã nằm trong ví).
  - **Đổi bằng Leo Xu** (mặc định tắt): bật thì nhập **Giá voucher (Leo Xu)** và **Mua lại sau khi đã dùng (ngày)** (mặc định 30). Voucher hiện trong **Cửa hàng Leo Xu** (Vui học > Cửa hàng, mục "Voucher giảm học phí"), trong **Ví voucher** (khối "Đổi voucher bằng Leo Xu") và vẫn hiện ở các ô "Voucher cho bạn" theo **Hiện ở đâu**; thẻ có hình Leo và nút giá xu thay cho "Lưu". Mỗi người giữ tối đa 1 voucher chưa dùng của bộ; dùng xong (đơn được tạo) thì sau số ngày đã nhập mới đổi tiếp. Chỉ bộ **mã động** mới bật được (mỗi lần đổi là một mã mới, "Tổng số mã tối đa" giới hạn tổng lượt đổi), và không bật cùng **Cho khách tự lưu**. Cột "Leo Xu" ở danh sách cho biết giá và số lượt đã đổi. **Từ 10/11/2026 công tắc "Bán voucher đổi bằng Leo Xu" ở trang Cửa hàng Leo Xu mặc định TẮT và nên để tắt**: Nghị định 147/2024/NĐ-CP Điều 57 cấm quy đổi xu, vật phẩm game ra tiền hoặc thứ có giá trị bên ngoài game, mà voucher giảm học phí có giá trị thật. Khi tắt, voucher đổi xu biến mất khỏi cửa hàng, ví và các ô "Voucher cho bạn", nhiệm vụ "Đổi 1 voucher bằng Leo Xu" ở chương 2 Hành trình cũng ẩn; voucher ai đã đổi trước đó vẫn dùng được. Chỉ bật lại khi đã có ý kiến luật sư. Muốn tặng voucher cho người dùng tích cực, dùng **Sự kiện voucher** gắn với hành động thật (đăng ký, mua khóa, xong chương Hành trình).
  - Nút **Mã** xem mã, số lượt đã dùng, người giữ; nút **Tặng** đưa voucher vào ví của các số điện thoại nhập vào.
- **Tab "Sự kiện phát"**: khi một việc xảy ra thì phát voucher của các bộ đã chọn vào ví (có thông báo). Loại sự kiện: **Đăng ký tài khoản mới**, **Đơn hàng đầu tiên được thanh toán**, **Mua một khóa học** (chọn khóa, trống = khóa bất kỳ), **Theo dõi một đối tác** và **Mua khóa bất kỳ của một đối tác** (sự kiện của đối tác, phải chọn đối tác). Mỗi người nhận **một lần** mỗi sự kiện. "Lời nhắn trong thông báo" để trống thì dùng câu mặc định.
- **Tab "Ví của khách"**: nhập số điện thoại để xem ví của một người (còn dùng, đã dùng cho đơn nào, hết hạn).
- **Voucher trên banner khuyến mãi**: trang **Bài viết** có bộ lọc **Loại** (Sự kiện, Khuyến mãi, Bài đọc, Video). Mở một bài loại **Khuyến mãi** > Sửa > ô **Voucher kèm banner**: chọn một bộ voucher. Banner "Chương trình nổi bật" ở trang chủ sẽ có 2 nút **Tìm hiểu thêm** và **Lưu mã**, và trong trang bài viết có thẻ voucher với nút **Lưu mã**; bấm Lưu mã thì voucher vào ví của khách (mỗi người 1 lần, khách chưa đăng nhập được mời đăng nhập). Bộ voucher không cần bật "Cho khách tự lưu", chỉ cần đang **Bật** và bài đang đăng. Để trống ô này thì banner chỉ có nút Tìm hiểu thêm. Danh sách bài có nhãn "Voucher #id" ở bài đã gắn.
- **Tab "Báo cáo"**: lượt dùng và tiền đã giảm theo tháng, voucher vào ví theo nguồn, sự kiện phát nhiều nhất.
- **Ai chịu tiền giảm:** anyLEARN. Hoa hồng đối tác và phần góp quỹ vẫn tính trên giá khóa, không trừ voucher.
- **Lưu ý:** dùng anyPoint ở bước thanh toán giờ cũng trừ thật vào số tiền đơn (trước đây chỉ trừ điểm, không trừ tiền).

### Hành trình & đơn đầu (menu Giải trí > "Hành trình & đơn đầu")

Mọi thứ dẫn gia đình mới tới **khóa học đầu tiên**. Mỗi tab có bảng số cài đặt; lưu xong là áp dụng ngay.

- **Hành trình HỌC không giới hạn!** (tên khách thấy): 5 chương nhiệm vụ một lần (Làm quen, Tìm lớp, Học thử, Đi học, Lan tỏa). Hệ thống **tự kiểm tra trên dữ liệu thật** (đã thêm bé, đã bật thông báo, đã thích 3 khóa, đã mua, đã điểm danh…), khách không phải bấm "xong". "Lưu địa chỉ nhà bạn" xong khi khách ghi địa chỉ trong Thông tin cá nhân (hoặc có địa chỉ đã lưu). "Thêm vào màn hình chính" và "Bật thông báo" là việc **không bắt buộc** (máy tính không làm được), không chặn chương 1. Mỗi nhiệm vụ và mỗi chương trả quà **một lần** mỗi tài khoản. Chương 4 và 5 chỉ mở sau đơn hàng đầu tiên; khách chưa đăng nhập thấy chương 1 bị khóa kèm "Đăng ký để nhận quà".
  - Cài đặt: bật / tắt cả Hành trình, bật / tắt từng nhiệm vụ, số Leo Xu mỗi nhiệm vụ và mỗi chương, anyPoint khi xong chương 2 và 4 (mặc định 0), tiền góp Foundation khi xong chương 1, khi đăng ký học thử, khi viết đánh giá có ảnh. Bảng "Số người đã nhận" cho biết khách hay dừng ở đâu.
  - Quà chương: chương 1 sticker + góp Foundation, chương 2 voucher (tạo ở trang Voucher > Sự kiện phát, loại **Xong một chương Hành trình**, chọn số chương) + anyPoint, chương 3 huy hiệu "Nhà hảo tâm nhỏ", chương 4 sticker + anyPoint, chương 5 huy hiệu "Đại sứ anyLEARN". Sự kiện voucher "Xong một chương" gắn được cho bất kỳ chương nào.
  - Khi khách nhận quà, **Leo hiện lên trao xu**: tia sáng vàng tỏa quanh Leo, xu bay ra và lấp lánh (khoảng 2,5 giây, chạm để bỏ qua).
- **Thưởng đơn đầu & giới thiệu**: khi đơn đầu tiên của một tài khoản được thanh toán: Leo Xu (mặc định 300), anyPoint (mặc định 0) cho **N người đầu tiên** ("Số người đầu tiên được thưởng anyPoint", 0 = không giới hạn). Nếu tài khoản đó đăng ký qua link giới thiệu, **cả người mời và người được mời** đều nhận Leo Xu, anyPoint và một phần góp Foundation đứng tên mình. Bảng "Đã thưởng" đếm số lần và tổng đã trả.
- **anyLEARN Foundation** (xây nhà vệ sinh cho trường vùng cao; luôn viết là "chương trình anyLEARN Foundation"):
  - Tiền góp tự động = phần quỹ của mỗi đơn (5% phần anyLEARN giữ lại sau phần đối tác, cài ở cấu hình hoa hồng), **đơn đầu tiên gấp đôi** (đổi ở "Đơn đầu tiên góp gấp mấy lần").
  - **Giá trị một căn**: đổi số này chỉ đổi phần trăm căn đang xây, không đổi số căn đã xong. Hạ thấp hơn số tiền đã có thì căn đang xây xong ở lần góp tiếp theo.
  - Khi một căn đủ tiền: mọi người đã góp cho căn đó nhận thông báo + huy hiệu. Bấm **Sửa thông tin** ở bảng "Căn đã xây xong" để điền trường, địa điểm, ngày khánh thành, ảnh, link chứng từ (hiện ở trang công khai `/foundation`).
  - **anyLEARN góp thêm**: ghi khoản anyLEARN tự góp (ví dụ khởi động).
  - **Nhập đơn cũ**: các đơn đã thanh toán trước khi có chương trình vẫn có dòng quỹ trong giao dịch nhưng chưa được tính vào tiến độ. Bấm **Xem trước** để xem số đơn và số tiền (tick "Gồm cả đơn từ hệ thống cũ" để thêm các đơn 2025), rồi **Nhập**. Mỗi đơn chỉ được tính một lần, ghi tên người mua và ngày của đơn, không gửi thông báo. Bấm lại sau này chỉ nhập các đơn chưa nhập.
  - **Gỡ** (bảng "Các khoản góp"): khoản nào nhập sai thì bấm Gỡ. Số tiền được trừ khỏi căn đang xây, khoản đó không còn hiện cho khách, và đơn đó sẽ không bị "Nhập đơn cũ" nhập lại. Không gỡ được khoản thuộc căn đã đủ tiền (số căn đã xây không bao giờ giảm). Đừng xóa thẳng trong cơ sở dữ liệu: tiến độ là con số lưu riêng nên sẽ không giảm theo.
  - Chữ hiển thị: từ bao nhiêu tiền là "1 bao gạch / 1 thùng sơn / 1 bao xi măng / 1 xe tải gạch" (mặc định 10.000 / 20.000 / 30.000 / 200.000đ; dưới mức bao gạch là "1 viên gạch"; mỗi mức có hình riêng trên trang Foundation), một viên gạch trong "Gạch của tôi" là bao nhiêu tiền.
  - Khách thấy (không ghi con số 5%, chỉ ghi "một phần nhỏ từ học phí của bạn"; căn gọi là "căn đầu tiên", "căn thứ 2"…; hình là thanh tiến độ có Leo đi tới chỗ đã góp được và căn nhà ở cuối): trang `/foundation`, dải trên trang chủ, dòng "Đăng ký khóa này góp … " ở trang khóa học, khung góp gạch ở trang đơn thành công, thẻ "Gạch của tôi" ở Tài khoản (có ô ẩn tên, khi đó hiện "Một phụ huynh").
- **Cấp học viên**: mỗi bé (và tài khoản tự học) có cấp theo số khóa **hoàn thành**: Hạt mầm, Chồi non (1), Lá xanh (3), Cây non (6), Đại thụ (10); đổi các mốc ở cài đặt. Một khóa hoàn thành khi: học xong 100% khóa video; hoặc lớp đã kết thúc và bé đi đủ tỉ lệ buổi (mặc định 80%); hoặc phụ huynh bấm "Đã hoàn thành" (tắt được). Danh sách cho phép **Bỏ** (bắt buộc lý do; dòng đã bỏ không bị hệ thống thêm lại), **Khôi phục**, **Thêm thủ công** (ID người học + ID khóa).
- **Quiz thử cho khách**: trang công khai `/quiz-thu` (không cần đăng nhập), lấy câu dễ từ Kho câu hỏi theo chủ đề chọn ở đây (mặc định nuôi dạy con). Số câu, mức khó cao nhất, Leo Xu tặng khi đăng ký từ trang kết quả (một lần mỗi tài khoản). Cần Kho câu hỏi có câu "Đang dùng" ở chủ đề đó.
- **Leo hướng dẫn**: Leo nhỏ ở góc dưới màn hình (trên thanh tab), chạm để nghe gợi ý; tự mở tối đa một lần mỗi trang mỗi ngày và chỉ khi có quà chờ hoặc nhiệm vụ ngay trên trang đó. Leo tự ẩn khi có cửa sổ hỏi đáp hoặc popup đang mở. Không hiện ở trang khóa học, giỏ, thanh toán, đơn hàng, trang học và trò chơi. Khách tắt ở Tài khoản > Thông báo > "Tắt Leo hướng dẫn".

### Nông trại anyLEARN (plan 22)

Menu "Giải trí" > "Vui học" > nút "Nông trại". Người chơi gieo hạt, tưới, bón phân, thu hoạch rồi bán ở chợ lấy Leo Xu.

- **Bật / tắt và mở dần**: công tắc "Bật Nông trại" ở phần Cài đặt; chuyển game `farm` sang "tester" hoặc "tắt" ở Vui học > "Mở dần từng game".
- **Cây trồng**: bảng các cây (thời gian lớn theo phút, số lần tưới, giá hạt, giá bán mỗi quả, số quả mỗi vụ, XP, cấp mở). Hai cột cuối tính sẵn **lãi khi chăm đủ** và **lãi khi có bón phân** (cả hai đã trừ tiền hạt). Mục tiêu: chăm đủ lãi mỏng (10-20% tiền hạt), có bón lãi khá (35-50%). Dòng đỏ là lãi có bón trên 60% hoặc lỗ khi chăm đủ. Sửa xong bấm "Lưu" ở dòng đó; thay đổi áp dụng cho vụ gieo từ lúc đó (cây đang trồng giữ thông số cũ về thời gian).
- **Trần lãi (quan trọng nhất)**: Leo Xu đổi được voucher tiền thật, nên Nông trại **không trả theo sản lượng mà trả theo lãi ròng** (tiền bán trừ tiền mua hạt và phân). Mỗi người có trần mỗi ngày (mức nền + thêm theo cấp, tối đa) và trần mỗi tuần (mặc định 70 Leo Xu, khoảng 7.000đ theo giá voucher hiện tại). Vượt trần thì chợ không mua nữa, nông sản ở lại kho; người chơi thấy thanh "trần lãi hôm nay". Nếu thấy voucher bị đổi quá dễ, hạ **trần lãi tuần** trước, đừng sửa giá voucher.
- **Giá chợ**: dao động mỗi ngày quanh giá gốc (± `price_jitter`%, ai cũng thấy cùng giá); bán nhiều cùng một loại trong ngày thì các quả sau được trả 70% rồi 40%.
- **Chăm cây**: cây khát lớn chậm lại; tưới trễ hơn số phút cho phép thì mất 1 quả (không thấp hơn mức tối thiểu); chín mà không thu thì sau một lúc héo dần mất quả. Cây không bao giờ chết.
- **Số liệu**: người chơi, người vào vườn hôm nay, Leo Xu bán và chi hôm nay và 7 ngày. Nhìn mức "bán" so với "chi" để biết Nông trại đang thêm bao nhiêu Leo Xu vào hệ thống.
- **Cài đặt theo nhóm**: ngoài trần lãi còn các nhóm Thùng ủ phân (số phân mỗi lần, số phút ủ), Đơn hàng, Nhiệm vụ / Chương nhiệm vụ (kể cả `knowledge_seeds_daily`: số Hạt Tri thức tối đa mỗi ngày), Cấp vườn (`xp_base`, độ dốc XP), Nhắc nhở (tối đa 1 lần đẩy mỗi ngày, thưa dần nếu người chơi không mở). Mỗi số có min / max, lưu bằng nút "Lưu cài đặt".
- **Hạt Tri thức**: mỗi ngày người chơi nhận tối đa `knowledge_seeds_daily` hạt (mặc định 1) khi vào vườn nếu họ **có đơn hàng** (chờ thanh toán hoặc đã giao, kể cả đơn cũ), hoặc hôm nay đã điểm danh lớp / học xong một bài video. Leo hiện ra tặng ngay khi đăng nhập và khi đặt đơn xong. Hạt này chỉ trồng được Cây Tri thức (cấp 5), không mua được.
- **Mở ô đất**: ô 5 đến 12 mở ở cấp 3, 4, 5... đến 10 (mỗi cấp một ô), giá 30 đến 500 Leo Xu. Ba chỗ cây lâu năm ở góc vườn mở ở cấp 10, 11 và 12. Cây lâu năm (dâu sao băng, cam mặt trời, táo ngôi sao, thông kẹo gậy) trồng một lần, lớn tới khi ra quả đầu rồi cho quả mỗi 8 đến 12 giờ (3 quả mỗi lần), hết lượt thì nghỉ và nhổ để nhận 1 phân bón. Không cần tưới, không bị hái trộm. Giá trồng, thời gian, số lượt và giá bán sửa trong bảng Cây trồng (cột cây lâu năm nằm cùng bảng; thời gian ra quả lặp lại và số lượt hiện sửa trong cơ sở dữ liệu).
- **Số liệu thêm**: thu phân 7 ngày, đơn đã giao 7 ngày, đơn đang mở, Hạt Tri thức đã phát 7 ngày, và số người chơi theo nhóm cấp (1-3, 4-6, 7-10, 11+).
- **Tạm tắt (giấy phép G1, NĐ 147/2024)**: Leo Xu **không đổi được voucher** nữa, và tương tác giữa người chơi (hàng xóm, tưới giúp, hái trộm) bị tắt bằng công tắc "Cho người chơi tương tác" (nhóm Xã hội, mặc định tắt) và đã ẩn tab Hàng xóm. Chỉ bật lại khi đã có giấy phép phù hợp. Nút "Mời bạn" ở trang Vui học vẫn dùng.
- Ảnh cây: thêm sheet ảnh vào `assets/farm/`, chạy `python3 scripts/farm_split_sheet.py` rồi `python3 scripts/farm_assets.py` (xem CLAUDE.md), commit ảnh webp trong `anylearn_v2/public/farm`.

### Võ đài Leo (plan 23)

Menu "Giải trí" > "Vui học" > nút "Võ đài Leo". Người chơi trả lời trắc nghiệm để ra đòn: đúng là đánh, đúng liền 3/5/7/10 câu ra Đòn kép, Chưởng Leo, Bão sao, Tuyệt kỹ. Câu khó có nhiều giờ hơn và đánh mạnh hơn.

- **Bật / tắt**: cả game ở Vui học > "Mở dần từng game" (game `battle`: tất cả / tester / tắt). Từng chế độ ở tab Cài đặt > "Bật tắt": Đấu hạng, Hành trình, Đấu trực tiếp, Thách đấu bạn. Đấu trực tiếp và thách đấu bạn là **tương tác giữa người chơi** (liên quan giấy phép G1); tắt hai công tắc này là game chỉ còn đấu với quái, bóng và Leo máy.
- **Màn chơi**: 8 vùng (theo 8 hạng Leo rank), mỗi vùng 6 màn, màn 5 tinh anh, màn 6 trùm. Sửa tên quái, kỹ năng (sương mù, gió lốc, giáp đá, hồi máu), máu, số câu, sát thương mỗi lần quái đánh, năng lượng, bật / tắt; bấm "Lưu" ở dòng đó. Quái chỉ đánh khi người chơi trả lời sai, nên màn dễ hay khó chủ yếu do **máu quái so với số câu** và **sát thương so với 100 máu người chơi**. Cột "Người qua" cho biết bao nhiêu người đã qua màn: màn nào ít người qua bất thường thì giảm máu hoặc tăng số câu.
- **Cài đặt** (mỗi số có min / max): giây theo độ khó, sát thương gốc, thưởng nhanh, hệ số chuỗi và điểm cộng của từng chiêu; đấu hạng (năng lượng, máu, số câu, số ngày giữ bóng); Hành trình (máu người chơi, số vật phẩm 50:50 / thêm giờ mỗi màn, thông số kỹ năng trùm); hàng chờ và phòng; thưởng (Leo Xu mỗi trận thắng, số lần trong ngày, Leo Xu qua màn lần đầu, trùm, rương vùng, sticker khi hạ trùm); nhịp trận và chống gian lận (đúng dưới 1 giây = gắn cờ).
- **Đấu hạng** dùng chung sao Leo rank: thắng +1 sao (+2 nếu thắng tuyệt đối hoặc kết bằng Tuyệt kỹ), thua như một câu sai ở Leo rank (có khiên, có lá chắn hạng). Trận bị gắn cờ không tính sao, không nhận Leo Xu và không làm "bóng" cho người khác.
- **Số liệu**: người chơi, trận hôm nay / 7 ngày, trận trực tiếp và bạn bè, trận bị gắn cờ, Leo Xu phát 7 ngày; tab Thống kê cho tỉ lệ thắng theo chế độ (đấu với bóng / Leo máy nên quanh 50-60%).
- Ảnh và âm thanh: chạy `python3 scripts/battle_assets.py` (xem CLAUDE.md); chưa có ảnh thì game dùng hình Leo vẽ tạm, chưa có âm thanh thì im lặng.
