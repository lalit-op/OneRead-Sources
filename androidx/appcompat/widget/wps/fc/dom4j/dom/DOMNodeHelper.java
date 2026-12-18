package androidx.appcompat.widget.wps.fc.dom4j.dom;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.dom4j.Branch;
import androidx.appcompat.widget.wps.fc.dom4j.CharacterData;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import java.util.List;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes.dex */
public class DOMNodeHelper {
    public static final NodeList EMPTY_NODE_LIST = new EmptyNodeList();

    public static class EmptyNodeList implements NodeList {
        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return 0;
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i10) {
            return null;
        }
    }

    public static Node appendChild(androidx.appcompat.widget.wps.fc.dom4j.Node node, Node node2) {
        if (!(node instanceof Branch)) {
            throw new DOMException((short) 3, "Children not allowed for this node: " + node);
        }
        Branch branch = (Branch) node;
        Node parentNode = node2.getParentNode();
        if (parentNode != null) {
            parentNode.removeChild(node2);
        }
        branch.add((androidx.appcompat.widget.wps.fc.dom4j.Node) node2);
        return node2;
    }

    public static void appendData(CharacterData characterData, String str) {
        if (characterData.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + characterData);
        }
        String text = characterData.getText();
        if (text == null) {
            characterData.setText(text);
            return;
        }
        characterData.setText(text + str);
    }

    public static void appendElementsByTagName(List list, Branch branch, String str) {
        boolean zEquals = "*".equals(str);
        int iNodeCount = branch.nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            androidx.appcompat.widget.wps.fc.dom4j.Node node = branch.node(i10);
            if (node instanceof Element) {
                Element element = (Element) node;
                if (zEquals || str.equals(element.getName())) {
                    list.add(element);
                }
                appendElementsByTagName(list, element, str);
            }
        }
    }

    public static void appendElementsByTagNameNS(List list, Branch branch, String str, String str2) {
        boolean zEquals = "*".equals(str);
        boolean zEquals2 = "*".equals(str2);
        int iNodeCount = branch.nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            androidx.appcompat.widget.wps.fc.dom4j.Node node = branch.node(i10);
            if (node instanceof Element) {
                Element element = (Element) node;
                if ((zEquals || (((str == null || str.length() == 0) && (element.getNamespaceURI() == null || element.getNamespaceURI().length() == 0)) || (str != null && str.equals(element.getNamespaceURI())))) && (zEquals2 || str2.equals(element.getName()))) {
                    list.add(element);
                }
                appendElementsByTagNameNS(list, element, str, str2);
            }
        }
    }

    public static Attr asDOMAttr(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof Attr) {
            return (Attr) node;
        }
        notSupported();
        return null;
    }

    public static Document asDOMDocument(androidx.appcompat.widget.wps.fc.dom4j.Document document) {
        if (document == null) {
            return null;
        }
        if (document instanceof Document) {
            return (Document) document;
        }
        notSupported();
        return null;
    }

    public static DocumentType asDOMDocumentType(androidx.appcompat.widget.wps.fc.dom4j.DocumentType documentType) {
        if (documentType == null) {
            return null;
        }
        if (documentType instanceof DocumentType) {
            return (DocumentType) documentType;
        }
        notSupported();
        return null;
    }

    public static org.w3c.dom.Element asDOMElement(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof org.w3c.dom.Element) {
            return (org.w3c.dom.Element) node;
        }
        notSupported();
        return null;
    }

    public static Node asDOMNode(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof Node) {
            return (Node) node;
        }
        notSupported();
        return null;
    }

    public static Text asDOMText(CharacterData characterData) {
        if (characterData == null) {
            return null;
        }
        if (characterData instanceof Text) {
            return (Text) characterData;
        }
        notSupported();
        return null;
    }

    public static Node cloneNode(androidx.appcompat.widget.wps.fc.dom4j.Node node, boolean z10) {
        return asDOMNode((androidx.appcompat.widget.wps.fc.dom4j.Node) node.clone());
    }

    public static NodeList createNodeList(final List list) {
        return new NodeList() { // from class: androidx.appcompat.widget.wps.fc.dom4j.dom.DOMNodeHelper.1
            @Override // org.w3c.dom.NodeList
            public int getLength() {
                return list.size();
            }

            @Override // org.w3c.dom.NodeList
            public Node item(int i10) {
                if (i10 >= getLength()) {
                    return null;
                }
                return DOMNodeHelper.asDOMNode((androidx.appcompat.widget.wps.fc.dom4j.Node) list.get(i10));
            }
        };
    }

    public static void deleteData(CharacterData characterData, int i10, int i11) {
        if (characterData.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + characterData);
        }
        if (i11 < 0) {
            throw new DOMException((short) 1, d.b("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        if (text != null) {
            int length = text.length();
            if (i10 < 0 || i10 >= length) {
                throw new DOMException((short) 1, d.b("No text at offset: ", i10));
            }
            StringBuffer stringBuffer = new StringBuffer(text);
            stringBuffer.delete(i10, i11 + i10);
            characterData.setText(stringBuffer.toString());
        }
    }

    public static NamedNodeMap getAttributes(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static NodeList getChildNodes(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return EMPTY_NODE_LIST;
    }

    public static String getData(CharacterData characterData) {
        return characterData.getText();
    }

    public static Node getFirstChild(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static Node getLastChild(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static int getLength(CharacterData characterData) {
        String text = characterData.getText();
        if (text != null) {
            return text.length();
        }
        return 0;
    }

    public static String getLocalName(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static String getNamespaceURI(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static Node getNextSibling(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        int iIndexOf;
        int i10;
        Element parent = node.getParent();
        if (parent == null || (iIndexOf = parent.indexOf(node)) < 0 || (i10 = iIndexOf + 1) >= parent.nodeCount()) {
            return null;
        }
        return asDOMNode(parent.node(i10));
    }

    public static String getNodeValue(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return node.getText();
    }

    public static Document getOwnerDocument(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return asDOMDocument(node.getDocument());
    }

    public static Node getParentNode(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return asDOMNode(node.getParent());
    }

    public static String getPrefix(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return null;
    }

    public static Node getPreviousSibling(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        int iIndexOf;
        Element parent = node.getParent();
        if (parent == null || (iIndexOf = parent.indexOf(node)) <= 0) {
            return null;
        }
        return asDOMNode(parent.node(iIndexOf - 1));
    }

    public static boolean hasAttributes(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return node != null && (node instanceof Element) && ((Element) node).attributeCount() > 0;
    }

    public static boolean hasChildNodes(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        return false;
    }

    public static Node insertBefore(androidx.appcompat.widget.wps.fc.dom4j.Node node, Node node2, Node node3) {
        if (!(node instanceof Branch)) {
            throw new DOMException((short) 3, "Children not allowed for this node: " + node);
        }
        Branch branch = (Branch) node;
        List listContent = branch.content();
        int iIndexOf = listContent.indexOf(node3);
        if (iIndexOf < 0) {
            branch.add((androidx.appcompat.widget.wps.fc.dom4j.Node) node2);
        } else {
            listContent.add(iIndexOf, node2);
        }
        return node2;
    }

    public static void insertData(CharacterData characterData, int i10, String str) {
        if (characterData.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + characterData);
        }
        String text = characterData.getText();
        if (text == null) {
            characterData.setText(str);
            return;
        }
        int length = text.length();
        if (i10 < 0 || i10 > length) {
            throw new DOMException((short) 1, d.b("No text at offset: ", i10));
        }
        StringBuffer stringBuffer = new StringBuffer(text);
        stringBuffer.insert(i10, str);
        characterData.setText(stringBuffer.toString());
    }

    public static boolean isSupported(androidx.appcompat.widget.wps.fc.dom4j.Node node, String str, String str2) {
        return false;
    }

    public static void normalize(androidx.appcompat.widget.wps.fc.dom4j.Node node) {
        notSupported();
    }

    public static void notSupported() {
        throw new DOMException((short) 9, "Not supported yet");
    }

    public static Node removeChild(androidx.appcompat.widget.wps.fc.dom4j.Node node, Node node2) {
        if (node instanceof Branch) {
            ((Branch) node).remove((androidx.appcompat.widget.wps.fc.dom4j.Node) node2);
            return node2;
        }
        throw new DOMException((short) 3, "Children not allowed for this node: " + node);
    }

    public static Node replaceChild(androidx.appcompat.widget.wps.fc.dom4j.Node node, Node node2, Node node3) {
        if (!(node instanceof Branch)) {
            throw new DOMException((short) 3, "Children not allowed for this node: " + node);
        }
        List listContent = ((Branch) node).content();
        int iIndexOf = listContent.indexOf(node3);
        if (iIndexOf >= 0) {
            listContent.set(iIndexOf, node2);
            return node3;
        }
        throw new DOMException((short) 8, "Tried to replace a non existing child for node: " + node);
    }

    public static void replaceData(CharacterData characterData, int i10, int i11, String str) {
        if (characterData.isReadOnly()) {
            throw new DOMException((short) 7, "CharacterData node is read only: " + characterData);
        }
        if (i11 < 0) {
            throw new DOMException((short) 1, d.b("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        if (text != null) {
            int length = text.length();
            if (i10 < 0 || i10 >= length) {
                throw new DOMException((short) 1, d.b("No text at offset: ", i10));
            }
            StringBuffer stringBuffer = new StringBuffer(text);
            stringBuffer.replace(i10, i11 + i10, str);
            characterData.setText(stringBuffer.toString());
        }
    }

    public static void setData(CharacterData characterData, String str) {
        characterData.setText(str);
    }

    public static void setNodeValue(androidx.appcompat.widget.wps.fc.dom4j.Node node, String str) {
        node.setText(str);
    }

    public static void setPrefix(androidx.appcompat.widget.wps.fc.dom4j.Node node, String str) {
        notSupported();
    }

    public static String substringData(CharacterData characterData, int i10, int i11) {
        if (i11 < 0) {
            throw new DOMException((short) 1, d.b("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        int length = text != null ? text.length() : 0;
        if (i10 < 0 || i10 >= length) {
            throw new DOMException((short) 1, d.b("No text at offset: ", i10));
        }
        int i12 = i11 + i10;
        return i12 > length ? text.substring(i10) : text.substring(i10, i12);
    }

    public static boolean supports(androidx.appcompat.widget.wps.fc.dom4j.Node node, String str, String str2) {
        return false;
    }
}
