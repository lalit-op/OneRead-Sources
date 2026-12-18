package androidx.appcompat.widget.wps.fc.dom4j;

/* JADX INFO: loaded from: classes.dex */
public interface ElementPath {
    void addHandler(String str, ElementHandler elementHandler);

    Element getCurrent();

    Element getElement(int i10);

    String getPath();

    void removeHandler(String str);

    int size();
}
