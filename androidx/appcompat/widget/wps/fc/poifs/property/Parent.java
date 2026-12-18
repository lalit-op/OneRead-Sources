package androidx.appcompat.widget.wps.fc.poifs.property;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public interface Parent extends Child {
    void addChild(Property property);

    Iterator getChildren();

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Child
    void setNextChild(Child child);

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Child
    void setPreviousChild(Child child);
}
