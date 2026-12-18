package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcoe extends zzcqm {
    private final zzcei zzc;
    private final int zzd;
    private final Context zze;
    private final zzcnt zzf;
    private final zzdee zzg;
    private final zzdbk zzh;
    private final zzcvb zzi;
    private final boolean zzj;
    private boolean zzk;

    public zzcoe(zzcql zzcqlVar, Context context, zzcei zzceiVar, int i10, zzcnt zzcntVar, zzdee zzdeeVar, zzdbk zzdbkVar, zzcvb zzcvbVar) {
        super(zzcqlVar);
        this.zzk = false;
        this.zzc = zzceiVar;
        this.zze = context;
        this.zzd = i10;
        this.zzf = zzcntVar;
        this.zzg = zzdeeVar;
        this.zzh = zzdbkVar;
        this.zzi = zzcvbVar;
        this.zzj = ((Boolean) u.d.f17802c.zzb(zzbar.zzeQ)).booleanValue();
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcqm
    public final void zzb() {
        super.zzb();
        zzcei zzceiVar = this.zzc;
        if (zzceiVar != null) {
            zzceiVar.destroy();
        }
    }

    public final void zzc(zzaus zzausVar) {
        zzcei zzceiVar = this.zzc;
        if (zzceiVar != null) {
            zzceiVar.zzah(zzausVar);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzd(Activity activity, zzavf zzavfVar, boolean z10) {
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        if (this.zzj) {
            this.zzh.zzb();
        }
        zzbaj zzbajVar = zzbar.zzay;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            q qVar = q.B;
            h1 h1Var = qVar.f17160c;
            if (h1.b(context)) {
                zzbza.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzi.zzb();
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzaz)).booleanValue()) {
                    new zzfia(context.getApplicationContext(), qVar.f17174r.a()).zza(this.zza.zzb.zzb.zzb);
                    return;
                }
                return;
            }
        }
        if (this.zzk) {
            zzbza.zzj("App open interstitial ad is already visible.");
            this.zzi.zza(zzezx.zzd(10, null, null));
        }
        if (this.zzk) {
            return;
        }
        try {
            this.zzg.zza(z10, context, this.zzi);
            if (this.zzj) {
                this.zzh.zza();
            }
            this.zzk = true;
        } catch (zzded e4) {
            this.zzi.zzc(e4);
        }
    }

    public final void zze(long j10, int i10) {
        this.zzf.zza(j10, i10);
    }
}
