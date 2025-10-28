package com.demo.repo;

import com.demo.model.Address;
import com.demo.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {


    @Query("{'_id':?0}")
    @Update("{'$push':{'address':?1}}")
    void addAddress(String customerId, Address newAddress);

    @Query("{'_id':?0, 'address.type':?1}")
    @Update("{'$set':{'address':?2}")
    void updateAddress(String customerId, String type, Address newAddress);

    @Query("{'_id':?0, 'address.type':?1}")
    @Update("{'$pull':{'address':?1}}")
    void deleteAddress(String customerId, String type, Address address);

    @Query(value = "{'_id':?0, 'address.type':?1}", exists = true)
    boolean addressExistsByType(String customerId, String type);

    @Query("{'$or':[{'_id':{$eq:?0}},{'phone':{$eq:?1'}},{'email':{$eq:?2'}}]}")
    Customer findByIdPhoneEmail(String id, String phone, String email);
}
