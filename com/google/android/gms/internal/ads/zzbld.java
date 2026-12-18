package com.google.android.gms.internal.ads;

import java.util.Map;
import ya.o0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbld implements zzbhp {
    final /* synthetic */ zzbkm zza;
    final /* synthetic */ o0 zzb;
    final /* synthetic */ zzblr zzc;

    public zzbld(zzblr zzblrVar, zzapw zzapwVar, zzbkm zzbkmVar, o0 o0Var) {
        this.zzc = zzblrVar;
        this.zza = zzbkmVar;
        this.zzb = o0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.zzbhp, java.lang.Object] */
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
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        synchronized (this.zzc.zza) {
            zzbza.zzi("JS Engine is requesting an update");
            if (this.zzc.zzi == 0) {
                zzbza.zzi("Starting reload.");
                this.zzc.zzi = 2;
                this.zzc.zzd(null);
            }
            this.zza.zzr("/requestReload", this.zzb.f19203a);
        }
    }
}
