package androidx.appcompat.widget.wps.fc.dom4j.xpath;

import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.NodeFilter;
import androidx.appcompat.widget.wps.fc.dom4j.XPath;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.NamespaceContext;

/* JADX INFO: loaded from: classes.dex */
public class DefaultXPath implements XPath, NodeFilter, Serializable {
    private NamespaceContext namespaceContext;
    private String text;
    private XPath xpath;

    public DefaultXPath(String str) {
        this.text = str;
        this.xpath = parse(str);
    }

    public static XPath parse(String str) {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public boolean booleanValueOf(Object obj) {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public Object evaluate(Object obj) {
        return null;
    }

    public Object getCompareValue(Node node) {
        return valueOf(node);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public NamespaceContext getNamespaceContext() {
        return this.namespaceContext;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public String getText() {
        return this.text;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath, androidx.appcompat.widget.wps.fc.dom4j.NodeFilter
    public boolean matches(Node node) {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public Number numberValueOf(Object obj) {
        return null;
    }

    public void removeDuplicates(List list, Map map) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = map.get(it.next());
            if (hashSet.contains(obj)) {
                it.remove();
            } else {
                hashSet.add(obj);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public List selectNodes(Object obj) {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public List selectNodes(Object obj, XPath xPath) {
        List listSelectNodes = selectNodes(obj);
        xPath.sort(listSelectNodes);
        return listSelectNodes;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public List selectNodes(Object obj, XPath xPath, boolean z10) {
        List listSelectNodes = selectNodes(obj);
        xPath.sort(listSelectNodes, z10);
        return listSelectNodes;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public Object selectObject(Object obj) {
        return evaluate(obj);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public Node selectSingleNode(Object obj) {
        return null;
    }

    public void setNSContext(Object obj) {
        if (this.namespaceContext == null) {
            this.xpath.setNamespaceContext(DefaultNamespaceContext.create(obj));
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public void setNamespaceContext(NamespaceContext namespaceContext) {
        this.namespaceContext = namespaceContext;
        this.xpath.setNamespaceContext(namespaceContext);
    }

    public void setNamespaceContext1(NamespaceContext namespaceContext) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public void setNamespaceURIs(Map map) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public void sort(List list) {
        sort(list, false);
    }

    public void sort(List list, final Map map) {
        Collections.sort(list, new Comparator() { // from class: androidx.appcompat.widget.wps.fc.dom4j.xpath.DefaultXPath.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Object obj3 = map.get(obj);
                Object obj4 = map.get(obj2);
                if (obj3 == obj4) {
                    return 0;
                }
                if (obj3 instanceof Comparable) {
                    return ((Comparable) obj3).compareTo(obj4);
                }
                if (obj3 == null) {
                    return 1;
                }
                return (obj4 != null && obj3.equals(obj4)) ? 0 : -1;
            }
        });
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public void sort(List list, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        HashMap map = new HashMap(size);
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof Node) {
                Node node = (Node) obj;
                map.put(node, getCompareValue(node));
            }
        }
        sort(list, map);
        if (z10) {
            removeDuplicates(list, map);
        }
    }

    public String toString() {
        return "[XPath: " + this.xpath + "]";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.XPath
    public String valueOf(Object obj) {
        return "";
    }
}
