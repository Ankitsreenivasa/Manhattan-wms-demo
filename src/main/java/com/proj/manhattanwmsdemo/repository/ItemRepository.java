package com.proj.manhattanwmsdemo.repository;

import com.proj.manhattanwmsdemo.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // List<Item> findByLocation(String location);
}
