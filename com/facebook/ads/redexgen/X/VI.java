package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VI implements InterfaceC0576Dx {
    public static String[] A06 = {"z6XOcFfUlZLiYF0seOLnv3ze9s0DdTB", "", "kOUqzIhQkth8unrmunVXM7OloxceXCp", "vNZflObtCpyDQVnjonlKme7G1XHf5P9t", "ltwdc1Rff3GtcYqOYiouDHeI", "qE08X0G6Jnym0xvk75ZNBZoUEwP5MAza", "Z6LnFft16t74Gtd3ASLNWwB", "zHF"};
    public final C0630Gb A00;
    public final InterfaceC0650Gx A01;
    public final UU A02;
    public final C0659Hg A04;
    public final H2 A03 = new H2();
    public final AtomicBoolean A05 = new AtomicBoolean();

    public VI(Uri uri, String str, C0577Dy c0577Dy) {
        this.A00 = new C0630Gb(uri, 0L, -1L, str, 0);
        this.A01 = c0577Dy.A00();
        this.A02 = c0577Dy.A01(false);
        this.A04 = c0577Dy.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0576Dx
    public final void A4v() throws InterruptedException, IOException {
        this.A04.A00(-1000);
        try {
            H3.A03(this.A00, this.A01, this.A02, new byte[131072], this.A04, -1000, this.A03, this.A05, true);
        } finally {
            this.A04.A03(-1000);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0576Dx
    public final float A6V() {
        long j10 = this.A03.A01;
        if (j10 == -1) {
            return -1.0f;
        }
        long contentLength = this.A03.A00();
        float f10 = contentLength * 100.0f;
        if (A06[3].charAt(18) != 'l') {
            throw new RuntimeException();
        }
        A06[5] = "hhB6jfIM7FzfpB2Im4JpX4ZUe2epnCaG";
        return f10 / j10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0576Dx
    public final long A6W() {
        return this.A03.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0576Dx
    public final void cancel() {
        this.A05.set(true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0576Dx
    public final void remove() {
        H3.A05(this.A01, H3.A02(this.A00));
    }
}
