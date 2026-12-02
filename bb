Ex 1:

1, 
- Vì khi chọn kiến trúc sẽ giúp cho statup:
 + Định hướng phát tiển: Giúp cho đội ngũ lập trình viên thống nhất được cách thức tổ chức xây dựng hệ thống
+ Tiết kiệm chi phí: Giúp hạn chế việc sửa đổi hoặc xây dựng lại hệ thống trong tương lai
+ Đảm bảo khả năng có thể statup mở rộng hệ thống: Giúp cho hệ thống đáp ứng khi số luongj người dùng và dữ liệu sẽ tăng lên
+ Dễ dàng bảo trì hệ thống: Giúp lập trình viên dễ dàng sửa lỗi, bộ sung và nâng cấp hệ thống
+ Đảm bảo hiệu năng: Giúp hệ thống xử lý dữ liệu một cách nhanh chóng và sử dụng tài nguyên hiệu quả
+ Đảm bảo tính bảo mật: Hỗ trợ xây dựng các cơ chế bảo vệ dữ liệu và kiểm soát truy cập
+ Hỗ trợ khi làm việc nhóm: Dễ dàng phân chia trách nhiệm giữa các thành viên
+ Giảm thiểu rủi ro: Hạn chế nguy cơ quá tải và gián đoạn hệ thống

2, 
- Monolitic (Kiến trúc nguyên khối) là kiến trúc trong đó toàn bộ các chức năng được xây dựng, đóng gói và triển khai trong 1 ứng dụng thống nhất
+ Ưu điểm: Dễ dàng phát triển, dễ triển khai, chi phí ban đầu thấp, phù hợp với các dự án nhỏ
+ Nhược điểm: Khó mở rộng độc lập từng chức năng, thường phải triển khai lại toàn bộ hệ thống khi cập nhật

- Microservices(Kiến trúc vi dịch vụ) là kiến trục chia hệ thống thành nhiều dịch vụ nhỏ, mỗi dịch vụ đảm bảo một nhóm nghiệp vụ và có thể triển khai đọc lập
 + Ưu điểm: Dễ dàng mở rộng từng dịch vụ, triển khai độc lập và có khả năng cô lập sự cố
+ Nhược điểm: Chi phí vận hành cao, khó quản lý giao tiếp và tính nhất quán giữa các dịch vụ

- Client-Server (Kiến túc khách chủ) là kiến trúc trong đó client gửi yêu cầu đến server. Server tiếp nhận, xử lý và tarar kết quả về Client
+ Ưu điểm: Quản lý dữ liệu tập trung, hỗ trợ nhiều thiết bị và dễ kiểm soát
+ Nhược điểm: Phụ thuộc và kết nối mạng và khả năng xử lý của Server

EX 02

1. So sánh Monolith và Microservices
Tiêu chí	Monolith	Microservices
Kiến trúc	Một ứng dụng thống nhất	Nhiều dịch vụ độc lập
Công nghệ	Thường dùng chung công nghệ	Có thể sử dụng nhiều công nghệ
Triển khai	Triển khai toàn bộ hệ thống	Triển khai từng dịch vụ
Mở rộng	Mở rộng toàn bộ ứng dụng	Mở rộng từng dịch vụ
Hiệu năng	Giao tiếp nội bộ nhanh	Phát sinh độ trễ mạng
Bảo trì	Khó khăn nếu mã nguồn quá lớn	Dễ bảo trì từng dịch vụ
Cơ sở dữ liệu	Thường sử dụng chung	Thường quản lý dữ liệu riêng
Tính nhất quán dữ liệu	Dễ đảm bảo	Khó đảm bảo
Kiểm thử	Đơn giản hơn	Phức tạp hơn
Chi phí vận hành	Thấp hơn	Cao hơn
Độ phức tạp	Thấp	Cao
2. Ưu điểm của Microservices
Technology Independence: Mỗi dịch vụ có thể sử dụng ngôn ngữ lập trình và công nghệ khác nhau.
Scalability: Có thể mở rộng từng dịch vụ mà không cần mở rộng toàn bộ hệ thống.
Independent Deployment: Cho phép cập nhật và triển khai từng dịch vụ độc lập.
Maintainability: Dễ sửa lỗi và bảo trì trong phạm vi từng dịch vụ.
Fault Isolation: Có khả năng cô lập sự cố nếu được thiết kế tốt.
Team Independence: Nhiều nhóm lập trình có thể phát triển song song.
Extensibility: Dễ dàng bổ sung dịch vụ và chức năng mới.

