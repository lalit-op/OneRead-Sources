package androidx.appcompat.widget.wps.fc.dom4j;

import a.a;
import alldocumentreader.office.viewer.filereader.utils.d;

/* JADX INFO: loaded from: classes.dex */
public class XPathException extends RuntimeException {
    private String xpath;

    public XPathException(String str) {
        super(a.d("Exception occurred evaluting XPath: ", str));
        this.xpath = str;
    }

    public XPathException(String str, String str2) {
        super("Exception occurred evaluting XPath: " + str + " " + str2);
        this.xpath = str;
    }

    public String getXPath() {
        return this.xpath;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XPathException(String str, Exception exc) {
        StringBuilder sbF = d.f("Exception occurred evaluting XPath: ", str, ". Exception: ");
        sbF.append(exc.getMessage());
        super(sbF.toString());
        this.xpath = str;
    }
}
