package ecommerce.order.models;

import java.util.List;

public class ViewOrdersModel {
    private OrderModel orderModel;
    private List<OrderItemModel> orderItemModels;
    public OrderModel getOrderModel() { return orderModel; }
    public void setOrderModel(OrderModel orderModel) { this.orderModel = orderModel; }
    public List<OrderItemModel> getOrderItemModels() { return orderItemModels; }
    public void setOrderItemModels(List<OrderItemModel> orderItemModels) { this.orderItemModels = orderItemModels; }
}
