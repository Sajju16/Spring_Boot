package com.ngp.first1;

import com.ngp.first1.extended.tracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface TrackerRepository extends JpaRepository<tracker,Integer> {

}
