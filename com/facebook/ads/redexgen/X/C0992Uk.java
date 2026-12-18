package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0992Uk implements GW {
    public final Context A00;
    public final GW A01;
    public final InterfaceC0646Gt<? super GX> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C0992Uk(Context context, InterfaceC0646Gt<? super GX> interfaceC0646Gt, GW gw) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC0646Gt;
        this.A01 = gw;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C0992Uk(Context context, String str, InterfaceC0646Gt<? super GX> interfaceC0646Gt) {
        this(context, interfaceC0646Gt, new C2N(str, interfaceC0646Gt));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.GW
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0993Ul A4H() {
        return new C0993Ul(this.A00, this.A02, this.A01.A4H());
    }
}
