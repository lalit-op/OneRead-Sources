package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1087Ye extends C4Z implements InterfaceC03594l {
    public static byte[] A0F;
    public static String[] A0G = {"VKH6HNPW", "5SG7ZkmA1SrYT5HpW6e3lHPIEdQjCnoY", "GUFAcNFlkHbDslOxTlAKu2zM5da70L8W", "8EarDdUd0wjX", "ogiAdIZLqFL2ODTGKcli7xbzAuQZVFku", "k0c9canuweazyFazM74f3pFcokchiBr", "yJQv9VjGutzUoxdr6", "vBYUiSK7FkagYmvZS"};
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public C4J A04;
    public boolean A05;
    public int A06;
    public C4E A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C4C A0D;
    public final C4D A0E;

    public static String A0T(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0V() {
        A0F = new byte[]{30, 25, 1, 22, Field.NUMWORDS, 30, 19, Field.CONTROL, 24, 5, 30, 18, 25, 3, 22, 3, 30, 24, 25, 77};
    }

    static {
        A0V();
    }

    public C1087Ye(Context context) {
        this(context, 1, false);
    }

    public C1087Ye(Context context, int i10, boolean z10) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C4C(this);
        this.A0E = new C4D();
        this.A06 = 2;
        A2E(i10);
        A0h(z10);
        A1V(true);
    }

    private final int A04(int i10, C03554h c03554h, C03624o c03624o) {
        if (A0W() == 0 || i10 == 0) {
            return 0;
        }
        this.A07.A0B = true;
        A2D();
        int absDy = i10 > 0 ? 1 : -1;
        int consumed = Math.abs(i10);
        A0Y(absDy, consumed, true, c03624o);
        int i11 = this.A07.A07;
        int layoutDirection = A08(c03554h, this.A07, c03624o, false);
        int i12 = i11 + layoutDirection;
        if (i12 < 0) {
            return 0;
        }
        int absDy2 = consumed > i12 ? absDy * i12 : i10;
        int layoutDirection2 = -absDy2;
        this.A04.A0J(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    }

    private int A05(int i10, C03554h c03554h, C03624o c03624o, boolean z10) {
        int gap = this.A04.A07() - i10;
        if (gap > 0) {
            int i11 = -A04(-gap, c03554h, c03624o);
            int i12 = i10 + i11;
            if (z10) {
                int iA07 = this.A04.A07();
                int fixOffset = A0G[0].length();
                if (fixOffset == 7) {
                    throw new RuntimeException();
                }
                A0G[0] = "DiKLRwr5Jced9h1IWYQQBSe";
                int i13 = iA07 - i12;
                if (i13 > 0) {
                    this.A04.A0J(i13);
                    return i13 + i11;
                }
            }
            return i11;
        }
        return 0;
    }

    private int A06(int i10, C03554h c03554h, C03624o c03624o, boolean z10) {
        int iA0A;
        int gap = i10 - this.A04.A0A();
        if (gap > 0) {
            int i11 = -A04(gap, c03554h, c03624o);
            int i12 = i10 + i11;
            if (z10 && (iA0A = i12 - this.A04.A0A()) > 0) {
                this.A04.A0J(-iA0A);
                return i11 - iA0A;
            }
            return i11;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0033 A[EDGE_INSN: B:47:0x0033->B:16:0x0033 BREAK  A[LOOP:0: B:9:0x001d->B:48:0x001d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x001d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x001d A[SYNTHETIC] */
    private final int A08(C03554h c03554h, C4E c4e, C03624o c03624o, boolean z10) {
        boolean z11;
        int remainingSpace;
        int i10 = c4e.A00;
        int start = c4e.A07;
        if (start != Integer.MIN_VALUE) {
            int start2 = c4e.A00;
            if (start2 < 0) {
                int i11 = c4e.A07;
                int start3 = c4e.A00;
                c4e.A07 = i11 + start3;
            }
            A0e(c03554h, c4e);
        }
        int i12 = c4e.A00;
        int start4 = c4e.A02;
        int i13 = i12 + start4;
        C4D c4d = this.A0E;
        while (true) {
            if ((!c4e.A09 && i13 <= 0) || !c4e.A05(c03624o)) {
                break;
            }
            c4d.A00();
            A2H(c03554h, c03624o, c4e, c4d);
            if (c4d.A01) {
                break;
            }
            int i14 = c4e.A06;
            int remainingSpace2 = c4d.A00;
            int start5 = c4e.A05;
            c4e.A06 = i14 + (remainingSpace2 * start5);
            if (!c4d.A03 || this.A07.A08 != null || !c03624o.A07()) {
                int remainingSpace3 = c4e.A00;
                int start6 = c4d.A00;
                c4e.A00 = remainingSpace3 - start6;
                int start7 = c4d.A00;
                i13 -= start7;
            }
            int start8 = c4e.A07;
            if (start8 != Integer.MIN_VALUE) {
                int remainingSpace4 = c4e.A07;
                int start9 = c4d.A00;
                c4e.A07 = remainingSpace4 + start9;
                int start10 = c4e.A00;
                if (start10 < 0) {
                    int i15 = c4e.A07;
                    int i16 = c4e.A00;
                    int remainingSpace5 = A0G[0].length();
                    if (remainingSpace5 != 7) {
                        A0G[5] = "4Yaap7YPoeEmBfNVznjneaOXF1T3Chf";
                        c4e.A07 = i15 + i16;
                    }
                }
                A0e(c03554h, c4e);
                if (z10) {
                    z11 = c4d.A02;
                    remainingSpace = A0G[0].length();
                    if (remainingSpace != 7) {
                        A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                        if (z11) {
                            break;
                        }
                    }
                }
            } else if (z10) {
                z11 = c4d.A02;
                remainingSpace = A0G[0].length();
                if (remainingSpace != 7) {
                    A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                    if (z11) {
                        break;
                        break;
                    }
                }
            }
            throw new RuntimeException();
        }
        int start11 = c4e.A00;
        return i10 - start11;
    }

    private int A09(C03624o c03624o) {
        if (A0W() != 0) {
            A2D();
            return C03664s.A00(c03624o, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        if (A0G[5].length() != 31) {
            throw new RuntimeException();
        }
        A0G[5] = "JS1EmTokFkofHdCiZDqGUekHou375gK";
        return 0;
    }

    private int A0A(C03624o c03624o) {
        if (A0W() == 0) {
            return 0;
        }
        A2D();
        return C03664s.A02(c03624o, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B, this.A05);
    }

    private int A0B(C03624o c03624o) {
        if (A0W() != 0) {
            A2D();
            return C03664s.A01(c03624o, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[2] = "SnDsIEYZVkVP365fclIsQ2wSHS1GnuqA";
        strArr2[4] = "cd1sjhoNq3y2dBxKlbos6To2J3BafTHs";
        return 0;
    }

    private final int A0C(C03624o c03624o) {
        if (c03624o.A06()) {
            return this.A04.A0B();
        }
        return 0;
    }

    private View A0D() {
        return A0H(0, A0W());
    }

    private View A0E() {
        return A0H(A0W() - 1, -1);
    }

    private View A0F() {
        return A0t(this.A05 ? 0 : A0W() - 1);
    }

    private View A0G() {
        return A0t(this.A05 ? A0W() - 1 : 0);
    }

    private final View A0H(int i10, int i11) {
        int next;
        int acceptableBoundsFlag;
        int preferredBoundsFlag;
        A2D();
        if (i11 > i10) {
            next = 1;
        } else {
            next = i11 < i10 ? -1 : 0;
        }
        if (next == 0) {
            View viewA0t = A0t(i10);
            String[] strArr = A0G;
            String str = strArr[6];
            String str2 = strArr[7];
            int length = str.length();
            int next2 = str2.length();
            if (length != next2) {
                throw new RuntimeException();
            }
            A0G[5] = "tEP4S10y6AtQbDA9ff3H424KLTnX0k7";
            return viewA0t;
        }
        int preferredBoundsFlag2 = this.A04.A0F(A0t(i10));
        int next3 = this.A04.A0A();
        if (preferredBoundsFlag2 < next3) {
            acceptableBoundsFlag = 16644;
            preferredBoundsFlag = 16388;
        } else {
            acceptableBoundsFlag = 4161;
            preferredBoundsFlag = 4097;
        }
        int next4 = this.A00;
        if (next4 == 0) {
            return super.A04.A00(i10, i11, acceptableBoundsFlag, preferredBoundsFlag);
        }
        return super.A05.A00(i10, i11, acceptableBoundsFlag, preferredBoundsFlag);
    }

    private final View A0J(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        A2D();
        int i13 = 0;
        if (z10) {
            i12 = 24579;
        } else {
            i12 = 320;
        }
        if (z11) {
            i13 = 320;
        }
        int i14 = this.A00;
        int acceptableBoundsFlag = A0G[1].charAt(30);
        if (acceptableBoundsFlag != 111) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "NnwW0AnvRBQDKBAe7Vp9NN4SqY6y39Zg";
        strArr[4] = "snWQRfIRwdJNOSPMdDWVpUmegwlUrdsl";
        if (i14 == 0) {
            return super.A04.A00(i10, i11, i12, i13);
        }
        return super.A05.A00(i10, i11, i12, i13);
    }

    private View A0K(C03554h c03554h, C03624o c03624o) {
        return A2C(c03554h, c03624o, 0, A0W(), c03624o.A03());
    }

    private View A0L(C03554h c03554h, C03624o c03624o) {
        return A2C(c03554h, c03624o, A0W() - 1, -1, c03624o.A03());
    }

    private View A0M(C03554h c03554h, C03624o c03624o) {
        return this.A05 ? A0D() : A0E();
    }

    private View A0N(C03554h c03554h, C03624o c03624o) {
        return this.A05 ? A0E() : A0D();
    }

    private View A0O(C03554h c03554h, C03624o c03624o) {
        return this.A05 ? A0K(c03554h, c03624o) : A0L(c03554h, c03624o);
    }

    private View A0P(C03554h c03554h, C03624o c03624o) {
        return this.A05 ? A0L(c03554h, c03624o) : A0K(c03554h, c03624o);
    }

    private View A0Q(boolean z10, boolean z11) {
        if (this.A05) {
            return A0J(0, A0W(), z10, z11);
        }
        return A0J(A0W() - 1, -1, z10, z11);
    }

    private View A0R(boolean z10, boolean z11) {
        if (this.A05) {
            return A0J(A0W() - 1, -1, z10, z11);
        }
        return A0J(0, A0W(), z10, z11);
    }

    private final C4E A0S() {
        return new C4E();
    }

    private void A0U() {
        if (this.A00 == 1 || !A2J()) {
            this.A05 = this.A0A;
            return;
        }
        boolean z10 = !this.A0A;
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[6] = "rvopS3hSB7itRsuyG";
        strArr2[7] = "9RTUShXs4ZXrU4n03";
        this.A05 = z10;
    }

    private void A0W(int i10, int i11) {
        this.A07.A00 = this.A04.A07() - i11;
        this.A07.A03 = this.A05 ? -1 : 1;
        C4E c4e = this.A07;
        c4e.A01 = i10;
        c4e.A05 = 1;
        c4e.A06 = i11;
        c4e.A07 = Integer.MIN_VALUE;
    }

    private void A0X(int i10, int i11) {
        this.A07.A00 = i11 - this.A04.A0A();
        C4E c4e = this.A07;
        c4e.A01 = i10;
        c4e.A03 = this.A05 ? 1 : -1;
        C4E c4e2 = this.A07;
        c4e2.A05 = -1;
        c4e2.A06 = i11;
        c4e2.A07 = Integer.MIN_VALUE;
    }

    private void A0Y(int i10, int i11, boolean z10, C03624o c03624o) {
        int iA0A;
        this.A07.A09 = A0i();
        this.A07.A02 = A0C(c03624o);
        C4E c4e = this.A07;
        c4e.A05 = i10;
        int i12 = -1;
        if (i10 == 1) {
            c4e.A02 += this.A04.A08();
            View viewA0F = A0F();
            C4E c4e2 = this.A07;
            if (!this.A05) {
                i12 = 1;
            }
            c4e2.A03 = i12;
            this.A07.A01 = A0p(viewA0F) + this.A07.A03;
            this.A07.A06 = this.A04.A0C(viewA0F);
            iA0A = this.A04.A0C(viewA0F) - this.A04.A07();
        } else {
            View viewA0G = A0G();
            this.A07.A02 += this.A04.A0A();
            this.A07.A03 = this.A05 ? 1 : -1;
            this.A07.A01 = A0p(viewA0G) + this.A07.A03;
            this.A07.A06 = this.A04.A0F(viewA0G);
            iA0A = (-this.A04.A0F(viewA0G)) + this.A04.A0A();
        }
        C4E c4e3 = this.A07;
        c4e3.A00 = i11;
        if (z10) {
            c4e3.A00 -= iA0A;
        }
        this.A07.A07 = iA0A;
        int scrollingOffset = A0G[0].length();
        if (scrollingOffset == 7) {
            throw new RuntimeException();
        }
        A0G[1] = "rmKnvh8FAT7bzRdUkYGsCRYa1fX1DRoz";
    }

    private void A0Z(C4C c4c) {
        A0W(c4c.A01, c4c.A00);
    }

    private void A0a(C4C c4c) {
        A0X(c4c.A01, c4c.A00);
    }

    private void A0b(C03554h c03554h, int i10) {
        int iA0W = A0W();
        if (i10 < 0) {
            return;
        }
        int iA06 = this.A04.A06() - i10;
        if (this.A05) {
            for (int i11 = 0; i11 < iA0W; i11++) {
                View viewA0t = A0t(i11);
                int childCount = this.A04.A0F(viewA0t);
                if (childCount >= iA06) {
                    int childCount2 = this.A04.A0H(viewA0t);
                    if (childCount2 >= iA06) {
                    }
                }
                A0d(c03554h, 0, i11);
                return;
            }
            return;
        }
        for (int i12 = iA0W - 1; i12 >= 0; i12--) {
            View viewA0t2 = A0t(i12);
            int childCount3 = this.A04.A0F(viewA0t2);
            if (childCount3 >= iA06) {
                int childCount4 = this.A04.A0H(viewA0t2);
                if (childCount4 >= iA06) {
                }
            }
            int childCount5 = iA0W - 1;
            A0d(c03554h, childCount5, i12);
            return;
        }
    }

    private void A0c(C03554h c03554h, int i10) {
        if (i10 < 0) {
            return;
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[0] = "66";
        int iA0W = A0W();
        if (this.A05) {
            for (int i11 = iA0W - 1; i11 >= 0; i11--) {
                View viewA0t = A0t(i11);
                int limit = this.A04.A0C(viewA0t);
                if (limit <= i10) {
                    C4J c4j = this.A04;
                    String[] strArr2 = A0G;
                    String str = strArr2[6];
                    String str2 = strArr2[7];
                    int childCount = str.length();
                    int limit2 = str2.length();
                    if (childCount != limit2) {
                        int limit3 = c4j.A0G(viewA0t);
                        if (limit3 <= i10) {
                        }
                    } else {
                        A0G[3] = "uDZbJl3GZvnd0";
                        int limit4 = c4j.A0G(viewA0t);
                        if (limit4 <= i10) {
                        }
                    }
                }
                int limit5 = iA0W - 1;
                A0d(c03554h, limit5, i11);
                return;
            }
            return;
        }
        for (int i12 = 0; i12 < iA0W; i12++) {
            View viewA0t2 = A0t(i12);
            int iA0C = this.A04.A0C(viewA0t2);
            int childCount2 = A0G[3].length();
            if (childCount2 == 28) {
                throw new RuntimeException();
            }
            A0G[1] = "ET87P0AumYMcjI6vylu4qFXoEmTHeXod";
            if (iA0C <= i10) {
                int limit6 = this.A04.A0G(viewA0t2);
                if (limit6 <= i10) {
                }
            }
            A0d(c03554h, 0, i12);
            return;
        }
    }

    private void A0d(C03554h c03554h, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 > i10) {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                A14(i12, c03554h);
            }
            return;
        }
        while (i10 > i11) {
            A14(i10, c03554h);
            i10--;
        }
    }

    private void A0e(C03554h c03554h, C4E c4e) {
        if (!c4e.A0B || c4e.A09) {
            return;
        }
        int i10 = c4e.A05;
        String[] strArr = A0G;
        if (strArr[6].length() == strArr[7].length()) {
            String[] strArr2 = A0G;
            strArr2[2] = "M7iaeQoExhHh03f7x1XNzmreS2Lq1zJK";
            strArr2[4] = "3weclwG7n9RXAySrMV3Jn51LrKgutG4n";
            if (i10 == -1) {
                int i11 = c4e.A07;
                if (A0G[1].charAt(30) == 'o') {
                    A0G[3] = "CiNTyTfZO3PW6tP";
                    A0b(c03554h, i11);
                    return;
                }
            } else {
                A0c(c03554h, c4e.A07);
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A0f(C03554h c03554h, C03624o c03624o, int i10, int i11) {
        if (!c03624o.A08() || A0W() == 0 || c03624o.A07() || !A26()) {
            return;
        }
        int iA0D = 0;
        int scrapExtraEnd = 0;
        List<AbstractC03654r> listA0J = c03554h.A0J();
        int i12 = listA0J.size();
        int iA0p = A0p(A0t(0));
        for (int scrapSize = 0; scrapSize < i12; scrapSize++) {
            AbstractC03654r abstractC03654r = listA0J.get(scrapSize);
            if (!abstractC03654r.A0c()) {
                int direction = 1;
                if ((abstractC03654r.A0I() < iA0p) != this.A05) {
                    direction = -1;
                }
                if (direction == -1) {
                    iA0D += this.A04.A0D(abstractC03654r.A0H);
                } else {
                    scrapExtraEnd += this.A04.A0D(abstractC03654r.A0H);
                }
            }
        }
        this.A07.A08 = listA0J;
        if (iA0D > 0) {
            A0X(A0p(A0G()), i10);
            C4E c4e = this.A07;
            c4e.A02 = iA0D;
            c4e.A00 = 0;
            c4e.A04();
            A08(c03554h, this.A07, c03624o, false);
        }
        if (scrapExtraEnd > 0) {
            A0W(A0p(A0F()), i11);
            C4E c4e2 = this.A07;
            c4e2.A02 = scrapExtraEnd;
            c4e2.A00 = 0;
            c4e2.A04();
            A08(c03554h, this.A07, c03624o, false);
        }
        this.A07.A08 = null;
    }

    private void A0g(C03554h c03554h, C03624o c03624o, C4C c4c) {
        if (A0k(c03624o, c4c)) {
            return;
        }
        boolean zA0j = A0j(c03554h, c03624o, c4c);
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[3] = "XDJ2jDWhUW9a7iN";
        if (zA0j) {
            return;
        }
        c4c.A02();
        c4c.A01 = this.A0C ? c03624o.A03() - 1 : 0;
    }

    private final void A0h(boolean z10) {
        A22(null);
        if (z10 == this.A0A) {
            return;
        }
        this.A0A = z10;
        A0y();
    }

    private final boolean A0i() {
        return this.A04.A09() == 0 && this.A04.A06() == 0;
    }

    private boolean A0j(C03554h c03554h, C03624o c03624o, C4C c4c) {
        View viewA0P;
        int iA0A;
        if (A0W() == 0) {
            return false;
        }
        View viewA0s = A0s();
        if (viewA0s != null && c4c.A06(viewA0s, c03624o)) {
            c4c.A05(viewA0s);
            return true;
        }
        if (this.A08 != this.A0C) {
            return false;
        }
        if (c4c.A02) {
            viewA0P = A0O(c03554h, c03624o);
        } else {
            viewA0P = A0P(c03554h, c03624o);
        }
        if (viewA0P == null) {
            return false;
        }
        c4c.A04(viewA0P);
        if (!c03624o.A07() && A26()) {
            if (this.A04.A0F(viewA0P) >= this.A04.A07() || this.A04.A0C(viewA0P) < this.A04.A0A()) {
                if (c4c.A02) {
                    iA0A = this.A04.A07();
                } else {
                    iA0A = this.A04.A0A();
                }
                c4c.A00 = iA0A;
            }
        }
        return true;
    }

    private boolean A0k(C03624o c03624o, C4C c4c) {
        int i10;
        int startGap;
        if (c03624o.A07() || (i10 = this.A01) == -1) {
            return false;
        }
        if (i10 < 0 || i10 >= c03624o.A03()) {
            this.A01 = -1;
            this.A02 = Integer.MIN_VALUE;
            return false;
        }
        c4c.A01 = this.A01;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState == null || !linearLayoutManager$SavedState.A01()) {
            if (this.A02 == Integer.MIN_VALUE) {
                View viewA1q = A1q(this.A01);
                if (viewA1q != null) {
                    if (this.A04.A0D(viewA1q) > this.A04.A0B()) {
                        c4c.A02();
                        return true;
                    }
                    if (this.A04.A0F(viewA1q) - this.A04.A0A() < 0) {
                        c4c.A00 = this.A04.A0A();
                        c4c.A02 = false;
                        return true;
                    }
                    int endGap = this.A04.A07() - this.A04.A0C(viewA1q);
                    if (endGap < 0) {
                        c4c.A00 = this.A04.A07();
                        c4c.A02 = true;
                        return true;
                    }
                    if (c4c.A02) {
                        int startGap2 = this.A04.A0C(viewA1q);
                        C4J c4j = this.A04;
                        String[] strArr = A0G;
                        String str = strArr[2];
                        String str2 = strArr[4];
                        int endGap2 = str.charAt(4);
                        if (endGap2 == str2.charAt(4)) {
                            throw new RuntimeException();
                        }
                        A0G[3] = "ZbIhQvVoqDIGDPkO0OlvW9zioDplzu";
                        startGap = startGap2 + c4j.A05();
                    } else {
                        startGap = this.A04.A0F(viewA1q);
                    }
                    c4c.A00 = startGap;
                } else {
                    if (A0W() > 0) {
                        View child = A0t(0);
                        int endGap3 = A0p(child);
                        boolean z10 = this.A01 < endGap3;
                        boolean z11 = this.A05;
                        int endGap4 = A0G[1].charAt(30);
                        if (endGap4 != 111) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0G;
                        strArr2[2] = "1tNDA9T9nSDYektAgKE77gOe81bMFJSk";
                        strArr2[4] = "TZYqXNdWGZVKxzfIQyf7YZEk7yb7IRTm";
                        c4c.A02 = z10 == z11;
                    }
                    c4c.A02();
                }
                return true;
            }
            boolean z12 = this.A05;
            c4c.A02 = z12;
            if (z12) {
                c4c.A00 = this.A04.A07() - this.A02;
            } else {
                c4c.A00 = this.A04.A0A() + this.A02;
            }
            return true;
        }
        c4c.A02 = this.A03.A02;
        if (c4c.A02) {
            c4c.A00 = this.A04.A07() - this.A03.A00;
        } else {
            c4c.A00 = this.A04.A0A() + this.A03.A00;
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public int A1h(int i10, C03554h c03554h, C03624o c03624o) {
        if (this.A00 == 1) {
            return 0;
        }
        return A04(i10, c03554h, c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public int A1i(int i10, C03554h c03554h, C03624o c03624o) {
        if (this.A00 == 0) {
            return 0;
        }
        int iA04 = A04(i10, c03554h, c03624o);
        String[] strArr = A0G;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "CDnF1shpb";
        return iA04;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1j(C03624o c03624o) {
        return A09(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1k(C03624o c03624o) {
        return A0A(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1l(C03624o c03624o) {
        return A0B(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1m(C03624o c03624o) {
        return A09(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1n(C03624o c03624o) {
        return A0A(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final int A1o(C03624o c03624o) {
        return A0B(c03624o);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final Parcelable A1p() {
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            return new WrappedParcelable(new LinearLayoutManager$SavedState(linearLayoutManager$SavedState));
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState2 = new LinearLayoutManager$SavedState();
        if (A0W() > 0) {
            A2D();
            boolean didLayoutFromEnd = this.A08 ^ this.A05;
            linearLayoutManager$SavedState2.A02 = didLayoutFromEnd;
            if (didLayoutFromEnd) {
                View refChild = A0F();
                linearLayoutManager$SavedState2.A00 = this.A04.A07() - this.A04.A0C(refChild);
                linearLayoutManager$SavedState2.A01 = A0p(refChild);
            } else {
                View viewA0G = A0G();
                linearLayoutManager$SavedState2.A01 = A0p(viewA0G);
                linearLayoutManager$SavedState2.A00 = this.A04.A0F(viewA0G) - this.A04.A0A();
            }
        } else {
            linearLayoutManager$SavedState2.A00();
        }
        return new WrappedParcelable(linearLayoutManager$SavedState2);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    @Nullable
    public final View A1q(int i10) {
        int firstChild = A0W();
        if (firstChild == 0) {
            return null;
        }
        int childCount = i10 - A0p(A0t(0));
        if (childCount >= 0 && childCount < firstChild) {
            View viewA0t = A0t(childCount);
            if (A0p(viewA0t) == i10) {
                return viewA0t;
            }
        }
        return super.A1q(i10);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public View A1r(View view, int i10, C03554h c03554h, C03624o c03624o) {
        int maxScroll;
        View viewA0M;
        View nextCandidate;
        A0U();
        if (A0W() == 0 || (maxScroll = A2B(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        A2D();
        A2D();
        int layoutDir = this.A04.A0B();
        A0Y(maxScroll, (int) (layoutDir * 0.33333334f), false, c03624o);
        C4E c4e = this.A07;
        c4e.A07 = Integer.MIN_VALUE;
        c4e.A0B = false;
        A08(c03554h, c4e, c03624o, true);
        if (maxScroll == -1) {
            viewA0M = A0N(c03554h, c03624o);
        } else {
            viewA0M = A0M(c03554h, c03624o);
        }
        if (maxScroll == -1) {
            nextCandidate = A0G();
        } else {
            nextCandidate = A0F();
        }
        boolean zHasFocusable = nextCandidate.hasFocusable();
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "JGtMOr7ZHjmwUVfbInfaZmEhr0nxGN38";
        strArr[4] = "jCrgpf8bwQbyd1C9u6FfAt5OnK6gBhSa";
        if (zHasFocusable) {
            if (viewA0M == null) {
                return null;
            }
            return nextCandidate;
        }
        return viewA0M;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public C03494a A1s() {
        return new C03494a(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public void A1t(int i10) {
        this.A01 = i10;
        this.A02 = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A1u(int i10, int i11, C03624o c03624o, C4X c4x) {
        if (this.A00 != 0) {
            i10 = i11;
        }
        int delta = A0W();
        if (delta == 0 || i10 == 0) {
            return;
        }
        A2D();
        int i12 = i10 > 0 ? 1 : -1;
        int delta2 = Math.abs(i10);
        A0Y(i12, delta2, true, c03624o);
        A2I(c03624o, this.A07, c4x);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A1v(int i10, C4X c4x) {
        boolean z10;
        int direction;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null && linearLayoutManager$SavedState.A01()) {
            z10 = this.A03.A02;
            direction = this.A03.A01;
        } else {
            A0U();
            z10 = this.A05;
            int i11 = this.A01;
            String[] strArr = A0G;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0G[1] = "j12HxmlCdcFNOCf90EDMVBFIs8rsuaoM";
            if (i11 == -1) {
                direction = z10 ? i10 - 1 : 0;
            } else {
                direction = this.A01;
            }
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.A06 && direction >= 0 && direction < i10; i13++) {
            c4x.A3H(direction, 0);
            direction += i12;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A1w(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (A0G[1].charAt(30) == 'o') {
            A0G[1] = "tHEWx5U9TGfOm0s3U2zrO5nR7UMaVIoI";
            if (classLoader == null) {
                return;
            }
            if (A0G[5].length() == 31) {
                A0G[3] = "tm";
                Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
                if (state instanceof LinearLayoutManager$SavedState) {
                    this.A03 = (LinearLayoutManager$SavedState) state;
                    A0y();
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A1x(AccessibilityEvent accessibilityEvent) {
        super.A1x(accessibilityEvent);
        if (A0W() > 0) {
            accessibilityEvent.setFromIndex(A28());
            int iA29 = A29();
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[3] = "9E5bhv9RVKulu";
            accessibilityEvent.setToIndex(iA29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x020e  */
    @Override // com.facebook.ads.redexgen.X.C4Z
    public void A1y(C03554h c03554h, C03624o c03624o) {
        int extraForStart;
        int extraForEnd;
        int extraForStart2;
        View viewA1q;
        int current;
        int current2;
        String[] strArr;
        int i10 = -1;
        if ((this.A03 != null || this.A01 != -1) && c03624o.A03() == 0) {
            A1I(c03554h);
            return;
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null && linearLayoutManager$SavedState.A01()) {
            this.A01 = this.A03.A01;
        }
        A2D();
        this.A07.A0B = false;
        A0U();
        View viewA0s = A0s();
        if (!this.A0D.A03 || this.A01 != -1 || this.A03 != null) {
            this.A0D.A03();
            C4C c4c = this.A0D;
            c4c.A02 = this.A05 ^ this.A0C;
            A0g(c03554h, c03624o, c4c);
            C4C c4c2 = this.A0D;
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[0] = "pP9DXN24lJAGcvrzmJLzNvbz";
            c4c2.A03 = true;
        } else if (viewA0s != null && (this.A04.A0F(viewA0s) >= this.A04.A07() || this.A04.A0C(viewA0s) <= this.A04.A0A())) {
            this.A0D.A05(viewA0s);
        }
        int lastElement = A0C(c03624o);
        if (this.A07.A04 >= 0) {
            extraForStart = 0;
        } else {
            extraForStart = lastElement;
            lastElement = 0;
        }
        int extraForStart3 = extraForStart + this.A04.A0A();
        int startOffset = lastElement + this.A04.A08();
        if (c03624o.A07()) {
            int current3 = this.A01;
            String[] strArr2 = A0G;
            if (strArr2[6].length() != strArr2[7].length()) {
                A0G[1] = "HnPzY03honFOjhYT25K5WFAFMhFIclok";
                if (current3 != -1) {
                    if (this.A02 != Integer.MIN_VALUE && (viewA1q = A1q(current3)) != null) {
                        if (this.A05) {
                            current2 = this.A04.A07() - this.A04.A0C(viewA1q);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                current = current2 - this.A02;
                            } else {
                                String[] strArr3 = A0G;
                                strArr3[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr3[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                current = current2 - this.A02;
                            }
                        } else {
                            current = this.A02 - (this.A04.A0F(viewA1q) - this.A04.A0A());
                        }
                        if (current > 0) {
                            extraForStart3 += current;
                        } else {
                            startOffset -= current;
                        }
                    }
                }
            } else {
                String[] strArr4 = A0G;
                strArr4[2] = "wwbDuuRcKwQkcLvBFtW9wuMbOUuGYFzY";
                strArr4[4] = "YequbpJjhMyIl9uyXvP2gytASLo9xZ7L";
                if (current3 != -1) {
                    if (this.A02 != Integer.MIN_VALUE) {
                        if (this.A05) {
                            current2 = this.A04.A07() - this.A04.A0C(viewA1q);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                current = current2 - this.A02;
                            } else {
                                String[] strArr5 = A0G;
                                strArr5[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr5[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                current = current2 - this.A02;
                            }
                        } else {
                            current = this.A02 - (this.A04.A0F(viewA1q) - this.A04.A0A());
                        }
                        if (current > 0) {
                            extraForStart3 += current;
                        } else {
                            startOffset -= current;
                        }
                    }
                }
            }
        }
        if (this.A0D.A02) {
            if (this.A05) {
                i10 = 1;
            }
        } else if (!this.A05) {
            i10 = 1;
        }
        A2G(c03554h, c03624o, this.A0D, i10);
        A1H(c03554h);
        this.A07.A09 = A0i();
        this.A07.A0A = c03624o.A07();
        if (this.A0D.A02) {
            A0a(this.A0D);
            C4E c4e = this.A07;
            c4e.A02 = extraForStart3;
            A08(c03554h, c4e, c03624o, false);
            extraForStart2 = this.A07.A06;
            int i11 = this.A07.A01;
            if (this.A07.A00 > 0) {
                startOffset += this.A07.A00;
            }
            A0Z(this.A0D);
            C4E c4e2 = this.A07;
            c4e2.A02 = startOffset;
            c4e2.A01 += this.A07.A03;
            A08(c03554h, this.A07, c03624o, false);
            extraForEnd = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i12 = this.A07.A00;
                A0X(i11, extraForStart2);
                C4E c4e3 = this.A07;
                c4e3.A02 = i12;
                A08(c03554h, c4e3, c03624o, false);
                extraForStart2 = this.A07.A06;
            }
        } else {
            A0Z(this.A0D);
            C4E c4e4 = this.A07;
            c4e4.A02 = startOffset;
            A08(c03554h, c4e4, c03624o, false);
            extraForEnd = this.A07.A06;
            int i13 = this.A07.A01;
            if (this.A07.A00 > 0) {
                extraForStart3 += this.A07.A00;
            }
            A0a(this.A0D);
            C4E c4e5 = this.A07;
            c4e5.A02 = extraForStart3;
            c4e5.A01 += this.A07.A03;
            A08(c03554h, this.A07, c03624o, false);
            extraForStart2 = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i14 = this.A07.A00;
                A0W(i13, extraForEnd);
                C4E c4e6 = this.A07;
                c4e6.A02 = i14;
                A08(c03554h, c4e6, c03624o, false);
                extraForEnd = this.A07.A06;
            }
        }
        if (A0W() > 0) {
            if (this.A05 ^ this.A0C) {
                int iA05 = A05(extraForEnd, c03554h, c03624o, true);
                int extraForStart4 = extraForStart2 + iA05;
                int extraForEnd2 = extraForEnd + iA05;
                int iA06 = A06(extraForStart4, c03554h, c03624o, false);
                extraForStart2 = extraForStart4 + iA06;
                extraForEnd = extraForEnd2 + iA06;
            } else {
                int iA07 = A06(extraForStart2, c03554h, c03624o, true);
                int extraForStart5 = extraForStart2 + iA07;
                int extraForEnd3 = extraForEnd + iA07;
                int iA08 = A05(extraForEnd3, c03554h, c03624o, false);
                extraForStart2 = extraForStart5 + iA08;
                extraForEnd = extraForEnd3 + iA08;
            }
        }
        A0f(c03554h, c03624o, extraForStart2, extraForEnd);
        if (!c03624o.A07()) {
            this.A04.A0I();
        } else {
            this.A0D.A03();
        }
        this.A08 = this.A0C;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public void A1z(C03624o c03624o) {
        super.A1z(c03624o);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A20(E9 e10, C03554h c03554h) {
        super.A20(e10, c03554h);
        if (this.A09) {
            A1I(c03554h);
            c03554h.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public void A21(E9 e10, C03624o c03624o, int i10) {
        C1086Yd linearSmoothScroller = new C1086Yd(e10.getContext());
        linearSmoothScroller.A0A(i10);
        A1L(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final void A22(String str) {
        if (this.A03 == null) {
            super.A22(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final boolean A23() {
        if (A0Y() != 1073741824 && A0i() != 1073741824) {
            boolean zA1W = A1W();
            if (A0G[0].length() == 7) {
                throw new RuntimeException();
            }
            A0G[0] = "ZYU5Lu8KJdo1W8";
            if (zA1W) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final boolean A24() {
        return this.A00 == 0;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public final boolean A25() {
        return this.A00 == 1;
    }

    @Override // com.facebook.ads.redexgen.X.C4Z
    public boolean A26() {
        return this.A03 == null && this.A08 == this.A0C;
    }

    public final int A27() {
        View child = A0J(0, A0W(), true, false);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A28() {
        View child = A0J(0, A0W(), false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A29() {
        View child = A0J(A0W() - 1, -1, false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A2A() {
        return this.A00;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5 A[RETURN] */
    public final int A2B(int i10) {
        if (i10 == 1) {
            if (this.A00 == 1) {
                return -1;
            }
            boolean zA2J = A2J();
            if (A0G[0].length() != 7) {
                A0G[0] = "oHMhsTCUvi8O8";
                if (zA2J) {
                    return 1;
                }
                return -1;
            }
            String[] strArr = A0G;
            strArr[2] = "cASVkZ3y2DetEF9G8otARsSwnjimgRtg";
            strArr[4] = "wDGntkgp6XogcOY7rYz8EKhCse1aHWOv";
            if (zA2J) {
                return 1;
            }
            return -1;
        }
        if (i10 == 2) {
            if (this.A00 == 1) {
                return 1;
            }
            boolean zA2J2 = A2J();
            String[] strArr2 = A0G;
            if (strArr2[6].length() != strArr2[7].length()) {
                if (zA2J2) {
                    return -1;
                }
                return 1;
            }
            String[] strArr3 = A0G;
            strArr3[2] = "RrOYqAD7qkiKfoMMpmv8yvTfnugso6lX";
            strArr3[4] = "bATvX0yF7VRTLnTu9UqtYEiONslIi7NA";
            if (zA2J2) {
                return -1;
            }
            return 1;
        }
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[3] = "6DQtaB3lJkGKNvmH8s9QQc68TsOBLDE";
        if (i10 == 17) {
            if (this.A00 == 0) {
                return -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            if (this.A00 == 1) {
                return -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.A00 == 1) ? 1 : Integer.MIN_VALUE;
        }
        int i11 = this.A00;
        String[] strArr4 = A0G;
        if (strArr4[6].length() != strArr4[7].length()) {
            A0G[5] = "iK4U0ZRXzEtdW2fzfe8Bf3AGjQ0TqpV";
            if (i11 == 0) {
                return 1;
            }
        } else {
            A0G[3] = "iGul3AgWfaQLWccPz7lC";
            if (i11 == 0) {
                return 1;
            }
        }
        return Integer.MIN_VALUE;
    }

    public View A2C(C03554h c03554h, C03624o c03624o, int i10, int i11, int i12) {
        A2D();
        View view = null;
        View view2 = null;
        int iA0A = this.A04.A0A();
        int boundsEnd = this.A04.A07();
        int boundsStart = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View outOfBoundsMatch = A0t(i10);
            int iA0p = A0p(outOfBoundsMatch);
            if (iA0p >= 0 && iA0p < i12) {
                if (((C03494a) outOfBoundsMatch.getLayoutParams()).A02()) {
                    if (view == null) {
                        view = outOfBoundsMatch;
                    }
                } else if (this.A04.A0F(outOfBoundsMatch) >= boundsEnd || this.A04.A0C(outOfBoundsMatch) < iA0A) {
                    if (view2 == null) {
                        view2 = outOfBoundsMatch;
                    }
                } else {
                    return outOfBoundsMatch;
                }
            }
            i10 += boundsStart;
        }
        return view2 != null ? view2 : view;
    }

    public final void A2D() {
        if (this.A07 == null) {
            this.A07 = A0S();
        }
        if (this.A04 == null) {
            this.A04 = C4J.A02(this, this.A00);
        }
    }

    public final void A2E(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(A0T(0, 20, 1) + i10);
        }
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[1] = "wMuOUB68W5cmyVCUMue198JFnL9Wkeot";
        A22(null);
        if (i10 == this.A00) {
            return;
        }
        this.A00 = i10;
        this.A04 = null;
        A0y();
    }

    public final void A2F(int i10, int i11) {
        this.A01 = i10;
        this.A02 = i11;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[3] = "tDl3kZGUKMTs";
    }

    public void A2G(C03554h c03554h, C03624o c03624o, C4C c4c, int i10) {
    }

    public void A2H(C03554h c03554h, C03624o c03624o, C4E c4e, C4D c4d) {
        int iA0g;
        int left;
        int iA0e;
        int iA0E;
        View viewA03 = c4e.A03(c03554h);
        if (viewA03 == null) {
            c4d.A01 = true;
            return;
        }
        C03494a c03494a = (C03494a) viewA03.getLayoutParams();
        if (c4e.A08 == null) {
            if (this.A05 == (c4e.A05 == -1)) {
                A17(viewA03);
            } else {
                A19(viewA03, 0);
            }
        } else {
            boolean z10 = this.A05;
            int top = c4e.A05;
            if (z10 == (top == -1)) {
                A16(viewA03);
            } else {
                A18(viewA03, 0);
            }
        }
        A1A(viewA03, 0, 0);
        c4d.A00 = this.A04.A0D(viewA03);
        if (this.A00 == 1) {
            if (A2J()) {
                iA0E = A0h() - A0f();
                int right = this.A04.A0E(viewA03);
                iA0e = iA0E - right;
            } else {
                iA0e = A0e();
                iA0E = this.A04.A0E(viewA03) + iA0e;
            }
            int right2 = c4e.A05;
            if (right2 == -1) {
                left = c4e.A06;
                int i10 = c4e.A06;
                int right3 = c4d.A00;
                iA0g = i10 - right3;
            } else {
                iA0g = c4e.A06;
                left = c4e.A06 + c4d.A00;
            }
        } else {
            iA0g = A0g();
            left = this.A04.A0E(viewA03) + iA0g;
            int top2 = c4e.A05;
            if (top2 == -1) {
                iA0E = c4e.A06;
                int i11 = c4e.A06;
                int top3 = c4d.A00;
                iA0e = i11 - top3;
            } else {
                iA0e = c4e.A06;
                int i12 = c4e.A06;
                int top4 = c4d.A00;
                iA0E = i12 + top4;
            }
        }
        A1B(viewA03, iA0e, iA0g, iA0E, left);
        if (c03494a.A02() || c03494a.A01()) {
            c4d.A03 = true;
        }
        c4d.A02 = viewA03.hasFocusable();
    }

    public void A2I(C03624o c03624o, C4E c4e, C4X c4x) {
        int i10 = c4e.A01;
        if (i10 >= 0) {
            int pos = c03624o.A03();
            if (i10 < pos) {
                int pos2 = c4e.A07;
                c4x.A3H(i10, Math.max(0, pos2));
            }
        }
    }

    public final boolean A2J() {
        return A0a() == 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03594l
    public final PointF A48(int i10) {
        if (A0W() == 0) {
            return null;
        }
        int i11 = (i10 < A0p(A0t(0))) != this.A05 ? -1 : 1;
        int i12 = this.A00;
        int firstChildPos = A0G[0].length();
        if (firstChildPos == 7) {
            throw new RuntimeException();
        }
        A0G[5] = "5EjIyJt0kzQOvAP28HqeuGPqaebz9kN";
        if (i12 == 0) {
            return new PointF(i11, 0.0f);
        }
        return new PointF(0.0f, i11);
    }
}
