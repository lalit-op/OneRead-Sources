package c2;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1.b f4831a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f4834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f4835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f4836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f4837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4838i = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4832b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4833c = new HashMap();
    public final HashMap d = new HashMap();

    public final Rectangle a(int i10, String str) {
        if ("ctrTitle".equals(str)) {
            str = "title";
        }
        if (!(("title".equals(str) || "ctrTitle".equals(str) || "dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) ? false : true)) {
            g gVar = (g) this.f4833c.get(str);
            if (gVar != null) {
                return gVar.f4859a;
            }
            return null;
        }
        if (i10 <= 0) {
            return null;
        }
        HashMap map = this.d;
        g gVar2 = (g) map.get(Integer.valueOf(i10));
        if (gVar2 == null) {
            Iterator it = map.keySet().iterator();
            if (it.hasNext()) {
                gVar2 = (g) map.get(it.next());
            }
        }
        if (gVar2 != null) {
            return gVar2.f4859a;
        }
        return null;
    }

    public final i2.e b(int i10, String str) {
        if ("ctrTitle".equals(str)) {
            str = "title";
        }
        if (!(("title".equals(str) || "ctrTitle".equals(str) || "dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) ? false : true)) {
            g gVar = (g) this.f4833c.get(str);
            if (gVar != null) {
                return gVar.f4860b;
            }
            return null;
        }
        if (i10 <= 0) {
            return null;
        }
        HashMap map = this.d;
        g gVar2 = (g) map.get(Integer.valueOf(i10));
        if (gVar2 == null) {
            Iterator it = map.keySet().iterator();
            if (it.hasNext()) {
                gVar2 = (g) map.get(it.next());
            }
        }
        if (gVar2 != null) {
            return gVar2.f4860b;
        }
        return null;
    }
}
