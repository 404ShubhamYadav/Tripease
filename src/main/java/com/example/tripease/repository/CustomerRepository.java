package com.example.tripease.repository;

import com.example.tripease.Enum.Gender;
import com.example.tripease.model.Customer;
import lombok.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    public List<Customer> getByGender(Gender gender);
    public List<Customer> findByGenderAndAge(Gender gender, int age);

//    Hibernate Query Language(HQL)
    @Query("select c from Customer c where c.gender=:gender and c.age>:age")
    public List<Customer> getByGenderAgeGreaterThan(@Param("gender") Gender gender,
                                                   @Param("age") int age);
//    @Query(value="select * from Customer where gender = :gender and age > :age",
//            nativeQuery = true)
//    public List<Customer> getByGenderAgeGreaterThan(@Param("gender") String gender,
//                                                @Param("age") int age);

}
