package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.39, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass39 extends AbstractC0560Dh implements Handler.Callback {
    public static String[] A0D = {"gjDhtLri4FaGEAWjRmzGOIMLbPPteIUr", "gp3Mr1PqMY6rayIsxO9yJntmkSBHR7UD", "5ZPDaEp5A16UYvNfALSoSfbuhC4Pwik1", "wt", "uAQVQjgSUgDp2O8dWeXQS6qYbl", "Gm3ZCOzsQkh90YHushfajnERb16f", "RaSLUB1F0sju8CZYqMhotlzh76Y2FLCY", "Ujo7akDRrtwDl4IVTi3qcCtKoi2"};
    public int A00;
    public int A01;
    public Format A02;
    public V6 A03;
    public BK A04;
    public BJ A05;
    public BJ A06;
    public boolean A07;
    public boolean A08;
    public final Handler A09;
    public final C9S A0A;
    public final FT A0B;
    public final FU A0C;

    public AnonymousClass39(FU fu, Looper looper) {
        this(fu, looper, FT.A00);
    }

    public AnonymousClass39(FU fu, Looper looper, FT ft) {
        super(3);
        this.A0C = (FU) HD.A01(fu);
        this.A09 = looper == null ? null : new Handler(looper, this);
        this.A0B = ft;
        this.A0A = new C9S();
    }

    private long A00() {
        int i10 = this.A01;
        if (i10 == -1 || i10 >= this.A06.A6j()) {
            return Long.MAX_VALUE;
        }
        return this.A06.A6i(this.A01);
    }

    private void A01() {
        A06(Collections.emptyList());
    }

    private void A02() {
        this.A04 = null;
        this.A01 = -1;
        BJ bj = this.A06;
        if (bj != null) {
            bj.A08();
            this.A06 = null;
        }
        BJ bj2 = this.A05;
        if (bj2 != null) {
            bj2.A08();
            this.A05 = null;
        }
    }

    private void A03() {
        A02();
        this.A03.AE4();
        this.A03 = null;
        this.A00 = 0;
    }

    private void A04() {
        A03();
        this.A03 = this.A0B.A4J(this.A02);
    }

    private void A05(List<FQ> list) {
        this.A0C.AAf(list);
    }

    private void A06(List<FQ> list) {
        Handler handler = this.A09;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            A05(list);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A12() {
        this.A02 = null;
        A01();
        A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A15(long j10, boolean z10) {
        A01();
        this.A07 = false;
        this.A08 = false;
        if (this.A00 != 0) {
            A04();
        } else {
            A02();
            this.A03.flush();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0560Dh
    public final void A17(Format[] formatArr, long j10) throws C9F {
        this.A02 = formatArr[0];
        if (this.A03 != null) {
            this.A00 = 1;
        } else {
            this.A03 = this.A0B.A4J(this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8h() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8r() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AEH(long j10, long j11) throws Exception {
        if (this.A08) {
            return;
        }
        if (this.A05 == null) {
            this.A03.AF5(j10);
            try {
                this.A05 = this.A03.A4o();
            } catch (FS e4) {
                throw C9F.A01(e4, A0y());
            }
        }
        if (A7i() != 2) {
            return;
        }
        boolean z10 = false;
        if (this.A06 != null) {
            long jA00 = A00();
            while (jA00 <= j10) {
                this.A01++;
                jA00 = A00();
                z10 = true;
            }
        }
        BJ bj = this.A05;
        if (A0D[5].length() == 31) {
            throw new RuntimeException();
        }
        A0D[3] = "KD";
        if (bj != null) {
            boolean textRendererNeedsUpdate = bj.A04();
            if (textRendererNeedsUpdate) {
                if (!z10) {
                    long jA01 = A00();
                    String[] strArr = A0D;
                    if (strArr[2].charAt(19) != strArr[6].charAt(19)) {
                        String[] strArr2 = A0D;
                        strArr2[2] = "xJP4O1R5iBehlF3gjm9oxj2d0if1stmE";
                        strArr2[6] = "mrFlrw4gjycn3JZxSawox6A5ZMqGzaMP";
                        if (jA01 == Long.MAX_VALUE) {
                            if (this.A00 == 2) {
                                A04();
                            } else {
                                A02();
                                this.A08 = true;
                            }
                        }
                    } else {
                        String[] strArr3 = A0D;
                        strArr3[1] = "j9HNvuqeLVtstiy16y9LH7E8URqfplUR";
                        strArr3[0] = "4Jhirnf8T6FRv4glusNGUbVI8l7wWqUm";
                        if (jA01 == Long.MAX_VALUE) {
                            if (this.A00 == 2) {
                                A04();
                            } else {
                                A02();
                                this.A08 = true;
                            }
                        }
                    }
                }
            } else if (((AbstractC1036Wf) this.A05).A01 <= j10) {
                BJ bj2 = this.A06;
                if (bj2 != null) {
                    bj2.A08();
                }
                this.A06 = this.A05;
                this.A05 = null;
                this.A01 = this.A06.A7A(j10);
                z10 = true;
            }
        }
        if (z10) {
            A06(this.A06.A6H(j10));
        }
        if (this.A00 == 2) {
            return;
        }
        while (true) {
            try {
                boolean textRendererNeedsUpdate2 = this.A07;
                if (!textRendererNeedsUpdate2) {
                    if (this.A04 == null) {
                        this.A04 = this.A03.A4n();
                        if (this.A04 == null) {
                            return;
                        }
                    }
                    if (this.A00 == 1) {
                        this.A04.A02(4);
                        this.A03.ADo(this.A04);
                        this.A04 = null;
                        this.A00 = 2;
                        return;
                    }
                    int iA10 = A10(this.A0A, this.A04, false);
                    if (A0D[3].length() != 2) {
                        throw new RuntimeException();
                    }
                    A0D[5] = "w0qgeVmaHT9zi92RU59iiGmHeY";
                    if (iA10 == -4) {
                        boolean textRendererNeedsUpdate3 = this.A04.A04();
                        if (textRendererNeedsUpdate3) {
                            this.A07 = true;
                        } else {
                            this.A04.A00 = this.A0A.A00.A0G;
                            this.A04.A08();
                        }
                        this.A03.ADo(this.A04);
                        this.A04 = null;
                    } else if (iA10 == -3) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (FS e10) {
                throw C9F.A01(e10, A0y());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04809n
    public final int AFY(Format format) {
        if (this.A0B.AFZ(format)) {
            return AbstractC0560Dh.A0x(null, format.A0H) ? 4 : 2;
        }
        if (HV.A0A(format.A0O)) {
            return 1;
        }
        return 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            List<FQ> list = (List) message.obj;
            String[] strArr = A0D;
            if (strArr[1].charAt(30) != strArr[0].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[7] = "l6TDTpt99EyMX5wDtgW8ykbRvyz";
            strArr2[4] = "JTJkXOfBS96AZaGW1FTj7RQLpJ";
            A05(list);
            return true;
        }
        throw new IllegalStateException();
    }
}
