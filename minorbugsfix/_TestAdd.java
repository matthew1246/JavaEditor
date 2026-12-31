import java.io.File;
import javax.xml.parsers.*;
import org.w3c.dom.*;
public class _TestAdd {
  public static void main(String[] args) throws Exception {
    File pomFile=new File(args[0]);
    DocumentBuilderFactory factory=DocumentBuilderFactory.newInstance();
    factory.setNamespaceAware(true);
    DocumentBuilder builder = factory.newDocumentBuilder();
    Document doc=builder.parse(pomFile);
    doc.getDocumentElement().normalize();
    Element root=doc.getDocumentElement();
    String ns = root.getNamespaceURI();
    System.out.println("root ns="+ns+" local="+root.getLocalName()+" name="+root.getNodeName());
    Element dependencies = null;
    NodeList secondlevel = root.getChildNodes();
    for(int i = 0; i < secondlevel.getLength(); i++) {
      Node secondnode=(Node)secondlevel.item(i);
      if(secondnode.getNodeType() == Node.ELEMENT_NODE) {
        System.out.println(" child: local="+secondnode.getLocalName()+" name="+secondnode.getNodeName()+" ns="+secondnode.getNamespaceURI());
        if("dependencies".equals(secondnode.getLocalName())) {
          dependencies=(Element)secondnode;
        }
      }
    }
    System.out.println("found dependencies="+(dependencies!=null));
  }
}
