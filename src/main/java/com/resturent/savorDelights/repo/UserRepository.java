package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
   // @Query(value = "Select * from user where status=?1",nativeQuery = true)
    List<User> findAllByStatus(Status status);

   // @Query("Select u from User as u where u.userId=?1 And u.status=?2")
    Optional<User> findByUserIdAndStatus(long id, Status status);


    Optional<User> findByEmail(String email);

    Optional<User> findByEmailAndPasswordAndStatus(String email,String password,Status status);
}
