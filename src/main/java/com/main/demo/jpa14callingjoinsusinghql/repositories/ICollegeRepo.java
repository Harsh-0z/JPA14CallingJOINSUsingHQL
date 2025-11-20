package com.main.demo.jpa14callingjoinsusinghql.repositories;

import com.main.demo.jpa14callingjoinsusinghql.entities.College;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CollegeRepo extends JpaRepository<College,Integer> {
    @Query("SELECT c.cid,c.cname,c.caddress,s.sid,s.sname,s.sadd from College c inner join c.stds s ")
    public List<Object[]> showCollegesAndStudentsUsingJoins();
}
