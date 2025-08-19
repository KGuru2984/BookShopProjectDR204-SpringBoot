package com.online.bookshop.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.online.bookshop.DTO.UserDetails;
import com.online.bookshop.entity.UserRegistration;

@Repository
public interface UserRegistrationRepository extends JpaRepository<UserRegistration, Integer> 
{
	@Procedure(procedureName  = "new_registration")
	public String newUser( String p_username, String p_useremail, String p_userpassword,int p_usertype);
	
	@Procedure(procedureName = "add_log_email_details")
	public void logEmail(int p_userid, String p_message,String p_emailstatus);
	
	@Procedure(procedureName = "ValidateUser")
	public String userValidation(String p_useremail,String p_userpassword);
	
	@Query(value="call getallusers()", nativeQuery = true)
	public List<UserDetails> viewAllUsers();

	@Procedure(procedureName = "otpverify")
	public String otpValidation(String p_useremail,int p_otpvalue);	
	
	@Procedure(procedureName = "regenerate_otp")
	public String otpRegeneration(String p_useremail);
}

//@Param("p_username")
//@Param("p_useremail")
//@Param("p_userpassword")
//@Param("p_usertype") 