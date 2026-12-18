package androidx.appcompat.widget.wps.fc.dom4j.tree;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BackedList extends ArrayList {
    private AbstractBranch branch;
    private List branchContent;

    public BackedList(AbstractBranch abstractBranch, List list) {
        this(abstractBranch, list, list.size());
    }

    public BackedList(AbstractBranch abstractBranch, List list, int i10) {
        super(i10);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    public BackedList(AbstractBranch abstractBranch, List list, List list2) {
        super(list2);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int iIndexOf;
        int size = size();
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(j.h("Index value: ", i10, " is less than zero"));
        }
        if (i10 > size) {
            throw new IndexOutOfBoundsException(d.c("Index value: ", i10, " cannot be greater than the size: ", size));
        }
        if (size == 0) {
            iIndexOf = this.branchContent.size();
        } else {
            iIndexOf = i10 < size ? this.branchContent.indexOf(get(i10)) : this.branchContent.indexOf(get(size - 1)) + 1;
        }
        this.branch.addNode(iIndexOf, asNode(obj));
        super.add(i10, obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        this.branch.addNode(asNode(obj));
        return super.add(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        ensureCapacity(collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            add(i10, it.next());
            size--;
            i10++;
        }
        return size != 0;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureCapacity(collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            add(it.next());
            size--;
        }
        return size != 0;
    }

    public void addLocal(Object obj) {
        super.add(obj);
    }

    public Node asNode(Object obj) {
        if (obj instanceof Node) {
            return (Node) obj;
        }
        throw new IllegalAddException("This list must contain instances of Node. Invalid type: " + obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        for (Object obj : this) {
            this.branchContent.remove(obj);
            this.branch.childRemoved(asNode(obj));
        }
        super.clear();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        Object objRemove = super.remove(i10);
        if (objRemove != null) {
            this.branch.removeNode(asNode(objRemove));
        }
        return objRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        this.branch.removeNode(asNode(obj));
        return super.remove(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        int iIndexOf = this.branchContent.indexOf(get(i10));
        if (iIndexOf < 0) {
            iIndexOf = i10 == 0 ? 0 : a.d.API_PRIORITY_OTHER;
        }
        if (iIndexOf < this.branchContent.size()) {
            this.branch.removeNode(asNode(get(i10)));
            this.branch.addNode(iIndexOf, asNode(obj));
        } else {
            this.branch.removeNode(asNode(get(i10)));
            this.branch.addNode(asNode(obj));
        }
        this.branch.childAdded(asNode(obj));
        return super.set(i10, obj);
    }
}
