# Bài tập 3 — Xây dựng pipeline CI/CD kết nối PostgreSQL

Tệp nộp bài là [.gitlab-ci.yml](.gitlab-ci.yml). Repo dùng mã nguồn Payment Service làm dự án Gradle mẫu để chạy thử cấu hình. Image `gradle:9.9.4-jdk21` khớp với Gradle Wrapper và toolchain Java 21 của dự án.

| Stage | Job | Kết quả |
| --- | --- | --- |
| `test` | `test_job` | Khởi chạy `postgres:14-alpine` với alias `postgres` và chạy `./gradlew test` |
| `build` | `build_job` | Chạy `./gradlew build -x test` sau khi stage test thành công và lưu `build/libs/*.jar` với `expire_in: 1 day` |

GitLab Runner truyền `POSTGRES_DB`, `POSTGRES_USER` và `POSTGRES_PASSWORD` vào service. Ứng dụng lấy URL JDBC và thông tin đăng nhập tương ứng từ `DB_URL`, `DB_USERNAME` và `DB_PASSWORD`. Các giá trị trong cấu hình chỉ dùng cho database tạm của CI.

[Integration test](src/test/java/com/quickbite/payment/PostgresIntegrationTests.java) xác nhận đang kết nối đúng database PostgreSQL, ghi một số tiền vào bảng tạm rồi đọc lại để kiểm tra. Job test bật bài kiểm thử này bằng `POSTGRES_INTEGRATION_TEST=true`. Khi chạy Gradle ngoài CI mà chưa cấu hình PostgreSQL, các test mặc định vẫn chạy và bài kiểm thử PostgreSQL được bỏ qua.

## Kết quả trên GitLab Runner

[Pipeline #3223823693](https://gitlab.com/pgtrung1997/gitlab-ci-bai-3/-/pipelines/3223823693) đã **Passed** trên nhánh `main` tại commit `6527c921`. GitLab hiển thị tổng thời gian **2 phút 37 giây**.

- [`test_job`](https://gitlab.com/pgtrung1997/gitlab-ci-bai-3/-/jobs/19153987737) đã chạy test với PostgreSQL và báo **Passed**.
- [`build_job`](https://gitlab.com/pgtrung1997/gitlab-ci-bai-3/-/jobs/19153987738) đã đóng gói JAR, tải lên `artifacts.zip` và báo **Passed**.

![Pipeline GitLab Passed với cả test_job và build_job](BAI-3-GitLab-Pipeline-Passed.png)

[Tài liệu GitLab về CI/CD YAML](https://docs.gitlab.com/ci/yaml/)
