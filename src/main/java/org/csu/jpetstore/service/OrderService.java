package org.csu.jpetstore.service;

import org.csu.jpetstore.domain.Item;
import org.csu.jpetstore.domain.Order;
import org.csu.jpetstore.domain.Sequence;
import org.csu.jpetstore.persistence.ItemMapper;
import org.csu.jpetstore.persistence.LineItemMapper;
import org.csu.jpetstore.persistence.OrderMapper;
import org.csu.jpetstore.persistence.SequenceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private ItemMapper itemMapper;
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private LineItemMapper lineItemMapper;
    @Autowired
    private SequenceMapper sequenceMapper;
    /**
            * Gets the order.
   *
           * @param orderId
   *          the order id
   *
           * @return the order
   */
//    @Transactional
//    public Order getOrder(int orderId) {
//        Order order = orderMapper.getOrder(orderId);
//        order.setLineItems(lineItemMapper.getLineItemsByOrderId(orderId));
//
//        order.getLineItems().forEach(lineItem -> {
//            Item item = itemMapper.getItem(lineItem.getItemId());
//            item.setQuantity(itemMapper.getInventoryQuantity(lineItem.getItemId()));
//            lineItem.setItem(item);
//        });
//
//        return order;
//    }

    /**
     * Gets the orders by username.
     *
     * @param username
     *          the username
     *
     * @return the orders by username
     */
    public List<Order> getOrdersByUsername(String username) {
        return orderMapper.getOrdersByUsername(username);
    }

    /**
     * Gets the next id.
     *
     * @param name
     *          the name
     *
     * @return the next id
     */
//    public int getNextId(String name) {
//        Sequence sequence = sequenceMapper.getSequence(new Sequence(name));
//        if (sequence == null) {
//            /*throw new RuntimeException(
//                    "Error: A null sequence was returned from the database (could not get next " + name + " sequence).");*/
//            System.out.println(123);
//        }
//        Sequence parameterObject = new Sequence(name, sequence.getNextId() + 1);
//        sequenceMapper.updateSequence(parameterObject);
//        return sequence.getNextId();
//    }
}
