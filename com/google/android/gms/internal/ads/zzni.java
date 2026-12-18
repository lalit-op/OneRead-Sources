package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzni implements zznm {
    public static final zzfok zza = new zzfok() { // from class: com.google.android.gms.internal.ads.zzng
        @Override // com.google.android.gms.internal.ads.zzfok
        public final Object zza() {
            return zzni.zzl();
        }
    };
    private static final Random zzb = new Random();
    private final zzcm zzc;
    private final zzck zzd;
    private final HashMap zze;
    private final zzfok zzf;
    private zznl zzg;
    private zzcn zzh;
    private String zzi;

    public zzni() {
        throw null;
    }

    public zzni(zzfok zzfokVar) {
        this.zzf = zzfokVar;
        this.zzc = new zzcm();
        this.zzd = new zzck();
        this.zze = new HashMap();
        this.zzh = zzcn.zza;
    }

    private final zznh zzk(int i10, zzss zzssVar) {
        long j10 = Long.MAX_VALUE;
        zznh zznhVar = null;
        for (zznh zznhVar2 : this.zze.values()) {
            zznhVar2.zzg(i10, zzssVar);
            if (zznhVar2.zzj(i10, zzssVar)) {
                long j11 = zznhVar2.zzd;
                if (j11 == -1 || j11 < j10) {
                    zznhVar = zznhVar2;
                    j10 = j11;
                } else if (j11 == j10) {
                    int i11 = zzew.zza;
                    if (zznhVar.zze != null && zznhVar2.zze != null) {
                        zznhVar = zznhVar2;
                    }
                }
            }
        }
        if (zznhVar != null) {
            return zznhVar;
        }
        String strZzl = zzl();
        zznh zznhVar3 = new zznh(this, strZzl, i10, zzssVar);
        this.zze.put(strZzl, zznhVar3);
        return zznhVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzl() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @RequiresNonNull({"listener"})
    private final void zzm(zzlc zzlcVar) {
        if (zzlcVar.zzb.zzo()) {
            this.zzi = null;
            return;
        }
        zznh zznhVar = (zznh) this.zze.get(this.zzi);
        zznh zznhVarZzk = zzk(zzlcVar.zzc, zzlcVar.zzd);
        this.zzi = zznhVarZzk.zzb;
        zzh(zzlcVar);
        zzss zzssVar = zzlcVar.zzd;
        if (zzssVar == null || !zzssVar.zzb()) {
            return;
        }
        if (zznhVar != null && zznhVar.zzd == zzlcVar.zzd.zzd && zznhVar.zze != null && zznhVar.zze.zzb == zzlcVar.zzd.zzb && zznhVar.zze.zzc == zzlcVar.zzd.zzc) {
            return;
        }
        zzss zzssVar2 = zzlcVar.zzd;
        String unused = zzk(zzlcVar.zzc, new zzss(zzssVar2.zza, zzssVar2.zzd)).zzb;
        String unused2 = zznhVarZzk.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final synchronized String zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final synchronized String zze(zzcn zzcnVar, zzss zzssVar) {
        return zzk(zzcnVar.zzn(zzssVar.zza, this.zzd).zzd, zzssVar).zzb;
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final synchronized void zzf(zzlc zzlcVar) {
        zznl zznlVar;
        this.zzi = null;
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zznh zznhVar = (zznh) it.next();
            it.remove();
            if (zznhVar.zzf && (zznlVar = this.zzg) != null) {
                zznlVar.zzd(zzlcVar, zznhVar.zzb, false);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final void zzg(zznl zznlVar) {
        this.zzg = zznlVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r10.zzd.zzd < r0.zzd) goto L20;
     */
    @Override // com.google.android.gms.internal.ads.zznm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zzh(com.google.android.gms.internal.ads.zzlc r10) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzni.zzh(com.google.android.gms.internal.ads.zzlc):void");
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final synchronized void zzi(zzlc zzlcVar, int i10) {
        this.zzg.getClass();
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zznh zznhVar = (zznh) it.next();
            if (zznhVar.zzk(zzlcVar)) {
                it.remove();
                if (zznhVar.zzf) {
                    boolean zEquals = zznhVar.zzb.equals(this.zzi);
                    boolean z10 = false;
                    if (i10 == 0 && zEquals && zznhVar.zzg) {
                        z10 = true;
                    }
                    if (zEquals) {
                        this.zzi = null;
                    }
                    this.zzg.zzd(zzlcVar, zznhVar.zzb, z10);
                }
            }
        }
        zzm(zzlcVar);
    }

    @Override // com.google.android.gms.internal.ads.zznm
    public final synchronized void zzj(zzlc zzlcVar) {
        this.zzg.getClass();
        zzcn zzcnVar = this.zzh;
        this.zzh = zzlcVar.zzb;
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zznh zznhVar = (zznh) it.next();
            if (!zznhVar.zzl(zzcnVar, this.zzh) || zznhVar.zzk(zzlcVar)) {
                it.remove();
                if (zznhVar.zzf) {
                    if (zznhVar.zzb.equals(this.zzi)) {
                        this.zzi = null;
                    }
                    this.zzg.zzd(zzlcVar, zznhVar.zzb, false);
                }
            }
        }
        zzm(zzlcVar);
    }
}
