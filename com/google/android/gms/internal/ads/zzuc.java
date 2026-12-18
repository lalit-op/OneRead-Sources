package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzuc {
    private final zzen zza = new zzen(32);
    private zzub zzb;
    private zzub zzc;
    private zzub zzd;
    private long zze;
    private final zzwt zzf;

    public zzuc(zzwt zzwtVar, byte[] bArr) {
        this.zzf = zzwtVar;
        zzub zzubVar = new zzub(0L, 65536);
        this.zzb = zzubVar;
        this.zzc = zzubVar;
        this.zzd = zzubVar;
    }

    private final int zzi(int i10) {
        zzub zzubVar = this.zzd;
        if (zzubVar.zzc == null) {
            zzwm zzwmVarZzb = this.zzf.zzb();
            zzub zzubVar2 = new zzub(this.zzd.zzb, 65536);
            zzubVar.zzc = zzwmVarZzb;
            zzubVar.zzd = zzubVar2;
        }
        return Math.min(i10, (int) (this.zzd.zzb - this.zze));
    }

    private static zzub zzj(zzub zzubVar, long j10) {
        while (j10 >= zzubVar.zzb) {
            zzubVar = zzubVar.zzd;
        }
        return zzubVar;
    }

    private static zzub zzk(zzub zzubVar, long j10, ByteBuffer byteBuffer, int i10) {
        zzub zzubVarZzj = zzj(zzubVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (zzubVarZzj.zzb - j10));
            byteBuffer.put(zzubVarZzj.zzc.zza, zzubVarZzj.zza(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == zzubVarZzj.zzb) {
                zzubVarZzj = zzubVarZzj.zzd;
            }
        }
        return zzubVarZzj;
    }

    private static zzub zzl(zzub zzubVar, long j10, byte[] bArr, int i10) {
        zzub zzubVarZzj = zzj(zzubVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (zzubVarZzj.zzb - j10));
            System.arraycopy(zzubVarZzj.zzc.zza, zzubVarZzj.zza(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == zzubVarZzj.zzb) {
                zzubVarZzj = zzubVarZzj.zzd;
            }
        }
        return zzubVarZzj;
    }

    private static zzub zzm(zzub zzubVar, zzgr zzgrVar, zzue zzueVar, zzen zzenVar) {
        zzub zzubVarZzl;
        int iZzo;
        if (zzgrVar.zzk()) {
            long j10 = zzueVar.zzb;
            zzenVar.zzC(1);
            zzub zzubVarZzl2 = zzl(zzubVar, j10, zzenVar.zzH(), 1);
            long j11 = j10 + 1;
            byte b10 = zzenVar.zzH()[0];
            int i10 = b10 & 128;
            int i11 = b10 & 127;
            zzgo zzgoVar = zzgrVar.zza;
            byte[] bArr = zzgoVar.zza;
            if (bArr == null) {
                zzgoVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z10 = i10 != 0;
            zzubVarZzl = zzl(zzubVarZzl2, j11, zzgoVar.zza, i11);
            long j12 = j11 + ((long) i11);
            if (z10) {
                zzenVar.zzC(2);
                zzubVarZzl = zzl(zzubVarZzl, j12, zzenVar.zzH(), 2);
                j12 += 2;
                iZzo = zzenVar.zzo();
            } else {
                iZzo = 1;
            }
            int[] iArr = zzgoVar.zzd;
            if (iArr == null || iArr.length < iZzo) {
                iArr = new int[iZzo];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzgoVar.zze;
            if (iArr3 == null || iArr3.length < iZzo) {
                iArr3 = new int[iZzo];
            }
            int[] iArr4 = iArr3;
            if (z10) {
                int i12 = iZzo * 6;
                zzenVar.zzC(i12);
                zzubVarZzl = zzl(zzubVarZzl, j12, zzenVar.zzH(), i12);
                j12 += (long) i12;
                zzenVar.zzF(0);
                for (int i13 = 0; i13 < iZzo; i13++) {
                    iArr2[i13] = zzenVar.zzo();
                    iArr4[i13] = zzenVar.zzn();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzueVar.zza - ((int) (j12 - zzueVar.zzb));
            }
            zzaba zzabaVar = zzueVar.zzc;
            int i14 = zzew.zza;
            zzgoVar.zzc(iZzo, iArr2, iArr4, zzabaVar.zzb, zzgoVar.zza, zzabaVar.zza, zzabaVar.zzc, zzabaVar.zzd);
            long j13 = zzueVar.zzb;
            int i15 = (int) (j12 - j13);
            zzueVar.zzb = j13 + ((long) i15);
            zzueVar.zza -= i15;
        } else {
            zzubVarZzl = zzubVar;
        }
        if (!zzgrVar.zze()) {
            zzgrVar.zzi(zzueVar.zza);
            return zzk(zzubVarZzl, zzueVar.zzb, zzgrVar.zzb, zzueVar.zza);
        }
        zzenVar.zzC(4);
        zzub zzubVarZzl3 = zzl(zzubVarZzl, zzueVar.zzb, zzenVar.zzH(), 4);
        int iZzn = zzenVar.zzn();
        zzueVar.zzb += 4;
        zzueVar.zza -= 4;
        zzgrVar.zzi(iZzn);
        zzub zzubVarZzk = zzk(zzubVarZzl3, zzueVar.zzb, zzgrVar.zzb, iZzn);
        zzueVar.zzb += (long) iZzn;
        int i16 = zzueVar.zza - iZzn;
        zzueVar.zza = i16;
        ByteBuffer byteBuffer = zzgrVar.zze;
        if (byteBuffer == null || byteBuffer.capacity() < i16) {
            zzgrVar.zze = ByteBuffer.allocate(i16);
        } else {
            zzgrVar.zze.clear();
        }
        return zzk(zzubVarZzk, zzueVar.zzb, zzgrVar.zze, zzueVar.zza);
    }

    private final void zzn(int i10) {
        long j10 = this.zze + ((long) i10);
        this.zze = j10;
        zzub zzubVar = this.zzd;
        if (j10 == zzubVar.zzb) {
            this.zzd = zzubVar.zzd;
        }
    }

    public final int zza(zzr zzrVar, int i10, boolean z10) throws EOFException {
        int iZzi = zzi(i10);
        zzub zzubVar = this.zzd;
        int iZza = zzrVar.zza(zzubVar.zzc.zza, zzubVar.zza(this.zze), iZzi);
        if (iZza != -1) {
            zzn(iZza);
            return iZza;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long j10) {
        zzub zzubVar;
        if (j10 != -1) {
            while (true) {
                zzubVar = this.zzb;
                if (j10 < zzubVar.zzb) {
                    break;
                }
                this.zzf.zzc(zzubVar.zzc);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzubVar.zza) {
                this.zzc = zzubVar;
            }
        }
    }

    public final void zzd(zzgr zzgrVar, zzue zzueVar) {
        zzm(this.zzc, zzgrVar, zzueVar, this.zza);
    }

    public final void zze(zzgr zzgrVar, zzue zzueVar) {
        this.zzc = zzm(this.zzc, zzgrVar, zzueVar, this.zza);
    }

    public final void zzf() {
        zzub zzubVar = this.zzb;
        if (zzubVar.zzc != null) {
            this.zzf.zzd(zzubVar);
            zzubVar.zzb();
        }
        this.zzb.zze(0L, 65536);
        zzub zzubVar2 = this.zzb;
        this.zzc = zzubVar2;
        this.zzd = zzubVar2;
        this.zze = 0L;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzen zzenVar, int i10) {
        while (i10 > 0) {
            int iZzi = zzi(i10);
            zzub zzubVar = this.zzd;
            zzenVar.zzB(zzubVar.zzc.zza, zzubVar.zza(this.zze), iZzi);
            i10 -= iZzi;
            zzn(iZzi);
        }
    }
}
