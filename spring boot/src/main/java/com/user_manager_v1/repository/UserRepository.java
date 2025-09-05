package com.user_manager_v1.repository;

import com.user_manager_v1.models.SensorData;
import com.user_manager_v1.models.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

    @Query(value = "SELECT email FROM users WHERE email = :email ", nativeQuery = true)
    List<String> checkUserEmail(@Param("email") String email);

    @Query(value = "SELECT password FROM users WHERE email = :email", nativeQuery = true)
    String checkUserPasswordByEmail(@Param("email") String email);

    @Query(value = " SELECT * FROM users WHERE email = :email", nativeQuery = true)
    User GetUserDetailsByEmail(@Param("email") String email);
   // @Query(value = "select * from data where data_id=(select MAX(data_id) from data)", nativeQuery = true)
  //  SensorData GetUserDetailsByEmail1(@Param("email") String email);

    @Query(value = " select fumee from data where data_id=(select MAX(data_id) from data)", nativeQuery = true)
    String Getfumee();
    @Query(value = " select ultrason1 from data where data_id=(select MAX(data_id) from data)", nativeQuery = true)
    String Getultrason1();
    @Query(value = " select ultrason2 from data where data_id=(select MAX(data_id) from data)", nativeQuery = true)
    String Getultrason2();
    @Query(value = "SELECT * FROM data ORDER BY data_id DESC LIMIT 1", nativeQuery = true)
    SensorData getlastfumee( );
    @Query(value = "SELECT ultrason FROM data ORDER BY data_id DESC LIMIT 1", nativeQuery = true)
    int getlastultrason();

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO USERS(first_name, last_name, email, password) VALUES(:first_name, :last_name, :email, :password)", nativeQuery = true)
    int registerNewUser(@Param("first_name") String first_name,
                        @Param("last_name") String last_name,
                        @Param("email") String email,
                        @Param("password") String password);

    @Query(value = " select first_name from users ORDER BY user_id DESC LIMIT 1 ", nativeQuery = true)
    String Getfirstname();
    @Query(value = " select last_name from users ORDER BY user_id DESC LIMIT 1 ", nativeQuery = true)
    String Getlastname();
    @Query(value = " select email from users ORDER BY user_id DESC LIMIT 1", nativeQuery = true)
    String Getemail();

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO data(fumee,ultrason1,ultrason2) VALUES(:fumee,:ultrason1,:ultrason2)", nativeQuery = true)
    int registerNewdata(@Param("fumee") String fumee,
                        @Param("ultrason1") String ultrason1,
                        @Param("ultrason2") String ultrason2);



}
