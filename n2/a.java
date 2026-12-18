package n2;

import a.i;
import j2.h;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final GregorianCalendar f14659h = new GregorianCalendar();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f14660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f14661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14662c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f14664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q1.b f14665g = new q1.b(1);

    public a(short s10) {
        this.f14661b = s10;
    }

    public void a() {
        this.f14660a = null;
        this.f14664f = null;
        q1.b bVar = this.f14665g;
        if (bVar != null) {
            bVar.a();
            this.f14665g = null;
        }
    }

    public final short b() {
        Object obj = this.f14665g.f15381b.get((short) 0);
        if (obj != null) {
            return ((Short) obj).shortValue();
        }
        return (short) -1;
    }

    public final r2.e c() {
        return this.f14660a.f14675a.f(this.f14663e);
    }

    public final Date d(boolean z10) {
        Object obj;
        int i10;
        if (this.f14661b != 0 || (obj = this.f14664f) == null) {
            return null;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int iFloor = (int) Math.floor(dDoubleValue);
        int iA = (int) i.a(dDoubleValue, iFloor, 8.64E7d, 0.5d);
        int i11 = z10 ? 1904 : 1900;
        if (z10) {
            i10 = 1;
        } else {
            i10 = iFloor < 61 ? 0 : -1;
        }
        GregorianCalendar gregorianCalendar = f14659h;
        gregorianCalendar.clear();
        gregorianCalendar.set(i11, 0, iFloor + i10, 0, 0, 0);
        gregorianCalendar.set(14, iA);
        return gregorianCalendar.getTime();
    }

    public final int e() {
        Object obj = this.f14665g.f15381b.get((short) 2);
        if (obj != null) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    public final double f() {
        Object obj;
        if (this.f14661b != 0 || (obj = this.f14664f) == null) {
            return Double.NaN;
        }
        return ((Double) obj).doubleValue();
    }

    public final int g() {
        Object obj = this.f14665g.f15381b.get((short) 1);
        if (obj != null) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    public final h h() {
        d dVar = this.f14660a;
        Object obj = this.f14665g.f15381b.get((short) 4);
        int iIntValue = obj != null ? ((Integer) obj).intValue() : -1;
        if (iIntValue < 0) {
            dVar.getClass();
        } else if (iIntValue < dVar.f14695w.size()) {
            return (h) dVar.f14695w.get(iIntValue);
        }
        return null;
    }

    public final int i() {
        Object obj;
        if (this.f14661b != 1 || (obj = this.f14664f) == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    public final void j(h hVar) {
        if (this.f14660a.j() == 2) {
            q1.b bVar = this.f14665g;
            d dVar = this.f14660a;
            if (dVar.f14695w == null) {
                dVar.f14695w = new ArrayList();
            }
            int size = dVar.f14695w.size();
            dVar.f14695w.add(size, hVar);
            bVar.b((short) 4, Integer.valueOf(size));
        }
    }
}
