package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabj implements zzzu {
    private static final int[] zzc;
    private static final int zzf;
    private final byte[] zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private zzzx zzp;
    private zzabb zzq;
    private zzaax zzr;
    private boolean zzs;
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzabi
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzabj(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private static final int[] zzb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final byte[] zzd = zzew.zzab("#!AMR\n");
    private static final byte[] zze = zzew.zzab("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        zzc = iArr;
        zzf = iArr[8];
    }

    public zzabj() {
        this(0);
    }

    public zzabj(int i10) {
        this.zzg = new byte[1];
        this.zzm = -1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    @RequiresNonNull({"trackOutput"})
    private final int zze(zzzv zzzvVar) throws zzbu {
        int i10 = this.zzk;
        if (i10 == 0) {
            try {
                zzzvVar.zzj();
                ((zzzk) zzzvVar).zzm(this.zzg, 0, 1, false);
                byte b10 = this.zzg[0];
                if ((b10 & 131) > 0) {
                    throw zzbu.zza("Invalid padding bits for frame header " + ((int) b10), null);
                }
                int i11 = b10 >> 3;
                boolean z10 = this.zzh;
                int i12 = i11 & 15;
                if (!z10) {
                    if (!z10) {
                        if (i12 >= 12 && i12 <= 14) {
                        }
                    }
                    throw zzbu.zza("Illegal AMR " + (true != z10 ? "NB" : "WB") + " frame type " + i12, null);
                }
                if (i12 >= 10 && i12 <= 13) {
                    if (!z10) {
                        if (i12 >= 12) {
                        }
                    }
                    if (true != z10) {
                    }
                    throw zzbu.zza("Illegal AMR " + (true != z10 ? "NB" : "WB") + " frame type " + i12, null);
                }
                i10 = z10 ? zzc[i12] : zzb[i12];
                this.zzj = i10;
                this.zzk = i10;
                int i13 = this.zzm;
                if (i13 == -1) {
                    this.zzm = i10;
                    i13 = i10;
                }
                if (i13 == i10) {
                    this.zzn++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iZza = zzaaz.zza(this.zzq, zzzvVar, i10, true);
        if (iZza == -1) {
            return -1;
        }
        int i14 = this.zzk - iZza;
        this.zzk = i14;
        if (i14 > 0) {
            return 0;
        }
        this.zzq.zzs(this.zzi, 1, this.zzj, 0, null);
        this.zzi += 20000;
        return 0;
    }

    private static boolean zzf(zzzv zzzvVar, byte[] bArr) {
        zzzvVar.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        ((zzzk) zzzvVar).zzm(bArr2, 0, length, false);
        return Arrays.equals(bArr2, bArr);
    }

    private final boolean zzg(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        int length;
        byte[] bArr = zzd;
        if (zzf(zzzvVar, bArr)) {
            this.zzh = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = zze;
            if (!zzf(zzzvVar, bArr2)) {
                return false;
            }
            this.zzh = true;
            length = bArr2.length;
        }
        ((zzzk) zzzvVar).zzo(length, false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu {
        zzdl.zzb(this.zzq);
        int i10 = zzew.zza;
        if (zzzvVar.zzf() == 0 && !zzg(zzzvVar)) {
            throw zzbu.zza("Could not find AMR header.", null);
        }
        if (!this.zzs) {
            this.zzs = true;
            boolean z10 = this.zzh;
            String str = true != z10 ? "audio/3gpp" : "audio/amr-wb";
            int i11 = true != z10 ? 8000 : 16000;
            zzabb zzabbVar = this.zzq;
            zzad zzadVar = new zzad();
            zzadVar.zzS(str);
            zzadVar.zzL(zzf);
            zzadVar.zzw(1);
            zzadVar.zzT(i11);
            zzabbVar.zzk(zzadVar.zzY());
        }
        int iZze = zze(zzzvVar);
        if (this.zzl) {
            return iZze;
        }
        zzaaw zzaawVar = new zzaaw(-9223372036854775807L, 0L);
        this.zzr = zzaawVar;
        this.zzp.zzN(zzaawVar);
        this.zzl = true;
        return iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzp = zzzxVar;
        this.zzq = zzzxVar.zzv(0, 1);
        zzzxVar.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzi = 0L;
        this.zzj = 0;
        this.zzk = 0;
        this.zzo = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return zzg(zzzvVar);
    }
}
