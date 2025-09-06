package com.example.demo.BootstrapData;


import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Component
public class BootStrapData {

    private CustomerRepository customerRepository;
    private DivisionRepository divisionRepository;

    @Autowired
    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @PostConstruct
    public void sampleData() {
        if(customerRepository.count() == 1){
            Date date = new Date();
            Instant instant = date.toInstant();
            LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());

            Customer customer1 = new Customer();
            customer1.setFirstName("Layla");
            customer1.setLastName("Smith");
            customer1.setPostalCode("34021");
            customer1.setAddress("123 Ocean Rd");
            customer1.setPhone("(123)569-8888");
            customer1.setDivision(divisionRepository.findAll().get(6));
            customer1.setCreateDate(localDateTime);
            customerRepository.save(customer1);

            Customer customer2 = new Customer();
            customer2.setFirstName("Jane");
            customer2.setLastName("Doe");
            customer2.setPostalCode("55661");
            customer2.setAddress("123 Street");
            customer2.setPhone("(456)334-443");
            customer2.setDivision(divisionRepository.findAll().get(2));
            customer2.setCreateDate(localDateTime);
            customerRepository.save(customer2);

            Customer customer3 = new Customer();
            customer3.setFirstName("Tina");
            customer3.setLastName("Dunken");
            customer3.setPostalCode("30267");
            customer3.setAddress("445 Red Rd");
            customer3.setPhone("(656)569-8588");
            customer3.setDivision(divisionRepository.findAll().get(6));
            customer3.setCreateDate(localDateTime);
            customerRepository.save(customer3);

            Customer customer4 = new Customer();
            customer4.setFirstName("Tom");
            customer4.setLastName("Smith");
            customer4.setPostalCode("35673");
            customer4.setAddress("445 Silver Rd");
            customer4.setPhone("(656)549-8518");
            customer4.setDivision(divisionRepository.findAll().get(6));
            customer4.setCreateDate(localDateTime);
            customerRepository.save(customer4);

            Customer customer5 = new Customer();
            customer5.setFirstName("Dan");
            customer5.setLastName("Doe");
            customer5.setPostalCode("35773");
            customer5.setAddress("235 Silver Drive");
            customer5.setPhone("(456)249-7518");
            customer5.setDivision(divisionRepository.findAll().get(6));
            customer5.setCreateDate(localDateTime);
            customerRepository.save(customer5);


        }
    }
}