3. Nhược điểm và thách thức của Microservices
Network Latency: Phát sinh độ trễ khi các dịch vụ giao tiếp qua mạng.
Data Consistency: Khó đảm bảo tính nhất quán dữ liệu giữa các dịch vụ.
Operational Complexity: Việc triển khai, giám sát và vận hành trở nên phức tạp.
Debugging Complexity: Khó tìm kiếm nguyên nhân lỗi khi liên quan đến nhiều dịch vụ.
Testing Complexity: Kiểm thử tích hợp giữa các dịch vụ khó khăn hơn.
Security: Phải bảo mật nhiều API và kết nối giữa các dịch vụ.
Cascading Failure: Một dịch vụ gặp lỗi có thể gây lỗi dây chuyền.
Higher Cost: Tăng chi phí hạ tầng, nhân sự và vận hành.
4. Bài toán đánh đổi (Trade-off)
Lợi ích đạt được	Sự đánh đổi
Độc lập công nghệ	Khó quản lý nhiều công nghệ
Mở rộng linh hoạt	Tăng độ phức tạp của hạ tầng
Triển khai độc lập	Khó quản lý phiên bản API
Cô lập sự cố	Cần cơ chế chịu lỗi
Dữ liệu độc lập	Khó đảm bảo tính nhất quán
Phát triển song song	Tăng độ phức tạp khi tích hợp
Dễ bảo trì từng dịch vụ	Khó quản lý toàn bộ hệ thống
.
Ex 03

