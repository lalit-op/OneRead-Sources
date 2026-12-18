package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgso extends zzgpe {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, UnknownRecord.BITMAP_00E9, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER};
    private final int zzc;
    private final zzgpe zzd;
    private final zzgpe zze;
    private final int zzf;
    private final int zzg;

    private zzgso(zzgpe zzgpeVar, zzgpe zzgpeVar2) {
        this.zzd = zzgpeVar;
        this.zze = zzgpeVar2;
        int iZzd = zzgpeVar.zzd();
        this.zzf = iZzd;
        this.zzc = zzgpeVar2.zzd() + iZzd;
        this.zzg = Math.max(zzgpeVar.zzf(), zzgpeVar2.zzf()) + 1;
    }

    public static zzgpe zzG(zzgpe zzgpeVar, zzgpe zzgpeVar2) {
        if (zzgpeVar2.zzd() == 0) {
            return zzgpeVar;
        }
        if (zzgpeVar.zzd() == 0) {
            return zzgpeVar2;
        }
        int iZzd = zzgpeVar2.zzd() + zzgpeVar.zzd();
        if (iZzd < 128) {
            return zzH(zzgpeVar, zzgpeVar2);
        }
        if (zzgpeVar instanceof zzgso) {
            zzgso zzgsoVar = (zzgso) zzgpeVar;
            if (zzgpeVar2.zzd() + zzgsoVar.zze.zzd() < 128) {
                return new zzgso(zzgsoVar.zzd, zzH(zzgsoVar.zze, zzgpeVar2));
            }
            if (zzgsoVar.zzd.zzf() > zzgsoVar.zze.zzf() && zzgsoVar.zzg > zzgpeVar2.zzf()) {
                return new zzgso(zzgsoVar.zzd, new zzgso(zzgsoVar.zze, zzgpeVar2));
            }
        }
        return iZzd >= zzc(Math.max(zzgpeVar.zzf(), zzgpeVar2.zzf()) + 1) ? new zzgso(zzgpeVar, zzgpeVar2) : zzgsk.zza(new zzgsk(null), zzgpeVar, zzgpeVar2);
    }

    private static zzgpe zzH(zzgpe zzgpeVar, zzgpe zzgpeVar2) {
        int iZzd = zzgpeVar.zzd();
        int iZzd2 = zzgpeVar2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        zzgpeVar.zzC(bArr, 0, 0, iZzd);
        zzgpeVar2.zzC(bArr, 0, iZzd, iZzd2);
        return new zzgpa(bArr);
    }

    public static int zzc(int i10) {
        int[] iArr = zza;
        int length = iArr.length;
        return i10 >= 47 ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : iArr[i10];
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgpe)) {
            return false;
        }
        zzgpe zzgpeVar = (zzgpe) obj;
        if (this.zzc != zzgpeVar.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzgpeVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        zzgsl zzgslVar = null;
        zzgsm zzgsmVar = new zzgsm(this, zzgslVar);
        zzgoz zzgozVarZza = zzgsmVar.next();
        zzgsm zzgsmVar2 = new zzgsm(zzgpeVar, zzgslVar);
        zzgoz zzgozVarZza2 = zzgsmVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iZzd = zzgozVarZza.zzd() - i10;
            int iZzd2 = zzgozVarZza2.zzd() - i11;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i10 == 0 ? zzgozVarZza.zzg(zzgozVarZza2, i11, iMin) : zzgozVarZza2.zzg(zzgozVarZza, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.zzc;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzd) {
                zzgozVarZza = zzgsmVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
                zzgozVarZza = zzgozVarZza;
            }
            if (iMin == iZzd2) {
                zzgozVarZza2 = zzgsmVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpe, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzgsi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final byte zza(int i10) {
        zzgpe.zzB(i10, this.zzc);
        return zzb(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final byte zzb(int i10) {
        int i11 = this.zzf;
        return i10 < i11 ? this.zzd.zzb(i10) : this.zze.zzb(i10 - i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            this.zzd.zze(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.zze.zze(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.zzd.zze(bArr, i10, i11, i15);
            this.zze.zze(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final int zzi(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzi(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzi(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzi(this.zzd.zzi(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final int zzj(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzj(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzj(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzj(this.zzd.zzj(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final zzgpe zzk(int i10, int i11) {
        int iZzq = zzgpe.zzq(i10, i11, this.zzc);
        if (iZzq == 0) {
            return zzgpe.zzb;
        }
        if (iZzq == this.zzc) {
            return this;
        }
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzk(i10, i11);
        }
        if (i10 >= i12) {
            return this.zze.zzk(i10 - i12, i11 - i12);
        }
        zzgpe zzgpeVar = this.zzd;
        return new zzgso(zzgpeVar.zzk(i10, zzgpeVar.zzd()), this.zze.zzk(0, i11 - this.zzf));
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final zzgpm zzl() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        byte b10 = 0;
        zzgsm zzgsmVar = new zzgsm(this, null);
        while (zzgsmVar.hasNext()) {
            arrayList.add(zzgsmVar.next().zzn());
        }
        int i10 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i10 = byteBuffer.hasArray() ? i10 | 1 : byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
        }
        return i10 == 2 ? new zzgpi(arrayList, iRemaining, true, b10 == true ? 1 : 0) : zzgpm.zzH(new zzgqz(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final String zzm(Charset charset) {
        return new String(zzE(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final ByteBuffer zzn() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final void zzo(zzgot zzgotVar) {
        this.zzd.zzo(zzgotVar);
        this.zze.zzo(zzgotVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    public final boolean zzp() {
        int iZzj = this.zzd.zzj(0, 0, this.zzf);
        zzgpe zzgpeVar = this.zze;
        return zzgpeVar.zzj(iZzj, 0, zzgpeVar.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: zzs */
    public final zzgoy iterator() {
        return new zzgsi(this);
    }
}
