package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqp {
    private final db.c.InterfaceC0100c zza;
    private final db.c.b zzb;
    private db.c zzc;

    public zzbqp(db.c.InterfaceC0100c interfaceC0100c, db.c.b bVar) {
    }

    public static /* bridge */ /* synthetic */ db.c.b zzc(zzbqp zzbqpVar) {
        zzbqpVar.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ db.c.InterfaceC0100c zzd(zzbqp zzbqpVar) {
        zzbqpVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized db.c zzf(zzber zzberVar) {
        db.c cVar = this.zzc;
        if (cVar != null) {
            return cVar;
        }
        zzbqq zzbqqVar = new zzbqq(zzberVar);
        this.zzc = zzbqqVar;
        return zzbqqVar;
    }

    public final zzbfb zza() {
        return null;
    }

    public final zzbfe zzb() {
        return new zzbqo(this, null);
    }
}
