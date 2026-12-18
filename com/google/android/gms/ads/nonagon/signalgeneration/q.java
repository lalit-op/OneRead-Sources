package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.measurement.internal.zzah;
import java.util.concurrent.Callable;
import wb.d7;
import wb.m7;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7180a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7182c;

    public /* synthetic */ q(a aVar, String str) {
        this.f7181b = aVar;
        this.f7182c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f7180a;
        Object obj = this.f7182c;
        Object obj2 = this.f7181b;
        switch (i10) {
            case 0:
                return ((a) obj2).getClickSignals((String) obj);
            default:
                d7 d7Var = (d7) obj;
                m7 m7Var = (m7) obj2;
                String str = m7Var.f18187a;
                com.google.android.gms.common.internal.l.h(str);
                wb.g gVarG = d7Var.G(str);
                zzah zzahVar = zzah.ANALYTICS_STORAGE;
                if (gVarG.f(zzahVar) && wb.g.b(m7Var.f18206v).f(zzahVar)) {
                    return d7Var.E(m7Var).F();
                }
                d7Var.zzaA().f18043n.a("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public q(d7 d7Var, m7 m7Var) {
        this.f7182c = d7Var;
        this.f7181b = m7Var;
    }
}
