package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentType;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.xml.sax.EntityResolver;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDocument extends AbstractDocument {
    protected static final Iterator EMPTY_ITERATOR;
    protected static final List EMPTY_LIST;
    private List content;
    private DocumentType docType;
    private DocumentFactory documentFactory = DocumentFactory.getInstance();
    private transient EntityResolver entityResolver;
    private String name;
    private Element rootElement;

    static {
        List list = Collections.EMPTY_LIST;
        EMPTY_LIST = list;
        EMPTY_ITERATOR = list.iterator();
    }

    public DefaultDocument() {
    }

    public DefaultDocument(DocumentType documentType) {
        this.docType = documentType;
    }

    public DefaultDocument(Element element) {
        this.rootElement = element;
    }

    public DefaultDocument(Element element, DocumentType documentType) {
        this.rootElement = element;
        this.docType = documentType;
    }

    public DefaultDocument(String str) {
        this.name = str;
    }

    public DefaultDocument(String str, Element element, DocumentType documentType) {
        this.name = str;
        this.rootElement = element;
        this.docType = documentType;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public Document addDocType(String str, String str2, String str3) {
        setDocType(getDocumentFactory().createDocType(str, str2, str3));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void addNode(int i10, Node node) {
        if (node != null) {
            Document document = node.getDocument();
            if (document == null || document == this) {
                contentList().add(i10, node);
                childAdded(node);
            } else {
                throw new IllegalAddException(this, node, "The Node already has an existing document: " + document);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void addNode(Node node) {
        if (node != null) {
            Document document = node.getDocument();
            if (document == null || document == this) {
                contentList().add(node);
                childAdded(node);
            } else {
                throw new IllegalAddException(this, node, "The Node already has an existing document: " + document);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void clearContent() {
        contentRemoved();
        this.content = null;
        this.rootElement = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Object clone() {
        DefaultDocument defaultDocument = (DefaultDocument) super.clone();
        defaultDocument.rootElement = null;
        defaultDocument.content = null;
        defaultDocument.appendContent(this);
        return defaultDocument;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public List contentList() {
        if (this.content == null) {
            List listCreateContentList = createContentList();
            this.content = listCreateContentList;
            Element element = this.rootElement;
            if (element != null) {
                listCreateContentList.add(element);
            }
        }
        return this.content;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public DocumentType getDocType() {
        return this.docType;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public EntityResolver getEntityResolver() {
        return this.entityResolver;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getName() {
        return this.name;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public Element getRootElement() {
        return this.rootElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractDocument, androidx.appcompat.widget.wps.fc.dom4j.Document
    public String getXMLEncoding() {
        return this.encoding;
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
                backedListCreateResultList.add(obj);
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
                    backedListCreateResultList.add(processingInstruction);
                }
            }
        }
        return backedListCreateResultList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public boolean removeNode(Node node) {
        if (node == this.rootElement) {
            this.rootElement = null;
        }
        if (!contentList().remove(node)) {
            return false;
        }
        childRemoved(node);
        return true;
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

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractDocument
    public void rootElementAdded(Element element) {
        this.rootElement = element;
        element.setDocument(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void setContent(List list) {
        this.rootElement = null;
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
                Node node = (Node) obj;
                Document document = node.getDocument();
                if (document != null && document != this) {
                    node = (Node) node.clone();
                }
                if (node instanceof Element) {
                    if (this.rootElement != null) {
                        throw new IllegalAddException("A document may only contain one root element: " + list);
                    }
                    this.rootElement = (Element) node;
                }
                listCreateContentList.add(node);
                childAdded(node);
            }
        }
        this.content = listCreateContentList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public void setDocType(DocumentType documentType) {
        this.docType = documentType;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public void setEntityResolver(EntityResolver entityResolver) {
        this.entityResolver = entityResolver;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setName(String str) {
        this.name = str;
    }
}
