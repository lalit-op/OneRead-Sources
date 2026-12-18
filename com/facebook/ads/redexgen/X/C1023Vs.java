package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1023Vs implements BV {
    public static byte[] A04;
    public static String[] A05 = {"zdP8mq1V4qx9ZCdsfAD4NG7cLFVpQAAe", "koAkuIv", "fyRTvmHGGGsRl9BV6D3JToZwd0QymLEV", "Ol6FmQC", "pWzJ4KWOtVeOprDRKRooJjLfCIz1i7Yl", "FaGWZpOEFJ3DEiDU22ljd64Ld5pUV9HD", "txEKQBUTk3v9kOkzxdvVTnLo1IME9gDG", "VQ1knBpCfCAoSCLl3kVfN2N5wBdN5LBp"};
    public static final BY A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final Vr A02;
    public final C0655Hc A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[2].charAt(21) == strArr[4].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[6] = "6nR4pRT1Z5KTQHbqvhpghrBhlvQkSoKV";
            strArr2[5] = "SkXTa4uQceGhkSQtr6wVij7rDC15CMq5";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 67);
            i13++;
        }
    }

    public static void A01() {
        A04 = new byte[]{Field.SECTIONPAGES, Field.AUTOTEXT, 56};
    }

    static {
        A01();
        A06 = new C1024Vt();
        A07 = C0671Hs.A08(A00(0, 3, 72));
    }

    public C1023Vs() {
        this(0L);
    }

    public C1023Vs(long j10) {
        this.A01 = j10;
        this.A02 = new Vr(true);
        this.A03 = new C0655Hc(200);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A02.A4Y(bx, new C0547Cp(0, 1));
        bx.A5G();
        bx.AEd(new WU(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        int i10 = bw.read(this.A03.A00, 0, 200);
        if (i10 == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i10);
        if (!this.A00) {
            this.A02.ADN(this.A01, true);
            this.A00 = true;
        }
        this.A02.A4B(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A00 = false;
        this.A02.AEb();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        C0655Hc c0655Hc = new C0655Hc(10);
        C0654Hb c0654Hb = new C0654Hb(c0655Hc.A00);
        int startPosition = 0;
        while (true) {
            bw.ADP(c0655Hc.A00, 0, 10);
            c0655Hc.A0Y(0);
            if (c0655Hc.A0G() != A07) {
                break;
            }
            c0655Hc.A0Z(3);
            int iA0D = c0655Hc.A0D();
            startPosition += iA0D + 10;
            bw.A3L(iA0D);
        }
        bw.AES();
        bw.A3L(startPosition);
        int syncBytes = startPosition;
        int validFramesCount = 0;
        int i10 = 0;
        while (true) {
            bw.ADP(c0655Hc.A00, 0, 2);
            c0655Hc.A0Y(0);
            int headerPosition = 65526 & c0655Hc.A0I();
            if (headerPosition != 65520) {
                i10 = 0;
                validFramesCount = 0;
                bw.AES();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                bw.A3L(syncBytes);
            } else {
                i10++;
                if (i10 >= 4 && validFramesCount > 188) {
                    return true;
                }
                bw.ADP(c0655Hc.A00, 0, 4);
                c0654Hb.A07(14);
                int headerPosition3 = c0654Hb.A04(13);
                if (headerPosition3 <= 6) {
                    return false;
                }
                bw.A3L(headerPosition3 - 6);
                validFramesCount += headerPosition3;
            }
        }
    }
}
