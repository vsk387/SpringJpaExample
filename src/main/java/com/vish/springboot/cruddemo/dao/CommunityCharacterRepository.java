package com.vish.springboot.cruddemo.dao;

import com.vish.springboot.cruddemo.entity.CommunityCharacter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityCharacterRepository extends JpaRepository<CommunityCharacter, Integer>
{
    //thats it! awesome!
}
