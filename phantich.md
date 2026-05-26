# Phân tích logic lỗi

Số lượng không chính xác vì khi số lượng âm là lỗi nghiệp vụ mà lại
trả về exception throw new IllegalStateException() thay vì throw new IllegalArgumentException()

Trong phương thức `updateStock()` có 2 lỗi logic chính:

## 1. Sai loại Exception

```java
throw new IllegalStateException()
```

## 2. Chưa save số lượng vừa cập nhật

```java
productRepository.save(product)
```