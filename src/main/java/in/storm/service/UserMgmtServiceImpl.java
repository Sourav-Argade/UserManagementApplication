package in.storm.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.storm.bindings.ActivateAccount;
import in.storm.bindings.Login;
import in.storm.bindings.User;
import in.storm.entity.UserMaster;
import in.storm.repo.UserMasterRepo;

@Service
public class UserMgmtServiceImpl implements UserMgmtService {
	
	@Autowired
	private UserMasterRepo userMasterRepo;

	@Override
	public boolean saveUser(User user) {
		
		UserMaster entity = new UserMaster();
		BeanUtils.copyProperties(user, entity);
		
		entity.setPassword(generateRandomPwd());
		entity.setAccStatus("In-Active");
		
		
		// TODO: Send Registration mail
		
		UserMaster save = userMasterRepo.save(entity);
		return save.getUserId() != 0;
	}

	@Override
	public boolean ActivateUserAcc(ActivateAccount activeAcc) {
		
		UserMaster entity = new UserMaster();
		entity.setEmail(activeAcc.getEmail());
		entity.setPassword(activeAcc.getTempPwd());
		
		Example<UserMaster> of = Example.of(entity);
		List<UserMaster> findAll = userMasterRepo.findAll(of);
		
		if(findAll.isEmpty()) {
			return false;
		}else {
			UserMaster userMaster = findAll.get(0);
			userMaster.setPassword(activeAcc.getNewPwd());
			userMaster.setAccStatus("Active");
			userMasterRepo.save(userMaster);
			
			return true;
		}
		
	}

	private void findAll(int i) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User getUserById(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteUserById(Integer userId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean changeAccountStatus(Integer userId, String accStatus) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String login(Login login) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String forgotPwd(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	private String generateRandomPwd() {
	    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	    StringBuilder result = new StringBuilder();
	    Random random = new Random();
	    int length = 6;
	    for (int i = 0; i < length; i++) {
	        result.append(characters.charAt(random.nextInt(characters.length())));
	    }
	    return result.toString();
	}


}
