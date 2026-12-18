package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5C {
    public static byte[] A04;
    public static String[] A05 = {"3Lm1xoiqmVz", "7", "e", "S", "b9tO4", "WiIyJoqu6MmGONLqJ4ol82uO906afJVw", "5gKa3hz9VQf", "ZFmxpCIwvmg"};
    public final Intent A00;
    public final C5F A01;
    public final C1059Xc A02;
    public final InterfaceC0677Ia A03;

    public static String A0S(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0T() {
        A04 = new byte[]{Field.MACROBUTTON, Field.AUTONUM, 13, Field.AUTONUM, Field.MACROBUTTON, Field.ASK, Field.MACROBUTTON, 13, 48, Field.FILLIN, 60, Field.AUTONUM, Field.USERADDRESS, Field.IMPORT, 31, 20, 29, 21, 18, 25, 24, 61, 24, 56, 29, 8, 29, Field.USERADDRESS, 9, 18, 24, 16, 25, Field.DOCPROPERTY, Field.LISTNUM, Field.AUTOTEXT, 82, 77, Field.GREETINGLINE, 122, Field.SHAPE, 127, Field.LISTNUM, Field.AUTOTEXT, Field.LISTNUM, 121, 78, Field.DOCPROPERTY, Field.SHAPE, Field.CONTROL, Field.GREETINGLINE, Field.SECTION, 86, Field.INCLUDETEXT, 82, Field.SECTION, Field.CONTROL, 86, Field.CONTROL, 101, Field.LISTNUM, Field.CONTROL, 86, Field.BIDIOUTLINE, 114, Field.CONTROL, 119, 82, Field.FORMCHECKBOX, 82, 113, Field.FORMTEXT, Field.ADDRESSBLOCK, Field.CONTROL, Field.SHAPE, 86, 16, 15, 2, 3, 9, Field.SYMBOL, 18, 15, 11, 3, Field.SYMBOL, 22, 9, 10, 10, 15, 8, 1, Field.SYMBOL, 15, 8, 18, 3, 20, 16, 7, 10};
    }

    static {
        A0T();
    }

    public C5C(C5F c5f, Intent intent, InterfaceC0677Ia interfaceC0677Ia, C1059Xc c1059Xc) {
        this.A01 = c5f;
        this.A00 = intent;
        this.A03 = interfaceC0677Ia;
        this.A02 = c1059Xc;
    }

    public /* synthetic */ C5C(C5F c5f, Intent intent, InterfaceC0677Ia interfaceC0677Ia, C1059Xc c1059Xc, C5B c5b) {
        this(c5f, intent, interfaceC0677Ia, c1059Xc);
    }

    private F1 A00() {
        return (F1) this.A00.getSerializableExtra(A0S(0, 14, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A02() {
        C5F c5f = this.A01;
        return new TH(c5f, this.A02, this.A03, new YL(c5f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A03() {
        return new C0921Rq(this.A02, new C0953Sw(), this.A03, (C1122Zq) this.A00.getSerializableExtra(A0S(14, 19, 51)), new C6M(this.A02), new E7(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A04() {
        return new C04638w(this.A02, this.A03, new YL(this.A01), A00(), new C0954Sx(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A05() {
        return new C04638w(this.A02, this.A03, new YL(this.A01), (C0599Eu) this.A00.getSerializableExtra(A0S(51, 25, ShapeTypes.ELLIPSE_RIBBON)), new C0953Sw(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A06() {
        AbstractC1124Zs abstractC1124Zs = (AbstractC1124Zs) this.A00.getSerializableExtra(A0S(33, 18, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        C5B c5b = null;
        if (abstractC1124Zs == null) {
            return null;
        }
        String strA0L = abstractC1124Zs.A0L();
        String[] strArr = A05;
        if (strArr[2].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[4] = "1M84Q";
        strArr2[6] = "leaDHdAWfWg";
        OM omA02 = ON.A02(strA0L);
        if (omA02 == null) {
            return null;
        }
        return new S5(this.A02, new YL(this.A01), omA02, abstractC1124Zs.A0m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A07() {
        C5B c5b = null;
        if (IK.A2A(this.A02)) {
            C1059Xc c1059Xc = this.A02;
            return new C7G(c1059Xc, this.A03, new C6M(c1059Xc), new YL(this.A01), A00());
        }
        C1059Xc c1059Xc2 = this.A02;
        return new C7E(c1059Xc2, this.A03, new C6M(c1059Xc2), new YL(this.A01), A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A08() {
        return new AnonymousClass87(this.A02, new C0954Sx(), this.A03, A00(), new C6M(this.A02), new YL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A09() {
        return new T0(this.A02, this.A03, new YL(this.A01), A00(), null, new C0954Sx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A0A() {
        return new C7J(this.A02, new C0954Sx(), this.A03, A00(), new C6M(this.A02), new YL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A0B() {
        return new C7J(this.A02, new C0953Sw(), this.A03, (C0599Eu) this.A00.getSerializableExtra(A0S(51, 25, ShapeTypes.ELLIPSE_RIBBON)), new C6M(this.A02), new E7(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A0C() {
        C0599Eu c0599Eu = (C0599Eu) this.A00.getSerializableExtra(A0S(51, 25, ShapeTypes.ELLIPSE_RIBBON));
        C1059Xc c1059Xc = this.A02;
        return new C7E(c1059Xc, this.A03, new C6M(c1059Xc), new YL(this.A01), c0599Eu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A0D() {
        C0599Eu c0599Eu = (C0599Eu) this.A00.getSerializableExtra(A0S(51, 25, ShapeTypes.ELLIPSE_RIBBON));
        return new T0(this.A02, this.A03, new E7(this.A01), c0599Eu, c0599Eu.A0M(), new C0953Sw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0760Lk A0E(RelativeLayout relativeLayout) {
        C0955Sy c0955Sy = new C0955Sy(this.A02, new YK(this), this.A03, new YL(this.A01));
        c0955Sy.A05(relativeLayout);
        c0955Sy.A04(this.A00.getIntExtra(A0S(76, 27, 41), 200));
        LL.A0M(relativeLayout, -16777216);
        return c0955Sy;
    }
}
