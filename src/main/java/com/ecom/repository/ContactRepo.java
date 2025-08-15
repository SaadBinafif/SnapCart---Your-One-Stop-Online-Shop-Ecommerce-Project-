package com.ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.model.Contact;

public interface ContactRepo extends JpaRepository<Contact, Long> {
	List<Contact> findAllByOrderByCreatedAtDesc();
}