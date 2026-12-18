package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Branch;
import androidx.appcompat.widget.wps.fc.dom4j.Comment;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBranch extends AbstractNode implements Branch {
    protected static final int DEFAULT_CONTENT_LIST_SIZE = 5;

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Comment comment) {
        addNode(comment);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Element element) {
        addNode(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == 1) {
            add((Element) node);
            return;
        }
        if (nodeType == 7) {
            add((ProcessingInstruction) node);
        } else if (nodeType != 8) {
            invalidNodeTypeAddException(node);
        } else {
            add((Comment) node);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(ProcessingInstruction processingInstruction) {
        addNode(processingInstruction);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(QName qName) {
        Element elementCreateElement = getDocumentFactory().createElement(qName);
        add(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(String str) {
        Element elementCreateElement = getDocumentFactory().createElement(str);
        add(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(String str, String str2) {
        Element elementCreateElement = getDocumentFactory().createElement(str, str2);
        add(elementCreateElement);
        return elementCreateElement;
    }

    public Element addElement(String str, String str2, String str3) {
        return addElement(getDocumentFactory().createQName(str, Namespace.get(str2, str3)));
    }

    public abstract void addNode(int i10, Node node);

    public abstract void addNode(Node node);

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void appendContent(Branch branch) {
        int iNodeCount = branch.nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            add((Node) branch.node(i10).clone());
        }
    }

    public abstract void childAdded(Node node);

    public abstract void childRemoved(Node node);

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public List content() {
        return new ContentListFacade(this, contentList());
    }

    public abstract List contentList();

    public void contentRemoved() {
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof Node) {
                childRemoved((Node) obj);
            }
        }
    }

    public List createContentList() {
        return new ArrayList(5);
    }

    public List createContentList(int i10) {
        return new ArrayList(i10);
    }

    public List createEmptyList() {
        return new BackedList(this, contentList(), 0);
    }

    public BackedList createResultList() {
        return new BackedList(this, contentList());
    }

    public List createSingleResultList(Object obj) {
        BackedList backedList = new BackedList(this, contentList(), 1);
        backedList.addLocal(obj);
        return backedList;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element elementByID(String str) {
        int iNodeCount = nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            Node node = node(i10);
            if (node instanceof Element) {
                Element element = (Element) node;
                String strElementID = elementID(element);
                if (strElementID != null && strElementID.equals(str)) {
                    return element;
                }
                Element elementElementByID = element.elementByID(str);
                if (elementElementByID != null) {
                    return elementElementByID;
                }
            }
        }
        return null;
    }

    public String elementID(Element element) {
        return element.attributeValue("ID");
    }

    public String getContentAsStringValue(Object obj) {
        if (!(obj instanceof Node)) {
            return obj instanceof String ? (String) obj : "";
        }
        Node node = (Node) obj;
        short nodeType = node.getNodeType();
        return (nodeType == 1 || nodeType == 3 || nodeType == 4 || nodeType == 5) ? node.getStringValue() : "";
    }

    public String getContentAsText(Object obj) {
        if (!(obj instanceof Node)) {
            return obj instanceof String ? (String) obj : "";
        }
        Node node = (Node) obj;
        short nodeType = node.getNodeType();
        return (nodeType == 3 || nodeType == 4 || nodeType == 5) ? node.getText() : "";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getText() {
        List listContentList = contentList();
        if (listContentList == null) {
            return "";
        }
        int size = listContentList.size();
        if (size < 1) {
            return "";
        }
        String contentAsText = getContentAsText(listContentList.get(0));
        if (size == 1) {
            return contentAsText;
        }
        StringBuffer stringBuffer = new StringBuffer(contentAsText);
        for (int i10 = 1; i10 < size; i10++) {
            stringBuffer.append(getContentAsText(listContentList.get(i10)));
        }
        return stringBuffer.toString();
    }

    public String getTextTrim() {
        String text = getText();
        StringBuffer stringBuffer = new StringBuffer();
        StringTokenizer stringTokenizer = new StringTokenizer(text);
        while (stringTokenizer.hasMoreTokens()) {
            stringBuffer.append(stringTokenizer.nextToken());
            if (stringTokenizer.hasMoreTokens()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean hasContent() {
        return nodeCount() > 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int indexOf(Node node) {
        return contentList().indexOf(node);
    }

    public void invalidNodeTypeAddException(Node node) {
        throw new IllegalAddException("Invalid node type. Cannot add node: " + node + " to this branch: " + this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean isReadOnly() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Node node(int i10) {
        Object obj = contentList().get(i10);
        if (obj instanceof Node) {
            return (Node) obj;
        }
        if (obj instanceof String) {
            return getDocumentFactory().createText(obj.toString());
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public int nodeCount() {
        return contentList().size();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Iterator nodeIterator() {
        return contentList().iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Comment comment) {
        return removeNode(comment);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Element element) {
        return removeNode(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == 1) {
            return remove((Element) node);
        }
        if (nodeType == 7) {
            return remove((ProcessingInstruction) node);
        }
        if (nodeType == 8) {
            return remove((Comment) node);
        }
        invalidNodeTypeAddException(node);
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(ProcessingInstruction processingInstruction) {
        return removeNode(processingInstruction);
    }

    public abstract boolean removeNode(Node node);

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void setProcessingInstructions(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            addNode((ProcessingInstruction) it.next());
        }
    }
}
