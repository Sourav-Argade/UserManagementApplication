package in.storm.service;

import java.util.List;

import in.storm.bindings.ActivateAccount;
import in.storm.bindings.Login;
import in.storm.bindings.User;

public interface UserMgmtService {
	
	public boolean saveUser(User user);
	
	public boolean ActivateUserAcc(ActivateAccount activeAcc);
	
	public List<User> getAllUsers();
	
	public User getUserById(Integer userId);
	
	public boolean deleteUserById(Integer userId);
	
	public boolean changeAccountStatus(Integer userId, String accStatus);
	
	public String login(Login login);
	
	public String forgotPwd(String email);

}
