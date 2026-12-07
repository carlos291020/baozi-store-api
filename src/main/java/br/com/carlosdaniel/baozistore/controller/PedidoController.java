package br.com.carlosdaniel.baozistore.controller;
import br.com.carlosdaniel.baozistore.model.Pedido;
import br.com.carlosdaniel.baozistore.repository.PedidoRepository;
import br.com.carlosdaniel.baozistore.repository.ClienteRepository;
import br.com.carlosdaniel.baozistore.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoRepository repository;
 private final ClienteRepository clientes;
 private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository r, ClienteRepository c, ProdutoRepository p){repository=r;clientes=c;produtos=p;}
 @PostMapping public ResponseEntity<?> criar(@RequestBody Pedido pedido){
  if(pedido.getQuantidade()==null || pedido.getQuantidade()<=0)
   return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
  if(!clientes.existsById(pedido.getClienteId())) return ResponseEntity.badRequest().body("Cliente não encontrado.");
  if(!produtos.existsById(pedido.getProdutoId())) return ResponseEntity.badRequest().body("Produto não encontrado.");
  Pedido salvo=repository.save(pedido);
  return ResponseEntity.created(URI.create("/api/pedidos/"+salvo.getId())).body(salvo);
 }
 @GetMapping public List<Pedido> listar(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Pedido> buscar(@PathVariable Long id){
  return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){
  if(!repository.existsById(id)) return ResponseEntity.notFound().build();
  repository.deleteById(id); return ResponseEntity.noContent().build();
 }
}
