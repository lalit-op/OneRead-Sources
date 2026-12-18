package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzail implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzaij
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzail()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private long zzi;
    private zzaih zzj;
    private zzzx zzk;
    private boolean zzl;
    private final zzeu zzb = new zzeu(0);
    private final zzen zzd = new zzen(4096);
    private final SparseArray zzc = new SparseArray();
    private final zzaii zze = new zzaii();

    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws EOFException, InterruptedIOException {
        boolean z10;
        zzahn zzahpVar;
        zzdl.zzb(this.zzk);
        long jZzd = zzzvVar.zzd();
        if (jZzd != -1) {
            zzaii zzaiiVar = this.zze;
            if (!zzaiiVar.zze()) {
                return zzaiiVar.zza(zzzvVar, zzaauVar);
            }
        }
        if (!this.zzl) {
            this.zzl = true;
            zzaii zzaiiVar2 = this.zze;
            if (zzaiiVar2.zzb() != -9223372036854775807L) {
                zzaih zzaihVar = new zzaih(zzaiiVar2.zzd(), zzaiiVar2.zzb(), jZzd);
                this.zzj = zzaihVar;
                this.zzk.zzN(zzaihVar.zzb());
            } else {
                this.zzk.zzN(new zzaaw(zzaiiVar2.zzb(), 0L));
            }
        }
        zzaih zzaihVar2 = this.zzj;
        if (zzaihVar2 != null && zzaihVar2.zze()) {
            return zzaihVar2.zza(zzzvVar, zzaauVar);
        }
        zzzvVar.zzj();
        long jZze = jZzd != -1 ? jZzd - zzzvVar.zze() : -1L;
        if ((jZze != -1 && jZze < 4) || !zzzvVar.zzm(this.zzd.zzH(), 0, 4, true)) {
            return -1;
        }
        this.zzd.zzF(0);
        int iZze = this.zzd.zze();
        if (iZze == 441) {
            return -1;
        }
        if (iZze == 442) {
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(this.zzd.zzH(), 0, 10, false);
            this.zzd.zzF(9);
            zzzkVar.zzo((this.zzd.zzk() & 7) + 14, false);
            return 0;
        }
        if (iZze == 443) {
            zzzk zzzkVar2 = (zzzk) zzzvVar;
            zzzkVar2.zzm(this.zzd.zzH(), 0, 2, false);
            this.zzd.zzF(0);
            zzzkVar2.zzo(this.zzd.zzo() + 6, false);
            return 0;
        }
        if ((iZze >> 8) != 1) {
            ((zzzk) zzzvVar).zzo(1, false);
            return 0;
        }
        int i10 = iZze & FunctionEval.FunctionID.EXTERNAL_FUNC;
        zzaik zzaikVar = (zzaik) this.zzc.get(i10);
        if (!this.zzf) {
            if (zzaikVar == null) {
                zzahn zzahnVar = null;
                if (i10 == 189) {
                    zzahpVar = new zzahd(null);
                    z10 = true;
                } else {
                    z10 = true;
                    if ((i10 & 224) == 192) {
                        zzahpVar = new zzaib(null);
                    } else if ((i10 & 240) == 224) {
                        zzahpVar = new zzahp(null);
                        this.zzh = true;
                        this.zzi = zzzvVar.zzf();
                        zzahnVar = zzahpVar;
                    }
                    if (zzahnVar != null) {
                        zzahnVar.zzb(this.zzk, new zzaiz(Integer.MIN_VALUE, i10, 256));
                        zzaikVar = new zzaik(zzahnVar, this.zzb);
                        this.zzc.put(i10, zzaikVar);
                    }
                }
                this.zzg = z10;
                this.zzi = zzzvVar.zzf();
                zzahnVar = zzahpVar;
                if (zzahnVar != null) {
                    zzahnVar.zzb(this.zzk, new zzaiz(Integer.MIN_VALUE, i10, 256));
                    zzaikVar = new zzaik(zzahnVar, this.zzb);
                    this.zzc.put(i10, zzaikVar);
                }
            }
            long j10 = 1048576;
            if (this.zzg && this.zzh) {
                j10 = this.zzi + 8192;
            }
            if (zzzvVar.zzf() > j10) {
                this.zzf = true;
                this.zzk.zzC();
            }
        }
        zzzk zzzkVar3 = (zzzk) zzzvVar;
        zzzkVar3.zzm(this.zzd.zzH(), 0, 2, false);
        this.zzd.zzF(0);
        int iZzo = this.zzd.zzo() + 6;
        if (zzaikVar == null) {
            zzzkVar3.zzo(iZzo, false);
        } else {
            this.zzd.zzC(iZzo);
            zzzkVar3.zzn(this.zzd.zzH(), 0, iZzo, false);
            this.zzd.zzF(6);
            zzaikVar.zza(this.zzd);
            zzen zzenVar = this.zzd;
            zzenVar.zzE(zzenVar.zzb());
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzk = zzzxVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        zzeu zzeuVar = this.zzb;
        if (zzeuVar.zze() != -9223372036854775807L) {
            long jZzc = zzeuVar.zzc();
            if (jZzc != -9223372036854775807L && jZzc != 0 && jZzc != j11) {
                zzeuVar.zzf(j11);
            }
        } else {
            zzeuVar.zzf(j11);
        }
        zzaih zzaihVar = this.zzj;
        if (zzaihVar != null) {
            zzaihVar.zzd(j11);
        }
        for (int i10 = 0; i10 < this.zzc.size(); i10++) {
            ((zzaik) this.zzc.valueAt(i10)).zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzm(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzzkVar.zzl(bArr[13] & 7, false);
        zzzkVar.zzm(bArr, 0, 3, false);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }
}
