package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2N extends AbstractC0508Aq {
    public final int A00;
    public final int A01;
    public final InterfaceC0646Gt<? super GX> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2N(String str, InterfaceC0646Gt<? super GX> interfaceC0646Gt) {
        this(str, interfaceC0646Gt, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2N(String str, InterfaceC0646Gt<? super GX> interfaceC0646Gt, int i10, int i11, boolean z10) {
        this.A03 = str;
        this.A02 = interfaceC0646Gt;
        this.A00 = i10;
        this.A01 = i11;
        this.A04 = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0508Aq
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0510As A01(C0635Gi c0635Gi) {
        return new C0510As(this.A03, null, this.A02, this.A00, this.A01, this.A04, c0635Gi);
    }
}
