package com.wf.a03.repository;

import com.wf.a03.TacoOrder;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<TacoOrder, Long> {
     // TacoOrder save(TacoOrder order);

}
