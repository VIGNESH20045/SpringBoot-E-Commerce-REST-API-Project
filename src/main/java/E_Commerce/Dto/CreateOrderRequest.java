package E_Commerce.Dto;

import java.util.List;

import E_Commerce.Order.OrderItem;

public class CreateOrderRequest {
   private List<OrderItemDto> orderItems;

	public List<OrderItemDto> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItemDto> orderItems) {
		this.orderItems = orderItems;
	}
}
