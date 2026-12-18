package androidx.appcompat.widget.wps.fc.dom4j.dtd;

/* JADX INFO: loaded from: classes.dex */
public class InternalEntityDecl {
    private String name;
    private String value;

    public InternalEntityDecl() {
    }

    public InternalEntityDecl(String str, String str2) {
        this.name = str;
        this.value = str2;
    }

    private String escapeEntityValue(String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"') {
                str2 = "&#34;";
            } else if (cCharAt == '<') {
                str2 = "&#38;#60;";
            } else if (cCharAt == '>') {
                str2 = "&#62;";
            } else if (cCharAt == '&') {
                str2 = "&#38;#38;";
            } else if (cCharAt != '\'') {
                if (cCharAt < ' ') {
                    str2 = "&#" + ((int) cCharAt) + ";";
                } else {
                    stringBuffer.append(cCharAt);
                }
            } else {
                str2 = "&#39;";
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        String strSubstring;
        StringBuffer stringBuffer = new StringBuffer("<!ENTITY ");
        if (this.name.startsWith("%")) {
            stringBuffer.append("% ");
            strSubstring = this.name.substring(1);
        } else {
            strSubstring = this.name;
        }
        stringBuffer.append(strSubstring);
        stringBuffer.append(" \"");
        stringBuffer.append(escapeEntityValue(this.value));
        stringBuffer.append("\">");
        return stringBuffer.toString();
    }
}
