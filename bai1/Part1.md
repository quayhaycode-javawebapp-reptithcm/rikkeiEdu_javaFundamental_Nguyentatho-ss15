 Phần 1 - Phân tích logic

Dựa trên yêu cầu nghiệp vụ, phương thức `findByCategoryAndPriceLessThan` hiện tại đang mắc 2 lỗi logic nghiêm trọng:

1.  Sai toán tử so sánh giá:
    Vấn đề: Từ khóa `LessThan` tương ứng với toán tử `<`.
    Hệ quả: Các sản phẩm có giá bằng chính xác mức giá khách hàng nhập (`maxPrice`) sẽ bị loại bỏ khỏi kết quả, dẫn đến 
thiếu sót dữ liệu. Theo nghiệp vụ, chúng ta cần dùng toán tử $\le$.

2.  Thiếu điều kiện tồn kho (Stock Quantity):
    Vấn đề: Phương thức hoàn toàn bỏ qua thuộc tính `stockQuantity`.
    Hệ quả: Hệ thống hiển thị cả các sản phẩm đã hết hàng (`stockQuantity = 0`), vi phạm quy tắc bắt buộc "phải còn hàng
trong kho".

 Ví dụ dữ liệu (Test Case) chứng minh sai sót:
Giả sử hệ thống có các sản phẩm sau:

| Tên sản phẩm | Danh mục (Category) | Giá (Price) | Tồn kho (stockQuantity) |
| :--- | :--- | :--- | :--- |
| **iPhone 11** | Điện thoại | 10.000.000 | 5 |
| **Galaxy S10** | Điện thoại | 8.000.000 | 0 |

Tham số đầu vào:** `category = "Điện thoại"`, `maxPrice = 10.000.000`
Kết quả mong muốn:** Trả về **iPhone 11** (vì giá $\le$ 10tr và còn hàng). Không trả về Galaxy S10.
Kết quả từ code cũ:** * **Loại bỏ iPhone 11** vì `10.000.000 < 10.000.000` là Sai.
Trả về Galaxy S10** vì `8.000.000 < 10.000.000` là Đúng (mặc dù đã hết hàng). 
Kết luận:** Code cũ trả về kết quả ngược hoàn toàn với mong đợi của người dùng.

