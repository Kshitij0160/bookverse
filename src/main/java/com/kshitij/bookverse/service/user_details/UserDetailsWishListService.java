package com.kshitij.bookverse.service.user_details;


import com.kshitij.bookverse
.repository.user_details.UserDetailsWishListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class UserDetailsWishListService {
    final UserDetailsWishListRepository userDetailsWishListRepository;

    public UserDetailsWishListService(UserDetailsWishListRepository userDetailsWishListRepository){
        this.userDetailsWishListRepository = userDetailsWishListRepository;
    }


}
