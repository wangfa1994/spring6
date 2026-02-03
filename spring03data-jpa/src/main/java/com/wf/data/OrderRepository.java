package com.wf.data;

import com.wf.TacoOrder;
import org.springframework.data.repository.CrudRepository;


public interface OrderRepository 
         extends CrudRepository<TacoOrder, Long> {

}
