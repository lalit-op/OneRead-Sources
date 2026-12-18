package com.google.android.gms.internal.ads;

import a.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgpe implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzgpe zzb = new zzgpa(zzgqw.zzd);
    private static final zzgpd zzd;
    private int zzc = 0;

    static {
        int i10 = zzgop.zza;
        zzd = new zzgpd(null);
        zza = new zzgov();
    }

    public static void zzB(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 >= 0) {
                throw new ArrayIndexOutOfBoundsException(alldocumentreader.office.viewer.filereader.utils.d.c("Index > length: ", i10, ", ", i11));
            }
            throw new ArrayIndexOutOfBoundsException(alldocumentreader.office.viewer.filereader.utils.d.b("Index < 0: ", i10));
        }
    }

    private static zzgpe zzc(Iterator it, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
        }
        if (i10 == 1) {
            return (zzgpe) it.next();
        }
        int i11 = i10 >>> 1;
        zzgpe zzgpeVarZzc = zzc(it, i11);
        zzgpe zzgpeVarZzc2 = zzc(it, i10 - i11);
        if (com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER - zzgpeVarZzc.zzd() >= zzgpeVarZzc2.zzd()) {
            return zzgso.zzG(zzgpeVarZzc, zzgpeVarZzc2);
        }
        throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.c("ByteString would be too long: ", zzgpeVarZzc.zzd(), "+", zzgpeVarZzc2.zzd()));
    }

    public static int zzq(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(j.h("Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(alldocumentreader.office.viewer.filereader.utils.d.c("Beginning index larger than ending index: ", i10, ", ", i11));
        }
        throw new IndexOutOfBoundsException(alldocumentreader.office.viewer.filereader.utils.d.c("End index: ", i11, " >= ", i12));
    }

    public static zzgpb zzt() {
        return new zzgpb(128);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzgpe zzu(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = iterable.size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zzb : zzc(iterable.iterator(), size);
    }

    public static zzgpe zzv(byte[] bArr) {
        return zzw(bArr, 0, bArr.length);
    }

    public static zzgpe zzw(byte[] bArr, int i10, int i11) {
        zzq(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new zzgpa(bArr2);
    }

    public static zzgpe zzx(String str) {
        return new zzgpa(str.getBytes(zzgqw.zzb));
    }

    public static zzgpe zzy(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = inputStream.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            zzgpe zzgpeVarZzw = i10 == 0 ? null : zzw(bArr, 0, i10);
            if (zzgpeVarZzw == null) {
                return zzu(arrayList);
            }
            arrayList.add(zzgpeVarZzw);
            iMin = Math.min(iMin + iMin, 8192);
        }
    }

    public static zzgpe zzz(byte[] bArr) {
        return new zzgpa(bArr);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zzc;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zzc = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zzd());
        objArr[2] = zzd() <= 50 ? zzgte.zza(this) : zzgte.zza(zzk(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public final String zzA(Charset charset) {
        return zzd() == 0 ? "" : zzm(charset);
    }

    @Deprecated
    public final void zzC(byte[] bArr, int i10, int i11, int i12) {
        zzq(0, i12, zzd());
        zzq(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            zze(bArr, 0, i11, i12);
        }
    }

    public final boolean zzD() {
        return zzd() == 0;
    }

    public final byte[] zzE() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzgqw.zzd;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }

    public abstract byte zza(int i10);

    public abstract byte zzb(int i10);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i10, int i11, int i12);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i10, int i11, int i12);

    public abstract int zzj(int i10, int i11, int i12);

    public abstract zzgpe zzk(int i10, int i11);

    public abstract zzgpm zzl();

    public abstract String zzm(Charset charset);

    public abstract ByteBuffer zzn();

    public abstract void zzo(zzgot zzgotVar);

    public abstract boolean zzp();

    public final int zzr() {
        return this.zzc;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzgoy iterator() {
        return new zzgou(this);
    }
}
