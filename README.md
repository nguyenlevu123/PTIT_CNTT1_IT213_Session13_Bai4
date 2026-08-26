# BÀI 4: RESILIENT MULTI-SERVER FALLBACK & CIRCUIT BREAKER CHO MCP TOOLS

## 📌 1. Kiến Trúc Kháng Lỗi Multi-Server (`ResilientMcpToolService`)
- **Vấn đề**: Trong mô hình Multi-Server MCP Client, nếu một MCP Server quan trọng (như `postgresMcpClient`) bị sự cố ngắt kết nối hoặc crash, ứng dụng Spring Boot không được phép ném ngoại lệ làm hỏng phiên hội thoại của AI Agent.
- **Cơ chế Chuyển vùng (Fallback)**:
  1. Phát hiện sự cố gián đoạn kết nối tới Primary Server (`postgresMcpClient`).
  2. Tự động kích hoạt luồng Fallback chuyển tiếp câu lệnh tra cứu sang Secondary Server (`filesystemMcpClient`).
  3. Trả về kết quả từ bộ nhớ đệm tập tin cục bộ kèm thông báo `SUCCESS_VIA_FALLBACK`.
