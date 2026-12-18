package androidx.appcompat.widget.wps.fc.dom4j.io;

import a.a;
import androidx.appcompat.widget.wps.fc.dom4j.Attribute;
import androidx.appcompat.widget.wps.fc.dom4j.CDATA;
import androidx.appcompat.widget.wps.fc.dom4j.Comment;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentException;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Entity;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction;
import androidx.appcompat.widget.wps.fc.dom4j.Text;
import androidx.appcompat.widget.wps.fc.dom4j.tree.NamespaceStack;
import java.util.List;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes.dex */
public class DOMWriter {
    private static final String[] DEFAULT_DOM_DOCUMENT_CLASSES = {"org.apache.xerces.dom.DocumentImpl", "gnu.xml.dom.DomDocument", "org.apache.crimson.tree.XmlDocument", "com.sun.xml.tree.XmlDocument", "oracle.xml.parser.v2.XMLDocument", "oracle.xml.parser.XMLDocument", "org.dom4j.dom.DOMDocument"};
    private static boolean loggedWarning = false;
    private Class domDocumentClass;
    private NamespaceStack namespaceStack = new NamespaceStack();

    public DOMWriter() {
    }

    public DOMWriter(Class cls) {
        this.domDocumentClass = cls;
    }

    public void appendDOMTree(Document document, Node node, CDATA cdata) {
        node.appendChild(document.createCDATASection(cdata.getText()));
    }

    public void appendDOMTree(Document document, Node node, Comment comment) {
        node.appendChild(document.createComment(comment.getText()));
    }

