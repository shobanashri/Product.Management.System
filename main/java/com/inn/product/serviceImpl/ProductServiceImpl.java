package com.inn.product.serviceImpl;

import com.inn.product.POJO.Product;
import com.inn.product.dao.ProductDao;
import com.inn.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductDao productDao;

    @Override
    public ResponseEntity<String> addNewProduct(Map<String, String> requestMap) {
        try {
            if (validateAddNewProduct(requestMap, false)) {
                productDao.save(getProductFromMap(requestMap, false));
                return new ResponseEntity<String>("{\"message\":\"" + "Product Added Successfully." + "\" }", HttpStatus.OK);

            } else {
                return new ResponseEntity<String>("{\"message\":\"" + "Invalid data." + "\" }", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new ResponseEntity<String>("{\"message\":\"" + "Something Went Wrong at Product Service Impl." + "\" }", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private boolean validateAddNewProduct(Map<String, String> requestMap, Boolean validateId) {
        if (requestMap.containsKey("name") && requestMap.containsKey("price") && requestMap.containsKey("description")) {
            if (validateId && requestMap.containsKey("productId")) {
                return true;
            } else if (!validateId) {
                return true;
            }
        }
        return false;
    }

    private Product getProductFromMap(Map<String, String> requestMap, Boolean isAdd) {
        Product product = new Product();
        if (isAdd) {
            product.setId(Integer.parseInt(requestMap.get("productId")));
        }
        product.setName(requestMap.get("name"));
        product.setPrice(Float.parseFloat(requestMap.get("price")));
        product.setDescription(requestMap.get("description"));
        return product;
    }

    @Override
    public ResponseEntity<List<Product>> getAllProduct() {
        try {
            return new ResponseEntity<List<Product>>(productDao.findAll(), HttpStatus.OK);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new ResponseEntity<List<Product>>(new ArrayList<Product>(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    public ResponseEntity<String> updateProduct(Map<String, String> requestMap) {
        try {
            if (validateAddNewProduct(requestMap, true)) {
                Optional optional = productDao.findById(Integer.parseInt(requestMap.get("productId")));
                if (!optional.isEmpty()) {
                    productDao.save(getProductFromMap(requestMap, true));
                    return new ResponseEntity<String>("{\"message\":\"" + "Product Updated Successfully." + "\" }", HttpStatus.OK);
                } else {
                    return new ResponseEntity<String>("{\"message\":\"" + "You are trying to update the Product which doesn't exists." + "\" }", HttpStatus.BAD_REQUEST);
                }
            } else {
                return new ResponseEntity<String>("{\"message\":\"" + "Invalid Data." + "\" }", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new ResponseEntity<String>("{\"message\":\"" + "Something Went Wrong at Product Service Impl." + "\" }", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    public ResponseEntity<String> deleteProduct(int productId) {
        try {
            if (productId >= 0) {
                Optional<Product> optional = productDao.findById(productId);
                if (optional.isPresent()) {
                    productDao.deleteById(productId);
                    return new ResponseEntity<String>("{\"message\":\"" + "Product Deleted Successfully." + "\" }", HttpStatus.OK);
                } else {
                    return new ResponseEntity<String>("{\"message\":\"" + "You are trying to Deleting the Product doesn't exists." + "\"}", HttpStatus.NOT_FOUND);
                }

            } else {
                return new ResponseEntity<String>("{\"message\":\"" + "Invalid Product Id." + "\" }", HttpStatus.BAD_REQUEST);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new ResponseEntity<String>("{\"message\":\"" + "Something Went Wrong." + "\" }", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
