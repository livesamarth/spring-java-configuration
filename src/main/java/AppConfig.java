import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.jfs.repository.CustomerRepository;
import com.jfs.repository.CustomerRepositoryImpl;
import com.jfs.service.CustomerService;
import com.jfs.service.CustomerServiceImpl;

@Configuration
@ComponentScan({"com.jfs"}) //add this or below code
public class AppConfig {
//	@Bean(name = "customerService")
//	public CustomerService getCustomerService() {
//		CustomerServiceImpl service = new CustomerServiceImpl();
//		service.setCustomerRepository(getCustomerRepository());
//		return service;
//	}
//	@Bean(name = "customerRepository")
//	public CustomerRepository getCustomerRepository() {
//		return new CustomerRepositoryImpl();
//	}
}