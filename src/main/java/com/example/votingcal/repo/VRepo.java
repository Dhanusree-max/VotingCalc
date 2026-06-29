package com.example.votingcal.repo;

import com.example.votingcal.Entity.Ventity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VRepo extends JpaRepository<Ventity,Integer> {

}
