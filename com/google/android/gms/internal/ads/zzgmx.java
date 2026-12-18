package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;

/* JADX INFO: loaded from: classes2.dex */
final class zzgmx {
    static final byte[][] zza = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, Field.SECTION, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, Field.GOTOBUTTON, -79, -3, -122, 98, 5, 22, Field.SHAPE, Field.TOA, -72, 0}, new byte[]{Field.SHAPE, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, Field.DOCPROPERTY, -100, -125, -17, Field.HTMLCONTROL, 4, Field.INCLUDETEXT, Field.BIDIOUTLINE, -60, Field.HYPERLINK, Field.NUMCHARS, -114, -122, -40, 34, 78, -35, -48, -97, 17, Field.CONTROL}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};
    public static final /* synthetic */ int zzb = 0;

    public static void zza(long[] jArr, long[] jArr2, int i10) {
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = (int) jArr[i11];
            int i13 = (-i10) & (((int) jArr2[i11]) ^ i12);
            jArr[i11] = i12 ^ i13;
            jArr2[i11] = i13 ^ ((int) jArr2[i11]);
        }
    }
}
