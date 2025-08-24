package com.sofka.msclientes.infrastructure.controller;

import com.sofka.msclientes.application.service.ClienteService;
import com.sofka.msclientes.domain.model.Cliente;
import com.sofka.msclientes.infrastructure.dto.ClienteDtos;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
  private final ClienteService service;
  public ClienteController(ClienteService service){this.service=service;}

  @PostMapping
  public ClienteDtos.Response create(@Valid @RequestBody ClienteDtos.CreateOrUpdate req){
    Cliente c = new Cliente(null, req.nombre, req.genero, req.edad, req.identificacion, req.direccion, req.telefono, req.clienteId, req.contrasena, req.estado);
    c = service.create(c);
    return toRes(c);
  }
  @PutMapping("/{id}")
  public ClienteDtos.Response update(@PathVariable Long id, @Valid @RequestBody ClienteDtos.CreateOrUpdate req){
    Cliente c = new Cliente(id, req.nombre, req.genero, req.edad, req.identificacion, req.direccion, req.telefono, req.clienteId, req.contrasena, req.estado);
    c = service.update(id, c);
    return toRes(c);
  }
  @GetMapping("/{id}")
  public ClienteDtos.Response get(@PathVariable Long id){ return toRes(service.get(id)); }
  @GetMapping
  public List<ClienteDtos.Response> list(){ return service.list().stream().map(this::toRes).toList(); }
  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id){ service.delete(id); }

  private ClienteDtos.Response toRes(Cliente c){
    ClienteDtos.Response r = new ClienteDtos.Response();
    r.id=c.getId(); r.nombre=c.getNombre(); r.genero=c.getGenero(); r.edad=c.getEdad(); r.identificacion=c.getIdentificacion();
    r.direccion=c.getDireccion(); r.telefono=c.getTelefono(); r.clienteId=c.getClienteId(); r.estado=c.isEstado();
    return r;
  }
}
