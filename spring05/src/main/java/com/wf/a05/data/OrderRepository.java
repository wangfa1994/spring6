package com.wf.a05.data;

import com.wf.a05.TacoOrder;
import org.springframework.data.repository.CrudRepository;


public interface OrderRepository 
         extends CrudRepository<TacoOrder, Long> {

}
