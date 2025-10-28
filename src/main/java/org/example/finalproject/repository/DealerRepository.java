package org.example.finalproject.repository;

import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DealerRepository extends JpaRepository<Dealer, Long> {

    @Query("select s from Service s join s.dealers d where d.id = :dealerId")
    List<Service> findServicesByDealerID(@Param("dealerId") long dealerId);

}
