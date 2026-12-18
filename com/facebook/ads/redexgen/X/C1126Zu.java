package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1126Zu implements N9 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC1125Zt A01;
    public final /* synthetic */ C0971Tp A02;

    public C1126Zu(AbstractC1125Zt abstractC1125Zt, int i10, C0971Tp c0971Tp) {
        this.A01 = abstractC1125Zt;
        this.A00 = i10;
        this.A02 = c0971Tp;
    }

    @Override // com.facebook.ads.redexgen.X.N9
    public final void ABA(boolean z10) {
        if (this.A00 == 0) {
            this.A02.A1Z(this.A01.A04);
        }
        this.A02.A1c(z10, true);
    }
}
