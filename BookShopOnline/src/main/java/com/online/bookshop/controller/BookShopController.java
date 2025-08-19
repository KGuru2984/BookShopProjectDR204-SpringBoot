package com.online.bookshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.bookshop.Service.EmailService;
import com.online.bookshop.Service.RoleMasterService;
import com.online.bookshop.entity.RoleMasterEntity;

@RestController
public class BookShopController 
{
	@Autowired
	RoleMasterService rms;

	@Autowired
	EmailService es;
	
	@PostMapping("/addurole")
	public String rolemaster_add(@RequestBody RoleMasterEntity UserRM)
	{
		rms.addRecord(UserRM); // will go to the service layer and will execute the method 
		return "Record Added Successfully!";
	}
	@GetMapping("/getroles")
	public List<RoleMasterEntity> get_all_Roles()
	{
		return rms.getAllRoles();
	}
	
	@GetMapping("/getrole/{id}")
	public RoleMasterEntity get_role(@PathVariable("id") int role_id)
	{
		return rms.getRole(role_id);
	}
	
	@DeleteMapping("/removeroles")
	public String remove_roles()
	{
		rms.removeRoles();
		return "Record Deleted Successfully!";
	}
	
	@DeleteMapping("/removerole/{id}")
	public String remove_roleid(@PathVariable("id") int rid)
	{
		return rms.removeRole(rid);
	}
	
	@PutMapping("/modifyrole/{id}")
	public String role_modify(@PathVariable("id") int rid, @RequestBody RoleMasterEntity rem)
	{
		return rms.modifyRole(rid, rem);
	}
	
	@PostMapping("/checkemail")
	public String send_mail(@RequestParam String to,@RequestParam String subject,@RequestParam String body)
	{
		return es.sendEmail(to, subject, body).join();
	}

}
