package androidx.appcompat.widget.wps.fc.dom4j.io;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;

/* JADX INFO: loaded from: classes.dex */
class SAXModifyElementHandler implements ElementHandler {
    private ElementModifier elemModifier;
    private Element modifiedElement;

    public SAXModifyElementHandler(ElementModifier elementModifier) {
        this.elemModifier = elementModifier;
    }

    public Element getModifiedElement() {
        return this.modifiedElement;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #0 {Exception -> 0x0071, blocks: (B:2:0x0000, B:4:0x000a, B:6:0x001a, B:7:0x0037, B:13:0x0062, B:15:0x0066, B:8:0x003b, B:10:0x0041, B:12:0x0051), top: B:20:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
    public void onEnd(ElementPath elementPath) {
        try {
            Element current = elementPath.getCurrent();
            Element parent = current.getParent();
            if (parent == null) {
                if (current.isRootElement()) {
                    Element elementModifyElement = this.elemModifier.modifyElement((Element) current.clone());
                    this.modifiedElement = elementModifyElement;
                    if (elementModifyElement != null) {
                        elementModifyElement.setDocument(current.getDocument());
                        current.getDocument().setRootElement(this.modifiedElement);
                    }
                }
                if (elementPath instanceof ElementStack) {
                    ElementStack elementStack = (ElementStack) elementPath;
                    elementStack.popElement();
                    elementStack.pushElement(this.modifiedElement);
                }
            }
            Element elementModifyElement2 = this.elemModifier.modifyElement((Element) current.clone());
            this.modifiedElement = elementModifyElement2;
            if (elementModifyElement2 != null) {
                elementModifyElement2.setParent(current.getParent());
                this.modifiedElement.setDocument(current.getDocument());
                parent.content().set(parent.indexOf(current), this.modifiedElement);
            }
            current.detach();
            if (elementPath instanceof ElementStack) {
                ElementStack elementStack2 = (ElementStack) elementPath;
                elementStack2.popElement();
                elementStack2.pushElement(this.modifiedElement);
            }
        } catch (Exception e4) {
            throw new SAXModifyException(e4);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
    public void onStart(ElementPath elementPath) {
        this.modifiedElement = elementPath.getCurrent();
    }
}
