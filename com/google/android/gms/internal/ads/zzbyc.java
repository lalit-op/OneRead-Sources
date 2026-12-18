package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import javax.annotation.concurrent.GuardedBy;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyc {
    private final qb.c zza;
    private final zzbyn zzb;
    private final String zze;
    private final String zzf;
    private final Object zzd = new Object();

    @GuardedBy("lock")
    private long zzg = -1;

    @GuardedBy("lock")
    private long zzh = -1;

    @GuardedBy("lock")
    private long zzi = 0;

    @GuardedBy("lock")
    private long zzj = -1;

    @GuardedBy("lock")
    private long zzk = -1;

    @GuardedBy("lock")
    private final LinkedList zzc = new LinkedList();

    public zzbyc(qb.c cVar, zzbyn zzbynVar, String str, String str2) {
        this.zza = cVar;
        this.zzb = zzbynVar;
        this.zze = str;
        this.zzf = str2;
    }

    public final Bundle zza() {
        Bundle bundle;
        synchronized (this.zzd) {
            bundle = new Bundle();
            bundle.putString("seq_num", this.zze);
            bundle.putString("slotid", this.zzf);
            bundle.putBoolean("ismediation", false);
            bundle.putLong("treq", this.zzj);
            bundle.putLong("tresponse", this.zzk);
            bundle.putLong("timp", this.zzg);
            bundle.putLong("tload", this.zzh);
            bundle.putLong("pcc", this.zzi);
            bundle.putLong("tfetch", -1L);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzbyb) it.next()).zzb());
            }
            bundle.putParcelableArrayList("tclick", arrayList);
        }
        return bundle;
    }

    public final String zzc() {
        return this.zze;
    }

    public final void zzd() {
        synchronized (this.zzd) {
            if (this.zzk != -1) {
                zzbyb zzbybVar = new zzbyb(this);
                zzbybVar.zzd();
                this.zzc.add(zzbybVar);
                this.zzi++;
                this.zzb.zzd();
                this.zzb.zzc(this);
            }
        }
    }

    public final void zze() {
        synchronized (this.zzd) {
            if (this.zzk != -1 && !this.zzc.isEmpty()) {
                zzbyb zzbybVar = (zzbyb) this.zzc.getLast();
                if (zzbybVar.zza() == -1) {
                    zzbybVar.zzc();
                    this.zzb.zzc(this);
                }
            }
        }
    }

    public final void zzf() {
        synchronized (this.zzd) {
            if (this.zzk != -1 && this.zzg == -1) {
                this.zzg = this.zza.a();
                this.zzb.zzc(this);
            }
            this.zzb.zze();
        }
    }

    public final void zzg() {
        synchronized (this.zzd) {
            this.zzb.zzf();
        }
    }

    public final void zzh(boolean z10) {
        synchronized (this.zzd) {
            if (this.zzk != -1) {
                this.zzh = this.zza.a();
            }
        }
    }

    public final void zzi() {
        synchronized (this.zzd) {
            this.zzb.zzg();
        }
    }

    public final void zzj(z3 z3Var) {
        synchronized (this.zzd) {
            long jA = this.zza.a();
            this.zzj = jA;
            this.zzb.zzh(z3Var, jA);
        }
    }

    public final void zzk(long j10) {
        synchronized (this.zzd) {
            this.zzk = j10;
            if (j10 != -1) {
                this.zzb.zzc(this);
            }
        }
    }
}
