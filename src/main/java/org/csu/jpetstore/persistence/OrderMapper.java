package org.csu.jpetstore.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.csu.jpetstore.domain.Order;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
    @Select("SELECT * FROM orders WHERE orderid = #{ordersID}")
    Order getOrder(Integer ordersID);
    @Update("UPDATE orders SET status=1 WHERE orderid = #{orderID}")
    void updateOrderS(Integer orderID);
    @Select("SELECT * FROM orders WHERE  userid= #{ordersID}")
    List<Order> getOrdersByUserID(String userID);
}
