package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public abstract class zzccu implements com.google.android.gms.common.api.f {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzccu(zzcbj zzcbjVar) {
        Context context = zzcbjVar.getContext();
        this.zza = context;
        this.zzb = q.B.f17160c.t(context, zzcbjVar.zzn().zza);
        this.zzc = new WeakReference(zzcbjVar);
    }

    public static /* bridge */ /* synthetic */ void zze(zzccu zzccuVar, String str, Map map) {
        zzcbj zzcbjVar = (zzcbj) zzccuVar.zzc.get();
        if (zzcbjVar != null) {
            zzcbjVar.zzd("onPrecacheEvent", map);
        }
    }

    @Override // com.google.android.gms.common.api.f
    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String str, String str2, String str3, String str4) {
        zzbyt.zza.post(new zzcct(this, str, str2, str3, str4));
    }

    public final void zzh(String str, String str2, int i10) {
        zzbyt.zza.post(new zzccr(this, str, str2, i10));
    }

    public final void zzj(String str, String str2, long j10) {
        zzbyt.zza.post(new zzccs(this, str, str2, j10));
    }

    public final void zzn(String str, String str2, int i10, int i11, long j10, long j11, boolean z10, int i12, int i13) {
        zzbyt.zza.post(new zzccq(this, str, str2, i10, i11, j10, j11, z10, i12, i13));
    }

    public final void zzo(String str, String str2, long j10, long j11, boolean z10, long j12, long j13, long j14, int i10, int i11) {
        zzbyt.zza.post(new zzccp(this, str, str2, j10, j11, j12, j13, j14, z10, i10, i11));
    }

    public void zzp(int i10) {
    }

    public void zzq(int i10) {
    }

    public void zzr(int i10) {
    }

    public void zzs(int i10) {
    }

    public abstract boolean zzt(String str);

    public boolean zzu(String str, String[] strArr) {
        return zzt(str);
    }

    public boolean zzw(String str, String[] strArr, zzccm zzccmVar) {
        return zzt(str);
    }
}
