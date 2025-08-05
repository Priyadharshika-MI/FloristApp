package com.florist.service;

import com.florist.entity.Florist;
import com.florist.repository.FloristRepository;
import com.florist.exception.DuplicatePhoneNumberException;
import com.florist.exception.FloristNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FloristService {
    
    @Autowired
    private FloristRepository floristRepository;
    
    public Florist addFlorist(Florist florist) {
        if (floristRepository.existsByPhoneNumber(florist.getPhoneNumber())) {
            throw new DuplicatePhoneNumberException("Phone number already exists: " + florist.getPhoneNumber());
        }
        return floristRepository.save(florist);
    }
    
    public List<Florist> getAllFlorists() {
        return floristRepository.findAll();
    }
    
    public Florist getFloristById(Long id) {
        return floristRepository.findById(id)
                .orElseThrow(() -> new FloristNotFoundException("Florist not found with id: " + id));
    }
    
    public Florist updateFlorist(Long id, Florist floristDetails) {
        Florist florist = getFloristById(id);
        
        florist.setName(floristDetails.getName());
        florist.setFlowerSpecialties(floristDetails.getFlowerSpecialties());
        florist.setExperience(floristDetails.getExperience());
        florist.setStoreLocation(floristDetails.getStoreLocation());
        
        // Check if phone number is being changed and if it already exists
        if (!florist.getPhoneNumber().equals(floristDetails.getPhoneNumber())) {
            if (floristRepository.existsByPhoneNumber(floristDetails.getPhoneNumber())) {
                throw new DuplicatePhoneNumberException("Phone number already exists: " + floristDetails.getPhoneNumber());
            }
            florist.setPhoneNumber(floristDetails.getPhoneNumber());
        }
        
        return floristRepository.save(florist);
    }
    
    public void deleteFlorist(Long id) {
        Florist florist = getFloristById(id);
        floristRepository.delete(florist);
    }
}
