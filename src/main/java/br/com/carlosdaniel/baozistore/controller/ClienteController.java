package br.com.carlosdaniel.baozistore.controller;
import br.com.carlosdaniel.baozistore.model.Cliente;
import br.com.carlosdaniel.baozistore.repository.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteRepository repository;
 public ClienteController(ClienteRepository repository){this.repository=repository;}
 @PostMapping public ResponseEntity<Cliente> criar(@RequestBody Cliente obj){
  Cliente salvo=repository.save(obj);
  return ResponseEntity.created(URI.create("/api/clientes/"+salvo.getId())).body(salvo);
 }
 @GetMapping public List<Cliente> listar(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Cliente> buscar(@PathVariable Long id){
  return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
