package androidx.appcompat.widget.wps.fc.dom4j.io;

import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;

/* JADX INFO: loaded from: classes.dex */
class PruningDispatchHandler extends DispatchHandler {
    @Override // androidx.appcompat.widget.wps.fc.dom4j.io.DispatchHandler, androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
    public void onEnd(ElementPath elementPath) {
        super.onEnd(elementPath);
        if (getActiveHandlerCount() == 0) {
            elementPath.getCurrent().detach();
        }
    }
}
