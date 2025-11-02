import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Attr;

import java.io.File;

public class EscribirXML {

    public static void main(String[] args) throws TransformerException {
        // Crear un documento XML vacío.

        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;

        {
            try {
                dBuilder = dbFactory.newDocumentBuilder();
            } catch (ParserConfigurationException e) {
                throw new RuntimeException(e);
            }
        }

        Document doc = dBuilder.newDocument();

        // Crear el nodo raíz

        Element taller = doc.createElement("taller");
        doc.appendChild(taller);

        // Agregar elementos con atributos y texto

        Element coche = doc.createElement("coche");
        taller.appendChild(coche);

        Attr attr = doc.createAttribute("id");
        attr.setValue("1");
        coche.setAttributeNode(attr);

        // Crear elementos hijos (marca y modelo)
        Element marca = doc.createElement("marca");
        marca.setTextContent("Tesla");
        coche.appendChild(marca);

        Element modelo = doc.createElement("modelo");
        modelo.setTextContent("Model S");
        coche.appendChild(modelo);

        Element coche2 = doc.createElement("coche");
        taller.appendChild(coche2);
        coche2.setAttribute("id", "2");

        Element marca2 = doc.createElement("marca");
        marca2.setTextContent("BMW");
        coche2.appendChild(marca2);

        Element modelo2 = doc.createElement("modelo");
        modelo2.setTextContent("i8");
        coche2.appendChild(modelo2);

        // Transformar el documento en un archivo XML

        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File("coches.xml"));
        transformer.transform(source, result);

        System.out.println("Archivo XML creado con éxito!");
    }
}
