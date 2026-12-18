package mb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import wb.g7;
import wb.i3;
import wb.i6;
import wb.j6;
import wb.k7;
import wb.l4;
import wb.m5;
import wb.m7;
import wb.s5;
import wb.u4;
import wb.z2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14516c;

    public /* synthetic */ j0(int i10, Object obj, Object obj2) {
        this.f14514a = i10;
        this.f14516c = obj;
        this.f14515b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zb.o oVar;
        zb.o oVar2;
        zb.x xVar;
        switch (this.f14514a) {
            case 1:
                u4 u4Var = (u4) this.f14516c;
                u4Var.f18345a.b();
                u4Var.f18345a.l((m7) this.f14515b);
                return;
            case 2:
                m5 m5Var = (m5) this.f14516c;
                Bundle bundle = (Bundle) this.f14515b;
                m5Var.b();
                m5Var.c();
                com.google.android.gms.common.internal.l.h(bundle);
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                com.google.android.gms.common.internal.l.e(string);
                com.google.android.gms.common.internal.l.e(string2);
                com.google.android.gms.common.internal.l.h(bundle.get("value"));
                l4 l4Var = m5Var.f18367a;
                if (!l4Var.c()) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18043n.a("Conditional property not set since app measurement is disabled");
                    return;
                }
                g7 g7Var = new g7(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                try {
                    k7 k7Var = l4Var.f18134l;
                    l4.e(k7Var);
                    bundle.getString("app_id");
                    wb.s sVarL0 = k7Var.l0(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                    k7 k7Var2 = l4Var.f18134l;
                    l4.e(k7Var2);
                    bundle.getString("app_id");
                    wb.s sVarL1 = k7Var2.l0(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                    k7 k7Var3 = l4Var.f18134l;
                    l4.e(k7Var3);
                    bundle.getString("app_id");
                    l4Var.p().h(new wb.c(bundle.getString("app_id"), string2, g7Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), sVarL1, bundle.getLong("trigger_timeout"), sVarL0, bundle.getLong("time_to_live"), k7Var3.l0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 3:
                ((m5) this.f14516c).t((Boolean) this.f14515b, true);
                return;
            case 4:
                Object obj = this.f14516c;
                j6 j6Var = (j6) obj;
                z2 z2Var = j6Var.d;
                l4 l4Var2 = j6Var.f18367a;
                if (z2Var == null) {
                    i3 i3Var2 = l4Var2.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.a("Failed to send current screen to service");
                    return;
                }
                try {
                    s5 s5Var = (s5) this.f14515b;
                    if (s5Var == null) {
                        z2Var.p(0L, null, null, l4Var2.f18124a.getPackageName());
                    } else {
                        z2Var.p(s5Var.f18309c, s5Var.f18307a, s5Var.f18308b, l4Var2.f18124a.getPackageName());
                    }
                    ((j6) obj).n();
                    return;
                } catch (RemoteException e4) {
                    i3 i3Var3 = j6Var.f18367a.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.b(e4, "Failed to send current screen to the service");
                    return;
                }
            case 5:
                Object obj2 = this.f14515b;
                Object obj3 = this.f14516c;
                j6 j6Var2 = (j6) obj3;
                z2 z2Var2 = j6Var2.d;
                if (z2Var2 == null) {
                    i3 i3Var4 = j6Var2.f18367a.f18131i;
                    l4.g(i3Var4);
                    i3Var4.f18035f.a("Failed to send consent settings to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.l.h((m7) obj2);
                    z2Var2.v((m7) obj2);
                    ((j6) obj3).n();
                    return;
                } catch (RemoteException e10) {
                    i3 i3Var5 = j6Var2.f18367a.f18131i;
                    l4.g(i3Var5);
                    i3Var5.f18035f.b(e10, "Failed to send consent settings to the service");
                    return;
                }
            case 6:
                synchronized (((i6) this.f14516c)) {
                    ((i6) this.f14516c).f18052a = false;
                    if (!((i6) this.f14516c).f18054c.i()) {
                        i3 i3Var6 = ((i6) this.f14516c).f18054c.f18367a.f18131i;
                        l4.g(i3Var6);
                        i3Var6.f18043n.a("Connected to service");
                        j6 j6Var3 = ((i6) this.f14516c).f18054c;
                        z2 z2Var3 = (z2) this.f14515b;
                        j6Var3.b();
                        com.google.android.gms.common.internal.l.h(z2Var3);
                        j6Var3.d = z2Var3;
                        j6Var3.n();
                        j6Var3.m();
                    }
                    break;
                }
                return;
            case 7:
                Object obj4 = this.f14516c;
                try {
                    zb.g gVar = (zb.g) ((zb.a) ((zb.o) obj4).d).then((zb.g) this.f14515b);
                    if (gVar == null) {
                        ((zb.o) obj4).onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    zb.v vVar = zb.i.f19912b;
                    zb.o oVar3 = (zb.o) obj4;
                    gVar.f(vVar, oVar3);
                    gVar.d(vVar, oVar3);
                    gVar.a(vVar, oVar3);
                    return;
                } catch (RuntimeExecutionException e11) {
                    e = e11;
                    oVar2 = (zb.o) obj4;
                    if (e.getCause() instanceof Exception) {
                        xVar = oVar2.f19927c;
                        e = (Exception) e.getCause();
                    } else {
                        xVar = oVar2.f19927c;
                    }
                    xVar.r(e);
                    return;
                } catch (Exception e12) {
                    e = e12;
                    oVar2 = (zb.o) obj4;
                    xVar = oVar2.f19927c;
                    xVar.r(e);
                    return;
                }
            default:
                Object obj5 = this.f14516c;
                try {
                    zb.g gVarH = ((zb.f) ((zb.o) obj5).d).h(((zb.g) this.f14515b).l());
                    if (gVarH == null) {
                        oVar = (zb.o) obj5;
                        e = new NullPointerException("Continuation returned null");
                        oVar.onFailure(e);
                        return;
                    } else {
                        zb.v vVar2 = zb.i.f19912b;
                        zb.o oVar4 = (zb.o) obj5;
                        gVarH.f(vVar2, oVar4);
                        gVarH.d(vVar2, oVar4);
                        gVarH.a(vVar2, oVar4);
                        return;
                    }
                } catch (RuntimeExecutionException e13) {
                    e = e13;
                    oVar = (zb.o) obj5;
                    if (e.getCause() instanceof Exception) {
                        e = (Exception) e.getCause();
                    }
                } catch (CancellationException unused2) {
                    ((zb.o) obj5).b();
                    return;
                } catch (Exception e14) {
                    e = e14;
                    oVar = (zb.o) obj5;
                }
                break;
        }
    }
}
