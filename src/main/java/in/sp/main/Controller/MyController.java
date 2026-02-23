package in.sp.main.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController 
{
	
	
	@GetMapping("/user")
	public Map<String, Object> getUser(
	        @AuthenticationPrincipal OidcUser principal) {

	    Map<String, Object> data = new HashMap<>();

	    if (principal == null) {
	        data.put("error", "Not logged in");
	        return data;
	    }

	    System.out.println("User logged in ✔️");
	    System.out.println("Name: " + principal.getFullName());
	    System.out.println("Email: " + principal.getEmail());

	    // ⭐ FRONTEND ko ye milega
	    data.put("name", principal.getFullName());
	    data.put("email", principal.getEmail());

	    return data;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		/*
		 * @GetMapping("/") public String openIndexPage() { return "index"; }
		 * 
		 * @GetMapping("/login") public String openLoginPage() { return "login"; }
		 * 
		 * @GetMapping("/profile") public String
		 * openProfilePage(@AuthenticationPrincipal OidcUser principal, Model model) {
		 * if(principal != null) { String fullname = principal.getFullName(); String
		 * email = principal.getEmail();
		 * 
		 * model.addAttribute("modelName", fullname); model.addAttribute("modelEmail",
		 * email); } return "profile"; }
		 */
		
}