package androidx.appcompat.widget.wps.fc.dom4j;

import a.a;
import alldocumentreader.office.viewer.filereader.utils.d;

/* JADX INFO: loaded from: classes.dex */
public class InvalidXPathException extends IllegalArgumentException {
    private static final long serialVersionUID = 3257009869058881592L;

    public InvalidXPathException(String str) {
        super(a.d("Invalid XPath expression: ", str));
    }

    public InvalidXPathException(String str, String str2) {
        super("Invalid XPath expression: " + str + " " + str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InvalidXPathException(String str, Throwable th2) {
        StringBuilder sbF = d.f("Invalid XPath expression: '", str, "'. Caused by: ");
        sbF.append(th2.getMessage());
        super(sbF.toString());
    }
}
