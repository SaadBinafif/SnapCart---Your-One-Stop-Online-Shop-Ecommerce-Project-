package com.ecom.service;

import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;

import com.ecom.model.Contact;

public interface ContactService {

	public Contact saveContact(Contact contact);
	
	List<Contact> getAllContacts();
    
	long getTotalContacts();
    
	long getUnreadMessagesCount();
    
	void deleteContact(Long id) throws EmptyResultDataAccessException;
}
