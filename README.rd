Phần 1:
Input:
productId
userId
quantity (thường = 1 trong flash sale)

Output
Thành công: tạo Order + trừ kho
Thất bại:“Hết hàng”, “Vui lòng thử lại”

Giải pháp cho việc bán lố:
Sử dụng @Version để Optimistic Lock, thêm
@Version
private int version;
vào entity
-> mỗi lần update, version tăng khiến thread sau sẽ không tìm thấy version sau khi thread trước update thành công vì verion đã thay đổi

Luồng:
Begin transaction
Load Product
Check stock > 0 ?
- NO -> throw "Hết hàng"
- YES -> Giảm stock -> Tạo Order -> COMMIT
Nếu lỗi -> ROLLBACK
