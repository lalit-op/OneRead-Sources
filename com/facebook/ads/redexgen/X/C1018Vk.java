package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1018Vk implements InterfaceC0536Cb {
    public static byte[] A06;
    public static String[] A07 = {"3GVDuA8wFVUyMgpUpbIewfrR9H99KrEk", "JlICi14zqaUcthBIG11pWTw91wh2yVCw", "SCc1nWfYKQsHAUfYf8T5wZndFViKre8j", "glAeXwJzdtWksZ9B0aFClAzpFAfPstjY", "", "MoUOfVVsEVomZ5Pq9PB", "UtG2kZW99inEJ5Gw9pPEuhVI3SuCWANI", "WpnQHVSEOc3lam6iocwMhSGypVEKzNDF"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0523Bh A03;
    public boolean A04;
    public final C0655Hc A05 = new C0655Hc(10);

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[3].charAt(3) == 'p') {
                throw new RuntimeException();
            }
            A07[3] = "8BWuaIrledIbOr1Vvmzlm7GxjPqtlOKX";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 54);
            i13++;
        }
    }

    public static void A01() {
        A06 = new byte[]{121, Field.ADVANCE, 78, Field.GREETINGLINE, Field.BIDIOUTLINE, Field.AUTOTEXT, Field.AUTOTEXTLIST, Field.ADVANCE, Field.FORMDROPDOWN, Field.LISTNUM, 29, Field.ADVANCE, Field.FORMDROPDOWN, Field.MERGESEQ, Field.BIDIOUTLINE, Field.ADDIN, Field.ADVANCE, Field.AUTOTEXTLIST, 29, 116, 121, 14, 29, Field.TOA, Field.BIDIOUTLINE, Field.LISTNUM, 22, 59, 108, 13, 58, Field.USERADDRESS, 59, 58, Field.DDE, 43, 58, 58, Field.ASK, Field.QUOTE, 41, 43, Field.USERADDRESS, Field.QUOTE, Field.PAGEREF, 36, 101, Field.QUOTE, Field.DDEAUTO, 121};
    }

    static {
        A01();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009e  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (51 != r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (51 != r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
    
        r8.A05.A0Z(3);
        r8.A01 = r8.A05.A0D() + 10;
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A4B(com.facebook.ads.redexgen.X.C0655Hc r9) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1018Vk.A4B(com.facebook.ads.redexgen.X.Hc):void");
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4Y(BX bx, C0547Cp c0547Cp) {
        c0547Cp.A05();
        this.A03 = bx.AFc(c0547Cp.A03(), 4);
        this.A03.A5X(Format.A0B(c0547Cp.A04(), A00(35, 15, ShapeTypes.ELLIPSE_RIBBON), null, -1, null));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADM() {
        int i10;
        if (!this.A04 || (i10 = this.A01) == 0 || this.A00 != i10) {
            return;
        }
        this.A03.AEY(this.A02, 1, i10, 0, null);
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADN(long j10, boolean z10) {
        if (!z10) {
            return;
        }
        this.A04 = true;
        this.A02 = j10;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void AEb() {
        this.A04 = false;
    }
}
