import java.util.Optional;

import javax.management.loading.PrivateClassLoader;

public class Option {

	public static void main(String[] args) {
		
		User user = new User();
		//System.out.println(user.getUserName());
		Optional<String> optionalUser =user.getUserName();
		if(optionalUser.isEmpty()){
			System.out.println("optionalUser is empty");
		}else {
			System.out.println(optionalUser.get());
		}
				
	}
}


class User{
	private String userName;

	public Optional<String> getUserName() {
		return Optional.ofNullable(userName);
	}

	
	
}
