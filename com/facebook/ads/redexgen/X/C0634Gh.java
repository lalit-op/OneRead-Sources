package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0634Gh extends IOException {
    public final int A00;
    public final C0630Gb A01;

    public C0634Gh(IOException iOException, C0630Gb c0630Gb, int i10) {
        super(iOException);
        this.A01 = c0630Gb;
        this.A00 = i10;
    }

    public C0634Gh(String str, C0630Gb c0630Gb, int i10) {
        super(str);
        this.A01 = c0630Gb;
        this.A00 = i10;
    }

    public C0634Gh(String str, IOException iOException, C0630Gb c0630Gb, int i10) {
        super(str, iOException);
        this.A01 = c0630Gb;
        this.A00 = i10;
    }
}
