package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class F8 extends AbstractC1110Ze {
    public static String[] A04 = {"9yCAU6vHH5iW2uzgCW6HgdGPEZSQZZfL", "J47", "6rlZoFx9Uu0Bsrona1cKRXumzm4YYBbS", "bhq", "umQrlUDl61wUXIIBom7yT3QugrS", "j4Wkewb2uBFqLUCHLR63rcK9C", "eNU4QeIs11d2vjS0Im22LGZCKxJhHCKO", "6j5HGQ5u8FmBkqYMwiejF76PKOqfr1XC"};
    public final /* synthetic */ F6 A00;
    public final /* synthetic */ AbstractC1128Zw A01;
    public final /* synthetic */ C0599Eu A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F8(F6 f10, boolean z10, boolean z11, C0599Eu c0599Eu, AbstractC1128Zw abstractC1128Zw) {
        super(z10);
        this.A00 = f10;
        this.A03 = z11;
        this.A02 = c0599Eu;
        this.A01 = abstractC1128Zw;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1110Ze
    public final void A00() {
        this.A00.A01.ACT(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1110Ze
    public final void A01(boolean z10) {
        if (!IK.A1L(this.A00.A04) || !this.A03) {
            AtomicBoolean atomicBoolean = this.A00.A0C;
            if (A04[4].length() == 16) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[1] = "NG7";
            strArr[3] = "cbl";
            atomicBoolean.set(true);
            this.A00.A01.ACQ(this.A01);
            return;
        }
        F6 f10 = this.A00;
        f10.A06 = ON.A01(f10.A04, this.A02, 0, new C1135a3(this));
    }
}
