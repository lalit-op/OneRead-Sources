package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4Y extends TO<QA> implements C7L {
    public static String[] A02 = {"iVby5wy6H7l4dzY0Hld0xs9tuHtnGk", "Nr0U5YnFPaRVMsCPPiWFbDdqiRS3TX59", "NmHEOi9mcJk9OQjZmIqLk3AYwOx5ICK3", "j6OxXppfxNxejmkkIb10P2S2ED13bfax", "YxA", "okdCTGqDBxOQkU", "XAA3rxsPdfTGxXL8JCFSxOB2RupP9g", "Mu"};
    public C1059Xc A00;
    public boolean A01;

    public C4Y(QA qa2, C1059Xc c1059Xc) {
        super(qa2);
        this.A00 = c1059Xc;
        this.A01 = false;
    }

    private void A00(int i10) {
        if (!this.A01) {
            this.A00.A0E().A39(i10);
        }
        String[] strArr = A02;
        if (strArr[0].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        A02[1] = "k6Oe58jhR2JQ133LIP7LsY5lW6eco9l5";
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        QA qaA07 = A07();
        int iIntValue = 0;
        if (qaA07 == null) {
            A00(0);
            return;
        }
        View view = qaA07.A0C;
        Q9 q10 = (Q9) qaA07.A0E.get();
        int i10 = 1;
        boolean z10 = view == null;
        if (!z10 && q10 != null) {
            QB qbA0E = QA.A0E(view, qaA07.A0A, this.A00);
            if (qbA0E.A04()) {
                QA.A05(qaA07);
            } else {
                qaA07.A00 = 0;
            }
            boolean z11 = qaA07.A00 > qaA07.A09;
            boolean wasViewable = qaA07.A05 != null && qaA07.A05.A04();
            if (z11 || !qbA0E.A04()) {
                qaA07.A05 = qbA0E;
            }
            String strValueOf = String.valueOf(qbA0E.A01());
            synchronized (qaA07) {
                if (qaA07.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) qaA07.A06.get(strValueOf)).intValue();
                }
                qaA07.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z11 && !wasViewable) {
                this.A01 = true;
                qaA07.A03 = System.currentTimeMillis();
                if (qaA07.A07) {
                    this.A00.A0E().A3A();
                }
                q10.A02();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!qaA07.A0F) {
                    return;
                }
            } else if (!z11 && wasViewable) {
                this.A01 = true;
                if (qaA07.A07) {
                    this.A00.A0E().A2g(qbA0E.A02());
                }
                q10.A00();
            } else {
                q10.A01();
                if (!this.A01 && qaA07.A07) {
                    this.A00.A0E().A38(qbA0E.A02());
                }
                this.A01 = true;
            }
            if (!qaA07.A08 && qaA07.A04 != null) {
                qaA07.A0B.postDelayed(qaA07.A04, qaA07.A02);
                return;
            }
            return;
        }
        if (qaA07.A07) {
            if (!z10) {
                i10 = 2;
            }
            A00(i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C7L
    public final C1059Xc A5d() {
        return this.A00;
    }
}
