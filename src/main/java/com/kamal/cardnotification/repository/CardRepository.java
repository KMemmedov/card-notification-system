package com.kamal.cardnotification.repository;

import com.kamal.cardnotification.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository <CardEntity,Long>{
}
