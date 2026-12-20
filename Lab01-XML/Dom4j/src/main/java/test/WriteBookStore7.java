package test;

import java.io.FileOutputStream;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class WriteBookStore7 {
    private static class Book extends BookStore {
        String[] authors;
        String[] categories;
        String language;

        Book(String isbn, String title, int year, Integer edition, double price) {
            setIsbn(isbn);
            setTitle(title);
            setYear(year);
            if (edition != null) setEdition(edition.byteValue());
            setPrice(price);
        }
    }

    public static void main(String[] args) throws Exception {
        Book first = new Book("0123456001", "Java For Dummies", 2009, 7, 19.99);
        first.authors = new String[] {"Tan Ah Teck"};
        first.categories = new String[] {"Programming"};

        Book second = new Book("0123456002", "More Java For Dummies", 2008, null, 25.99);
        second.authors = new String[] {"Tan Ah Teck"};
        second.categories = new String[] {"Programming"};

        Book third = new Book("0123456010", "The Complete Guide to Fishing", 2000, 2, 49.99);
        third.authors = new String[] {"Bill Jones", "James Cook", "Mary Turing"};
        third.categories = new String[] {"Fishing", "Leisure"};
        third.language = "French";

        Document doc = DocumentHelper.createDocument();
        doc.addComment(" bookstore.xml ");
        Element root = doc.addElement("bookstore");
        for (Book book : new Book[] {first, second, third}) {
            addBook(root, book);
        }

        try (FileOutputStream out = new FileOutputStream("bookstore7.xml")) {
            XMLWriter writer = new XMLWriter(out, OutputFormat.createPrettyPrint());
            writer.write(doc);
            writer.flush();
        }
        System.out.println("Created bookstore7.xml");
    }

    private static void addBook(Element root, Book book) {
        Element item = root.addElement("book");
        item.addAttribute("ISBN", book.getIsbn());
        item.addElement("title").addText(book.getTitle());
        for (String author : book.authors) {
            item.addElement("author").addText(author);
        }
        for (String category : book.categories) {
            item.addElement("category").addText(category);
        }
        if (book.language != null) {
            item.addElement("language").addText(book.language);
        }
        item.addElement("year").addText(book.getYear().toString());
        if (book.getEdition() != null) {
            item.addElement("edition").addText(book.getEdition().toString());
        }
        item.addElement("price").addText(book.getPrice().toString());
    }
}
