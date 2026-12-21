package th.ac.ku.kps.eng.cpe.soa.lab2;

import java.io.File;
import java.io.FileOutputStream;

import javax.xml.XMLConstants;
import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.SchemaFactory;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.SchemaOutputResolver;
import javax.xml.transform.stream.StreamSource;

public class MainXSD {
    public static void main(String[] args) throws Exception {
        File xsdFile = new File("customer.xsd");
        JAXBContext context = JAXBContext.newInstance(Customer.class);

        try (FileOutputStream output = new FileOutputStream(xsdFile)) {
            context.generateSchema(new SchemaOutputResolver() {
                @Override
                public Result createOutput(String namespaceUri, String suggestedFileName) {
                    StreamResult result = new StreamResult(output);
                    result.setSystemId(xsdFile.toURI().toString());
                    return result;
                }
            });
        }

        SchemaFactory factory =
                SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        factory.newSchema(xsdFile)
                .newValidator()
                .validate(new StreamSource(new File("customer-jaxb.xml")));

        System.out.println("Created customer.xsd");
        System.out.println("XML validation passed");
    }
}