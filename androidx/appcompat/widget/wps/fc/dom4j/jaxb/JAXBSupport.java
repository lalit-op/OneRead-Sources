package androidx.appcompat.widget.wps.fc.dom4j.jaxb;

/* JADX INFO: loaded from: classes.dex */
abstract class JAXBSupport {
    private ClassLoader classloader;
    private String contextPath;

    public JAXBSupport(String str) {
        this.contextPath = str;
    }

    public JAXBSupport(String str, ClassLoader classLoader) {
        this.contextPath = str;
        this.classloader = classLoader;
    }
}
