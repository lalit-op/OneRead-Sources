package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import javax.annotation.Nullable;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdcv extends zzcqm {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdbk zze;
    private final zzdee zzf;
    private final zzcrg zzg;
    private final zzfia zzh;
    private final zzcvb zzi;
    private boolean zzj;

    public zzdcv(zzcql zzcqlVar, Context context, @Nullable zzcei zzceiVar, zzdbk zzdbkVar, zzdee zzdeeVar, zzcrg zzcrgVar, zzfia zzfiaVar, zzcvb zzcvbVar) {
        super(zzcqlVar);
        this.zzj = false;
        this.zzc = context;
        this.zzd = new WeakReference(zzceiVar);
        this.zze = zzdbkVar;
        this.zzf = zzdeeVar;
        this.zzg = zzcrgVar;
        this.zzh = zzfiaVar;
        this.zzi = zzcvbVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcei zzceiVar = (zzcei) this.zzd.get();
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzgn)).booleanValue()) {
                if (!this.zzj && zzceiVar != null) {
                    zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdcu
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzceiVar.destroy();
                        }
                    });
                }
            } else if (zzceiVar != null) {
                zzceiVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    public final boolean zza() {
        return this.zzg.zzg();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    /* JADX WARN: Code duplicated, block: B:14:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    /* JADX WARN: Code duplicated, block: B:9:0x004c  */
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
    public final boolean zzc(boolean z10, @Nullable Activity activity) {
        Context context;
        this.zze.zzb();
        zzbaj zzbajVar = zzbar.zzay;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            h1 h1Var = q.B.f17160c;
            if (h1.b(this.zzc)) {
                zzbza.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzi.zzb();
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzaz)).booleanValue()) {
                    this.zzh.zza(this.zza.zzb.zzb.zzb);
                }
            } else {
                if (this.zzj) {
                    zzbza.zzj("The interstitial ad has been showed.");
                    this.zzi.zza(zzezx.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzj) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    try {
                        this.zzf.zza(z10, context, this.zzi);
                        this.zze.zza();
                        this.zzj = true;
                        return true;
                    } catch (zzded e4) {
                        this.zzi.zzc(e4);
                    }
                }
            }
        } else {
            if (this.zzj) {
                zzbza.zzj("The interstitial ad has been showed.");
                this.zzi.zza(zzezx.zzd(10, null, null));
            }
            context = activity;
            if (!this.zzj) {
                if (activity == null) {
                    context = this.zzc;
                }
                this.zzf.zza(z10, context, this.zzi);
                this.zze.zza();
                this.zzj = true;
                return true;
            }
        }
        return false;
    }
}
