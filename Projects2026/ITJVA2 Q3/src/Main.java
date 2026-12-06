import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;

public class Main extends DefaultHandler {

    // Used for checking which element is currently open
    private String currentElement = "";

    public static void main(String[] args) {
        try {
            // Instantiate the SAX parser using factory
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            // Parse file
            File inputFile = new File("staff.xml");
            saxParser.parse(inputFile, new Main());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }


    }

    //Start element:
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {

        currentElement = qName;

        // Check if the current element is an employee to print the ID attribute
        if (qName.equalsIgnoreCase("employee")) {
            String id = attributes.getValue("id");
            System.out.println("\nEmployee ID: " + id);
        }
    }

    //End element:
    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        // Clear the element tracker when a tag closes
        currentElement = "";
    }

    //characters element:
    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        String data = new String(ch, start, length).trim();

        // Print unless the string is empty
        if (data.length() > 0) {
            if (currentElement.equalsIgnoreCase("firstname")) {
                System.out.println("First Name: " + data);
            } else if (currentElement.equalsIgnoreCase("lastname")) {
                System.out.println("Last Name:  " + data);
            } else if (currentElement.equalsIgnoreCase("role")) {
                System.out.println("Role:       " + data);
            } else if (currentElement.equalsIgnoreCase("salary")) {
                System.out.println("Salary:     R" + data);
            }
        }
    }
}
