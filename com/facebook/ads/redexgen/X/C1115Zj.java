package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1115Zj implements C6E {
    public static String[] A03 = {"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    public final /* synthetic */ C02761d A00;
    public final /* synthetic */ C1059Xc A01;
    public final /* synthetic */ boolean A02;

    public C1115Zj(C02761d c02761d, C1059Xc c1059Xc, boolean z10) {
        this.A00 = c02761d;
        this.A01 = c1059Xc;
        this.A02 = z10;
    }

    private void A00(boolean z10) {
        if (!z10) {
            InterfaceC02751c interfaceC02751c = this.A00.A04;
            String[] strArr = A03;
            if (strArr[7].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "3TR1ccuSepVqqTAhPt5x";
            strArr2[3] = "2nf30Z9fIqCCPDXuu277";
            interfaceC02751c.AA6(AdError.CACHE_ERROR);
            return;
        }
        if (IK.A1I(this.A01)) {
            boolean z11 = this.A02;
            String[] strArr3 = A03;
            if (strArr3[7].length() == strArr3[0].length()) {
                throw new RuntimeException();
            }
            A03[4] = "td5rO8fwqS2g7pt7eIgv7CCFkrrD";
            if (z11) {
                C02761d c02761d = this.A00;
                c02761d.A02 = ON.A01(this.A01, c02761d.A03, 1, new C1116Zk(this));
                return;
            }
        }
        this.A00.A04.AA7();
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        A00(true);
    }
}
