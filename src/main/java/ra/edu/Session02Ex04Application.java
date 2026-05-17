package ra.edu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session02Ex04Application {

    public static void main(String[] args) {
        SpringApplication.run(Session02Ex04Application.class, args);
    }

    /*
    ===========================================================
    PHÂN TÍCH SOAP VÀ REST
    ===========================================================

    1. SOAP
    - Bảo mật cao với WS-Security
    - Hỗ trợ transaction mạnh
    - Phù hợp hệ thống ngân hàng và enterprise
    - Nhược điểm: XML nặng, hiệu suất chậm hơn REST

    2. REST
    - Nhanh và nhẹ nhờ JSON
    - Dễ phát triển và mở rộng
    - Phù hợp microservices, mobile và web
    - Nhược điểm: transaction và security không mạnh bằng SOAP

    ===========================================================
    ĐỀ XUẤT KIẾN TRÚC
    ===========================================================

    - Legacy Core Banking:
        -> Sử dụng SOAP
        Vì cần bảo mật cao và transaction mạnh.

    - Microservices mới:
        -> Sử dụng REST
        Vì cần hiệu suất cao, dễ scale và phát triển nhanh.

    ===========================================================
    GLOSSARY
    ===========================================================

    SOAP:
    Protocol Web Service dùng XML.

    REST:
    Kiến trúc Web Service dùng HTTP và JSON.

    JSON:
    Định dạng dữ liệu nhẹ cho REST API.

    XML:
    Định dạng dữ liệu có cấu trúc cho SOAP.

    Stateless:
    Server không lưu trạng thái client.

    WS-Security:
    Chuẩn bảo mật của SOAP.
    */
}