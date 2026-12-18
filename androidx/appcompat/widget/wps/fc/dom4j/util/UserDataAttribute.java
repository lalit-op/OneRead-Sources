package androidx.appcompat.widget.wps.fc.dom4j.util;

import androidx.appcompat.widget.wps.fc.dom4j.QName;
import androidx.appcompat.widget.wps.fc.dom4j.tree.DefaultAttribute;

/* JADX INFO: loaded from: classes.dex */
public class UserDataAttribute extends DefaultAttribute {
    private Object data;

    public UserDataAttribute(QName qName) {
        super(qName);
    }

    public UserDataAttribute(QName qName, String str) {
        super(qName, str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractAttribute, androidx.appcompat.widget.wps.fc.dom4j.Attribute
    public Object getData() {
        return this.data;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractAttribute, androidx.appcompat.widget.wps.fc.dom4j.Attribute
    public void setData(Object obj) {
        this.data = obj;
    }
}
