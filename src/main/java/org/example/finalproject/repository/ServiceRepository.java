package org.example.finalproject.repository;

import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ServiceRepository extends JpaRepository<Service, Long> {

    @Query("select d from Dealer d JOIN d.services s where s.ID= :serviceId")
    List<Dealer> findAllDealersByServiceID(@Param("serviceId") long id);

}
