package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzbrt;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.internal.measurement.zzcf;
import wb.i3;
import wb.j6;
import wb.k7;
import wb.l4;
import wb.z2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7200c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7201e;

    public /* synthetic */ y(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f7198a = i10;
        this.f7199b = obj;
        this.f7200c = obj2;
        this.d = obj3;
        this.f7201e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [wb.k7, wb.w4] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v5, types: [wb.j6, wb.v4] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.measurement.zzcf] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7198a;
        byte[] bArrF = null;
        bArrF = null;
        bArrF = null;
        bArrF = null;
        ?? r3 = this.f7201e;
        ?? r10 = this.d;
        Object obj = this.f7200c;
        Object obj2 = this.f7199b;
        try {
            switch (i10) {
                case 0:
                    ((c) obj2).f7110l.a((String) obj, (String) r10, (zzdpd) r3);
                    return;
                case 1:
                    oa.e eVar = (oa.e) r10;
                    new zzbrt((Context) obj2, (AdFormat) obj, eVar != null ? eVar.f15034a : null).zzb((eb.b) r3);
                    return;
                default:
                    try {
                        j6 j6Var = (j6) r3;
                        z2 z2Var = j6Var.d;
                        if (z2Var == null) {
                            i3 i3Var = j6Var.f18367a.f18131i;
                            l4.g(i3Var);
                            i3Var.f18035f.a("Discarding data. Failed to send event to service to bundle");
                        } else {
                            bArrF = z2Var.F((wb.s) obj2, (String) obj);
                            ((j6) r3).n();
                        }
                        break;
                    } catch (RemoteException e4) {
                        i3 i3Var2 = ((j6) r3).f18367a.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18035f.b(e4, "Failed to send event to the service to bundle");
                    }
                    return;
            }
        } finally {
            k7 k7Var = ((j6) r3).f18367a.f18134l;
            l4.e(k7Var);
            k7Var.y((zzcf) r10, bArrF);
        }
        k7 k7Var2 = ((j6) r3).f18367a.f18134l;
        l4.e(k7Var2);
        k7Var2.y((zzcf) r10, bArrF);
    }

    public y(j6 j6Var, wb.s sVar, String str, zzcf zzcfVar) {
        this.f7198a = 2;
        this.f7201e = j6Var;
        this.f7199b = sVar;
        this.f7200c = str;
        this.d = zzcfVar;
    }
}
