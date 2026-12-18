package androidx.appcompat.widget.wps.fc.dom4j.util;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import androidx.appcompat.widget.wps.fc.dom4j.tree.DefaultElement;

/* JADX INFO: loaded from: classes.dex */
public class UserDataElement extends DefaultElement {
    private Object data;

    public UserDataElement(QName qName) {
        super(qName);
    }

    public UserDataElement(String str) {
        super(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.DefaultElement, androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Object clone() {
        UserDataElement userDataElement = (UserDataElement) super.clone();
        if (userDataElement != this) {
            userDataElement.data = getCopyOfUserData();
        }
        return userDataElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public Element createElement(QName qName) {
        Element elementCreateElement = getDocumentFactory().createElement(qName);
        elementCreateElement.setData(getCopyOfUserData());
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public Element createElement(String str) {
        Element elementCreateElement = getDocumentFactory().createElement(str);
        elementCreateElement.setData(getCopyOfUserData());
        return elementCreateElement;
    }

    public Object getCopyOfUserData() {
        return this.data;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public Object getData() {
        return this.data;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement, androidx.appcompat.widget.wps.fc.dom4j.Element
    public void setData(Object obj) {
        this.data = obj;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractElement
    public String toString() {
        return super.toString() + " userData: " + this.data;
    }
}
