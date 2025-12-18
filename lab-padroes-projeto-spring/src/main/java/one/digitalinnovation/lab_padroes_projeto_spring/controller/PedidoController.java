package one.digitalinnovation.lab_padroes_projeto_spring.controller;


import one.digitalinnovation.lab_padroes_projeto_spring.dto.PedidoRequestDTO;
import one.digitalinnovation.lab_padroes_projeto_spring.model.Pedido;
import one.digitalinnovation.lab_padroes_projeto_spring.service.PedidoService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    public Pedido criarPedido(@RequestBody PedidoRequestDTO dto){
        return pedidoService.criarPedido(
                dto.getProdutoId(),
                dto.getQuantidade(),
                dto.getTipoDesconto()

        );
    }
}
