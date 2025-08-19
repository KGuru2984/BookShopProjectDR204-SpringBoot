package com.online.bookshop.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.online.bookshop.Repository.RoleMasterRepository;
import com.online.bookshop.entity.RoleMasterEntity;

@Service
public class RoleMasterService {

	@Autowired
	RoleMasterRepository RoleRepo;
	
	public void addRecord(RoleMasterEntity RM)
	{
		//RoleMasterEntity RM=new RoleMasterEntity("User", "For User Login");
		
		RoleRepo.save(RM); // will go to the repository and will call the save method
		
	}
	
	public List<RoleMasterEntity> getAllRoles()
	{
		return RoleRepo.findAll();
	}
	
	public RoleMasterEntity getRole(int rid)
	{
		return RoleRepo.findById(rid).orElseThrow(() -> new RuntimeException("Role ID not found :"+ rid));
	}
	
	
	public void removeRoles()
	{
		RoleRepo.deleteAll();
	}
	
	public String removeRole(int roleid)
	{
		if(RoleRepo.existsById(roleid))
		{
		RoleRepo.deleteById(roleid);
		return "Record for ID  "+ roleid +" deleted successfully";
		}
		else
		{
			return "Record for ID "+ roleid + " not exists!";
		}
		
	}
	
	
	public String modifyRole(int roleid,RoleMasterEntity rem1)
	{
		Optional<RoleMasterEntity> optionalRole=RoleRepo.findById(roleid);
		
		if(optionalRole.isPresent())
		{
			System.out.println(rem1.getRolename());
			System.out.println(rem1.getRoledescription());
			RoleMasterEntity existingRole=optionalRole.get();
			existingRole.setRolename(rem1.getRolename());
			existingRole.setRoledescription(rem1.getRoledescription());
			
			if(rem1.getFlag()!=' ' && rem1.getFlag()!='\0')
			{
				existingRole.setFlag(rem1.getFlag());
			}
			
			RoleRepo.save(existingRole);
			return "Record ID "+roleid +" changed successfully!";
		}
		else
		{
			return "Record ID "+roleid +" not found!";
		}
		
		
	}
	
}