1. Khái niệm Domain-Driven Design (DDD)
Domain-Driven Design (DDD) là phương pháp thiết kế phần mềm lấy nghiệp vụ doanh nghiệp làm trung tâm, tập trung vào việc hiểu và mô hình hóa các quy tắc nghiệp vụ thay vì chỉ tập trung vào công nghệ, cơ sở dữ liệu hoặc giao diện.
Mục tiêu của DDD là giúp mã nguồn phản ánh chính xác nghiệp vụ thực tế, giảm độ phức tạp và nâng cao khả năng bảo trì hệ thống.
2. Ưu điểm của DDD
Ưu điểm	Giải thích
Business Alignment	Mã nguồn phản ánh đúng yêu cầu và quy tắc nghiệp vụ của doanh nghiệp.
Ubiquitous Language	Sử dụng ngôn ngữ chung giữa lập trình viên, chuyên gia nghiệp vụ và khách hàng, giúp hạn chế hiểu sai yêu cầu.
Separation of Concerns	Phân chia rõ ràng trách nhiệm giữa các thành phần.
Bounded Context	Xác định ranh giới nghiệp vụ, hạn chế sự phụ thuộc giữa các Domain.
Maintainability	Giúp mã nguồn dễ đọc, sửa lỗi và bảo trì.
Extensibility	Dễ dàng bổ sung hoặc thay đổi nghiệp vụ.
Testability	Dễ dàng kiểm thử các quy tắc nghiệp vụ độc lập.
Low Coupling	Giảm sự phụ thuộc giữa các thành phần.
High Cohesion	Tập trung các dữ liệu và hành vi có liên quan vào cùng một mô hình nghiệp vụ.
Core Domain	Tập trung nguồn lực phát triển vào những nghiệp vụ mang lại giá trị cốt lõi cho doanh nghiệp.
3. Nhược điểm và khó khăn của DDD
Nhược điểm	Giải thích
High Learning Curve	Đường cong học tập cao, yêu cầu lập trình viên hiểu nhiều khái niệm và nguyên tắc thiết kế.
Time Consuming	Tốn thời gian phân tích, thảo luận và mô hình hóa nghiệp vụ.
Domain Expert Dependency	Cần sự tham gia thường xuyên của chuyên gia nghiệp vụ.
Initial Cost	Chi phí phân tích và thiết kế ban đầu có thể cao.
Design Complexity	Việc xác định Domain, Subdomain và Bounded Context không đơn giản.
Overengineering	Có thể làm hệ thống trở nên phức tạp không cần thiết nếu áp dụng cho dự án nhỏ.
Refactoring Difficulty	Khó chuyển đổi hệ thống cũ có mã nguồn phụ thuộc chồng chéo sang DDD.
Team Collaboration	Yêu cầu sự phối hợp chặt chẽ giữa các thành viên trong dự án.
Model Maintenance	Phải thường xuyên cập nhật mô hình khi nghiệp vụ thay đổi.
4. Các khái niệm quan trọng trong DDD
Khái niệm	Ý nghĩa
Domain	Lĩnh vực nghiệp vụ mà phần mềm cần giải quyết.
Subdomain	Một nhóm nghiệp vụ nhỏ thuộc Domain.
Core Domain	Nghiệp vụ cốt lõi tạo ra giá trị và lợi thế cạnh tranh.
Ubiquitous Language	Ngôn ngữ chung giữa đội ngũ phát triển và chuyên gia nghiệp vụ.
Bounded Context	Ranh giới mà trong đó một mô hình nghiệp vụ có ý nghĩa nhất quán.
Entity	Đối tượng nghiệp vụ có định danh riêng.
Value Object	Đối tượng được xác định bằng giá trị thay vì định danh.
Aggregate	Nhóm các đối tượng nghiệp vụ được quản lý như một đơn vị nhất quán.
Repository	Thành phần cung cấp khả năng truy xuất và lưu trữ các đối tượng nghiệp vụ.
Domain Service	Thành phần xử lý nghiệp vụ không phù hợp để đặt trong một Entity hoặc Value Object.
Domain Event	Sự kiện ghi nhận một thay đổi có ý nghĩa trong nghiệp vụ.
5. Khi nào nên áp dụng DDD?
Nên áp dụng DDD	Không cần áp dụng DDD đầy đủ
Hệ thống có nghiệp vụ phức tạp	Dự án nhỏ, nghiệp vụ đơn giản
Nhiều quy tắc nghiệp vụ	Ứng dụng chỉ thực hiện CRUD
Dự án phát triển lâu dài	Dự án thử nghiệm ngắn hạn
Nghiệp vụ thường xuyên thay đổi	Yêu cầu đơn giản, ổn định
Có chuyên gia nghiệp vụ hỗ trợ	Nguồn lực phân tích hạn chế
Hệ thống khó bảo trì do thiếu ranh giới nghiệp vụ	Hệ thống có cấu trúc đơn giản, dễ quản lý
6. Đề xuất giải pháp cho Team Leader
Đối với hệ thống đang gặp tình trạng Big Ball of Mud, nên áp dụng DDD từng bước:
Phân tích và xác định nghiệp vụ cốt lõi.
Xây dựng ngôn ngữ chung (Ubiquitous Language).
Phân chia các Subdomain và xác định Bounded Context.
Tách logic nghiệp vụ khỏi giao diện và cơ sở dữ liệu.
Cải tiến mã nguồn từng phần thay vì viết lại toàn bộ hệ thống.
Xây dựng các bài kiểm thử nghiệp vụ.
Thường xuyên trao đổi với chuyên gia nghiệp vụ.
Ex04
1. Xác định các module nghiệp vụ chính
Áp dụng phương pháp Top-down, phân chia Shopee dựa trên các khả năng kinh doanh chính, thay vì phân chia theo công nghệ hoặc cơ sở dữ liệu.
STT	Module (Service)	Trách nhiệm nghiệp vụ
1	User Management Service	Quản lý tài khoản, đăng ký, đăng nhập, thông tin cá nhân và phân quyền người dùng.
2	Seller Management Service	Quản lý người bán, thông tin cửa hàng và hoạt động kinh doanh của cửa hàng.
3	Product Management Service	Quản lý sản phẩm, danh mục, hình ảnh, mô tả và giá bán sản phẩm.
4	Inventory Service	Quản lý số lượng hàng tồn kho, giữ hàng và cập nhật số lượng hàng còn lại.
5	Shopping Cart Service	Quản lý giỏ hàng, thêm, xóa và thay đổi số lượng sản phẩm dự kiến mua.
6	Order Management Service	Tạo đơn hàng, tính tổng tiền, hủy đơn và quản lý trạng thái đơn hàng.
7	Payment Service	Xử lý thanh toán, xác nhận giao dịch và thực hiện hoàn tiền.
8	Shipping Service	Quản lý vận chuyển, tính phí giao hàng và theo dõi trạng thái giao hàng.
9	Promotion Service	Quản lý mã giảm giá, chương trình khuyến mãi và điều kiện áp dụng ưu đãi.
10	Review Service	Quản lý đánh giá, nhận xét và xếp hạng sản phẩm.
11	Notification Service	Gửi thông báo về đơn hàng, thanh toán, vận chuyển và khuyến mãi.
12	Customer Support Service	Tiếp nhận khiếu nại, hỗ trợ khách hàng và xử lý yêu cầu đổi trả.
2. Đảm bảo các module không chồng chéo chức năng
Module	Chịu trách nhiệm	Không chịu trách nhiệm
User	Quản lý tài khoản	Quản lý cửa hàng
Seller	Quản lý cửa hàng	Cập nhật tồn kho
Product	Quản lý thông tin và giá sản phẩm	Quản lý số lượng tồn kho
Inventory	Quản lý tồn kho	Thay đổi giá sản phẩm
Shopping Cart	Quản lý sản phẩm dự kiến mua	Xác nhận đơn hàng
Order	Quản lý đơn hàng và tính tổng tiền	Xử lý giao dịch thanh toán
Payment	Xử lý thanh toán và hoàn tiền	Tính tổng tiền đơn hàng
Shipping	Quản lý vận chuyển	Xử lý thanh toán
Promotion	Xác định ưu đãi và mức giảm giá	Thay đổi giá gốc sản phẩm
Review	Quản lý đánh giá	Chỉnh sửa thông tin sản phẩm
Notification	Gửi thông báo	Thay đổi trạng thái đơn hàng
Customer Support	Xử lý khiếu nại và yêu cầu đổi trả	Trực tiếp thực hiện giao dịch hoàn tiền


