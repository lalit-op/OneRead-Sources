package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0988Ug implements GW {
    public final InterfaceC0646Gt<? super C0989Uh> A00;

    public C0988Ug() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C0988Ug(InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt) {
        this.A00 = interfaceC0646Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GW
    public final GX A4H() {
        return new C0989Uh(this.A00);
    }
}
