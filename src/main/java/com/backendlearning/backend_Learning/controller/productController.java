package com.backendlearning.backend_Learning.controller;

import com.backendlearning.backend_Learning.model.Product;
import com.backendlearning.backend_Learning.services.productService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {

    @Autowired
    productService service;

    // we need an object mapper to map the json string
    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {

        Product prod = service.getProductbyId(id);

        if(prod != null) {
            return new ResponseEntity<>(prod,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

//    @PostMapping("/product")
//    public ResponseEntity<?> addProduct(@RequestPart Product produc, @RequestPart MultipartFile imageFile) {
//        System.out.println("product : "+produc);
//        System.out.println("image : "+imageFile);
//        try {
//            Product pr = service.addProduct(produc,imageFile);
//            return new ResponseEntity<>(pr,HttpStatus.CREATED);
//
//        }
//        catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") String productJson, @RequestPart("imageFile") MultipartFile imageFile) {

        try {
            // Convert JSON string to Product object
            Product product = objectMapper.readValue(productJson, Product.class);
            Product pr = service.addProduct(product, imageFile);
            return new ResponseEntity<>(pr, HttpStatus.CREATED);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error parsing product data", HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable long productId) {
        Product product = service.getProductbyId(productId);
        byte[] byImage = product.getImageDate();

        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(byImage);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable long id ,
                                                @RequestPart Product product,
                                                @RequestPart MultipartFile imageFile) throws IOException {

        Product pro = service.updateProduct(id,product,imageFile);
        if(pro != null) {
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> delectProduct(@PathVariable long id) {
        Product pro = service.getProductbyId(id);
        if(pro != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Delected",HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Product not Found",HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String Keyword) {
        List<Product> products = service.searchProducts(Keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);

    }
}