Ex05
1. Core Domain – Nghiệp vụ cốt lõi
Là những nghiệp vụ tạo ra giá trị kinh doanh, lợi thế cạnh tranh và sự khác biệt của Shopee so với các nền tảng thương mại điện tử khác.
STT	Module (Service)	Lý do phân loại
1	Search Service	Tìm kiếm và xếp hạng sản phẩm phù hợp với nhu cầu khách hàng.
2	Recommendation Service	Cá nhân hóa và đề xuất sản phẩm dựa trên hành vi mua sắm.
3	Promotion Service	Quản lý Flash Sale, Voucher, Freeship và các chiến dịch khuyến mãi.
4	Order Management Service	Quản lý quy trình mua bán giữa người mua và nhiều nhà bán hàng trên sàn.
5	Seller Management Service	Phát triển hệ sinh thái người bán, quản lý chất lượng và hiệu quả kinh doanh của cửa hàng.
Mức độ ưu tiên: Cao nhất. Cần tập trung đầu tư nhân lực, công nghệ và tự phát triển các logic nghiệp vụ tạo lợi thế cạnh tranh.
2. Supporting Domain – Nghiệp vụ hỗ trợ
Là những nghiệp vụ cần thiết để hỗ trợ Core Domain hoạt động hiệu quả nhưng không trực tiếp tạo ra lợi thế cạnh tranh chính.
STT	Module (Service)	Lý do phân loại
1	Product Management Service	Quản lý thông tin, danh mục và giá bán sản phẩm.
2	Inventory Service	Quản lý số lượng hàng tồn kho và tình trạng hàng hóa.
3	Shopping Cart Service	Quản lý giỏ hàng trước khi khách hàng đặt mua.
4	Payment Service	Hỗ trợ thanh toán, xác nhận giao dịch và hoàn tiền.
5	Shipping Service	Quản lý vận chuyển, giao nhận và theo dõi đơn hàng.
6	Review Service	Quản lý đánh giá và nhận xét sản phẩm.
7	Customer Support Service	Hỗ trợ khách hàng, giải quyết khiếu nại và yêu cầu đổi trả.
Mức độ ưu tiên: Trung bình đến cao. Cần phát triển phù hợp với nghiệp vụ của hệ thống nhưng có thể tận dụng các giải pháp có sẵn.
3. Generic Domain – Nghiệp vụ phổ thông
Là những nghiệp vụ phổ biến mà nhiều hệ thống phần mềm đều có, không tạo ra sự khác biệt đáng kể cho doanh nghiệp.
STT	Module (Service)	Lý do phân loại
1	Authentication Service	Xử lý đăng nhập, xác thực và cấp quyền truy cập.
2	User Management Service	Quản lý thông tin tài khoản người dùng cơ bản.
3	Notification Service	Gửi thông báo qua Email, SMS và Push Notification.
4	File Storage Service	Lưu trữ hình ảnh, video và tài liệu.
5	Logging Service	Ghi nhật ký hoạt động và lỗi hệ thống.
Mức độ ưu tiên đầu tư phát triển riêng: Thấp hơn Core Domain. Có thể sử dụng thư viện, dịch vụ bên thứ ba hoặc giải pháp có sẵn để tiết kiệm thời gian và chi phí. Logging và File Storage chính xác hơn là các năng lực kỹ thuật dùng chung.
4. Bảng so sánh tổng hợp
Tiêu chí	Core Domain	Supporting Domain	Generic Domain
Vai trò	Tạo lợi thế cạnh tranh	Hỗ trợ nghiệp vụ chính	Cung cấp chức năng phổ thông
Giá trị chiến lược	Cao	Trung bình	Thấp
Tính đặc thù	Cao	Trung bình	Thấp
Ưu tiên đầu tư riêng	Cao nhất	Trung bình đến cao	Thấp hơn
Giải pháp	Ưu tiên tự phát triển	Tự phát triển hoặc tích hợp	Ưu tiên giải pháp có sẵn
Ví dụ	Search, Recommendation	Inventory, Shipping	Authentication, Notification


