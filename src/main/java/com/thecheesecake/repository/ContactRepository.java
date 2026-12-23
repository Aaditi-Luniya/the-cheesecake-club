package com.thecheesecake.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.thecheesecake.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}