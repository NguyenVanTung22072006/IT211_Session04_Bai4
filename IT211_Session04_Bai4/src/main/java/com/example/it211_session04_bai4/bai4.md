# Phần 1 – Phân tích lỗi

```java id="9u4x7p"
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```

## Lỗi 1: Dùng sai HTTP Method

Đang cập nhật sản phẩm nhưng lại dùng:

```java id="8m1r2k"
@PostMapping
```

`POST` dùng để tạo mới dữ liệu.
Cập nhật dữ liệu phải dùng:

```java id="x5n9qd"
@PutMapping
```

---

## Lỗi 2: Không xử lý trường hợp ID không tồn tại

Method chỉ cập nhật trực tiếp mà không kiểm tra `productId` có tồn tại hay không.

Điều này có thể:

* Gây lỗi dữ liệu.
* Hoặc cập nhật sai thông tin.

Theo yêu cầu nghiệp vụ:

* Nếu `productId` không tồn tại phải trả về lỗi phù hợp (`404 Not Found`).
