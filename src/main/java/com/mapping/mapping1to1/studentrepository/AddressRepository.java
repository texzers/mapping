package com.mapping.mapping1to1.studentrepository;

import com.mapping.mapping1to1.studententity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Integer> {
}
