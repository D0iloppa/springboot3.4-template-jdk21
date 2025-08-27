package com.d0iloppa.springboot3.template.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author doil
 * @date 25. 8. 27.
 */
@Repository
public interface APIRepository extends JpaRepository<SampleEntity, Long> {
}
