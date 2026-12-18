package androidx.appcompat.widget.wps.fc.dom4j.io;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class DispatchHandler implements ElementHandler {
    private ElementHandler defaultHandler;
    private boolean atRoot = true;
    private String path = PackagingURIHelper.FORWARD_SLASH_STRING;
    private ArrayList pathStack = new ArrayList();
    private ArrayList handlerStack = new ArrayList();
    private HashMap handlers = new HashMap();

    public void addHandler(String str, ElementHandler elementHandler) {
        this.handlers.put(str, elementHandler);
    }

    public boolean containsHandler(String str) {
        return this.handlers.containsKey(str);
    }

    public int getActiveHandlerCount() {
        return this.handlerStack.size();
    }

    public ElementHandler getHandler(String str) {
        return (ElementHandler) this.handlers.get(str);
    }

    public String getPath() {
        return this.path;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
    public void onEnd(ElementPath elementPath) {
        ElementHandler elementHandler;
        HashMap map = this.handlers;
        if (map == null || !map.containsKey(this.path)) {
            if (this.handlerStack.isEmpty() && (elementHandler = this.defaultHandler) != null) {
            }
            ArrayList arrayList = this.pathStack;
            this.path = (String) arrayList.remove(arrayList.size() - 1);
            if (this.pathStack.size() == 0) {
                this.atRoot = true;
            }
        }
        elementHandler = (ElementHandler) this.handlers.get(this.path);
        ArrayList arrayList2 = this.handlerStack;
        arrayList2.remove(arrayList2.size() - 1);
        elementHandler.onEnd(elementPath);
        ArrayList arrayList3 = this.pathStack;
        this.path = (String) arrayList3.remove(arrayList3.size() - 1);
        if (this.pathStack.size() == 0) {
            this.atRoot = true;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
    public void onStart(ElementPath elementPath) {
        ElementHandler elementHandler;
        Element current = elementPath.getCurrent();
        this.pathStack.add(this.path);
        if (this.atRoot) {
            this.path += current.getName();
            this.atRoot = false;
        } else {
            this.path += PackagingURIHelper.FORWARD_SLASH_STRING + current.getName();
        }
        HashMap map = this.handlers;
        if (map != null && map.containsKey(this.path)) {
            elementHandler = (ElementHandler) this.handlers.get(this.path);
            this.handlerStack.add(elementHandler);
        } else if (!this.handlerStack.isEmpty() || (elementHandler = this.defaultHandler) == null) {
            return;
        }
        elementHandler.onStart(elementPath);
    }

    public ElementHandler removeHandler(String str) {
        return (ElementHandler) this.handlers.remove(str);
    }

    public void resetHandlers() {
        this.atRoot = true;
        this.path = PackagingURIHelper.FORWARD_SLASH_STRING;
        this.pathStack.clear();
        this.handlerStack.clear();
        this.handlers.clear();
        this.defaultHandler = null;
    }

    public void setDefaultHandler(ElementHandler elementHandler) {
        this.defaultHandler = elementHandler;
    }
}