Ex06
1. Cách 1 – Phân tách theo Business Capability
Phân chia module dựa trên các chức năng kinh doanh chính của TikTok.
STT	Module (Service)	Trách nhiệm
1	User Service	Quản lý tài khoản và hồ sơ người dùng.
2	Video Service	Quản lý đăng tải, chỉnh sửa và phát video.
3	Recommendation Service	Đề xuất video phù hợp với sở thích người dùng.
4	Interaction Service	Quản lý lượt thích, bình luận và chia sẻ.
5	Social Service	Quản lý quan hệ theo dõi giữa người dùng.
6	Advertising Service	Quản lý quảng cáo và doanh thu quảng cáo.
7	Livestream Service	Quản lý hoạt động phát trực tiếp.
8	Search Service	Tìm kiếm video, người dùng và hashtag.
9	Payment Service	Quản lý thanh toán và giao dịch trực tuyến.
10	Notification Service	Quản lý và gửi thông báo.
11	Content Moderation Service	Kiểm duyệt nội dung vi phạm.
12	Analytics Service	Thống kê và phân tích dữ liệu người dùng.
2. Cách 2 – Phân tách theo Sub-domain
2.1. Core Domain – Nghiệp vụ cốt lõi
Module	Trách nhiệm
For You Algorithm	Cá nhân hóa bảng tin video.
Recommendation Engine	Đề xuất nội dung theo sở thích.
Content Ranking	Xếp hạng mức độ phù hợp của video.
Trend Detection	Phát hiện các xu hướng thịnh hành.
User Behavior Analysis	Phân tích hành vi người dùng.
Advertising Optimization	Tối ưu hóa phân phối quảng cáo.
Đặc điểm: Tạo lợi thế cạnh tranh, cần ưu tiên đầu tư và tự phát triển.
2.2. Supporting Domain – Nghiệp vụ hỗ trợ
Module	Trách nhiệm
Video Management	Quản lý thông tin và vòng đời video.
Comment Management	Quản lý bình luận.
Like Management	Quản lý lượt thích.
Follow Management	Quản lý lượt theo dõi.
Livestream Management	Quản lý phát trực tiếp.
Content Moderation	Kiểm duyệt nội dung.
Campaign Management	Quản lý chiến dịch quảng cáo.
Content Search	Tìm kiếm nội dung.
Đặc điểm: Hỗ trợ nghiệp vụ cốt lõi nhưng không phải lợi thế cạnh tranh chính trong phương án thiết kế này.
2.3. Generic Domain – Nghiệp vụ phổ thông
Module	Trách nhiệm
Authentication	Xác thực người dùng.
Authorization	Phân quyền truy cập.
Video Transcoding	Chuyển đổi định dạng và độ phân giải video.
File Storage	Lưu trữ video và hình ảnh.
Notification	Gửi thông báo.
Payment Processing	Xử lý giao dịch thanh toán thông thường.
Đặc điểm: Có thể sử dụng thư viện, công nghệ có sẵn hoặc dịch vụ bên thứ ba.
3. So sánh hai phương pháp
Tiêu chí	Business Capability	Sub-domain
Cách phân chia	Theo chức năng kinh doanh	Theo tính chất và giá trị nghiệp vụ
Mục tiêu	Phân chia module	Xác định ranh giới và giá trị nghiệp vụ
Tốc độ phát triển ban đầu	Thường nhanh hơn	Cần thêm thời gian phân tích
Độ phức tạp	Thấp hơn	Cao hơn
Phân bổ nhân lực	Theo chức năng	Ưu tiên nghiệp vụ cốt lõi
Khả năng phát triển lâu dài	Tốt nếu ranh giới rõ ràng	Tốt với nghiệp vụ phức tạp
4. Cách chia nào giúp Team phát triển nhanh hơn?
Business Capability giúp Team phát triển nhanh hơn trong giai đoạn đầu vì dễ phân chia chức năng, giao nhiệm vụ và triển khai song song.
Sub-domain mang lại lợi ích lâu dài vì giúp Team tập trung vào nghiệp vụ cốt lõi, giảm chồng chéo trách nhiệm và tối ưu nguồn lực.
Đối với TikTok, nên kết hợp cả hai phương pháp: sử dụng Business Capability để phân chia module và Sub-domain để xác định mức độ ưu tiên đầu tư. Các dịch vụ có lượng dữ liệu lớn như Video và Recommendation cần được thiết kế để có thể mở rộng độc lập.