    public void appendDOMTree(Document document, Node node, Element element) {
        org.w3c.dom.Element elementCreateElementNS = document.createElementNS(element.getNamespaceURI(), element.getQualifiedName());
        int size = this.namespaceStack.size();
        Namespace namespace = element.getNamespace();
        if (isNamespaceDeclaration(namespace)) {
            this.namespaceStack.push(namespace);
            writeNamespace(elementCreateElementNS, namespace);
        }
        List listDeclaredNamespaces = element.declaredNamespaces();
        int size2 = listDeclaredNamespaces.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Namespace namespace2 = (Namespace) listDeclaredNamespaces.get(i10);
            if (isNamespaceDeclaration(namespace2)) {
                this.namespaceStack.push(namespace2);
                writeNamespace(elementCreateElementNS, namespace2);
            }
        }
        int iAttributeCount = element.attributeCount();
        for (int i11 = 0; i11 < iAttributeCount; i11++) {
            Attribute attribute = element.attribute(i11);
            elementCreateElementNS.setAttributeNS(attribute.getNamespaceURI(), attribute.getQualifiedName(), attribute.getValue());
        }
        appendDOMTree(document, elementCreateElementNS, element.content());
        node.appendChild(elementCreateElementNS);
        while (this.namespaceStack.size() > size) {
            this.namespaceStack.pop();
        }
    }

    public void appendDOMTree(Document document, Node node, Entity entity) {
        node.appendChild(document.createEntityReference(entity.getName()));
    }

    public void appendDOMTree(Document document, Node node, ProcessingInstruction processingInstruction) {
        node.appendChild(document.createProcessingInstruction(processingInstruction.getTarget(), processingInstruction.getText()));
    }

    public void appendDOMTree(Document document, Node node, String str) {
        node.appendChild(document.createTextNode(str));
    }

    public void appendDOMTree(Document document, Node node, List list) {
        String text;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof Element) {
                appendDOMTree(document, node, (Element) obj);
            } else {
                if (obj instanceof String) {
                    text = (String) obj;
                } else if (obj instanceof Text) {
                    text = ((Text) obj).getText();
                } else if (obj instanceof CDATA) {
                    appendDOMTree(document, node, (CDATA) obj);
                } else if (obj instanceof Comment) {
                    appendDOMTree(document, node, (Comment) obj);
                } else if (obj instanceof Entity) {
                    appendDOMTree(document, node, (Entity) obj);
                } else if (obj instanceof ProcessingInstruction) {
                    appendDOMTree(document, node, (ProcessingInstruction) obj);
                }
                appendDOMTree(document, node, text);
            }
        }
    }

    public String attributeNameForNamespace(Namespace namespace) {
        String prefix = namespace.getPrefix();
        return prefix.length() > 0 ? "xmlns:".concat(prefix) : "xmlns";
    }

    public Document createDomDocument(androidx.appcompat.widget.wps.fc.dom4j.Document document) throws DocumentException {
        Class cls = this.domDocumentClass;
        if (cls != null) {
            try {
                return (Document) cls.newInstance();
            } catch (Exception e4) {
                throw new DocumentException("Could not instantiate an instance of DOM Document with class: ".concat(this.domDocumentClass.getName()), e4);
            }
        }
        Document documentCreateDomDocumentViaJAXP = createDomDocumentViaJAXP();
        if (documentCreateDomDocumentViaJAXP != null) {
            return documentCreateDomDocumentViaJAXP;
        }
        Class domDocumentClass = getDomDocumentClass();
        try {
            return (Document) domDocumentClass.newInstance();
        } catch (Exception e10) {
            throw new DocumentException("Could not instantiate an instance of DOM Document with class: ".concat(domDocumentClass.getName()), e10);
        }
    }

    public Document createDomDocument(androidx.appcompat.widget.wps.fc.dom4j.Document document, DOMImplementation dOMImplementation) {
        return dOMImplementation.createDocument(null, null, null);
    }

    public Document createDomDocumentViaJAXP() {
        try {
            return JAXPHelper.createDocument(false, true);
        } catch (Throwable th2) {
            if (loggedWarning) {
                return null;
            }
            loggedWarning = true;
            if (!SAXHelper.isVerboseErrorReporting()) {
                return null;
            }
            th2.printStackTrace();
            return null;
        }
    }

    public Class getDomDocumentClass() {
        Class<?> cls = this.domDocumentClass;
        if (cls == null) {
            int length = DEFAULT_DOM_DOCUMENT_CLASSES.length;
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    cls = Class.forName(DEFAULT_DOM_DOCUMENT_CLASSES[i10], true, DOMWriter.class.getClassLoader());
                    if (cls != null) {
                        break;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return cls;
    }

    public boolean isNamespaceDeclaration(Namespace namespace) {
        String uri;
        return (namespace == null || namespace == Namespace.NO_NAMESPACE || namespace == Namespace.XML_NAMESPACE || (uri = namespace.getURI()) == null || uri.length() <= 0 || this.namespaceStack.contains(namespace)) ? false : true;
    }

    public void resetNamespaceStack() {
        this.namespaceStack.clear();
        this.namespaceStack.push(Namespace.XML_NAMESPACE);
    }

    public void setDomDocumentClass(Class cls) {
        this.domDocumentClass = cls;
    }

    public void setDomDocumentClassName(String str) throws DocumentException {
        try {
            this.domDocumentClass = Class.forName(str, true, DOMWriter.class.getClassLoader());
        } catch (Exception e4) {
            throw new DocumentException(a.d("Could not load the DOM Document class: ", str), e4);
        }
    }

    public Document write(androidx.appcompat.widget.wps.fc.dom4j.Document document) throws DocumentException {
        if (document instanceof Document) {
            return (Document) document;
        }
        resetNamespaceStack();
        Document documentCreateDomDocument = createDomDocument(document);
        appendDOMTree(documentCreateDomDocument, documentCreateDomDocument, document.content());
        this.namespaceStack.clear();
        return documentCreateDomDocument;
    }

    public Document write(androidx.appcompat.widget.wps.fc.dom4j.Document document, DOMImplementation dOMImplementation) {
        if (document instanceof Document) {
            return (Document) document;
        }
        resetNamespaceStack();
        Document documentCreateDomDocument = createDomDocument(document, dOMImplementation);
        appendDOMTree(documentCreateDomDocument, documentCreateDomDocument, document.content());
        this.namespaceStack.clear();
        return documentCreateDomDocument;
    }

    public void writeNamespace(org.w3c.dom.Element element, Namespace namespace) {
        element.setAttribute(attributeNameForNamespace(namespace), namespace.getURI());
    }
}
