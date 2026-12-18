package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0912Rh extends K1 {
    public static byte[] A01;
    public final /* synthetic */ C7J A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.LEFT_RIGHT_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{100, Field.HTMLCONTROL, 86, Field.CONTROL, Field.ADDRESSBLOCK, 18, Field.FILESIZE, Field.FORMDROPDOWN, Field.SECTION, 18, Field.BIDIOUTLINE, Field.CONTROL, Field.INCLUDETEXT, Field.CONTROL, 64, 18, Field.SECTIONPAGES, 64, Field.CONTROL, Field.SECTIONPAGES, Field.FORMDROPDOWN, 64, Field.CONTROL, 86};
    }

    public C0912Rh(C7J c7j) {
        this.A00 = c7j;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A07) {
            this.A00.A0G(A00(0, 24, 76));
        }
    }
}
