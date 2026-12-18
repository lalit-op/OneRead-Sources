package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WW implements InterfaceC0523Bh {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void A5X(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final int AEW(BW bw, int i10, boolean z10) throws InterruptedException, IOException {
        int iAFG = bw.AFG(i10);
        if (iAFG == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        return iAFG;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void AEX(C0655Hc c0655Hc, int i10) {
        c0655Hc.A0Z(i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void AEY(long j10, int i10, int i11, int i12, C0522Bg c0522Bg) {
    }
}
