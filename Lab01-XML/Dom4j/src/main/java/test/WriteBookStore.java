package test;

import java.io.FileOutputStream;

import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class WriteBookStore {

public static void main(String[] args) throws Exception {
// 6.2 สร้างออบเจ็กต์และใส่ข้อมูล
BookStore b = new BookStore();
b.setIsbn("0123456001");
b.setTitle("Java For Dummies");
b.setAuthor("Tan Ah Teck");
b.setCatagory("Programming");
b.setYear(2009);
b.setEdition((byte) 7);
b.setPrice(19.99);

// 6.3 อ่านข้อมูลจากออบเจ็กต์มาสร้าง XML
Document doc = DocumentHelper.createDocument();
doc.addComment(" bookstore.xml ");

Element root = doc.addElement("bookstore");
Element book = root.addElement("book");

book.addAttribute("ISBN", b.getIsbn());
book.addElement("title").addText(b.getTitle());
book.addElement("author").addText(b.getAuthor());
book.addElement("category").addText(b.getCatagory());
book.addElement("year").addText(String.valueOf(b.getYear()));
book.addElement("edition").addText(String.valueOf(b.getEdition()));
book.addElement("price").addText(String.valueOf(b.getPrice()));

try (FileOutputStream fos = new FileOutputStream("bookstore.xml")) {
	OutputFormat format = OutputFormat.createPrettyPrint();
	XMLWriter writer = new XMLWriter(fos, format);
	writer.write(doc);
	writer.flush();
	}
	}
	}

