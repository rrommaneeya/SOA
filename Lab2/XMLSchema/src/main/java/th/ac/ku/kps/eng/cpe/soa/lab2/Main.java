package th.ac.ku.kps.eng.cpe.soa.lab2;

import java.io.File;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

public class Main {
    public static void main(String[] args) throws JAXBException {
        Customer customer = new Customer();
        customer.setName("Jane Doe");
        customer.getPhoneNumbers().add(new PhoneNumber("12345"));
        customer.getPhoneNumbers().add(new PhoneNumber("222"));

        JAXBContext context = JAXBContext.newInstance(Customer.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
        marshaller.setProperty(
                Marshaller.JAXB_SCHEMA_LOCATION,
                "http://localhost:8080/xml/ http://localhost:8080/xml/customer.xsd"
        );

        marshaller.marshal(customer, System.out);
        marshaller.marshal(customer, new File("customer-jaxb.xml"));
    }
}