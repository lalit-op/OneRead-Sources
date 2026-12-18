package androidx.appcompat.widget.wps.fc.dom4j.dtd;

import alldocumentreader.office.viewer.filereader.utils.d;

/* JADX INFO: loaded from: classes.dex */
public class ElementDecl {
    private String model;
    private String name;

    public ElementDecl() {
    }

    public ElementDecl(String str, String str2) {
        this.name = str;
        this.model = str2;
    }

    public String getModel() {
        return this.model;
    }

    public String getName() {
        return this.name;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<!ELEMENT ");
        sb2.append(this.name);
        sb2.append(" ");
        return d.e(sb2, this.model, ">");
    }
}
