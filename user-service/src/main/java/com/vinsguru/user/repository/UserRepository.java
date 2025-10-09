package com.vinsguru.user.repository;

import com.vinsguru.user.enitity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository <User, Integer> {

}
