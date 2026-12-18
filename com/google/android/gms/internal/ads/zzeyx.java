package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.List;
import ra.g;
import wa.e4;
import wa.k4;
import wa.t3;
import wa.u;
import wa.u0;
import wa.y0;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyx {
    public final t3 zza;
    public final zzbjx zzb;
    public final zzeib zzc;
    public final z3 zzd;
    public final e4 zze;
    public final String zzf;
    public final ArrayList zzg;
    public final ArrayList zzh;
    public final zzbdl zzi;
    public final k4 zzj;
    public final int zzk;
    public final ra.a zzl;
    public final g zzm;
    public final u0 zzn;
    public final zzeyk zzo;
    public final boolean zzp;
    public final boolean zzq;
    public final y0 zzr;

    public /* synthetic */ zzeyx(zzeyv zzeyvVar, zzeyw zzeywVar) {
        this.zze = zzeyvVar.zzb;
        this.zzf = zzeyvVar.zzc;
        this.zzr = zzeyvVar.zzs;
        int i10 = zzeyvVar.zza.f17824a;
        long j10 = zzeyvVar.zza.f17825b;
        Bundle bundle = zzeyvVar.zza.f17826c;
        int i11 = zzeyvVar.zza.d;
        List list = zzeyvVar.zza.f17827e;
        boolean z10 = zzeyvVar.zza.f17828f;
        int i12 = zzeyvVar.zza.f17829g;
        boolean z11 = true;
        if (!zzeyvVar.zza.f17830h && !zzeyvVar.zze) {
            z11 = false;
        }
        this.zzd = new z3(i10, j10, bundle, i11, list, z10, i12, z11, zzeyvVar.zza.f17831i, zzeyvVar.zza.f17832j, zzeyvVar.zza.f17833k, zzeyvVar.zza.f17834l, zzeyvVar.zza.f17835m, zzeyvVar.zza.f17836n, zzeyvVar.zza.f17837o, zzeyvVar.zza.f17838p, zzeyvVar.zza.f17839q, zzeyvVar.zza.f17840r, zzeyvVar.zza.f17841s, zzeyvVar.zza.t, zzeyvVar.zza.f17842u, zzeyvVar.zza.f17843v, h1.s(zzeyvVar.zza.f17844w), zzeyvVar.zza.x);
        this.zza = zzeyvVar.zzd != null ? zzeyvVar.zzd : zzeyvVar.zzh != null ? zzeyvVar.zzh.zzf : null;
        this.zzg = zzeyvVar.zzf;
        this.zzh = zzeyvVar.zzg;
        this.zzi = zzeyvVar.zzf == null ? null : zzeyvVar.zzh == null ? new zzbdl(new ra.d.a().a()) : zzeyvVar.zzh;
        this.zzj = zzeyvVar.zzi;
        this.zzk = zzeyvVar.zzm;
        this.zzl = zzeyvVar.zzj;
        this.zzm = zzeyvVar.zzk;
        this.zzn = zzeyvVar.zzl;
        this.zzb = zzeyvVar.zzn;
        this.zzo = new zzeyk(zzeyvVar.zzo, null);
        this.zzp = zzeyvVar.zzp;
        this.zzc = zzeyvVar.zzq;
        this.zzq = zzeyvVar.zzr;
    }

    public final zzbfo zza() {
        g gVar = this.zzm;
        if (gVar == null && this.zzl == null) {
            return null;
        }
        if (gVar != null) {
            IBinder iBinder = gVar.f15823c;
            if (iBinder == null) {
                return null;
            }
            return zzbfn.zzc(iBinder);
        }
        IBinder iBinder2 = this.zzl.f15808b;
        if (iBinder2 == null) {
            return null;
        }
        return zzbfn.zzc(iBinder2);
    }

    public final boolean zzb() {
        return this.zzf.matches((String) u.d.f17802c.zzb(zzbar.zzcI));
    }
}
