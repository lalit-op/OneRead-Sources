package t2;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import wb.d7;
import wb.i3;
import wb.j;
import wb.k3;
import wb.l4;
import wb.o3;
import wb.t3;
import wb.z4;

/* JADX INFO: loaded from: classes.dex */
public final class f implements k3, z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16172c;

    public f(int i10) {
        this.f16170a = i10;
        if (i10 != 1) {
            this.f16171b = new l2.a(0, 0, 0, 0);
            this.f16172c = new e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #0 {all -> 0x00f3, blocks: (B:13:0x0063, B:14:0x0067, B:16:0x006d, B:17:0x0073, B:18:0x008f, B:21:0x009a, B:22:0x00a1, B:24:0x00a3, B:25:0x00b1, B:27:0x00b3, B:29:0x00b7, B:32:0x00be, B:33:0x00bf), top: B:58:0x0063, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6 A[Catch: SQLiteException -> 0x00f1, all -> 0x0179, TryCatch #4 {SQLiteException -> 0x00f1, blocks: (B:12:0x0027, B:34:0x00c7, B:36:0x00dc, B:38:0x00e2, B:40:0x00ed, B:39:0x00e6, B:44:0x00f4, B:45:0x00fc), top: B:64:0x0027, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0129 A[Catch: all -> 0x0179, PHI: r10
  0x0129: PHI (r10v19 int) = (r10v2 int), (r10v0 int) binds: [B:11:0x0025, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0179, blocks: (B:4:0x0011, B:5:0x0013, B:47:0x0129, B:52:0x0168, B:51:0x0154, B:12:0x0027, B:34:0x00c7, B:36:0x00dc, B:38:0x00e2, B:40:0x00ed, B:39:0x00e6, B:44:0x00f4, B:45:0x00fc, B:46:0x00fd), top: B:59:0x0011, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154 A[Catch: all -> 0x0179, TryCatch #1 {all -> 0x0179, blocks: (B:4:0x0011, B:5:0x0013, B:47:0x0129, B:52:0x0168, B:51:0x0154, B:12:0x0027, B:34:0x00c7, B:36:0x00dc, B:38:0x00e2, B:40:0x00ed, B:39:0x00e6, B:44:0x00f4, B:45:0x00fc, B:46:0x00fd), top: B:59:0x0011, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0099 A[SYNTHETIC] */
    @Override // wb.k3
    public final void a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        o3 o3Var;
        j jVar;
        long jLongValue;
        d7 d7Var = (d7) this.f16172c;
        d7Var.zzaB().b();
        d7Var.c();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th3) {
                d7Var.t = false;
                d7Var.w();
                throw th3;
            }
        }
        ArrayList<Long> arrayList = d7Var.x;
        l.h(arrayList);
        d7Var.x = null;
        if (i10 == 200) {
            if (th2 == null) {
                try {
                    t3 t3Var = d7Var.f17933i.f18184g;
                    ((qb.e) d7Var.zzax()).getClass();
                    t3Var.b(System.currentTimeMillis());
                    d7Var.f17933i.f18185h.b(0L);
                    d7Var.y();
                    d7Var.zzaA().f18043n.c(Integer.valueOf(i10), "Successful upload. Got network response. code, size", Integer.valueOf(bArr.length));
                    j jVar2 = d7Var.f17928c;
                    d7.D(jVar2);
                    jVar2.I();
                    try {
                        for (Long l10 : arrayList) {
                            try {
                                jVar = d7Var.f17928c;
                                d7.D(jVar);
                                jLongValue = l10.longValue();
                                jVar.b();
                                jVar.c();
                                try {
                                    if (jVar.v().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e4) {
                                    i3 i3Var = jVar.f18367a.f18131i;
                                    l4.g(i3Var);
                                    i3Var.f18035f.b(e4, "Failed to delete a bundle in a queue table");
                                    throw e4;
                                }
                            } catch (SQLiteException e10) {
                                ArrayList arrayList2 = d7Var.f17947y;
                                if (arrayList2 == null || !arrayList2.contains(l10)) {
                                    throw e10;
                                }
                            }
                        }
                        j jVar3 = d7Var.f17928c;
                        d7.D(jVar3);
                        jVar3.h();
                        j jVar4 = d7Var.f17928c;
                        d7.D(jVar4);
                        jVar4.J();
                        d7Var.f17947y = null;
                        o3Var = d7Var.f17927b;
                        d7.D(o3Var);
                        if (o3Var.g() || !d7Var.A()) {
                            d7Var.f17948z = -1L;
                            d7Var.y();
                        } else {
                            d7Var.p();
                        }
                        d7Var.f17939o = 0L;
                    } catch (Throwable th4) {
                        j jVar5 = d7Var.f17928c;
                        d7.D(jVar5);
                        jVar5.J();
                        throw th4;
                    }
                } catch (SQLiteException e11) {
                    d7Var.zzaA().f18035f.b(e11, "Database error while trying to delete uploaded bundles");
                    ((qb.e) d7Var.zzax()).getClass();
                    d7Var.f17939o = SystemClock.elapsedRealtime();
                    d7Var.zzaA().f18043n.b(Long.valueOf(d7Var.f17939o), "Disable upload, time");
                }
            } else {
                d7Var.zzaA().f18043n.c(Integer.valueOf(i10), "Network upload failed. Will retry later. code, error", th2);
                t3 t3Var2 = d7Var.f17933i.f18185h;
                ((qb.e) d7Var.zzax()).getClass();
                t3Var2.b(System.currentTimeMillis());
                if (i10 != 503 || i10 == 429) {
                    t3 t3Var3 = d7Var.f17933i.f18183f;
                    ((qb.e) d7Var.zzax()).getClass();
                    t3Var3.b(System.currentTimeMillis());
                }
                j jVar6 = d7Var.f17928c;
                d7.D(jVar6);
                jVar6.K(arrayList);
                d7Var.y();
            }
        } else if (i10 == 204) {
            i10 = 204;
            if (th2 == null) {
                t3 t3Var4 = d7Var.f17933i.f18184g;
                ((qb.e) d7Var.zzax()).getClass();
                t3Var4.b(System.currentTimeMillis());
                d7Var.f17933i.f18185h.b(0L);
                d7Var.y();
                d7Var.zzaA().f18043n.c(Integer.valueOf(i10), "Successful upload. Got network response. code, size", Integer.valueOf(bArr.length));
                j jVar7 = d7Var.f17928c;
                d7.D(jVar7);
                jVar7.I();
                while (r10.hasNext()) {
                    jVar = d7Var.f17928c;
                    d7.D(jVar);
                    jLongValue = l10.longValue();
                    jVar.b();
                    jVar.c();
                    if (jVar.v().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                }
                j jVar8 = d7Var.f17928c;
                d7.D(jVar8);
                jVar8.h();
                j jVar9 = d7Var.f17928c;
                d7.D(jVar9);
                jVar9.J();
                d7Var.f17947y = null;
                o3Var = d7Var.f17927b;
                d7.D(o3Var);
                if (o3Var.g()) {
                    d7Var.f17948z = -1L;
                    d7Var.y();
                } else {
                    d7Var.f17948z = -1L;
                    d7Var.y();
                }
                d7Var.f17939o = 0L;
            } else {
                d7Var.zzaA().f18043n.c(Integer.valueOf(i10), "Network upload failed. Will retry later. code, error", th2);
                t3 t3Var5 = d7Var.f17933i.f18185h;
                ((qb.e) d7Var.zzax()).getClass();
                t3Var5.b(System.currentTimeMillis());
                if (i10 != 503) {
                    t3 t3Var6 = d7Var.f17933i.f18183f;
                    ((qb.e) d7Var.zzax()).getClass();
                    t3Var6.b(System.currentTimeMillis());
                } else {
                    t3 t3Var7 = d7Var.f17933i.f18183f;
                    ((qb.e) d7Var.zzax()).getClass();
                    t3Var7.b(System.currentTimeMillis());
                }
                j jVar10 = d7Var.f17928c;
                d7.D(jVar10);
                jVar10.K(arrayList);
                d7Var.y();
            }
        } else {
            d7Var.zzaA().f18043n.c(Integer.valueOf(i10), "Network upload failed. Will retry later. code, error", th2);
            t3 t3Var8 = d7Var.f17933i.f18185h;
            ((qb.e) d7Var.zzax()).getClass();
            t3Var8.b(System.currentTimeMillis());
            if (i10 != 503) {
                t3 t3Var9 = d7Var.f17933i.f18183f;
                ((qb.e) d7Var.zzax()).getClass();
                t3Var9.b(System.currentTimeMillis());
            } else {
                t3 t3Var10 = d7Var.f17933i.f18183f;
                ((qb.e) d7Var.zzax()).getClass();
                t3Var10.b(System.currentTimeMillis());
            }
            j jVar11 = d7Var.f17928c;
            d7.D(jVar11);
            jVar11.K(arrayList);
            d7Var.y();
        }
        d7Var.t = false;
        d7Var.w();
    }

    public final e b(w2.g gVar, l2.a aVar) {
        e eVar = (e) this.f16172c;
        eVar.f16165a = 0.0f;
        eVar.f16166b = 0.0f;
        eVar.f16167c = false;
        eVar.d = false;
        eVar.f16168e = 0.0f;
        eVar.f16169f = 0.0f;
        g gVar2 = gVar.f17482l;
        int i10 = gVar2.f16174b;
        int i11 = gVar2.f16173a;
        gVar.f17472a.getClass();
        for (int i12 = aVar.f13710b; i12 <= aVar.d; i12++) {
            if (!gVar.f17472a.l(i12)) {
                float fE = gVar.f17472a.e(i12) * gVar.f17475e;
                e eVar2 = (e) this.f16172c;
                eVar2.f16165a += fE;
                if (i12 < i10) {
                    eVar2.f16168e += fE;
                }
            }
        }
        for (int i13 = aVar.f13709a; i13 <= aVar.f13711c; i13++) {
            if (!gVar.f17472a.h(i13).d()) {
                float f10 = gVar.f17472a.h(i13).f14670f * gVar.f17475e;
                e eVar3 = (e) this.f16172c;
                eVar3.f16166b += f10;
                if (i13 < i11) {
                    eVar3.f16169f += f10;
                }
            }
        }
        return (e) this.f16172c;
    }

    public final void c(String str, String str2, Bundle bundle, long j10) {
        try {
            ((zzci) this.f16171b).zze(str, str2, bundle, j10);
        } catch (RemoteException e4) {
            l4 l4Var = ((AppMeasurementDynamiteService) this.f16172c).f7387a;
            if (l4Var != null) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.b(e4, "Event interceptor threw exception");
            }
        }
    }

    public final boolean d(w2.g gVar, l2.a aVar, int i10, int i11) {
        g gVar2 = gVar.f17482l;
        int i12 = gVar2.f16174b;
        int i13 = gVar2.f16173a;
        gVar.f17472a.getClass();
        n2.d dVar = gVar.f17472a;
        int i14 = aVar.f13710b;
        int i15 = aVar.d;
        int i16 = aVar.f13709a;
        int i17 = aVar.f13711c;
        while (i14 <= i15 && dVar.l(i14)) {
            i14++;
        }
        while (i15 >= i14 && dVar.l(i15)) {
            i15--;
        }
        while (i16 <= i17 && dVar.h(i16).d()) {
            i16++;
        }
        while (i17 >= i16 && dVar.h(i17).d()) {
            i17--;
        }
        Object obj = this.f16171b;
        l2.a aVar2 = (l2.a) obj;
        aVar2.f13710b = i14;
        aVar2.f13709a = i16;
        aVar2.d = i15;
        aVar2.f13711c = i17;
        if (((l2.a) obj).f13710b == i11 && ((l2.a) obj).f13709a == i10) {
            return true;
        }
        if (i10 != ((l2.a) obj).f13709a || i11 <= ((l2.a) obj).f13710b) {
            if (i11 != ((l2.a) obj).f13710b || i10 <= ((l2.a) obj).f13709a) {
                if (i10 > ((l2.a) obj).f13709a && i11 > ((l2.a) obj).f13710b && i11 == i12 && i10 == i13) {
                    return true;
                }
            } else if (i10 == i13) {
                return true;
            }
        } else if (i11 == i12) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        switch (this.f16170a) {
            case 1:
                if (!(obj instanceof m4.c)) {
                    return false;
                }
                m4.c cVar = (m4.c) obj;
                Object obj2 = cVar.f14363a;
                Object obj3 = this.f16171b;
                if (!(obj2 == obj3 || (obj2 != null && obj2.equals(obj3)))) {
                    return false;
                }
                Object obj4 = this.f16172c;
                Object obj5 = cVar.f14364b;
                return obj5 == obj4 || (obj5 != null && obj5.equals(obj4));
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        switch (this.f16170a) {
            case 1:
                Object obj = this.f16171b;
                int iHashCode = obj == null ? 0 : obj.hashCode();
                Object obj2 = this.f16172c;
                return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f16170a) {
            case 1:
                return "Pair{" + String.valueOf(this.f16171b) + " " + String.valueOf(this.f16172c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f16170a = i10;
        this.f16172c = obj;
        this.f16171b = obj2;
    }

    public f(me.b bVar) {
        this.f16170a = 4;
        this.f16172c = Collections.synchronizedMap(new HashMap());
        this.f16171b = bVar;
    }
}
