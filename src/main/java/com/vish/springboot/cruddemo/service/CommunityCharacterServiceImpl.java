package com.vish.springboot.cruddemo.service;

import com.vish.springboot.cruddemo.dao.CommunityCharacterRepository;
import com.vish.springboot.cruddemo.entity.CommunityCharacter;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//in service layer, we just call the DAO methods yo thats it
@Service
public class CommunityCharacterServiceImpl implements CommunityCharacterService
{

    private CommunityCharacterRepository communityCharacterRepository;

    @Autowired
    public CommunityCharacterServiceImpl(CommunityCharacterRepository theCommunityCharacterRepository)
    {
        communityCharacterRepository= theCommunityCharacterRepository;
    }

    @Override
    public List<CommunityCharacter> findAll() {
        return communityCharacterRepository.findAll();
    }

    @Override
    public CommunityCharacter findById(int theId)
    {
        Optional<CommunityCharacter> result = communityCharacterRepository.findById(theId);

        CommunityCharacter theCommunityCharacter= null;

        if(result.isPresent())
        {
            theCommunityCharacter= result.get();
        }
        else
        {
            //we didnt find the employee for the given id!
            throw new RuntimeException("Did not find Community Character Id: "+theId);
        }

        return theCommunityCharacter;
    }

    @Override
    public CommunityCharacter save(CommunityCharacter theCommunityCharacter)
    {
        return communityCharacterRepository.save(theCommunityCharacter);
    }

    @Override
    public void deleteById(int theId)
    {
        communityCharacterRepository.deleteById(theId);
    }

}
