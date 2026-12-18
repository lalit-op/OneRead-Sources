package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ElementIterator extends FilterIterator {
    public ElementIterator(Iterator it) {
        super(it);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.FilterIterator
    public boolean matches(Object obj) {
        return obj instanceof Element;
    }
}
