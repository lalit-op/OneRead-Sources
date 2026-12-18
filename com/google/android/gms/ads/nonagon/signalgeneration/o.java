package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzapx;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.ArrayList;
import wa.d4;
import wa.o2;
import wb.d7;
import wb.f4;
import wb.k7;
import wb.l4;
import wb.m6;
import wb.q3;
import wb.r5;
import wb.t3;
import wb.x4;
import wb.x6;
import wb.z3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7178c;

    public /* synthetic */ o(int i10, Object obj, Object obj2) {
        this.f7176a = i10;
        this.f7177b = obj;
        this.f7178c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        switch (this.f7176a) {
            case 0:
                a aVar = (a) this.f7177b;
                String str = (String) this.f7178c;
                aVar.getClass();
                Uri uriZza = Uri.parse(str);
                try {
                    uriZza = aVar.f7091c.zza(uriZza, aVar.f7089a, aVar.f7090b, null);
                    break;
                } catch (zzapx e4) {
                    zzbza.zzf("Failed to append the click signal to URL: ", e4);
                    va.q.B.f17163g.zzu(e4, "TaggingLibraryJsInterface.recordClick");
                }
                aVar.f7095h.zzc(uriZza.toString(), null);
                return;
            case 1:
                oa.d dVar = (oa.d) this.f7177b;
                o2 o2Var = (o2) this.f7178c;
                dVar.getClass();
                try {
                    wa.g0 g0Var = dVar.f15031c;
                    d4 d4Var = dVar.f15029a;
                    Context context = dVar.f15030b;
                    d4Var.getClass();
                    g0Var.zzg(d4.a(context, o2Var));
                    return;
                } catch (RemoteException e10) {
                    zzbza.zzh("Failed to load ad.", e10);
                    return;
                }
            case 2:
                ((x4) this.f7177b).a();
                if (fd.b.X()) {
                    ((x4) this.f7177b).zzaB().k(this);
                    return;
                }
                z10 = ((wb.l) this.f7178c).f18115c != 0;
                ((wb.l) this.f7178c).f18115c = 0L;
                if (z10) {
                    ((wb.l) this.f7178c).b();
                    return;
                }
                return;
            case 3:
                d7 d7Var = (d7) this.f7177b;
                d7Var.b();
                Runnable runnable = (Runnable) this.f7178c;
                d7Var.zzaB().b();
                if (d7Var.f17940p == null) {
                    d7Var.f17940p = new ArrayList();
                }
                d7Var.f17940p.add(runnable);
                d7Var.p();
                return;
            case 4:
                d7 d7Var2 = (d7) this.f7178c;
                d7Var2.zzaB().b();
                d7Var2.f17935k = new z3(d7Var2);
                wb.j jVar = new wb.j(d7Var2);
                jVar.e();
                d7Var2.f17928c = jVar;
                wb.f fVarF = d7Var2.F();
                f4 f4Var = d7Var2.f17926a;
                com.google.android.gms.common.internal.l.h(f4Var);
                fVarF.f17966c = f4Var;
                m6 m6Var = new m6(d7Var2);
                m6Var.e();
                d7Var2.f17933i = m6Var;
                wb.b bVar = new wb.b(d7Var2);
                bVar.e();
                d7Var2.f17930f = bVar;
                r5 r5Var = new r5(d7Var2);
                r5Var.e();
                d7Var2.f17932h = r5Var;
                x6 x6Var = new x6(d7Var2);
                x6Var.e();
                d7Var2.f17929e = x6Var;
                d7Var2.d = new q3(d7Var2);
                if (d7Var2.f17941q != d7Var2.f17942r) {
                    d7Var2.zzaA().f18035f.c(Integer.valueOf(d7Var2.f17941q), "Not all upload components initialized", Integer.valueOf(d7Var2.f17942r));
                }
                d7Var2.f17937m = true;
                d7Var2.zzaB().b();
                wb.j jVar2 = d7Var2.f17928c;
                d7.D(jVar2);
                jVar2.L();
                if (d7Var2.f17933i.f18184g.a() == 0) {
                    t3 t3Var = d7Var2.f17933i.f18184g;
                    ((qb.e) d7Var2.zzax()).getClass();
                    t3Var.b(System.currentTimeMillis());
                }
                d7Var2.y();
                return;
            case 5:
                AppMeasurementDynamiteService appMeasurementDynamiteService = (AppMeasurementDynamiteService) this.f7178c;
                k7 k7Var = appMeasurementDynamiteService.f7387a.f18134l;
                l4.e(k7Var);
                zzcf zzcfVar = (zzcf) this.f7177b;
                l4 l4Var = appMeasurementDynamiteService.f7387a;
                if (l4Var.A != null && l4Var.A.booleanValue()) {
                    z10 = true;
                }
                k7Var.v(zzcfVar, z10);
                return;
            default:
                synchronized (((zb.q) this.f7178c).f19932b) {
                    zb.c cVar = ((zb.q) this.f7178c).f19933c;
                    if (cVar != null) {
                        cVar.onComplete((zb.g) this.f7177b);
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, int i10) {
        this.f7176a = i10;
        this.f7178c = obj;
        this.f7177b = obj2;
    }

    public o(d7 d7Var, Runnable runnable) {
        this.f7176a = 3;
        this.f7177b = d7Var;
        this.f7178c = runnable;
    }
}
