package c2;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1.b f4825a;
    public HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f4828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4829f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4830g = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f4826b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f4827c = new HashMap();

    public final Rectangle a(int i10, String str) {
        g gVar;
        if (("title".equals(str) || "ctrTitle".equals(str) || "dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) ? false : true) {
            if (i10 <= 0 || (gVar = (g) this.f4827c.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return gVar.f4859a;
        }
        g gVar2 = (g) this.f4826b.get(str);
        if (gVar2 != null) {
            return gVar2.f4859a;
        }
        return null;
    }

    public final i2.e b(int i10, String str) {
        g gVar;
        if (("title".equals(str) || "ctrTitle".equals(str) || "dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) ? false : true) {
            if (i10 <= 0 || (gVar = (g) this.f4827c.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return gVar.f4860b;
        }
        g gVar2 = (g) this.f4826b.get(str);
        if (gVar2 != null) {
            return gVar2.f4860b;
        }
        return null;
    }
}
