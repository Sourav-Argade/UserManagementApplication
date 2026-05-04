package in.storm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.storm.entity.UserMaster;

public interface UserMasterRepo extends JpaRepository<UserMaster, Integer>{

}
