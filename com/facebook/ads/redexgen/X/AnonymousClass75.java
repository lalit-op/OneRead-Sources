package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.75, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass75 extends PT {
    public int A00;
    public boolean A01;
    public final C8V<AnonymousClass72> A02;
    public final C8V<C04186z> A03;
    public final C8V<NC> A04;
    public final C8V<C04176y> A05;
    public final C8V<M0> A06;
    public final C8V<C0774Ly> A07;
    public final C8V<C0773Lx> A08;
    public final C8V<C0728Kc> A09;
    public final C8V<KD> A0A;
    public final RA A0B;
    public final M9 A0C;
    public final AbstractC0741Kr A0D;

    public AnonymousClass75(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, RA ra2, String str) {
        this(c1059Xc, interfaceC0677Ia, ra2, new ArrayList(), str);
    }

    public AnonymousClass75(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, RA ra2, String str, @Nullable Bundle bundle) {
        this(c1059Xc, interfaceC0677Ia, ra2, new ArrayList(), str, bundle, null);
    }

    public AnonymousClass75(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, RA ra2, String str, @Nullable Map<String, String> extraParams) {
        this(c1059Xc, interfaceC0677Ia, ra2, new ArrayList(), str, null, extraParams);
    }

    public AnonymousClass75(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, RA ra2, List<C2A> list, String str) {
        super(c1059Xc, interfaceC0677Ia, ra2, list, str, !ra2.A0h(), new PS(c1059Xc, ra2));
        this.A0D = new AbstractC0741Kr() { // from class: com.facebook.ads.redexgen.X.76
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0742Ks c0742Ks) {
                this.A00.A0Z();
            }
        };
        this.A07 = new R7(this);
        this.A03 = new R6(this);
        this.A04 = new R5(this);
        this.A05 = new R4(this);
        this.A02 = new R3(this);
        this.A06 = new C0904Qz(this);
        this.A09 = new QD(this);
        this.A0A = new C0854Pb(this);
        this.A08 = new R9(this);
        this.A0C = new M9() { // from class: com.facebook.ads.redexgen.X.78
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MK mk) {
                AnonymousClass75 anonymousClass75 = this.A00;
                anonymousClass75.A00 = anonymousClass75.A0B.getDuration();
            }
        };
        this.A01 = false;
        this.A0B = ra2;
        this.A0B.getEventBus().A03(this.A0D, this.A05, this.A07, this.A04, this.A03, this.A02, this.A06, this.A09, this.A0A, this.A0C, this.A08);
    }

    public AnonymousClass75(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, RA ra2, List<C2A> list, String str, @Nullable Bundle bundle, @Nullable Map<String, String> map) {
        super(c1059Xc, interfaceC0677Ia, ra2, list, str, !ra2.A0h(), bundle, map, new PS(c1059Xc, ra2));
        this.A0D = new AbstractC0741Kr() { // from class: com.facebook.ads.redexgen.X.76
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0742Ks c0742Ks) {
                this.A00.A0Z();
            }
        };
        this.A07 = new R7(this);
        this.A03 = new R6(this);
        this.A04 = new R5(this);
        this.A05 = new R4(this);
        this.A02 = new R3(this);
        this.A06 = new C0904Qz(this);
        this.A09 = new QD(this);
        this.A0A = new C0854Pb(this);
        this.A08 = new R9(this);
        this.A0C = new M9() { // from class: com.facebook.ads.redexgen.X.78
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C8V
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MK mk) {
                AnonymousClass75 anonymousClass75 = this.A00;
                anonymousClass75.A00 = anonymousClass75.A0B.getDuration();
            }
        };
        this.A01 = false;
        this.A0B = ra2;
        this.A0B.getEventBus().A03(this.A0D, this.A05, this.A07, this.A04, this.A03, this.A02, this.A06, this.A09, this.A0A, this.A08);
    }

    public final void A0g() {
        R8 r10 = new R8(this);
        if (this.A0B.A0l()) {
            LF.A00(r10);
        } else {
            this.A0B.getStateHandler().post(r10);
        }
    }
}
