package com.techlab.productosapi.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {
    public List<String> obtenerProductos() {
        return Arrays.asList("Notebook", "Mouse", "Teclado");
    }
}
