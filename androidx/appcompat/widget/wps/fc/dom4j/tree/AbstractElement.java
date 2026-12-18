package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Attribute;
import androidx.appcompat.widget.wps.fc.dom4j.CDATA;
import androidx.appcompat.widget.wps.fc.dom4j.CharacterData;
import androidx.appcompat.widget.wps.fc.dom4j.Comment;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Entity;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import androidx.appcompat.widget.wps.fc.dom4j.Text;
import androidx.appcompat.widget.wps.fc.dom4j.Visitor;
import androidx.appcompat.widget.wps.fc.dom4j.io.OutputFormat;
import androidx.appcompat.widget.wps.fc.dom4j.io.XMLWriter;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractElement extends AbstractBranch implements Element {
    private static final DocumentFactory DOCUMENT_FACTORY = DocumentFactory.getInstance();
    protected static final Iterator EMPTY_ITERATOR;
    protected static final List EMPTY_LIST;
    protected static final boolean USE_STRINGVALUE_SEPARATOR = false;
    protected static final boolean VERBOSE_TOSTRING = false;

    static {
        List list = Collections.EMPTY_LIST;
        EMPTY_LIST = list;
        EMPTY_ITERATOR = list.iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
        int iAttributeCount = attributeCount();
        for (int i10 = 0; i10 < iAttributeCount; i10++) {
            visitor.visit(attribute(i10));
        }
        int iNodeCount = nodeCount();
        for (int i11 = 0; i11 < iNodeCount; i11++) {
            node(i11).accept(visitor);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(Attribute attribute) {
        if (attribute.getParent() != null) {
            throw new IllegalAddException((Element) this, (Node) attribute, "The Attribute already has an existing parent \"" + attribute.getParent().getQualifiedName() + "\"");
        }
        if (attribute.getValue() != null) {
            attributeList().add(attribute);
            childAdded(attribute);
        } else {
            Attribute attribute2 = attribute(attribute.getQName());
            if (attribute2 != null) {
                remove(attribute2);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(CDATA cdata) {
        addNode(cdata);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Comment comment) {
        addNode(comment);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Element element) {
        addNode(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(Entity entity) {
        addNode(entity);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(Namespace namespace) {
        addNode(namespace);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == 1) {
            add((Element) node);
            return;
        }
        if (nodeType == 2) {
            add((Attribute) node);
            return;
        }
        if (nodeType == 3) {
            add((Text) node);
            return;
        }
        if (nodeType == 4) {
            add((CDATA) node);
            return;
        }
        if (nodeType == 5) {
            add((Entity) node);
            return;
        }
        if (nodeType == 7) {
            add((ProcessingInstruction) node);
            return;
        }
        if (nodeType == 8) {
            add((Comment) node);
        } else if (nodeType != 13) {
            invalidNodeTypeAddException(node);
        } else {
            add((Namespace) node);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(ProcessingInstruction processingInstruction) {
        addNode(processingInstruction);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(Text text) {
        addNode(text);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addAttribute(QName qName, String str) {
        Attribute attribute = attribute(qName);
        if (str != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else {
                attribute.setValue(str);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addAttribute(String str, String str2) {
        Attribute attribute = attribute(str);
        if (str2 != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else {
                attribute.setValue(str2);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addCDATA(String str) {
        addNewNode(getDocumentFactory().createCDATA(str));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addComment(String str) {
        addNewNode(getDocumentFactory().createComment(str));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(String str) {
        Namespace namespaceForPrefix;
        String strSubstring;
        DocumentFactory documentFactory = getDocumentFactory();
        int iIndexOf = str.indexOf(":");
        if (iIndexOf > 0) {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            namespaceForPrefix = getNamespaceForPrefix(strSubstring2);
            if (namespaceForPrefix == null) {
                throw new IllegalAddException("No such namespace prefix: " + strSubstring2 + " is in scope on: " + this + " so cannot add element: " + str);
            }
        } else {
            namespaceForPrefix = getNamespaceForPrefix("");
            strSubstring = str;
        }
        Element elementCreateElement = namespaceForPrefix != null ? documentFactory.createElement(documentFactory.createQName(strSubstring, namespaceForPrefix)) : documentFactory.createElement(str);
        addNewNode(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addEntity(String str, String str2) {
        addNewNode(getDocumentFactory().createEntity(str, str2));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addNamespace(String str, String str2) {
        addNewNode(getDocumentFactory().createNamespace(str, str2));
        return this;
    }

    public void addNewNode(int i10, Node node) {
        contentList().add(i10, node);
        childAdded(node);
    }

    public void addNewNode(Node node) {
        contentList().add(node);
        childAdded(node);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void addNode(int i10, Node node) {
        if (node.getParent() == null) {
            addNewNode(i10, node);
            return;
        }
        throw new IllegalAddException((Element) this, node, "The Node already has an existing parent of \"" + node.getParent().getQualifiedName() + "\"");
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void addNode(Node node) {
        if (node.getParent() == null) {
            addNewNode(node);
            return;
        }
        throw new IllegalAddException((Element) this, node, "The Node already has an existing parent of \"" + node.getParent().getQualifiedName() + "\"");
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addProcessingInstruction(String str, String str2) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addProcessingInstruction(String str, Map map) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element addText(String str) {
        addNewNode(getDocumentFactory().createText(str));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List additionalNamespaces() {
        List listContentList = contentList();
        int size = listContentList.size();
        BackedList backedListCreateResultList = createResultList();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Namespace) {
                Namespace namespace = (Namespace) obj;
                if (!namespace.equals(getNamespace())) {
                    backedListCreateResultList.addLocal(namespace);
                }
            }
        }
        return backedListCreateResultList;
    }

    public List additionalNamespaces(String str) {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Namespace) {
                Namespace namespace = (Namespace) obj;
                if (!str.equals(namespace.getURI())) {
                    backedListCreateResultList.addLocal(namespace);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void appendAttributes(Element element) {
        int iAttributeCount = element.attributeCount();
        for (int i10 = 0; i10 < iAttributeCount; i10++) {
            Attribute attribute = element.attribute(i10);
            if (attribute.supportsParent()) {
                addAttribute(attribute.getQName(), attribute.getValue());
            } else {
                add(attribute);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String asXML() {
        try {
            StringWriter stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter, new OutputFormat());
            xMLWriter.write((Element) this);
            xMLWriter.flush();
            return stringWriter.toString();
        } catch (IOException e4) {
            throw new RuntimeException("IOException while generating textual representation: " + e4.getMessage());
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(int i10) {
        return (Attribute) attributeList().get(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(QName qName) {
        List listAttributeList = attributeList();
        int size = listAttributeList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Attribute attribute = (Attribute) listAttributeList.get(i10);
            if (qName.equals(attribute.getQName())) {
                return attribute;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(String str) {
        List listAttributeList = attributeList();
        int size = listAttributeList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Attribute attribute = (Attribute) listAttributeList.get(i10);
            if (str.equals(attribute.getName())) {
                return attribute;
            }
        }
        return null;
    }

    public Attribute attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public int attributeCount() {
        return attributeList().size();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Iterator attributeIterator() {
        return attributeList().iterator();
    }

    public abstract List attributeList();

    public abstract List attributeList(int i10);

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String attributeValue(QName qName) {
        Attribute attribute = attribute(qName);
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String attributeValue(QName qName, String str) {
        String strAttributeValue = attributeValue(qName);
        return strAttributeValue != null ? strAttributeValue : str;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String attributeValue(String str) {
        Attribute attribute = attribute(str);
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String attributeValue(String str, String str2) {
        String strAttributeValue = attributeValue(str);
        return strAttributeValue != null ? strAttributeValue : str2;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List attributes() {
        return new ContentListFacade(this, attributeList());
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void childAdded(Node node) {
        if (node != null) {
            node.setParent(this);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void childRemoved(Node node) {
        if (node != null) {
            node.setParent(null);
            node.setDocument(null);
        }
    }

    public List createAttributeList() {
        return createAttributeList(5);
    }

    public List createAttributeList(int i10) {
        return new ArrayList(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element createCopy() {
        Element elementCreateElement = createElement(getQName());
        elementCreateElement.appendAttributes(this);
        elementCreateElement.appendContent(this);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element createCopy(QName qName) {
        Element elementCreateElement = createElement(qName);
        elementCreateElement.appendAttributes(this);
        elementCreateElement.appendContent(this);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element createCopy(String str) {
        Element elementCreateElement = createElement(str);
        elementCreateElement.appendAttributes(this);
        elementCreateElement.appendContent(this);
        return elementCreateElement;
    }

    public Element createElement(QName qName) {
        return getDocumentFactory().createElement(qName);
    }

    public Element createElement(String str) {
        return getDocumentFactory().createElement(str);
    }

    public Iterator createSingleIterator(Object obj) {
        return new SingleIterator(obj);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List declaredNamespaces() {
        BackedList backedListCreateResultList = createResultList();
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Namespace) {
                backedListCreateResultList.addLocal(obj);
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element element(QName qName) {
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Element) {
                Element element = (Element) obj;
                if (qName.equals(element.getQName())) {
                    return element;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element element(String str) {
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Element) {
                Element element = (Element) obj;
                if (str.equals(element.getName())) {
                    return element;
                }
            }
        }
        return null;
    }

    public Element element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Iterator elementIterator() {
        return elements().iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Iterator elementIterator(QName qName) {
        return elements(qName).iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Iterator elementIterator(String str) {
        return elements(str).iterator();
    }

    public Iterator elementIterator(String str, Namespace namespace) {
        return elementIterator(getDocumentFactory().createQName(str, namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String elementText(QName qName) {
        Element element = element(qName);
        if (element != null) {
            return element.getText();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String elementText(String str) {
        Element element = element(str);
        if (element != null) {
            return element.getText();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String elementTextTrim(QName qName) {
        Element element = element(qName);
        if (element != null) {
            return element.getTextTrim();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String elementTextTrim(String str) {
        Element element = element(str);
        if (element != null) {
            return element.getTextTrim();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List elements() {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Element) {
                backedListCreateResultList.addLocal(obj);
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List elements(QName qName) {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Element) {
                Element element = (Element) obj;
                if (qName.equals(element.getQName())) {
                    backedListCreateResultList.addLocal(element);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List elements(String str) {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Element) {
                Element element = (Element) obj;
                if (str.equals(element.getName())) {
                    backedListCreateResultList.addLocal(element);
                }
            }
        }
        return backedListCreateResultList;
    }

    public List elements(String str, Namespace namespace) {
        return elements(getDocumentFactory().createQName(str, namespace));
    }

    public void ensureAttributesCapacity(int i10) {
        if (i10 > 1) {
            List listAttributeList = attributeList();
            if (listAttributeList instanceof ArrayList) {
                ((ArrayList) listAttributeList).ensureCapacity(i10);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Object getData() {
        return getText();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory;
        QName qName = getQName();
        return (qName == null || (documentFactory = qName.getDocumentFactory()) == null) ? DOCUMENT_FACTORY : documentFactory;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getName() {
        return getQName().getName();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Namespace getNamespaceForPrefix(String str) {
        Namespace namespaceForPrefix;
        if (str == null) {
            str = "";
        }
        if (str.equals(getNamespacePrefix())) {
            return getNamespace();
        }
        if (str.equals(ContentTypes.EXTENSION_XML)) {
            return Namespace.XML_NAMESPACE;
        }
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Namespace) {
                Namespace namespace = (Namespace) obj;
                if (str.equals(namespace.getPrefix())) {
                    return namespace;
                }
            }
        }
        Element parent = getParent();
        if (parent != null && (namespaceForPrefix = parent.getNamespaceForPrefix(str)) != null) {
            return namespaceForPrefix;
        }
        if (str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Namespace getNamespaceForURI(String str) {
        if (str == null || str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        if (str.equals(getNamespaceURI())) {
            return getNamespace();
        }
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Namespace) {
                Namespace namespace = (Namespace) obj;
                if (str.equals(namespace.getURI())) {
                    return namespace;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public List getNamespacesForURI(String str) {
        BackedList backedListCreateResultList = createResultList();
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if ((obj instanceof Namespace) && ((Namespace) obj).getURI().equals(str)) {
                backedListCreateResultList.addLocal(obj);
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public short getNodeType() {
        return (short) 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getPath(Element element) {
        if (this == element) {
            return ".";
        }
        Element parent = getParent();
        if (parent == null) {
            return PackagingURIHelper.FORWARD_SLASH_STRING + getXPathNameStep();
        }
        if (parent == element) {
            return getXPathNameStep();
        }
        return parent.getPath(element) + PackagingURIHelper.FORWARD_SLASH_STRING + getXPathNameStep();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public QName getQName(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(":");
        if (iIndexOf > 0) {
            strSubstring = str.substring(0, iIndexOf);
            str = str.substring(iIndexOf + 1);
        } else {
            strSubstring = "";
        }
        Namespace namespaceForPrefix = getNamespaceForPrefix(strSubstring);
        return namespaceForPrefix != null ? getDocumentFactory().createQName(str, namespaceForPrefix) : getDocumentFactory().createQName(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getStringValue() {
        List listContentList = contentList();
        int size = listContentList.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return getContentAsStringValue(listContentList.get(0));
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < size; i10++) {
            String contentAsStringValue = getContentAsStringValue(listContentList.get(i10));
            if (contentAsStringValue.length() > 0) {
                stringBuffer.append(contentAsStringValue);
            }
        }
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getUniquePath(Element element) {
        int iIndexOf;
        Element parent = getParent();
        if (parent == null) {
            return PackagingURIHelper.FORWARD_SLASH_STRING + getXPathNameStep();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (parent != element) {
            stringBuffer.append(parent.getUniquePath(element));
            stringBuffer.append(PackagingURIHelper.FORWARD_SLASH_STRING);
        }
        stringBuffer.append(getXPathNameStep());
        List listElements = parent.elements(getQName());
        if (listElements.size() > 1 && (iIndexOf = listElements.indexOf(this)) >= 0) {
            stringBuffer.append("[");
            stringBuffer.append(Integer.toString(iIndexOf + 1));
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }

    public String getXPathNameStep() {
        String namespaceURI = getNamespaceURI();
        if (namespaceURI == null || namespaceURI.length() == 0) {
            return getName();
        }
        String namespacePrefix = getNamespacePrefix();
        if (namespacePrefix != null && namespacePrefix.length() != 0) {
            return getQualifiedName();
        }
        return "*[name()='" + getName() + "']";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public Node getXPathResult(int i10) {
        Node node = node(i10);
        return (node == null || node.supportsParent()) ? node : node.asXPathResult(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean hasMixedContent() {
        List listContentList = contentList();
        if (listContentList != null && !listContentList.isEmpty() && listContentList.size() >= 2) {
            Iterator it = listContentList.iterator();
            Class<?> cls = null;
            while (it.hasNext()) {
                Class<?> cls2 = it.next().getClass();
                if (cls2 != cls) {
                    if (cls != null) {
                        return true;
                    }
                    cls = cls2;
                }
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int indexOf(Node node) {
        return contentList().indexOf(node);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean isRootElement() {
        Document document = getDocument();
        return document != null && document.getRootElement() == this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean isTextOnly() {
        List listContentList = contentList();
        if (listContentList != null && !listContentList.isEmpty()) {
            for (Object obj : listContentList) {
                if (!(obj instanceof CharacterData) && !(obj instanceof String)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Node node(int i10) {
        Object obj;
        if (i10 >= 0) {
            List listContentList = contentList();
            if (i10 < listContentList.size() && (obj = listContentList.get(i10)) != null) {
                return obj instanceof Node ? (Node) obj : getDocumentFactory().createText(obj.toString());
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int nodeCount() {
        return contentList().size();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Iterator nodeIterator() {
        return contentList().iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void normalize() {
        List listContentList = contentList();
        int i10 = 0;
        while (true) {
            Text text = null;
            while (i10 < listContentList.size()) {
                Node node = (Node) listContentList.get(i10);
                if (node instanceof Text) {
                    Text text2 = (Text) node;
                    String text3 = text2.getText();
                    if (text != null) {
                        text.appendText(text3);
                    } else if (text3 != null && text3.length() > 0) {
                        i10++;
                        text = text2;
                    }
                    remove(text2);
                } else {
                    if (node instanceof Element) {
                        ((Element) node).normalize();
                    }
                    i10++;
                }
            }
            return;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public ProcessingInstruction processingInstruction(String str) {
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                if (str.equals(processingInstruction.getName())) {
                    return processingInstruction;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public List processingInstructions() {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                backedListCreateResultList.addLocal(obj);
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public List processingInstructions(String str) {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                if (str.equals(processingInstruction.getName())) {
                    backedListCreateResultList.addLocal(processingInstruction);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(Attribute attribute) {
        List listAttributeList = attributeList();
        boolean zRemove = listAttributeList.remove(attribute);
        if (zRemove) {
            childRemoved(attribute);
            return zRemove;
        }
        Attribute attribute2 = attribute(attribute.getQName());
        if (attribute2 == null) {
            return zRemove;
        }
        listAttributeList.remove(attribute2);
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(CDATA cdata) {
        return removeNode(cdata);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Comment comment) {
        return removeNode(comment);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Element element) {
        return removeNode(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(Entity entity) {
        return removeNode(entity);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(Namespace namespace) {
        return removeNode(namespace);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == 1) {
            return remove((Element) node);
        }
        if (nodeType == 2) {
            return remove((Attribute) node);
        }
        if (nodeType == 3) {
            return remove((Text) node);
        }
        if (nodeType == 4) {
            return remove((CDATA) node);
        }
        if (nodeType == 5) {
            return remove((Entity) node);
        }
        if (nodeType == 7) {
            return remove((ProcessingInstruction) node);
        }
        if (nodeType == 8) {
            return remove((Comment) node);
        }
        if (nodeType != 13) {
            return false;
        }
        return remove((Namespace) node);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(ProcessingInstruction processingInstruction) {
        return removeNode(processingInstruction);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(Text text) {
        return removeNode(text);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public boolean removeNode(Node node) {
        boolean zRemove = contentList().remove(node);
        if (zRemove) {
            childRemoved(node);
        }
        return zRemove;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean removeProcessingInstruction(String str) {
        Iterator it = contentList().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) next).getName())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setAttributeValue(QName qName, String str) {
        addAttribute(qName, str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setAttributeValue(String str, String str2) {
        addAttribute(str, str2);
    }

    public void setAttributes(Attributes attributes, NamespaceStack namespaceStack, boolean z10) {
        int length = attributes.getLength();
        if (length > 0) {
            DocumentFactory documentFactory = getDocumentFactory();
            if (length == 1) {
                String qName = attributes.getQName(0);
                if (z10 || !qName.startsWith("xmlns")) {
                    String uri = attributes.getURI(0);
                    String localName = attributes.getLocalName(0);
                    add(documentFactory.createAttribute(this, namespaceStack.getAttributeQName(uri, localName, qName), attributes.getValue(0)));
                    return;
                }
                return;
            }
            List listAttributeList = attributeList(length);
            listAttributeList.clear();
            for (int i10 = 0; i10 < length; i10++) {
                String qName2 = attributes.getQName(i10);
                if (z10 || !qName2.startsWith("xmlns")) {
                    String uri2 = attributes.getURI(i10);
                    String localName2 = attributes.getLocalName(i10);
                    Attribute attributeCreateAttribute = documentFactory.createAttribute(this, namespaceStack.getAttributeQName(uri2, localName2, qName2), attributes.getValue(i10));
                    listAttributeList.add(attributeCreateAttribute);
                    childAdded(attributeCreateAttribute);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setData(Object obj) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setName(String str) {
        setQName(getDocumentFactory().createQName(str));
    }

    public void setNamespace(Namespace namespace) {
        setQName(getDocumentFactory().createQName(getName(), namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setText(String str) {
        List listContentList = contentList();
        if (listContentList != null) {
            Iterator it = listContentList.iterator();
            while (it.hasNext()) {
                short nodeType = ((Node) it.next()).getNodeType();
                if (nodeType == 3 || nodeType == 4 || nodeType == 5) {
                    it.remove();
                }
            }
        }
        addText(str);
    }

    public String toString() {
        String namespaceURI = getNamespaceURI();
        if (namespaceURI == null || namespaceURI.length() <= 0) {
            return super.toString() + " [Element: <" + getQualifiedName() + " attributes: " + attributeList() + "/>]";
        }
        return super.toString() + " [Element: <" + getQualifiedName() + " uri: " + namespaceURI + " attributes: " + attributeList() + "/>]";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void write(Writer writer) throws IOException {
        new XMLWriter(writer, new OutputFormat()).write((Element) this);
    }
}
