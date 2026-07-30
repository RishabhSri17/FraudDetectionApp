package com.finance.frauddetection.notes;

/**
 * Reference-only file.
 *
 * These are legacy snippets removed during the recent customer SQL migration,
 * preserved as comments so you can reuse them later if needed.
 */
public final class LegacyCustomerMigrationComments {
    private LegacyCustomerMigrationComments() {
    }

    /*
    // [1] Old in-memory CustomerRepository (hardcoded customers)
    @Repository
    public class CustomerRepository {
        private List<Customer> customers = new ArrayList<>();

        public CustomerRepository() {
            customers.add(new Customer(1, "Rahul Sharma", "ACC1001", "India"));
            customers.add(new Customer(2, "Priya Verma", "ACC1002", "India"));
            customers.add(new Customer(3, "John Smith", "ACC1003", "USA"));
        }

        public List<Customer> getCustomers() {
            return customers;
        }

        public Customer getCustomerById(int id) {
            return customers.stream().filter(customer -> customer.getId() == id)
                    .findFirst().orElse(null);
        }
    }
    */

    /*
    // [2] Old FraudDetectionService dependency style (concrete repo + old method name)
    import com.finance.frauddetection.repository.CustomerRepository;

    private CustomerRepository customerRepository;

    public FraudDetectionService(ITransactionRepository transactionRepository,
                                 CustomerRepository customerRepository) {
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
    }

    Customer customer = customerRepository.getCustomerById(transaction.getCustomerId());
    */

    /*
    // [3] Old CustomerController payload style (entity as request body)
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer createdCustomer = customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable int id, @RequestBody Customer customer) {
        Customer updatedCustomer = customerService.updateCustomer(id, customer);
        if (updatedCustomer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCustomer);
    }
    */

    /*
    // [4] Old CustomerControllerTest setup (Spring WebMvc slice annotations)
    @WebMvcTest(CustomerController.class)
    class CustomerControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private CustomerService customerService;
    }
    */

    /*
    // [5] Old empty CustomerController placeholder
    public class CustomerController {
    }
    */
}

