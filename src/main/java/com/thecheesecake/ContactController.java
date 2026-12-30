
package com.thecheesecake;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.thecheesecake.entity.Contact;
import com.thecheesecake.repository.ContactRepository;

@Controller
@CrossOrigin(origins = "https://the-cheesecake-club-site.onrender.com")
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @PostMapping("/api/contact")
    @ResponseBody
    public ResponseEntity<String> saveContact(
            @RequestBody Contact contact) {

        contactRepository.save(contact);

        return ResponseEntity.ok(
            "Your message has been submitted successfully!"
        );
    }
}

