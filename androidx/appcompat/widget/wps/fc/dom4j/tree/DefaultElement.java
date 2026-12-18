package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Attribute;
import androidx.appcompat.widget.wps.fc.dom4j.Branch;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DefaultElement extends AbstractElement {
    private static final transient DocumentFactory DOCUMENT_FACTORY = DocumentFactory.getInstance();
    private Object attributes;
    private Object content;
    private Branch parentBranch;
    private QName qname;

    public DefaultElement(QName qName) {
        this.qname = qName;
    }

    public DefaultElement(QName qName, int i10) {
        this.qname = qName;
        if (i10 > 1) {
            this.attributes = new ArrayList(i10);
        }
    }

    public DefaultElement(String str) {
        this.qname = DOCUMENT_FACTORY.createQName(str);
    }

    public DefaultElement(String str, Namespace namespace) {
        this.qname = DOCUMENT_FACTORY.createQName(str, namespace);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public void add(Attribute attribute) {
        if (attribute.getParent() != null) {
            throw new IllegalAddException((Element) this, (Node) attribute, "The Attribute already has an existing parent \"" + attribute.getParent().getQualifiedName() + "\"");
        }
        if (attribute.getValue() == null) {
            Attribute attribute2 = attribute(attribute.getQName());
            if (attribute2 != null) {
                remove(attribute2);
                return;
            }
            return;
        }
        if (this.attributes == null) {
            this.attributes = attribute;
        } else {
            attributeList().add(attribute);
        }
        childAdded(attribute);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public void addNewNode(Node node) {
        Object obj = this.content;
        if (obj == null) {
            this.content = node;
        } else if (obj instanceof List) {
            ((List) obj).add(node);
        } else {
            List listCreateContentList = createContentList();
            listCreateContentList.add(obj);
            listCreateContentList.add(node);
            this.content = listCreateContentList;
        }
        childAdded(node);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public List additionalNamespaces() {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Namespace)) {
                return createEmptyList();
            }
            Namespace namespace = (Namespace) obj;
            return namespace.equals(getNamespace()) ? createEmptyList() : createSingleResultList(namespace);
        }
        List list = (List) obj;
        int size = list.size();
        BackedList backedListCreateResultList = createResultList();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof Namespace) {
                Namespace namespace2 = (Namespace) obj2;
                if (!namespace2.equals(getNamespace())) {
                    backedListCreateResultList.addLocal(namespace2);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public List additionalNamespaces(String str) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (obj instanceof Namespace) {
                Namespace namespace = (Namespace) obj;
                if (!str.equals(namespace.getURI())) {
                    return createSingleResultList(namespace);
                }
            }
            return createEmptyList();
        }
        List list = (List) obj;
        BackedList backedListCreateResultList = createResultList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof Namespace) {
                Namespace namespace2 = (Namespace) obj2;
                if (!str.equals(namespace2.getURI())) {
                    backedListCreateResultList.addLocal(namespace2);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(int i10) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (Attribute) ((List) obj).get(i10);
        }
        if (obj == null || i10 != 0) {
            return null;
        }
        return (Attribute) obj;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(QName qName) {
        Object obj = this.attributes;
        if (!(obj instanceof List)) {
            if (obj == null) {
                return null;
            }
            Attribute attribute = (Attribute) obj;
            if (qName.equals(attribute.getQName())) {
                return attribute;
            }
            return null;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Attribute attribute2 = (Attribute) list.get(i10);
            if (qName.equals(attribute2.getQName())) {
                return attribute2;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Attribute attribute(String str) {
        Object obj = this.attributes;
        if (!(obj instanceof List)) {
            if (obj == null) {
                return null;
            }
            Attribute attribute = (Attribute) obj;
            if (str.equals(attribute.getName())) {
                return attribute;
            }
            return null;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Attribute attribute2 = (Attribute) list.get(i10);
            if (str.equals(attribute2.getName())) {
                return attribute2;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public Attribute attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public int attributeCount() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Iterator attributeIterator() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        return obj != null ? createSingleIterator(obj) : AbstractElement.EMPTY_ITERATOR;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public List attributeList() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj == null) {
            List listCreateAttributeList = createAttributeList();
            this.attributes = listCreateAttributeList;
            return listCreateAttributeList;
        }
        List listCreateAttributeList2 = createAttributeList();
        listCreateAttributeList2.add(obj);
        this.attributes = listCreateAttributeList2;
        return listCreateAttributeList2;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public List attributeList(int i10) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        List listCreateAttributeList = createAttributeList(i10);
        if (obj == null) {
            this.attributes = listCreateAttributeList;
            return listCreateAttributeList;
        }
        listCreateAttributeList.add(obj);
        this.attributes = listCreateAttributeList;
        return listCreateAttributeList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public List attributes() {
        return new ContentListFacade(this, attributeList());
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void clearContent() {
        if (this.content != null) {
            contentRemoved();
            this.content = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Object clone() {
        DefaultElement defaultElement = (DefaultElement) super.clone();
        if (defaultElement != this) {
            defaultElement.content = null;
            defaultElement.attributes = null;
            defaultElement.appendAttributes(this);
            defaultElement.appendContent(this);
        }
        return defaultElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public List contentList() {
        Object obj = this.content;
        if (obj instanceof List) {
            return (List) obj;
        }
        List listCreateContentList = createContentList();
        if (obj != null) {
            listCreateContentList.add(obj);
        }
        this.content = listCreateContentList;
        return listCreateContentList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public List declaredNamespaces() {
        BackedList backedListCreateResultList = createResultList();
        Object obj = this.content;
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                if (obj2 instanceof Namespace) {
                    backedListCreateResultList.addLocal(obj2);
                }
            }
        } else if (obj instanceof Namespace) {
            backedListCreateResultList.addLocal(obj);
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element element(QName qName) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Element)) {
                return null;
            }
            Element element = (Element) obj;
            if (qName.equals(element.getQName())) {
                return element;
            }
            return null;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof Element) {
                Element element2 = (Element) obj2;
                if (qName.equals(element2.getQName())) {
                    return element2;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Element element(String str) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (!(obj instanceof Element)) {
                return null;
            }
            Element element = (Element) obj;
            if (str.equals(element.getName())) {
                return element;
            }
            return null;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof Element) {
                Element element2 = (Element) obj2;
                if (str.equals(element2.getName())) {
                    return element2;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public Element element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Document getDocument() {
        Branch branch = this.parentBranch;
        if (branch instanceof Document) {
            return (Document) branch;
        }
        if (branch instanceof Element) {
            return ((Element) branch).getDocument();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory = this.qname.getDocumentFactory();
        return documentFactory != null ? documentFactory : DOCUMENT_FACTORY;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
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
        Object obj = this.content;
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                if (obj2 instanceof Namespace) {
                    Namespace namespace = (Namespace) obj2;
                    if (str.equals(namespace.getPrefix())) {
                        return namespace;
                    }
                }
            }
        } else if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (str.equals(namespace2.getPrefix())) {
                return namespace2;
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

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Namespace getNamespaceForURI(String str) {
        if (str == null || str.length() <= 0) {
            return Namespace.NO_NAMESPACE;
        }
        if (str.equals(getNamespaceURI())) {
            return getNamespace();
        }
        Object obj = this.content;
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                if (obj2 instanceof Namespace) {
                    Namespace namespace = (Namespace) obj2;
                    if (str.equals(namespace.getURI())) {
                        return namespace;
                    }
                }
            }
        } else if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (str.equals(namespace2.getURI())) {
                return namespace2;
            }
        }
        Element parent = getParent();
        if (parent != null) {
            return parent.getNamespaceForURI(str);
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Element getParent() {
        Branch branch = this.parentBranch;
        if (branch instanceof Element) {
            return (Element) branch;
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public QName getQName() {
        return this.qname;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getStringValue() {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            return obj != null ? getContentAsStringValue(obj) : "";
        }
        List list = (List) obj;
        int size = list.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return getContentAsStringValue(list.get(0));
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < size; i10++) {
            String contentAsStringValue = getContentAsStringValue(list.get(i10));
            if (contentAsStringValue.length() > 0) {
                stringBuffer.append(contentAsStringValue);
            }
        }
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getText() {
        Object obj = this.content;
        if (obj instanceof List) {
            return super.getText();
        }
        return obj != null ? getContentAsText(obj) : "";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int indexOf(Node node) {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).indexOf(node);
        }
        return (obj == null || !obj.equals(node)) ? -1 : 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Node node(int i10) {
        Object obj;
        if (i10 < 0) {
            return null;
        }
        Object obj2 = this.content;
        if (obj2 instanceof List) {
            List list = (List) obj2;
            if (i10 >= list.size()) {
                return null;
            }
            obj = list.get(i10);
        } else {
            if (i10 != 0) {
                obj2 = null;
            }
            obj = obj2;
        }
        if (obj != null) {
            return obj instanceof Node ? (Node) obj : new DefaultText(obj.toString());
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int nodeCount() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Iterator nodeIterator() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        return obj != null ? createSingleIterator(obj) : AbstractElement.EMPTY_ITERATOR;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public ProcessingInstruction processingInstruction(String str) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (!(obj instanceof ProcessingInstruction)) {
                return null;
            }
            ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
            if (str.equals(processingInstruction.getName())) {
                return processingInstruction;
            }
            return null;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction2 = (ProcessingInstruction) obj2;
                if (str.equals(processingInstruction2.getName())) {
                    return processingInstruction2;
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public List processingInstructions() {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            return obj instanceof ProcessingInstruction ? createSingleResultList(obj) : createEmptyList();
        }
        List list = (List) obj;
        BackedList backedListCreateResultList = createResultList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof ProcessingInstruction) {
                backedListCreateResultList.addLocal(obj2);
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public List processingInstructions(String str) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (obj instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                if (str.equals(processingInstruction.getName())) {
                    return createSingleResultList(processingInstruction);
                }
            }
            return createEmptyList();
        }
        List list = (List) obj;
        BackedList backedListCreateResultList = createResultList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction2 = (ProcessingInstruction) obj2;
                if (str.equals(processingInstruction2.getName())) {
                    backedListCreateResultList.addLocal(processingInstruction2);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public boolean remove(Attribute attribute) {
        Attribute attribute2;
        Object obj = this.attributes;
        boolean z10 = true;
        if (obj instanceof List) {
            List list = (List) obj;
            boolean zRemove = list.remove(attribute);
            if (zRemove || (attribute2 = attribute(attribute.getQName())) == null) {
                z10 = zRemove;
            } else {
                list.remove(attribute2);
            }
        } else if (obj == null || !(attribute.equals(obj) || attribute.getQName().equals(((Attribute) obj).getQName()))) {
            z10 = false;
        } else {
            this.attributes = null;
        }
        if (z10) {
            childRemoved(attribute);
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public boolean removeNode(Node node) {
        boolean zRemove;
        Object obj = this.content;
        if (obj == null) {
            zRemove = false;
        } else if (obj == node) {
            this.content = null;
            zRemove = true;
        } else if (obj instanceof List) {
            zRemove = ((List) obj).remove(node);
        } else {
            zRemove = false;
        }
        if (zRemove) {
            childRemoved(node);
        }
        return zRemove;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean removeProcessingInstruction(String str) {
        Object obj = this.content;
        if (!(obj instanceof List)) {
            if (!(obj instanceof ProcessingInstruction) || !str.equals(((ProcessingInstruction) obj).getName())) {
                return false;
            }
            this.content = null;
            return true;
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) next).getName())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public void setAttributeList(List list) {
        this.attributes = list;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setAttributes(List list) {
        if (list instanceof ContentListFacade) {
            list = ((ContentListFacade) list).getBackingList();
        }
        this.attributes = list;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void setContent(List list) {
        Node nodeCreateText;
        contentRemoved();
        if (list instanceof ContentListFacade) {
            list = ((ContentListFacade) list).getBackingList();
        }
        if (list == null) {
            this.content = null;
            return;
        }
        int size = list.size();
        List listCreateContentList = createContentList(size);
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof Node) {
                nodeCreateText = (Node) obj;
                Element parent = nodeCreateText.getParent();
                if (parent != null && parent != this) {
                    nodeCreateText = (Node) nodeCreateText.clone();
                }
            } else {
                if (obj != null) {
                    nodeCreateText = getDocumentFactory().createText(obj.toString());
                }
            }
            listCreateContentList.add(nodeCreateText);
            childAdded(nodeCreateText);
        }
        this.content = listCreateContentList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setDocument(Document document) {
        if ((this.parentBranch instanceof Document) || document != null) {
            this.parentBranch = document;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setParent(Element element) {
        if ((this.parentBranch instanceof Element) || element != null) {
            this.parentBranch = element;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setQName(QName qName) {
        this.qname = qName;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean supportsParent() {
        return true;
    }
}
