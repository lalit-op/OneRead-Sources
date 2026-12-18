package androidx.appcompat.widget.wps.fc.util;

/* JADX INFO: loaded from: classes.dex */
public class SystemOutLogger extends POILogger {
    private String _cat;

    @Override // androidx.appcompat.widget.wps.fc.util.POILogger
    public boolean check(int i10) {
        int i11;
        try {
            i11 = Integer.parseInt(System.getProperty("poi.log.level", POILogger.WARN + ""));
        } catch (SecurityException unused) {
            i11 = POILogger.DEBUG;
        }
        return i10 >= i11;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.POILogger
    public void initialize(String str) {
        this._cat = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.POILogger
    public void log(int i10, Object obj) {
        log(i10, obj, (Throwable) null);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.POILogger
    public void log(int i10, Object obj, Throwable th2) {
        if (check(i10)) {
            System.out.println("[" + this._cat + "] " + obj);
            if (th2 != null) {
                th2.printStackTrace(System.out);
            }
        }
    }
}
