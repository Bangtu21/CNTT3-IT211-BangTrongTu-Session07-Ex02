Việc chỉ in log trong @Before Advice không thể ngăn chặn phương thức gốc thực thi tại vì:
    - @Before Advice chỉ được dùng để thực hiện logic trước khi method gốc chạy tuy nhiên nếu
trong @Before chỉ dùng để in cảnh báo mà không chặn đứt luồng chạy thì chương trình chỉ đơn giản
là in thông báo ra và tiếp tục thực thi method gốc do không có Exeption nào được ném ra nên luồng
chương trình không bị gián đoạn