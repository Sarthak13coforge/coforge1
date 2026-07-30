package com.coforge.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.entitire.Customer;
import com.coforge.service.CustomerService;

/*
@Controller
//@RestController
@ResponseBody
public class CustomerController {
	
	@Autowired
	CustomerService service;
	
	@RequestMapping("/customers")
	public List<Customer> getAllCustomers(){
		return service.getAllCustomers();
	}
	
	
	@RequestMapping(value = "/customers",method = RequestMethod.POST)
	public int addCustomer(Customer customer) {
		return service.addCustomer(customer);
	}
	
	@RequestMapping("/customers/{cid}")
	public Customer getCustomerById(@PathVariable("cid") long cid) {
		return service.getCustomerById(cid);
	}
	
	@ResponseBody
	@RequestMapping(value = "/customers",method =RequestMethod.PUT)
	public int updateCustomer(@RequestBody Customer customer) {
		return service.updateCustomer(customer);
	}
	
	@RequestMapping(value = "/customers/{cid}",method= RequestMethod.DELETE)
	public int deleteCustomer(@PathVariable("cid") long cid) {
		
		return service.deleteCustomer(cid);
	}
}
*/

@Controller
public class CustomerController {

    @Autowired
    CustomerService service;

    @RequestMapping("/customers")
    public String customers(Model model) {

        model.addAttribute("customers", service.getAllCustomers());

        return "customers";
    }

    @GetMapping("/customer/add")
    public String addCustomerPage(Model model) {

        model.addAttribute("customer", new Customer());

        return "add-customer";
    }

    @PostMapping("/customer/save")
    public String saveCustomer(Customer customer) {

        service.addCustomer(customer);

        return "redirect:/customers";
    }

    @GetMapping("/customer/update/{cid}")
    public String updatePage(@PathVariable("cid") int cid, Model model) {

        model.addAttribute("customer", service.getCustomerById(cid));

        return "update-customer";
    }

    @PostMapping("/customer/update")
    public String update(Customer customer) {

        service.updateCustomer(customer);

        return "redirect:/customers";
    }

    @GetMapping("/customer/delete/{cid}")
    public String delete(@PathVariable("cid") int cid) {
        service.deleteCustomer(cid);
        return "redirect:/customers";
    }

}
