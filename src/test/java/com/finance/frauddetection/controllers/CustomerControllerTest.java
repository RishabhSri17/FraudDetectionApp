package com.finance.frauddetection.controllers;

import com.finance.frauddetection.models.Customer;
import com.finance.frauddetection.services.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CustomerControllerTest {

    private MockMvc createMockMvc(CustomerService customerService) {
        CustomerController controller = new CustomerController(customerService);
        return MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getAllCustomersReturnsList() throws Exception {
        CustomerService customerService = mock(CustomerService.class);
        MockMvc mockMvc = createMockMvc(customerService);
        when(customerService.getAllCustomers())
                .thenReturn(List.of(new Customer(1, "Rahul Sharma", "ACC1001", "India")));

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Rahul Sharma"));
    }

    @Test
    void getCustomerByIdReturnsNotFoundWhenMissing() throws Exception {
        CustomerService customerService = mock(CustomerService.class);
        MockMvc mockMvc = createMockMvc(customerService);
        when(customerService.getCustomerById(99)).thenReturn(null);

        mockMvc.perform(get("/api/customers/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createCustomerReturnsCreated() throws Exception {
        CustomerService customerService = mock(CustomerService.class);
        MockMvc mockMvc = createMockMvc(customerService);
        when(customerService.createCustomer(any(Customer.class)))
                .thenReturn(new Customer(10, "Asha", "ACC1010", "India"));

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Asha\",\"accountNumber\":\"ACC1010\",\"registeredCountry\":\"India\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.accountNumber").value("ACC1010"));
    }

    @Test
    void updateCustomerReturnsNotFoundWhenMissing() throws Exception {
        CustomerService customerService = mock(CustomerService.class);
        MockMvc mockMvc = createMockMvc(customerService);
        when(customerService.updateCustomer(eq(55), any(Customer.class))).thenReturn(null);

        mockMvc.perform(put("/api/customers/55")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Updated\",\"accountNumber\":\"ACC2055\",\"registeredCountry\":\"USA\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteCustomerReturnsNoContentWhenDeleted() throws Exception {
        CustomerService customerService = mock(CustomerService.class);
        MockMvc mockMvc = createMockMvc(customerService);
        when(customerService.deleteCustomer(2)).thenReturn(true);

        mockMvc.perform(delete("/api/customers/2"))
                .andExpect(status().isNoContent());
    }
}

