package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1011Vd implements InterfaceC0542Cj {
    public static byte[] A03;
    public InterfaceC0523Bh A00;
    public C0667Ho A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Field.LISTNUM, Field.MERGESEQ, Field.MERGESEQ, Field.CONTROL, 82, Field.HYPERLINK, Field.LISTNUM, Field.AUTOTEXT, 82, Field.ADVANCE, Field.DOCPROPERTY, 20, Field.INCLUDEPICTURE, 22, Field.NOTEREF, Field.HYPERLINK, Field.AUTOTEXT, Field.GREETINGLINE, 8, 14};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0542Cj
    public final void A4B(C0655Hc c0655Hc) {
        if (!this.A02) {
            if (this.A01.A05() == -9223372036854775807L) {
                return;
            }
            this.A00.A5X(Format.A02(null, A00(0, 20, 99), this.A01.A05()));
            this.A02 = true;
        }
        int iA04 = c0655Hc.A04();
        this.A00.AEX(c0655Hc, iA04);
        this.A00.AEY(this.A01.A04(), 1, iA04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0542Cj
    public final void A8X(C0667Ho c0667Ho, BX bx, C0547Cp c0547Cp) {
        this.A01 = c0667Ho;
        c0547Cp.A05();
        this.A00 = bx.AFc(c0547Cp.A03(), 4);
        this.A00.A5X(Format.A0B(c0547Cp.A04(), A00(0, 20, 99), null, -1, null));
    }
}
