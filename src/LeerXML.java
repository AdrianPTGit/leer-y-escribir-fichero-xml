import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import java.io.File;
import java.io.IOException;

public class LeerXML {
    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {
        // 1. Cargar fichero XML
        File archivo = new File("coches.xml");  // tu archivo XML
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.parse(archivo);

// Normaliza el XML (opcional pero recomendable)
        doc.getDocumentElement().normalize();

        // 2. Obtener el nodo raíz

        Element raiz = doc.getDocumentElement();
        System.out.println("Nodo raíz: " + raiz.getNodeName());

        // 3.Obtener una lista de elementos por etiqueta

        NodeList listaCoches = doc.getElementsByTagName("coche");
        System.out.println("Número de coches: " + listaCoches.getLength());

        // 4.Recorrer los nodos y leer atributos y elementos hijos

        for (int i = 0; i < listaCoches.getLength(); i++) {
            Node nodoCoche = listaCoches.item(i);

            if (nodoCoche.getNodeType() == Node.ELEMENT_NODE) {
                Element elementoCoche = (Element) nodoCoche;

                // Leer atributo id
                String id = elementoCoche.getAttribute("id");

                // Leer elementos hijos (marca y modelo)
                String marca = elementoCoche.getElementsByTagName("marca").item(0).getTextContent();
                String modelo = elementoCoche.getElementsByTagName("modelo").item(0).getTextContent();

                System.out.println("Coche id=" + id + ": " + marca + " " + modelo);
            }
        }

    }
}
