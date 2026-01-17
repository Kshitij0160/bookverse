package com.kshitij.bookverse.service.subcategory_details;

import com.kshitij.bookverse
.model.Subcategory;
import com.kshitij.bookverse
.repository.subcategory_details.SubcategoryDetailsInformationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SubcategoryDetailsInformationService {
    final SubcategoryDetailsInformationRepository subcategoryDetailsInformationRepository;

    public SubcategoryDetailsInformationService(SubcategoryDetailsInformationRepository subcategoryDetailsInformationRepository) {
        this.subcategoryDetailsInformationRepository = subcategoryDetailsInformationRepository;
    }

    public Iterable<Subcategory> listAll() {
        return subcategoryDetailsInformationRepository.findAll();
    }

    public Subcategory get(int id) {
        if (subcategoryDetailsInformationRepository.findById(id).isPresent())
            return subcategoryDetailsInformationRepository.findById(id).get();
        else
            return null;
    }

    public void delete(int id) {
        subcategoryDetailsInformationRepository.deleteById(id);
    }

    public void save(Subcategory subcategory) {
        subcategoryDetailsInformationRepository.save(subcategory);
    }
}
