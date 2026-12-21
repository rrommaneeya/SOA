package th.ac.ku.kps.eng.cpe.soa.lab2;

import java.io.File;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

public class JAXBGenerateObject {
    public static void main(String[] args) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Customer.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        Customer customer = (Customer) unmarshaller.unmarshal(
                new File("customer-jaxb.xml"));

        System.out.println("Customer Name: " + customer.getName());
        for (PhoneNumber phone : customer.getPhoneNumbers()) {
            System.out.println("phone number Id: " + phone.getNumber());
        }
    }
}