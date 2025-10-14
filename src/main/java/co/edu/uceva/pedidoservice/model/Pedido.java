package co.edu.uceva.pedidoservice.model;

import co.edu.uceva.pedidoservice.dto.ProductoDTO;

public record Pedido(String id, ProductoDTO producto, int cantidad) {
}
