package org.example.clienteservice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private Map<Long, Cliente> db =  new HashMap<>();
    private Long idCounter = 1L;

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        cliente.setId(idCounter++);
        db.put(cliente.getId(), cliente);
        return cliente;
    }
}
