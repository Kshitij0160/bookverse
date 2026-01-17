package com.kshitij.bookverse.service.category_details;

import com.kshitij.bookverse
.model.Book;
import com.kshitij.bookverse
.model.Campaign;
import com.kshitij.bookverse
.model.Category;
import com.kshitij.bookverse
.model.HotList;
import com.kshitij.bookverse
.repository.ProductRepository;
import com.kshitij.bookverse
.repository.category_details.CategoryDetailsInformationRepository;
import com.kshitij.bookverse
.service.CampaignDetailsService;
import com.kshitij.bookverse
.service.HotListDetailsService;
import com.kshitij.bookverse
.service.product_details.ProductDetailsInformationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CategoryDetailsInformationService {

    final CategoryDetailsInformationRepository categoryDetailsInformationRepository;
    final ProductRepository productRepository;
    final ProductDetailsInformationService productDetailsInformationService;
    final HotListDetailsService hotListDetailsService;
    final CampaignDetailsService campaignDetailsService;

    public CategoryDetailsInformationService(CategoryDetailsInformationRepository categoryDetailsInformationRepository, ProductRepository productRepository, ProductDetailsInformationService productDetailsInformationService, HotListDetailsService hotListDetailsService, CampaignDetailsService campaignDetailsService) {
        this.categoryDetailsInformationRepository = categoryDetailsInformationRepository;
        this.productRepository = productRepository;
        this.productDetailsInformationService = productDetailsInformationService;
        this.hotListDetailsService = hotListDetailsService;
        this.campaignDetailsService = campaignDetailsService;
    }

    public Iterable<Category> listAll() {
        return categoryDetailsInformationRepository.findAll();
    }

    public Category get(int id) {
        if (categoryDetailsInformationRepository.findById(id).isPresent())
            return categoryDetailsInformationRepository.findById(id).get();
        else
            return null;
    }

    public void delete(int id) {
        Category category = get(id);
        for (Book book : category.getBooks()) {
            productDetailsInformationService.deleteProduct(book.getProductId());
        }
        for (HotList hotList : hotListDetailsService.listAll()) {
            if (hotList.getCategories().indexOf(category) != -1) {
                hotListDetailsService.delete(hotList.getId());
            }
        }
        for (Campaign campaign : campaignDetailsService.listAll()) {
            if (campaign.getCategories().indexOf(category) != -1) {
                campaignDetailsService.delete(campaign.getId());
            }
        }
        categoryDetailsInformationRepository.deleteById(id);
    }

    public void save(Category user) {
        categoryDetailsInformationRepository.save(user);
    }
}
