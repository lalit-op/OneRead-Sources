package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaas {
    public static int zza(ByteBuffer byteBuffer) {
        return (int) ((zzd(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    public static long zzb(byte[] bArr) {
        return zzd(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    public static List zzc(byte[] bArr) {
        int i10 = bArr[11] & 255;
        int i11 = bArr[10] & 255;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(zzf(zze((i10 << 8) | i11)));
        arrayList.add(zzf(zze(3840L)));
        return arrayList;
    }

    private static long zzd(byte b10, byte b11) {
        int i10;
        int i11;
        int i12 = b10 & 255;
        int i13 = i12 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = b11 & Field.BARCODE;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = Constants.CP_MAC_ROMAN << (i15 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : Constants.CP_MAC_ROMAN << i15;
        }
        return ((long) i10) * ((long) i11);
    }

    private static long zze(long j10) {
        return (j10 * 1000000000) / 48000;
    }

    private static byte[] zzf(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }
}
