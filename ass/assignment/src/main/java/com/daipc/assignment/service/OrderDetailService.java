package com.daipc.assignment.service;

import com.daipc.assignment.entity.OrderDetail;

public interface OrderDetailService {

    public void add(OrderDetail orderDetail);

    public void remove(long id);

    public void update(OrderDetail orderDetail);

    public void clear();

}
