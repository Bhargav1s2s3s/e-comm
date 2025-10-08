package com.backendlearning.backend_Learning.services;

import com.backendlearning.backend_Learning.model.Product;
import com.backendlearning.backend_Learning.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class productService {

    @Autowired
    ProductRepo proRepo;


    public List<Product> getAll() {
        return proRepo.findAll();
    }

    public Product getProductbyId(Long id) {
        return proRepo.findById(id).get();
    }

    public Product addProduct(Product produ, MultipartFile imageFile) throws IOException {
        produ.setImageName(imageFile.getOriginalFilename());
        produ.setImageType(imageFile.getContentType());
        produ.setImageDate(imageFile.getBytes());
        return proRepo.save(produ);

    }

    public Product updateProduct(long id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageDate(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());

        return proRepo.save(product);
    }

    public void deleteProduct(long id) {
        proRepo.deleteById(id);
    }

    public List<Product> searchProducts(String keyWord) {
        return proRepo.searchProduct(keyWord);
    }
}
