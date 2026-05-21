package spring_boot.session07ex02.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public void addProduct(){
        System.out.println("Thêm sản phẩm thành công");
    }
}
