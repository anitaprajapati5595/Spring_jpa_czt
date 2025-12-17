/**
 * 
 */
package com.czt.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 
 */

@RestController
public class HelloController {

	// method for first rest service
	@GetMapping("/lookup")
	public String helloRestService() {

		return "My first REST Service-->BOA";
	}

}
