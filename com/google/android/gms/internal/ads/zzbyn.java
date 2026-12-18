package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import va.q;
import wa.u;
import wa.z3;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyn implements zzaty {
    final zzbyk zza;
    private final z0 zze;
    private final Object zzd = new Object();
    final HashSet zzb = new HashSet();
    final HashSet zzc = new HashSet();
    private boolean zzg = false;
    private final zzbyl zzf = new zzbyl();

    public zzbyn(String str, z0 z0Var) {
        this.zza = new zzbyk(str, z0Var);
        this.zze = z0Var;
    }

    @Override // com.google.android.gms.internal.ads.zzaty
    public final void zza(boolean z10) {
        zzbyk zzbykVar;
        int iZzc;
        q.B.f17166j.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z10) {
            this.zze.i(jCurrentTimeMillis);
            this.zze.k(this.zza.zzd);
            return;
        }
        if (jCurrentTimeMillis - this.zze.zzd() > ((Long) u.d.f17802c.zzb(zzbar.zzaN)).longValue()) {
            zzbykVar = this.zza;
            iZzc = -1;
        } else {
            zzbykVar = this.zza;
            iZzc = this.zze.zzc();
        }
        zzbykVar.zzd = iZzc;
        this.zzg = true;
    }

    public final zzbyc zzb(qb.c cVar, String str) {
        return new zzbyc(cVar, this, this.zzf.zza(), str);
    }

    public final void zzc(zzbyc zzbycVar) {
        synchronized (this.zzd) {
            this.zzb.add(zzbycVar);
        }
    }

    public final void zzd() {
        synchronized (this.zzd) {
            this.zza.zzb();
        }
    }

    public final void zze() {
        synchronized (this.zzd) {
            this.zza.zzc();
        }
    }

    public final void zzf() {
        synchronized (this.zzd) {
            this.zza.zzd();
        }
    }

    public final void zzg() {
        synchronized (this.zzd) {
            this.zza.zze();
        }
    }

    public final void zzh(z3 z3Var, long j10) {
        synchronized (this.zzd) {
            this.zza.zzf(z3Var, j10);
        }
    }

    public final void zzi(HashSet hashSet) {
        synchronized (this.zzd) {
            this.zzb.addAll(hashSet);
        }
    }

    public final boolean zzj() {
        return this.zzg;
    }

    public final Bundle zzk(Context context, zzfad zzfadVar) {
        HashSet hashSet = new HashSet();
        synchronized (this.zzd) {
            hashSet.addAll(this.zzb);
            this.zzb.clear();
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("app", this.zza.zza(context, this.zzf.zzb()));
        Bundle bundle2 = new Bundle();
        Iterator it = this.zzc.iterator();
        if (it.hasNext()) {
            throw null;
        }
        bundle.putBundle("slots", bundle2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((zzbyc) it2.next()).zza());
        }
        bundle.putParcelableArrayList("ads", arrayList);
        zzfadVar.zzc(hashSet);
        return bundle;
    }
}
