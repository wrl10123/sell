package com.alone.sell.service;

import com.alone.sell.dto.OrderDTO;

/**
 * @author Wang Renlei
 * @Date 2020/3/31 0031
 */
public interface IPushMessageService {

    //订单状态变更消息
    void orderStatus(OrderDTO orderDTO);

    //


}
