package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VQ implements D9 {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.D9
    public final Metadata A4k(C0553Cx c0553Cx) {
        ByteBuffer byteBuffer = c0553Cx.A01;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C0655Hc c0655Hc = new C0655Hc(bArrArray, iLimit);
        String strA0Q = c0655Hc.A0Q();
        String strA0Q2 = c0655Hc.A0Q();
        long jA0M = c0655Hc.A0M();
        return new Metadata(new EventMessage(strA0Q, strA0Q2, C0671Hs.A0F(c0655Hc.A0M(), 1000L, jA0M), c0655Hc.A0M(), Arrays.copyOfRange(bArrArray, c0655Hc.A06(), iLimit), C0671Hs.A0F(c0655Hc.A0M(), 1000000L, jA0M)));
    }
}
