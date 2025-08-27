package ort.da.ejemplocliente.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.ejemplocliente.modelo.Cliente;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @GetMapping("/crear")
    public Cliente crearCliente(){
        Cliente cliente = new Cliente();
        return cliente;
    }

    @PostMapping("/crear")
    public Cliente crearCliente(@RequestBody Cliente cliente){
        return cliente;
    }
}
