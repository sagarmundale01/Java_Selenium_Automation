package practicejava;

public class ReferenceTypeArray {

    public static void main(String[] args) {

        Customer[] customer = new Customer[2];
        Customer customer1 = new Customer("Jonh", "Acce123");
        Customer customer2 = new Customer("Peter", "Acce1234");

        customer[0] = customer1;
        customer[1] = customer2;

        for(int i=0; i<customer.length; i++) {
            Customer customerObject = customer[i];
            String name = customerObject.getCustomerName();
            System.out.println("Customer name is... " + name);
        }
    }
}
