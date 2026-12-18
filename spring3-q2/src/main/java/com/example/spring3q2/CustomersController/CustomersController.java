package com.example.spring3q2.CustomersController;

import com.example.spring3q2.ApiResponse.ApiResponse;
import com.example.spring3q2.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomersController {

   ArrayList<Customers>customersArrayList=new ArrayList<>();

//    Get all the customers
    @GetMapping("/get-customer")
    public ArrayList<Customers> getCustomer(){
        return customersArrayList;
    }
//    Add new customers
    @PostMapping("/add-customer")
    public ApiResponse addCustomer(@RequestBody Customers customer){

        customersArrayList.add(customer);
        return new ApiResponse("customer added");
    }
//    Update customers
@PutMapping("/update-customers/{index}")
public ApiResponse updateCustomers(@PathVariable int index,@RequestBody Customers customers){
        customersArrayList.set(index,customers);
        return new  ApiResponse("customer update");
}

//    Delete customers
    @DeleteMapping("/Delete-customers/{index}")
    public ApiResponse  DeleteCustomers(@PathVariable int index){
        customersArrayList.remove(index);
        return new ApiResponse("customers Deleted ");
    }


//    Deposit money to customer
@PutMapping("/Deposit/{amount}/{id}")
    public ApiResponse Deposit(@PathVariable int amount ,@PathVariable String id){

        for (Customers customer:customersArrayList) {
            if (customer.getID().equals(id)) {
                double newBalance = customer.getBalance() + amount;
                customer.setBalance(newBalance);
                return new ApiResponse("Deposit money successfully");
            }
        }
    return new ApiResponse("customer not found ");
    }
//    Withdraw money from customers
    @PutMapping("/withdraw/{amount}/{id}")
public ApiResponse  withdraw(@PathVariable int amount ,@PathVariable String id){
        for(Customers customer:customersArrayList){
            if(customer.getID().equals(id)){

                if(customer.getBalance()>=amount){
                    double newBalance= customer.getBalance()-amount;
                    customer.setBalance(newBalance);
                    return new ApiResponse(" Withdraw money is successfully");
                }
                return new ApiResponse(" Withdraw money is  not success the amount more than balance  ");
            }


        }
        return  new ApiResponse("Customer not found");





}










}
