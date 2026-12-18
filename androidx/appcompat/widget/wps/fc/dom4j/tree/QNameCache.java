package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class QNameCache {
    private DocumentFactory documentFactory;
    protected Map noNamespaceCache = Collections.synchronizedMap(new WeakHashMap());
    protected Map namespaceCache = Collections.synchronizedMap(new WeakHashMap());

    public QNameCache() {
    }

    public QNameCache(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    public Map createMap() {
        return Collections.synchronizedMap(new HashMap());
    }

    public QName createQName(String str) {
        return new QName(str);
    }

    public QName createQName(String str, Namespace namespace) {
        return new QName(str, namespace);
    }

    public QName createQName(String str, Namespace namespace, String str2) {
        return new QName(str, namespace, str2);
    }

    public QName get(String str) {
        QName qName;
        if (str != null) {
            qName = (QName) this.noNamespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        this.noNamespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public QName get(String str, Namespace namespace) {
        QName qName;
        Map namespaceCache = getNamespaceCache(namespace);
        if (str != null) {
            qName = (QName) namespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str, namespace);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        namespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public QName get(String str, Namespace namespace, String str2) {
        QName qName;
        Map namespaceCache = getNamespaceCache(namespace);
        if (str != null) {
            qName = (QName) namespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str, namespace, str2);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        namespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public QName get(String str, String str2) {
        int iIndexOf = str.indexOf(58);
        return iIndexOf < 0 ? get(str, Namespace.get(str2)) : get(str.substring(iIndexOf + 1), Namespace.get(str.substring(0, iIndexOf), str2));
    }

    public Map getNamespaceCache(Namespace namespace) {
        if (namespace == Namespace.NO_NAMESPACE) {
            return this.noNamespaceCache;
        }
        Map map = namespace != null ? (Map) this.namespaceCache.get(namespace) : null;
        if (map != null) {
            return map;
        }
        Map mapCreateMap = createMap();
        this.namespaceCache.put(namespace, mapCreateMap);
        return mapCreateMap;
    }

    public List getQNames() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.noNamespaceCache.values());
        Iterator it = this.namespaceCache.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((Map) it.next()).values());
        }
        return arrayList;
    }

    public QName intern(QName qName) {
        return get(qName.getName(), qName.getNamespace(), qName.getQualifiedName());
    }
}
