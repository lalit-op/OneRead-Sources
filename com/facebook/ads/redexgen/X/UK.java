package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UK implements InterfaceC1196bC<IQ, IV> {
    public UH A00;

    public UK(UH uh2) {
        this.A00 = uh2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1196bC
    public final void A5L(C1193b9<IQ, IV> c1193b9, InterfaceC1182ay interfaceC1182ay) {
        int i10 = IO.A00[interfaceC1182ay.A81(c1193b9).ordinal()];
        if (i10 != 1 && i10 != 2) {
            return;
        }
        this.A00.A02(c1193b9, interfaceC1182ay);
    }
}
