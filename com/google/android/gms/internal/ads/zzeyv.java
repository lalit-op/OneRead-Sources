package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.l;
import java.util.ArrayList;
import ra.g;
import wa.e4;
import wa.k4;
import wa.t3;
import wa.u0;
import wa.y0;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyv {
    private z3 zza;
    private e4 zzb;
    private String zzc;
    private t3 zzd;
    private boolean zze;
    private ArrayList zzf;
    private ArrayList zzg;
    private zzbdl zzh;
    private k4 zzi;
    private ra.a zzj;
    private g zzk;
    private u0 zzl;
    private zzbjx zzn;
    private zzeib zzq;
    private y0 zzs;
    private int zzm = 1;
    private final zzeyi zzo = new zzeyi();
    private boolean zzp = false;
    private boolean zzr = false;

    public final zzeyv zzA(zzbdl zzbdlVar) {
        this.zzh = zzbdlVar;
        return this;
    }

    public final zzeyv zzB(ArrayList arrayList) {
        this.zzf = arrayList;
        return this;
    }

    public final zzeyv zzC(ArrayList arrayList) {
        this.zzg = arrayList;
        return this;
    }

    public final zzeyv zzD(g gVar) {
        this.zzk = gVar;
        if (gVar != null) {
            this.zze = gVar.f15821a;
            this.zzl = gVar.f15822b;
        }
        return this;
    }

    public final zzeyv zzE(z3 z3Var) {
        this.zza = z3Var;
        return this;
    }

    public final zzeyv zzF(t3 t3Var) {
        this.zzd = t3Var;
        return this;
    }

    public final zzeyx zzG() {
        l.i(this.zzc, "ad unit must not be null");
        l.i(this.zzb, "ad size must not be null");
        l.i(this.zza, "ad request must not be null");
        return new zzeyx(this, null);
    }

    public final String zzI() {
        return this.zzc;
    }

    public final boolean zzO() {
        return this.zzp;
    }

    public final zzeyv zzQ(y0 y0Var) {
        this.zzs = y0Var;
        return this;
    }

    public final z3 zze() {
        return this.zza;
    }

    public final e4 zzg() {
        return this.zzb;
    }

    public final zzeyi zzo() {
        return this.zzo;
    }

    public final zzeyv zzp(zzeyx zzeyxVar) {
        this.zzo.zza(zzeyxVar.zzo.zza);
        this.zza = zzeyxVar.zzd;
        this.zzb = zzeyxVar.zze;
        this.zzs = zzeyxVar.zzr;
        this.zzc = zzeyxVar.zzf;
        this.zzd = zzeyxVar.zza;
        this.zzf = zzeyxVar.zzg;
        this.zzg = zzeyxVar.zzh;
        this.zzh = zzeyxVar.zzi;
        this.zzi = zzeyxVar.zzj;
        zzq(zzeyxVar.zzl);
        zzD(zzeyxVar.zzm);
        this.zzp = zzeyxVar.zzp;
        this.zzq = zzeyxVar.zzc;
        this.zzr = zzeyxVar.zzq;
        return this;
    }

    public final zzeyv zzq(ra.a aVar) {
        this.zzj = aVar;
        if (aVar != null) {
            this.zze = aVar.f15807a;
        }
        return this;
    }

    public final zzeyv zzr(e4 e4Var) {
        this.zzb = e4Var;
        return this;
    }

    public final zzeyv zzs(String str) {
        this.zzc = str;
        return this;
    }

    public final zzeyv zzt(k4 k4Var) {
        this.zzi = k4Var;
        return this;
    }

    public final zzeyv zzu(zzeib zzeibVar) {
        this.zzq = zzeibVar;
        return this;
    }

    public final zzeyv zzv(zzbjx zzbjxVar) {
        this.zzn = zzbjxVar;
        this.zzd = new t3(false, true, false);
        return this;
    }

    public final zzeyv zzw(boolean z10) {
        this.zzp = z10;
        return this;
    }

    public final zzeyv zzx(boolean z10) {
        this.zzr = true;
        return this;
    }

    public final zzeyv zzy(boolean z10) {
        this.zze = z10;
        return this;
    }

    public final zzeyv zzz(int i10) {
        this.zzm = i10;
        return this;
    }
}
