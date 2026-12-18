package androidx.appcompat.widget.wps.fc.dom4j.io;

import androidx.appcompat.widget.wps.fc.dom4j.Branch;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.tree.NamespaceStack;
import java.util.ArrayList;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public class DOMReader {
    private DocumentFactory factory;
    private NamespaceStack namespaceStack;

    public DOMReader() {
        DocumentFactory documentFactory = DocumentFactory.getInstance();
        this.factory = documentFactory;
        this.namespaceStack = new NamespaceStack(documentFactory);
    }

    public DOMReader(DocumentFactory documentFactory) {
        this.factory = documentFactory;
        this.namespaceStack = new NamespaceStack(documentFactory);
    }

    private String getPrefix(String str) {
        int iIndexOf = str.indexOf(58, 5);
        return iIndexOf != -1 ? str.substring(iIndexOf + 1) : "";
    }

    public void clearNamespaceStack() {
        this.namespaceStack.clear();
        NamespaceStack namespaceStack = this.namespaceStack;
        Namespace namespace = Namespace.XML_NAMESPACE;
        if (namespaceStack.contains(namespace)) {
            return;
        }
        this.namespaceStack.push(namespace);
    }

    public Document createDocument() {
        return getDocumentFactory().createDocument();
    }

    public DocumentFactory getDocumentFactory() {
        return this.factory;
    }

    public Namespace getNamespace(String str, String str2) {
        return getDocumentFactory().createNamespace(str, str2);
    }

    public Document read(org.w3c.dom.Document document) {
        if (document instanceof Document) {
            return (Document) document;
        }
        Document documentCreateDocument = createDocument();
        clearNamespaceStack();
        NodeList childNodes = document.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            readTree(childNodes.item(i10), documentCreateDocument);
        }
        return documentCreateDocument;
    }

    public void readElement(Node node, Branch branch) {
        Node namedItem;
        int size = this.namespaceStack.size();
        String namespaceURI = node.getNamespaceURI();
        node.getPrefix();
        NamedNodeMap attributes = node.getAttributes();
        if (attributes != null && namespaceURI == null && (namedItem = attributes.getNamedItem("xmlns")) != null) {
            namespaceURI = namedItem.getNodeValue();
        }
        Element elementAddElement = branch.addElement(this.namespaceStack.getQName(namespaceURI, node.getLocalName(), node.getNodeName()));
        if (attributes != null) {
            int length = attributes.getLength();
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = attributes.item(i10);
                String nodeName = nodeItem.getNodeName();
                if (nodeName.startsWith("xmlns")) {
                    elementAddElement.add(this.namespaceStack.addNamespace(getPrefix(nodeName), nodeItem.getNodeValue()));
                } else {
                    arrayList.add(nodeItem);
                }
            }
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Node node2 = (Node) arrayList.get(i11);
                elementAddElement.addAttribute(this.namespaceStack.getQName(node2.getNamespaceURI(), node2.getLocalName(), node2.getNodeName()), node2.getNodeValue());
            }
        }
        NodeList childNodes = node.getChildNodes();
        int length2 = childNodes.getLength();
        for (int i12 = 0; i12 < length2; i12++) {
            readTree(childNodes.item(i12), elementAddElement);
        }
        while (this.namespaceStack.size() > size) {
            this.namespaceStack.pop();
        }
    }

    public void readTree(Node node, Branch branch) {
        Document document;
        boolean z10 = branch instanceof Element;
        Element element = null;
        if (z10) {
            document = null;
            element = (Element) branch;
        } else {
            document = (Document) branch;
        }
        switch (node.getNodeType()) {
            case 1:
                readElement(node, branch);
                break;
            case 3:
                element.addText(node.getNodeValue());
                break;
            case 4:
                element.addCDATA(node.getNodeValue());
                break;
            case 5:
                Node firstChild = node.getFirstChild();
                element.addEntity(node.getNodeName(), firstChild != null ? firstChild.getNodeValue() : "");
                break;
            case 6:
                element.addEntity(node.getNodeName(), node.getNodeValue());
                break;
            case 7:
                if (!z10) {
                    ((Document) branch).addProcessingInstruction(node.getNodeName(), node.getNodeValue());
                } else {
                    ((Element) branch).addProcessingInstruction(node.getNodeName(), node.getNodeValue());
                }
                break;
            case 8:
                if (!z10) {
                    ((Document) branch).addComment(node.getNodeValue());
                } else {
                    ((Element) branch).addComment(node.getNodeValue());
                }
                break;
            case 10:
                DocumentType documentType = (DocumentType) node;
                document.addDocType(documentType.getName(), documentType.getPublicId(), documentType.getSystemId());
                break;
        }
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.factory = documentFactory;
        this.namespaceStack.setDocumentFactory(documentFactory);
    }
}
