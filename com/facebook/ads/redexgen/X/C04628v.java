package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.view.dynamiclayout.DynamicWebViewController$AdFormatType;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class C04628v extends FrameLayout implements S0 {
    public static byte[] A0A;
    public static String[] A0B = {"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
    public QA A00;

    @DynamicWebViewController$AdFormatType
    public final int A01;
    public final AbstractC1124Zs A02;
    public final C1059Xc A03;
    public final InterfaceC0677Ia A04;
    public final LD A05;
    public final OB A06;
    public final OM A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.BORDER_CALLOUT_3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{118, Field.ADVANCE, Field.HTMLCONTROL, 18, Field.SECTION, 21, Field.FORMTEXT, Field.SECTION, Field.ADVANCE, Field.FORMCHECKBOX, Field.SECTION, 21, 116, 64, Field.ADDIN, Field.BIDIOUTLINE, 80, Field.HTMLCONTROL, 86, 80, 123, 80, Field.SECTION, Field.SECTIONPAGES, Field.LISTNUM, Field.FORMCHECKBOX, Field.GREETINGLINE, 116, 86, Field.SECTION, Field.BIDIOUTLINE, Field.INCLUDEPICTURE, Field.BIDIOUTLINE, Field.SECTION, 76, Field.NUMWORDS, 21, 120, Field.ADVANCE, Field.GREETINGLINE, 80, 21, Field.FORMTEXT, 64, Field.FORMCHECKBOX, 80, 21, Field.SECTION, Field.ADDRESSBLOCK, Field.ADVANCE, Field.SECTION, 21, Field.BIDIOUTLINE, Field.SECTION, 18, Field.FORMTEXT, 21, Field.BIDIOUTLINE, Field.HTMLCONTROL, 21, 76, Field.LISTNUM, 64, Field.FORMCHECKBOX, 21, 116, Field.HTMLCONTROL, Field.ADDIN, Field.FORMCHECKBOX, Field.LISTNUM, Field.BIDIOUTLINE, Field.ADDIN, 120, Field.ADVANCE, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.FORMDROPDOWN, 80, Field.FORMTEXT, Field.SECTION, Field.NUMWORDS, 77, Field.HYPERLINK, Field.AUTOTEXTLIST, 21, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 80, Field.NUMWORDS, 30, 26, 25, Field.DDE, 60, Field.EQ, 61, Field.AUTONUM, 59, 61, 22, 61, 44, Field.GLOSSARY, Field.IMPORT, 42, Field.MACROBUTTON, Field.AUTONUM, Field.SYMBOL, 8, Field.AUTONUM, Field.AUTONUMOUT, Field.QUOTE, Field.USERADDRESS, 33, Field.USERADDRESS, Field.QUOTE, Field.DDEAUTO, 77, Field.SECTIONPAGES, Field.FORMCHECKBOX, 77, Field.FILESIZE, 113, Field.ADDRESSBLOCK, Field.SECTION, Field.HTMLCONTROL, Field.BIDIOUTLINE, 77, Field.MERGESEQ, Field.IMPORT, 56, Field.DDE, 48, Field.GLOSSARY, 60, 24, 61, 29, 56, Field.DDE, 56, Field.NUMWORDS, 44, Field.IMPORT, 61, Field.AUTONUMLGL, 60, 33, Field.FILLIN, Field.EQ, Field.ASK, Field.IMPORT, 56, 61, Field.IMPORT, Field.BARCODE, 22, 9, 5, 23, Field.AUTONUMOUT, 25, 16, 5};
    }

    static {
        A02();
    }

    public C04628v(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, OB ob2, AbstractC1124Zs abstractC1124Zs, String str, @DynamicWebViewController$AdFormatType int i10, LD ld2) {
        super(c1059Xc);
        this.A03 = c1059Xc;
        this.A04 = interfaceC0677Ia;
        this.A02 = abstractC1124Zs;
        this.A08 = str;
        this.A06 = ob2;
        this.A01 = i10;
        if (this.A01 == 3) {
            this.A07 = new OM(this.A03, abstractC1124Zs, interfaceC0677Ia, i10);
            this.A09 = false;
        } else {
            OM preloadedDynamicWebViewController = ON.A02(abstractC1124Zs.A0L());
            if (preloadedDynamicWebViewController != null) {
                this.A07 = preloadedDynamicWebViewController;
                this.A09 = true;
            } else {
                this.A07 = new OM(this.A03, abstractC1124Zs, interfaceC0677Ia, i10);
                ON.A03(abstractC1124Zs, this.A07);
                this.A09 = false;
            }
        }
        if (ld2 != null) {
            this.A05 = ld2;
            this.A07.A0Z(ld2);
        } else {
            this.A05 = this.A07.A0L();
        }
        this.A07.A0c(new S7(this));
        this.A07.A0a(ob2);
        EnumC0739Kp.A04(this, EnumC0739Kp.A0A);
        if (IK.A1Q(c1059Xc)) {
            c1059Xc.A0A().AFr(this.A07.A0O(), abstractC1124Zs.A0m(), false, false, true);
        }
        A04();
    }

    public C04628v(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, AbstractC1124Zs abstractC1124Zs, String str, @DynamicWebViewController$AdFormatType int i10) {
        this(c1059Xc, interfaceC0677Ia, null, abstractC1124Zs, str, i10, null);
    }

    private final void A03() {
        this.A07.A0d(this);
        if (!this.A09) {
            this.A03.A0E().A4z();
            this.A07.A0X();
        } else {
            this.A03.A0E().A50();
            String[] strArr = A0B;
            if (strArr[6].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "EW3rEVX7vA8fzU";
            strArr2[4] = "ztAtYR2DvpL08d";
            if (this.A07.A0k()) {
                if (this.A01 == 4) {
                    OB ob2 = this.A06;
                    if (ob2 != null) {
                        ob2.AAs(this);
                    }
                    if (IK.A1Q(this.A03)) {
                        this.A03.A0A().AAg();
                    }
                } else {
                    AFS();
                }
            }
        }
        A08();
    }

    private final void A04() {
        OM.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent intent, AbstractC1124Zs abstractC1124Zs) {
        intent.putExtra(A01(ShapeTypes.FLOW_CHART_DISPLAY, 8, 17), EnumC0711Jj.A05);
        intent.putExtra(A01(ShapeTypes.DOUBLE_WAVE, 18, 40), abstractC1124Zs);
        intent.addFlags(268435456);
    }

    @SuppressLint({"CatchGeneralException"})
    private final void A06(AbstractC1124Zs abstractC1124Zs) {
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A03);
        A05(adActivityIntentA04, abstractC1124Zs);
        try {
            KG.A09(this.A03, adActivityIntentA04);
        } catch (Exception e4) {
            this.A03.A07().A9C(A01(107, 11, 38), C04347s.A0D, new C04357t(e4));
            Log.e(A01(90, 17, 41), A01(0, 90, 68), e4);
        }
    }

    private void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NI ni = new NI(this.A03, this.A08, this.A00, this.A05, this.A04);
        HashMap map = new HashMap();
        map.put(A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 12, 95), A01(148, 9, 37));
        ni.A08(this.A02.A0m(), str, map);
    }

    public final void A08() {
        LL.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A89() {
        A07(this.A02.A0h().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8A(String str) {
        A07(str);
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8E() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8w() {
        new Handler(Looper.getMainLooper()).post(new S6(this));
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AB4() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AB8() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ABm(boolean z10) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ACZ() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AD5(boolean z10) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AD7(boolean z10) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ADL(String str) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AFS() {
        OB ob2 = this.A06;
        if (ob2 != null) {
            ob2.AAs(this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void close() {
    }

    public InterfaceC0677Ia getAdEventManager() {
        return this.A04;
    }

    public OM getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setAdViewabilityChecker(QA qa2) {
        this.A00 = qa2;
        this.A07.A0e(qa2);
    }
}
