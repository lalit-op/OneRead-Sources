package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1184b0 {
    public static String[] A0C = {"YcCIPLCDTe1wGTKdO7xqYhpFwQzvmXtt", "FfIdHaSVTal814YVh5tJNVr21T0wsSAo", "HLDls6wic6LzndIKtUvgWnGJ4QMP07cO", "ccYpD8PuArRKO9YkPTuVfhIh5pDN1br2", "LFFD576NBTVByEN649EglQB81U0zBBuc", "sO5gz1O188I9hNkbLLxzl8j4JWiDgVKK", "Hord6YvHX1lmSPmhXyMRW660HCYjcXOm", "5HbQDpK1pfSpB47EOovGOWVGJlrw1BSl"};

    @Nullable
    public InterfaceC1188b4 A00;
    public boolean A01;
    public final Rect A02;
    public final Rect A03;
    public final Handler A04;
    public final RO A05;
    public final InterfaceC1195bB A06;
    public final C1186b2 A07;
    public final InterfaceC0621Fs A08;
    public final Runnable A09;
    public final List<Rect> A0A;
    public final List<View> A0B;

    public C1184b0(InterfaceC1195bB interfaceC1195bB, RO ro, InterfaceC0621Fs interfaceC0621Fs, C1186b2 c1186b2, Handler handler) {
        this(interfaceC1195bB, ro, interfaceC0621Fs, c1186b2, handler, 100);
    }

    public C1184b0(InterfaceC1195bB interfaceC1195bB, RO ro, InterfaceC0621Fs interfaceC0621Fs, C1186b2 c1186b2, Handler handler, int i10) {
        this.A03 = new Rect();
        this.A02 = new Rect();
        this.A0B = new ArrayList();
        this.A0A = new ArrayList();
        this.A01 = false;
        this.A06 = interfaceC1195bB;
        this.A05 = ro;
        this.A08 = interfaceC0621Fs;
        this.A07 = c1186b2;
        this.A04 = handler;
        this.A09 = new RunnableC1185b1(this, i10);
    }

    private void A03(long j10) {
        if (this.A0B.isEmpty()) {
            this.A06.A85(this.A0A);
            this.A08.A3r(j10, this.A0A);
            this.A08.A5H();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(long j10) {
        this.A06.A85(this.A0A);
        this.A08.A3r(j10, this.A0A);
        if (this.A0B.isEmpty()) {
            this.A07.A03(this.A0B);
            for (View view : this.A0B) {
                C1193b9 c1193b9A00 = this.A07.A00(view);
                Iterator<Rect> it = this.A0A.iterator();
                while (it.hasNext()) {
                    if (C1177at.A00(view, this.A03, this.A02, it.next()) && c1193b9A00 != C1193b9.A08) {
                        InterfaceC0621Fs interfaceC0621Fs = this.A08;
                        Rect containerRect = this.A03;
                        Rect rect = this.A02;
                        if (A0C[0].charAt(21) != 'h') {
                            throw new RuntimeException();
                        }
                        A0C[6] = "BhrT0c14O8Thrmtg3HRzOfRcpCyh5HNl";
                        interfaceC0621Fs.A3K(c1193b9A00, containerRect, rect);
                    }
                }
            }
            this.A08.A5H();
            InterfaceC1188b4 interfaceC1188b4 = this.A00;
            if (interfaceC1188b4 != null) {
                interfaceC1188b4.ACU();
            }
            this.A0B.clear();
            String[] strArr = A0C;
            if (strArr[1].charAt(9) != strArr[3].charAt(9)) {
                String[] strArr2 = A0C;
                strArr2[1] = "lmQ3TWUKEycrXTOUs6diKoA3HcDn9Pdd";
                strArr2[3] = "T2sieqBmgvCwHjMtYcExspPM2F3LyLlD";
                return;
            }
            throw new RuntimeException();
        }
        throw new IllegalStateException();
    }

    public final void A07() {
        InterfaceC1188b4 interfaceC1188b4 = this.A00;
        if (interfaceC1188b4 != null) {
            interfaceC1188b4.ACU();
        }
        if (this.A01) {
            this.A04.removeCallbacks(this.A09);
            A03(this.A05.A9v());
        }
        this.A01 = false;
        if (A0C[0].charAt(21) != 'h') {
            throw new RuntimeException();
        }
        A0C[0] = "Da2exFZBguRvp8OTbNDxEhbqIKaEOHIs";
    }

    public final void A08() {
        if (!this.A01) {
            this.A01 = true;
            this.A04.post(this.A09);
        }
    }

    public final void A09(@Nullable InterfaceC1190b6 interfaceC1190b6) {
        this.A08.AFB(interfaceC1190b6);
    }

    public final void A0A(@Nullable InterfaceC1188b4 interfaceC1188b4) {
        this.A00 = interfaceC1188b4;
    }
}
