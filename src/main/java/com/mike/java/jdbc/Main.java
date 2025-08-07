package com.mike.java.jdbc;


import com.mike.java.jdbc.model.Product;
import com.mike.java.jdbc.repository.ProductRepositoryImpl;
import com.mike.java.jdbc.repository.Repository;
import com.mike.java.jdbc.util.ConnectionDatabase;

import java.sql.*;


public class Main {
    public static void main(String[] args) {

        try (Connection conn = ConnectionDatabase.getInstance()) {
            Repository<Product> repository = new ProductRepositoryImpl();

//            System.out.println("Ver todos los productos");
//            repository.getAll().forEach(System.out::println);

//            System.out.println("Obtener por id");
//            System.out.println(repository.getById(2L));

//            System.out.println("Crear nuevo producto");
//            Product product = new Product("Air Jordan 4 Cave Stone",215, new Date());
//            repository.save(product);

//            System.out.println("Editar producto");
//            Product product = new Product();
//            product.setId(4L);
//            product.setName("Air Jordan 4 Cave Stone");
//            product.setPrice(215);
//            repository.save(product);

//            System.out.println("Eliminar producto");
//            repository.delete(3L);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}