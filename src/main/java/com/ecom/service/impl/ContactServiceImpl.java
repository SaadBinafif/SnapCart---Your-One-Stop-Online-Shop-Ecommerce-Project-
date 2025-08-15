package com.ecom.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.model.Contact;
import com.ecom.repository.ContactRepo;
import com.ecom.service.ContactService;

@Service
public class ContactServiceImpl implements ContactService {
	
	@Autowired
    private ContactRepo contactRepo;

	@Override
    public Contact saveContact(Contact contact) {
		if (contact.getMessage() == null || contact.getMessage().trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        
        if (contact.getName() == null || contact.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        if (contact.getEmail() == null || contact.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        contact.setCreatedAt(LocalDateTime.now());
        return contactRepo.save(contact);
    }

	 @Override
	    public List<Contact> getAllContacts() {
	        return contactRepo.findAllByOrderByCreatedAtDesc();
	    }

	    @Override
	    public long getTotalContacts() {
	        return contactRepo.count();
	    }

	    @Override
	    public long getUnreadMessagesCount() {
	        return contactRepo.count();
	    }

	    @Override
	    public void deleteContact(Long id) {
	        contactRepo.deleteById(id);
	    }
}
