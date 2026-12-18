package androidx.appcompat.widget.wps.fc.dom4j.util;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class PerThreadSingleton implements SingletonStrategy {
    private String singletonClassName = null;
    private ThreadLocal perThreadCache = new ThreadLocal();

    @Override // androidx.appcompat.widget.wps.fc.dom4j.util.SingletonStrategy
    public Object instance() {
        Object objNewInstance;
        WeakReference weakReference = (WeakReference) this.perThreadCache.get();
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        try {
            try {
                objNewInstance = Thread.currentThread().getContextClassLoader().loadClass(this.singletonClassName).newInstance();
            } catch (Exception unused) {
                objNewInstance = null;
            }
        } catch (Exception unused2) {
            objNewInstance = Class.forName(this.singletonClassName).newInstance();
        }
        this.perThreadCache.set(new WeakReference(objNewInstance));
        return objNewInstance;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.util.SingletonStrategy
    public void reset() {
        this.perThreadCache = new ThreadLocal();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String str) {
        this.singletonClassName = str;
    }
}
