package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzti implements zzsq, zzsp {
    private final zzsq[] zza;
    private zzsp zze;
    private zzur zzf;
    private final zzsd zzi;
    private final ArrayList zzc = new ArrayList();
    private final HashMap zzd = new HashMap();
    private zzul zzh = new zzsc(new zzul[0]);
    private final IdentityHashMap zzb = new IdentityHashMap();
    private zzsq[] zzg = new zzsq[0];

    public zzti(zzsd zzsdVar, long[] jArr, zzsq[] zzsqVarArr, byte... bArr) {
        this.zzi = zzsdVar;
        this.zza = zzsqVarArr;
        for (int i10 = 0; i10 < zzsqVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.zza[i10] = new zztg(zzsqVarArr[i10], j10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zza(long j10, zzkq zzkqVar) {
        zzsq[] zzsqVarArr = this.zzg;
        return (zzsqVarArr.length > 0 ? zzsqVarArr[0] : this.zza[0]).zza(j10, zzkqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzb() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzc() {
        return this.zzh.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzd() {
        long j10 = -9223372036854775807L;
        for (zzsq zzsqVar : this.zzg) {
            long jZzd = zzsqVar.zzd();
            if (jZzd == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && zzsqVar.zze(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (zzsq zzsqVar2 : this.zzg) {
                    if (zzsqVar2 == zzsqVar) {
                        break;
                    }
                    if (zzsqVar2.zze(jZzd) != jZzd) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jZzd;
            } else if (jZzd != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zze(long j10) {
        long jZze = this.zzg[0].zze(j10);
        int i10 = 1;
        while (true) {
            zzsq[] zzsqVarArr = this.zzg;
            if (i10 >= zzsqVarArr.length) {
                return jZze;
            }
            if (zzsqVarArr[i10].zze(jZze) != jZze) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzf(zzwe[] zzweVarArr, boolean[] zArr, zzuj[] zzujVarArr, boolean[] zArr2, long j10) {
        int length;
        Integer num;
        int length2 = zzweVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i10 = 0;
        while (true) {
            length = zzweVarArr.length;
            num = null;
            if (i10 >= length) {
                break;
            }
            zzuj zzujVar = zzujVarArr[i10];
            num = zzujVar != null ? (Integer) this.zzb.get(zzujVar) : null;
            iArr[i10] = num == null ? -1 : num.intValue();
            iArr2[i10] = -1;
            zzwe zzweVar = zzweVarArr[i10];
            if (zzweVar != null) {
                zzcp zzcpVar = (zzcp) this.zzd.get(zzweVar.zze());
                zzcpVar.getClass();
                int i11 = 0;
                while (true) {
                    zzsq[] zzsqVarArr = this.zza;
                    if (i11 >= zzsqVarArr.length) {
                        break;
                    }
                    if (zzsqVarArr[i11].zzh().zza(zzcpVar) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
            i10++;
        }
        this.zzb.clear();
        zzuj[] zzujVarArr2 = new zzuj[length];
        Object[] objArr = new zzwe[length];
        ArrayList arrayList = new ArrayList(this.zza.length);
        long j11 = j10;
        int i12 = 0;
        Object[] objArr2 = new zzuj[length];
        while (i12 < this.zza.length) {
            for (int i13 = 0; i13 < zzweVarArr.length; i13++) {
                objArr2[i13] = iArr[i13] == i12 ? zzujVarArr[i13] : num;
                if (iArr2[i13] == i12) {
                    zzwe zzweVar2 = zzweVarArr[i13];
                    zzweVar2.getClass();
                    zzcp zzcpVar2 = (zzcp) this.zzd.get(zzweVar2.zze());
                    zzcpVar2.getClass();
                    objArr[i13] = new zztf(zzweVar2, zzcpVar2);
                } else {
                    objArr[i13] = num;
                }
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            Object[] objArr3 = objArr2;
            Object[] objArr4 = objArr;
            long jZzf = this.zza[i12].zzf(objArr, zArr, objArr2, zArr2, j11);
            if (i14 == 0) {
                j11 = jZzf;
            } else if (jZzf != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < zzweVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    Object obj = objArr3[i15];
                    obj.getClass();
                    zzujVarArr2[i15] = obj;
                    this.zzb.put(obj, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    zzdl.zzf(objArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList2.add(this.zza[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            objArr2 = objArr3;
            objArr = objArr4;
            num = null;
        }
        System.arraycopy(zzujVarArr2, 0, zzujVarArr, 0, length);
        zzsq[] zzsqVarArr2 = (zzsq[]) arrayList.toArray(new zzsq[0]);
        this.zzg = zzsqVarArr2;
        this.zzh = new zzsc(zzsqVarArr2);
        return j11;
    }

    @Override // com.google.android.gms.internal.ads.zzuk
    public final /* bridge */ /* synthetic */ void zzg(zzul zzulVar) {
        zzsp zzspVar = this.zze;
        zzspVar.getClass();
        zzspVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final zzur zzh() {
        zzur zzurVar = this.zzf;
        zzurVar.getClass();
        return zzurVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsp
    public final void zzi(zzsq zzsqVar) {
        this.zzc.remove(zzsqVar);
        if (!this.zzc.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (zzsq zzsqVar2 : this.zza) {
            i10 += zzsqVar2.zzh().zzc;
        }
        zzcp[] zzcpVarArr = new zzcp[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            zzsq[] zzsqVarArr = this.zza;
            if (i11 >= zzsqVarArr.length) {
                this.zzf = new zzur(zzcpVarArr);
                zzsp zzspVar = this.zze;
                zzspVar.getClass();
                zzspVar.zzi(this);
                return;
            }
            zzur zzurVarZzh = zzsqVarArr[i11].zzh();
            int i13 = zzurVarZzh.zzc;
            int i14 = 0;
            while (i14 < i13) {
                zzcp zzcpVarZzb = zzurVarZzh.zzb(i14);
                zzcp zzcpVarZzc = zzcpVarZzb.zzc(i11 + ":" + zzcpVarZzb.zzc);
                this.zzd.put(zzcpVarZzc, zzcpVarZzb);
                zzcpVarArr[i12] = zzcpVarZzc;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzj(long j10, boolean z10) {
        for (zzsq zzsqVar : this.zzg) {
            zzsqVar.zzj(j10, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzk() {
        for (zzsq zzsqVar : this.zza) {
            zzsqVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzl(zzsp zzspVar, long j10) {
        this.zze = zzspVar;
        Collections.addAll(this.zzc, this.zza);
        for (zzsq zzsqVar : this.zza) {
            zzsqVar.zzl(this, j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final void zzm(long j10) {
        this.zzh.zzm(j10);
    }

    public final zzsq zzn(int i10) {
        zzsq zzsqVar = this.zza[i10];
        return zzsqVar instanceof zztg ? ((zztg) zzsqVar).zza : zzsqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzo(long j10) {
        if (this.zzc.isEmpty()) {
            return this.zzh.zzo(j10);
        }
        int size = this.zzc.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzsq) this.zzc.get(i10)).zzo(j10);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzp() {
        return this.zzh.zzp();
    }
}
