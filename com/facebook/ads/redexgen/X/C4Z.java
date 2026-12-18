package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4Z {
    public static byte[] A0I;
    public static String[] A0J = {"NGwI4w5wjKKwr8vIXUEBgcadgt82Mvhc", "UEWVJJvMFTFlt7hH7ERCIJOXwkHPD", "VrTEPZjwbsMyuvHOm", "2WwBzOWctlsBfaK16SO", "SN9IkStz5", "kDHla2kaeJhueA2usdy0jZceB2KGO", "Oz8ehwpCKAgd43CqPtwSSE9zN5", "pRsAYaXPUkY6EiG3qKZOmbtQ8"};
    public int A00;
    public C03463x A01;

    @Nullable
    public AbstractC03604m A02;
    public E9 A03;
    public boolean A08;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public final InterfaceC03684u A0G = new YW(this);
    public final InterfaceC03684u A0H = new YV(this);
    public C03704w A04 = new C03704w(this.A0G);
    public C03704w A05 = new C03704w(this.A0H);
    public boolean A09 = false;
    public boolean A07 = false;
    public boolean A06 = false;
    public boolean A0F = true;
    public boolean A0E = true;

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        byte[] bArr = {-2, 33, 33, 34, 33, -35, 19, Field.ASK, 34, Field.AUTONUMOUT, -35, Field.PAGEREF, 30, 48, -35, 15, 34, 32, Field.AUTONUM, 32, 41, 34, Field.GLOSSARY, 19, Field.ASK, 34, Field.AUTONUMOUT, -35, 30, 48, -35, Field.DDE, 30, Field.GLOSSARY, 34, 43, Field.EQ, -35, 31, Field.GOTOBUTTON, Field.EQ, -35, Field.MACROBUTTON, Field.ASK, 34, Field.AUTONUMOUT, -35, Field.ASK, 48, -35, 43, 44, Field.EQ, -35, 30, -35, Field.GLOSSARY, 34, 30, 41, -35, 32, Field.PAGEREF, Field.ASK, 41, 33, -21, -35, 18, 43, Field.QUOTE, Field.ASK, 41, Field.EQ, 34, Field.GLOSSARY, 34, 33, -35, Field.ASK, 43, 33, 34, Field.AUTONUMLGL, -9, -35, -5, 8, 8, 9, 14, -70, 7, 9, 16, -1, -70, -5, -70, -3, 2, 3, 6, -2, -70, 0, 12, 9, 7, -70, 8, 9, 8, -57, -1, 18, 3, 13, 14, 3, 8, 1, -70, 3, 8, -2, -1, 18, -44, -80, -61, -63, -41, -63, -54, -61, -48, -76, -57, -61, -43, 9, 31, Field.PAGEREF, -48, 29, Field.PAGEREF, Field.QUOTE, 36, -48, 31, Field.ASK, 21, 34, 34, 25, 20, 21, -48, 31, 30, -4, 17, 41, 31, Field.PAGEREF, 36, -13, 24, 25, Field.NUMCHARS, 20, 34, 21, 30, -40, 2, 21, 19, 41, 19, Field.NUMCHARS, 21, 34, -48, 34, 21, 19, 41, 19, Field.NUMCHARS, 21, 34, -36, -48, 3, 36, 17, 36, 21, -48, Field.QUOTE, 36, 17, 36, 21, -39, -48, -78, -56, -50, 121, -58, -50, -52, -51, 121, -56, -49, -66, -53, -53, -62, -67, -66, 121, -52, -58, -56, -56, -51, -63, -84, -68, -53, -56, -59, -59, -83, -56, -87, -56, -52, -62, -51, -62, -56, -57, 121, -51, -56, 121, -52, -50, -55, -55, -56, -53, -51, 121, -52, -58, -56, -56, -51, -63, 121, -52, -68, -53, -56, -59, -59, -62, -57, -64};
        String[] strArr = A0J;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0J[6] = "kyP20liVKsmkdJ";
        A0I = bArr;
    }

    public abstract C03494a A1s();

    static {
        A08();
    }

    public static int A00(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int mode2 = Math.max(i11, i12);
            return Math.min(size, mode2);
        }
        if (mode != 1073741824) {
            int mode3 = Math.max(i11, i12);
            return mode3;
        }
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public static int A01(int i10, int i11, int i12, int i13, boolean z10) {
        int iMax = Math.max(0, i10 - i12);
        int i14 = 0;
        int resultMode = 0;
        if (z10) {
            if (i13 >= 0) {
                i14 = i13;
                String[] strArr = A0J;
                String str = strArr[5];
                String str2 = strArr[1];
                int resultSize = str.length();
                int size = str2.length();
                if (resultSize == size) {
                    A0J[6] = "ru0BYCJI67FO4KgBABZqajada";
                    resultMode = 1073741824;
                }
                throw new RuntimeException();
            }
            if (i13 == -1) {
                if (i11 == Integer.MIN_VALUE) {
                    i14 = iMax;
                    resultMode = i11;
                } else if (i11 != 0) {
                    if (i11 == 1073741824) {
                        i14 = iMax;
                        resultMode = i11;
                    }
                } else {
                    i14 = 0;
                    resultMode = 0;
                }
            } else if (i13 == -2) {
                i14 = 0;
                int resultSize2 = A0J[7].length();
                if (resultSize2 != 8) {
                    A0J[7] = "MUtJOOU4WeR0TtYG1JH";
                    resultMode = 0;
                } else {
                    resultMode = 0;
                }
            }
            int size2 = View.MeasureSpec.makeMeasureSpec(i14, resultMode);
            return size2;
        }
        if (i13 >= 0) {
            i14 = i13;
            resultMode = 1073741824;
        } else if (i13 == -1) {
            i14 = iMax;
            resultMode = i11;
        } else if (i13 == -2) {
            i14 = iMax;
            int resultSize3 = A0J[0].charAt(31);
            if (resultSize3 != 112) {
                String[] strArr2 = A0J;
                strArr2[2] = "mbdH64CAyADsqDHKi";
                strArr2[4] = "uvhJn14mL";
                resultMode = (i11 == Integer.MIN_VALUE || i11 == 1073741824) ? Integer.MIN_VALUE : 0;
            }
            throw new RuntimeException();
        }
        int size3 = View.MeasureSpec.makeMeasureSpec(i14, resultMode);
        return size3;
    }

    private final int A02(View view) {
        return ((C03494a) view.getLayoutParams()).A03.bottom;
    }

    private final int A03(View view) {
        return ((C03494a) view.getLayoutParams()).A03.left;
    }

    private final int A04(View view) {
        return ((C03494a) view.getLayoutParams()).A03.right;
    }

    private final int A05(View view) {
        return ((C03494a) view.getLayoutParams()).A03.top;
    }

    private final int A06(C03554h c03554h, C03624o c03624o) {
        return 0;
    }

    private final void A09(int i10) {
        A0C(i10, A0t(i10));
    }

    private final void A0A(int i10) {
        View child = A0t(i10);
        if (child != null) {
            this.A01.A0D(i10);
        }
    }

    private final void A0B(int i10, int i11) {
        View view = A0t(i10);
        if (view != null) {
            A09(i10);
            A0E(view, i11);
        } else {
            throw new IllegalArgumentException(A07(85, 44, 79) + i10 + this.A03.toString());
        }
    }

    private void A0C(int i10, View view) {
        this.A01.A0C(i10);
    }

    private final void A0D(View view) {
        this.A01.A0F(view);
    }

    private final void A0E(View view, int i10) {
        A0F(view, i10, (C03494a) view.getLayoutParams());
    }

    private final void A0F(View view, int i10, C03494a c03494a) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F.A0c()) {
            this.A03.A0t.A09(abstractC03654rA0F);
        } else {
            C03734z c03734z = this.A03.A0t;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[0] = "mtQ3Ck4zhf6OC1ISSa3eadAcnNcPftbe";
            c03734z.A0A(abstractC03654rA0F);
        }
        this.A01.A0H(view, i10, c03494a, abstractC03654rA0F.A0c());
    }

    private void A0G(View view, int i10, boolean z10) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (z10 || abstractC03654rA0F.A0c()) {
            this.A03.A0t.A09(abstractC03654rA0F);
        } else {
            this.A03.A0t.A0A(abstractC03654rA0F);
        }
        C03494a c03494a = (C03494a) view.getLayoutParams();
        if (abstractC03654rA0F.A0i() || abstractC03654rA0F.A0d()) {
            if (abstractC03654rA0F.A0d()) {
                abstractC03654rA0F.A0S();
            } else {
                abstractC03654rA0F.A0O();
            }
            this.A01.A0H(view, i10, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            E9 e10 = this.A03;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "5ABI9jSeQ";
            if (parent == e10) {
                int iA07 = this.A01.A07(view);
                if (i10 == -1) {
                    i10 = this.A01.A05();
                }
                if (iA07 != -1) {
                    if (iA07 != i10) {
                        this.A03.A06.A0B(iA07, i10);
                    }
                } else {
                    throw new IllegalStateException(A07(0, 85, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + this.A03.indexOfChild(view) + this.A03.A1I());
                }
            } else {
                this.A01.A0I(view, i10, false);
                c03494a.A01 = true;
                AbstractC03604m abstractC03604m = this.A02;
                if (abstractC03604m != null && abstractC03604m.A0F()) {
                    this.A02.A0C(view);
                }
            }
        }
        if (c03494a.A02) {
            abstractC03654rA0F.A0H.invalidate();
            c03494a.A02 = false;
        }
    }

    private final void A0H(View view, Rect rect) {
        E9.A0o(view, rect);
    }

    private void A0J(C03554h c03554h, int i10, View view) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F.A0h()) {
            return;
        }
        if (abstractC03654rA0F.A0b() && !abstractC03654rA0F.A0c() && !this.A03.A04.A0A()) {
            A0A(i10);
            c03554h.A0b(abstractC03654rA0F);
        } else {
            A09(i10);
            c03554h.A0W(view);
            this.A03.A0t.A0C(abstractC03654rA0F);
        }
    }

    private final void A0K(C03554h c03554h, C03624o c03624o, AccessibilityEvent accessibilityEvent) {
        E9 e10 = this.A03;
        if (e10 == null || accessibilityEvent == null) {
            return;
        }
        boolean z10 = true;
        if (A0J[6].length() == 1) {
            throw new RuntimeException();
        }
        String[] strArr = A0J;
        strArr[2] = "A1LbQwkKC8kdEmdjm";
        strArr[4] = "mpAFCzQjd";
        if (!e10.canScrollVertically(1) && !this.A03.canScrollVertically(-1) && !this.A03.canScrollHorizontally(-1) && !this.A03.canScrollHorizontally(1)) {
            z10 = false;
        }
        accessibilityEvent.setScrollable(z10);
        if (A0J[7].length() != 8) {
            A0J[0] = "LKoEdNrfwYhRE769hHSL4lsoF7TmWWKx";
            if (this.A03.A04 == null) {
                return;
            }
        } else if (this.A03.A04 == null) {
            return;
        }
        accessibilityEvent.setItemCount(this.A03.A04.A0D());
    }

    private final void A0L(C03554h c03554h, C03624o c03624o, C03273d c03273d) {
        if (this.A03.canScrollVertically(-1) || this.A03.canScrollHorizontally(-1)) {
            c03273d.A0N(8192);
            c03273d.A0R(true);
        }
        if (this.A03.canScrollVertically(1) || this.A03.canScrollHorizontally(1)) {
            c03273d.A0N(4096);
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0J;
            strArr2[2] = "WKK7ZU1nOyoZ4isR3";
            strArr2[4] = "S1xUaVTVF";
            c03273d.A0R(true);
        }
        C03243a collectionInfo = C03243a.A00(A0r(c03554h, c03624o), A0q(c03554h, c03624o), A0P(c03554h, c03624o), A06(c03554h, c03624o));
        c03273d.A0P(collectionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(AbstractC03604m abstractC03604m) {
        if (this.A02 == abstractC03604m) {
            this.A02 = null;
        }
    }

    private final boolean A0N() {
        AbstractC03604m abstractC03604m = this.A02;
        return abstractC03604m != null && abstractC03604m.A0F();
    }

    public static boolean A0O(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
        }
        return true;
    }

    private final boolean A0P(C03554h c03554h, C03624o c03624o) {
        return false;
    }

    private final boolean A0Q(C03554h c03554h, C03624o c03624o, int i10, Bundle bundle) {
        E9 e10 = this.A03;
        if (e10 == null) {
            return false;
        }
        int iA0X = 0;
        int iA0f = 0;
        if (i10 == 4096) {
            if (e10.canScrollVertically(1)) {
                iA0X = (A0X() - A0g()) - A0d();
            }
            if (this.A03.canScrollHorizontally(1)) {
                int iA0h = A0h();
                int hScroll = A0e();
                if (A0J[7].length() == 8) {
                    throw new RuntimeException();
                }
                A0J[7] = "6TTpYbQ6a4";
                iA0f = (iA0h - hScroll) - A0f();
            }
        } else if (i10 == 8192) {
            if (e10.canScrollVertically(-1)) {
                iA0X = -((A0X() - A0g()) - A0d());
            }
            if (this.A03.canScrollHorizontally(-1)) {
                iA0f = -((A0h() - A0e()) - A0f());
            }
        }
        if (iA0X == 0 && iA0f == 0) {
            return false;
        }
        this.A03.scrollBy(iA0f, iA0X);
        return true;
    }

    private final boolean A0R(C03554h c03554h, C03624o c03624o, View view, int i10, Bundle bundle) {
        return false;
    }

    private boolean A0S(E9 e10, int i10, int i11) {
        View focusedChild = e10.getFocusedChild();
        if (focusedChild == null) {
            return false;
        }
        int parentBottom = A0e();
        int parentRight = A0g();
        int parentTop = A0h();
        int parentTop2 = parentTop - A0f();
        int parentLeft = A0X();
        int parentLeft2 = parentLeft - A0d();
        Rect rect = this.A03.A0p;
        A0H(focusedChild, rect);
        if (rect.left - i10 >= parentTop2 || rect.right - i10 <= parentBottom || rect.top - i11 >= parentLeft2 || rect.bottom - i11 <= parentRight) {
            return false;
        }
        if (A0J[3].length() == 28) {
            throw new RuntimeException();
        }
        A0J[0] = "D1nd79aIos3YYe4Hq7EzCaafqnQh2NEe";
        return true;
    }

    @Deprecated
    private final boolean A0T(E9 e10, View view, View view2) {
        return A0N() || e10.A1v();
    }

    private int[] A0U(View view, Rect rect) {
        int[] iArr = new int[2];
        int offScreenRight = A0e();
        int offScreenTop = A0g();
        int dy = A0h() - A0f();
        int offScreenLeft = A0X() - A0d();
        int childBottom = (view.getLeft() + rect.left) - view.getScrollX();
        int childRight = (view.getTop() + rect.top) - view.getScrollY();
        int childTop = rect.width() + childBottom;
        int parentLeft = rect.height();
        int childLeft = Math.min(0, childBottom - offScreenRight);
        int parentBottom = Math.min(0, childRight - offScreenTop);
        int parentTop = Math.max(0, childTop - dy);
        int parentLeft2 = Math.max(0, (parentLeft + childRight) - offScreenLeft);
        if (A0a() == 1) {
            if (parentTop == 0) {
                parentTop = Math.max(childLeft, childTop - dy);
            }
        } else {
            parentTop = childLeft != 0 ? childLeft : Math.min(childBottom - offScreenRight, parentTop);
        }
        if (parentBottom == 0) {
            parentBottom = Math.min(childRight - offScreenTop, parentLeft2);
        }
        iArr[0] = parentTop;
        iArr[1] = parentBottom;
        if (A0J[0].charAt(31) == 'p') {
            throw new RuntimeException();
        }
        A0J[0] = "97vXAXgJ0WxvI5IvBZpOR2Ky1DZNuVnu";
        return iArr;
    }

    public final int A0V() {
        return -1;
    }

    public final int A0W() {
        C03463x c03463x = this.A01;
        if (c03463x != null) {
            return c03463x.A05();
        }
        return 0;
    }

    public final int A0X() {
        return this.A0A;
    }

    public final int A0Y() {
        return this.A0B;
    }

    public final int A0Z() {
        E9 e10 = this.A03;
        C4N a4 = e10 != null ? e10.getAdapter() : null;
        if (a4 != null) {
            return a4.A0D();
        }
        return 0;
    }

    public final int A0a() {
        return C3E.A01(this.A03);
    }

    public final int A0b() {
        return C3E.A02(this.A03);
    }

    public final int A0c() {
        return C3E.A03(this.A03);
    }

    public final int A0d() {
        E9 e10 = this.A03;
        if (e10 != null) {
            return e10.getPaddingBottom();
        }
        return 0;
    }

    public final int A0e() {
        E9 e10 = this.A03;
        if (e10 != null) {
            return e10.getPaddingLeft();
        }
        return 0;
    }

    public final int A0f() {
        E9 e10 = this.A03;
        if (e10 != null) {
            return e10.getPaddingRight();
        }
        return 0;
    }

    public final int A0g() {
        E9 e10 = this.A03;
        if (e10 != null) {
            return e10.getPaddingTop();
        }
        return 0;
    }

    public final int A0h() {
        return this.A0C;
    }

    public final int A0i() {
        return this.A0D;
    }

    public final int A0j(View view) {
        return view.getBottom() + A02(view);
    }

    public final int A0k(View view) {
        return view.getLeft() - A03(view);
    }

    public final int A0l(View view) {
        Rect rect = ((C03494a) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int A0m(View view) {
        Rect rect = ((C03494a) view.getLayoutParams()).A03;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public final int A0n(View view) {
        return view.getRight() + A04(view);
    }

    public final int A0o(View view) {
        return view.getTop() - A05(view);
    }

    public final int A0p(View view) {
        return ((C03494a) view.getLayoutParams()).A00();
    }

    public int A0q(C03554h c03554h, C03624o c03624o) {
        E9 e10 = this.A03;
        if (e10 == null || e10.A04 == null || !A24()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    public int A0r(C03554h c03554h, C03624o c03624o) {
        E9 e10 = this.A03;
        if (e10 == null || e10.A04 == null || !A25()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    public final View A0s() {
        E9 e10 = this.A03;
        if (e10 == null) {
            return null;
        }
        View focusedChild = e10.getFocusedChild();
        String[] strArr = A0J;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0J[3] = "iiKud1wfkCloFGZ1U";
        if (focusedChild != null) {
            C03463x c03463x = this.A01;
            String[] strArr2 = A0J;
            if (strArr2[5].length() != strArr2[1].length()) {
                A0J[0] = "7ET4ZuKdeEmot2qkcvXky1gJdqYIXUUX";
                if (!c03463x.A0K(focusedChild)) {
                    return focusedChild;
                }
            } else {
                A0J[7] = "xPYIlKgRfeB9qWlMIQGlIgoODb";
                if (!c03463x.A0K(focusedChild)) {
                    return focusedChild;
                }
            }
        }
        return null;
    }

    public final View A0t(int i10) {
        C03463x c03463x = this.A01;
        if (c03463x != null) {
            return c03463x.A09(i10);
        }
        return null;
    }

    public final View A0u(View view, int i10) {
        return null;
    }

    public C03494a A0v(Context context, AttributeSet attributeSet) {
        return new C03494a(context, attributeSet);
    }

    public C03494a A0w(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C03494a) {
            return new C03494a((C03494a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C03494a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C03494a(layoutParams);
    }

    public final void A0x() {
        AbstractC03604m abstractC03604m = this.A02;
        if (abstractC03604m != null) {
            abstractC03604m.A09();
        }
    }

    public final void A0y() {
        E9 e10 = this.A03;
        if (e10 != null) {
            e10.requestLayout();
        }
    }

    public final void A0z(int i10) {
        E9 e10 = this.A03;
        if (e10 != null) {
            e10.A1U(i10);
        }
    }

    public final void A10(int i10) {
        E9 e10 = this.A03;
        if (e10 != null) {
            e10.A1V(i10);
        }
    }

    public final void A11(int i10, int i11) {
        this.A0C = View.MeasureSpec.getSize(i10);
        this.A0D = View.MeasureSpec.getMode(i10);
        if (this.A0D == 0 && !E9.A1B) {
            this.A0C = 0;
        }
        this.A0A = View.MeasureSpec.getSize(i11);
        this.A0B = View.MeasureSpec.getMode(i11);
        if (this.A0B == 0 && !E9.A1B) {
            this.A0A = 0;
        }
    }

    public final void A12(int i10, int i11) {
        int iA0W = A0W();
        if (iA0W == 0) {
            this.A03.A1b(i10, i11);
            return;
        }
        int i12 = a.d.API_PRIORITY_OTHER;
        int i13 = a.d.API_PRIORITY_OTHER;
        int maxY = Integer.MIN_VALUE;
        int maxX = Integer.MIN_VALUE;
        for (int i14 = 0; i14 < iA0W; i14++) {
            View viewA0t = A0t(i14);
            Rect rect = this.A03.A0p;
            A0H(viewA0t, rect);
            int count = rect.left;
            if (count < i12) {
                i12 = rect.left;
            }
            int count2 = rect.right;
            if (count2 > maxY) {
                maxY = rect.right;
            }
            int count3 = rect.top;
            if (count3 < i13) {
                i13 = rect.top;
            }
            int count4 = rect.bottom;
            if (count4 > maxX) {
                maxX = rect.bottom;
            }
        }
        this.A03.A0p.set(i12, i13, maxY, maxX);
        String[] strArr = A0J;
        String str = strArr[2];
        String str2 = strArr[4];
        int minX = str.length();
        int count5 = str2.length();
        if (minX == count5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[2] = "hT857kPIBtMq0qM94";
        strArr2[4] = "qfhhOTku3";
        A15(this.A03.A0p, i10, i11);
    }

    public final void A13(int i10, int i11) {
        this.A03.setMeasuredDimension(i10, i11);
    }

    public final void A14(int i10, C03554h c03554h) {
        View view = A0t(i10);
        A0A(i10);
        c03554h.A0X(view);
    }

    public void A15(Rect rect, int i10, int i11) {
        int usedHeight = rect.width() + A0e() + A0f();
        int iHeight = rect.height();
        int usedWidth = A0g();
        int i12 = iHeight + usedWidth;
        int usedWidth2 = A0d();
        int width = i12 + usedWidth2;
        int usedWidth3 = A0c();
        int usedHeight2 = A00(i10, usedHeight, usedWidth3);
        int usedWidth4 = A0b();
        A13(usedHeight2, A00(i11, width, usedWidth4));
    }

    public final void A16(View view) {
        A18(view, -1);
    }

    public final void A17(View view) {
        A19(view, -1);
    }

    public final void A18(View view, int i10) {
        A0G(view, i10, true);
    }

    public final void A19(View view, int i10) {
        A0G(view, i10, false);
    }

    public final void A1A(View view, int i10, int i11) {
        C03494a c03494a = (C03494a) view.getLayoutParams();
        Rect rectA1D = this.A03.A1D(view);
        int i12 = i10 + rectA1D.left + rectA1D.right;
        int i13 = i11 + rectA1D.top + rectA1D.bottom;
        int iA01 = A01(A0h(), A0i(), A0e() + A0f() + c03494a.leftMargin + c03494a.rightMargin + i12, c03494a.width, A24());
        int iA0X = A0X();
        int iA0Y = A0Y();
        int widthSpec = A0g();
        int iA02 = A01(iA0X, iA0Y, widthSpec + A0d() + c03494a.topMargin + c03494a.bottomMargin + i13, c03494a.height, A25());
        if (A1a(view, iA01, iA02, c03494a)) {
            view.measure(iA01, iA02);
        }
    }

    public final void A1B(View view, int i10, int i11, int i12, int i13) {
        C03494a c03494a = (C03494a) view.getLayoutParams();
        Rect rect = c03494a.A03;
        view.layout(rect.left + i10 + c03494a.leftMargin, rect.top + i11 + c03494a.topMargin, (i12 - rect.right) - c03494a.rightMargin, (i13 - rect.bottom) - c03494a.bottomMargin);
    }

    public final void A1C(View view, C03273d c03273d) {
        AbstractC03654r abstractC03654rA0F = E9.A0F(view);
        if (abstractC03654rA0F != null && !abstractC03654rA0F.A0c() && !this.A01.A0K(abstractC03654rA0F.A0H)) {
            A1K(this.A03.A0r, this.A03.A0s, view, c03273d);
        }
    }

    public final void A1D(View view, C03554h c03554h) {
        A0D(view);
        c03554h.A0X(view);
    }

    public final void A1E(View view, boolean z10, Rect rect) {
        Matrix matrix;
        if (z10) {
            Rect rect2 = ((C03494a) view.getLayoutParams()).A03;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.A03 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.A03.A0q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            int iFloor = (int) Math.floor(rectF.left);
            int iFloor2 = (int) Math.floor(rectF.top);
            float f10 = rectF.right;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "WbBFuKAltYM";
            rect.set(iFloor, iFloor2, (int) Math.ceil(f10), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void A1F(C03273d c03273d) {
        A0L(this.A03.A0r, this.A03.A0s, c03273d);
    }

    public final void A1G(C03554h c03554h) {
        int iA0E = c03554h.A0E();
        for (int i10 = iA0E - 1; i10 >= 0; i10--) {
            View viewA0F = c03554h.A0F(i10);
            AbstractC03654r abstractC03654rA0F = E9.A0F(viewA0F);
            if (!abstractC03654rA0F.A0h()) {
                abstractC03654rA0F.A0Z(false);
                if (abstractC03654rA0F.A0e()) {
                    this.A03.removeDetachedView(viewA0F, false);
                }
                if (this.A03.A05 != null) {
                    this.A03.A05.A0K(abstractC03654rA0F);
                }
                abstractC03654rA0F.A0Z(true);
                c03554h.A0V(viewA0F);
            }
        }
        c03554h.A0L();
        if (iA0E > 0) {
            this.A03.invalidate();
        }
    }

    public final void A1H(C03554h c03554h) {
        int childCount = A0W();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            A0J(c03554h, i10, A0t(i10));
        }
    }

    public final void A1I(C03554h c03554h) {
        for (int iA0W = A0W() - 1; iA0W >= 0; iA0W--) {
            if (!E9.A0F(A0t(iA0W)).A0h()) {
                A14(iA0W, c03554h);
            }
        }
    }

    public void A1J(C03554h c03554h, C03624o c03624o, int i10, int i11) {
        this.A03.A1b(i10, i11);
    }

    public void A1K(C03554h c03554h, C03624o c03624o, View view, C03273d c03273d) {
        int iA0p = A25() ? A0p(view) : 0;
        int iA0p2 = A24() ? A0p(view) : 0;
        String[] strArr = A0J;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0J[3] = "h476R5jl";
        C03253b itemInfo = C03253b.A00(iA0p, 1, iA0p2, 1, false, false);
        c03273d.A0Q(itemInfo);
    }

    public final void A1L(AbstractC03604m abstractC03604m) {
        AbstractC03604m abstractC03604m2 = this.A02;
        if (abstractC03604m2 != null && abstractC03604m != abstractC03604m2 && abstractC03604m2.A0F()) {
            this.A02.A09();
        }
        this.A02 = abstractC03604m;
        this.A02.A0D(this.A03, this);
    }

    public void A1M(E9 e10) {
    }

    public final void A1N(E9 e10) {
        this.A07 = true;
    }

    public final void A1O(E9 e10) {
        A11(View.MeasureSpec.makeMeasureSpec(e10.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(e10.getHeight(), 1073741824));
    }

    public final void A1P(E9 e10) {
        if (e10 == null) {
            this.A03 = null;
            this.A01 = null;
            this.A0C = 0;
            this.A0A = 0;
        } else {
            this.A03 = e10;
            this.A01 = e10.A01;
            this.A0C = e10.getWidth();
            this.A0A = e10.getHeight();
        }
        this.A0D = 1073741824;
        this.A0B = 1073741824;
    }

    public void A1Q(E9 e10, int i10, int i11) {
    }

    public void A1R(E9 e10, int i10, int i11) {
    }

    public void A1S(E9 e10, int i10, int i11, int i12) {
    }

    public void A1T(E9 e10, int i10, int i11, Object obj) {
    }

    public final void A1U(E9 e10, C03554h c03554h) {
        this.A07 = false;
        A20(e10, c03554h);
    }

    public final void A1V(boolean z10) {
        this.A06 = z10;
    }

    public final boolean A1W() {
        int iA0W = A0W();
        for (int i10 = 0; i10 < iA0W; i10++) {
            ViewGroup.LayoutParams layoutParams = A0t(i10).getLayoutParams();
            int childCount = layoutParams.width;
            if (childCount < 0) {
                int childCount2 = layoutParams.height;
                if (childCount2 < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A1X() {
        E9 e10 = this.A03;
        return e10 != null && e10.A0B;
    }

    public final boolean A1Y() {
        return this.A0E;
    }

    public final boolean A1Z(int i10, Bundle bundle) {
        return A0Q(this.A03.A0r, this.A03.A0s, i10, bundle);
    }

    public final boolean A1a(View view, int i10, int i11, C03494a c03494a) {
        return (!view.isLayoutRequested() && this.A0F && A0O(view.getWidth(), i10, c03494a.width) && A0O(view.getHeight(), i11, c03494a.height)) ? false : true;
    }

    public final boolean A1b(View view, int i10, Bundle bundle) {
        return A0R(this.A03.A0r, this.A03.A0s, view, i10, bundle);
    }

    public boolean A1c(C03494a c03494a) {
        return c03494a != null;
    }

    public final boolean A1d(E9 e10, View view, Rect rect, boolean z10) {
        return A1e(e10, view, rect, z10, false);
    }

    public final boolean A1e(E9 e10, View view, Rect rect, boolean z10, boolean z11) {
        int[] scrollAmount = A0U(view, rect);
        int i10 = scrollAmount[0];
        int i11 = scrollAmount[1];
        if ((z11 && !A0S(e10, i10, i11)) || (i10 == 0 && i11 == 0)) {
            return false;
        }
        if (z10) {
            e10.scrollBy(i10, i11);
        } else {
            e10.A1f(i10, i11);
        }
        return true;
    }

    public final boolean A1f(E9 e10, C03624o c03624o, View view, View view2) {
        return A0T(e10, view, view2);
    }

    public final boolean A1g(E9 e10, ArrayList<View> views, int i10, int i11) {
        return false;
    }

    public int A1h(int i10, C03554h c03554h, C03624o c03624o) {
        return 0;
    }

    public int A1i(int i10, C03554h c03554h, C03624o c03624o) {
        return 0;
    }

    public int A1j(C03624o c03624o) {
        return 0;
    }

    public int A1k(C03624o c03624o) {
        return 0;
    }

    public int A1l(C03624o c03624o) {
        return 0;
    }

    public int A1m(C03624o c03624o) {
        return 0;
    }

    public int A1n(C03624o c03624o) {
        return 0;
    }

    public int A1o(C03624o c03624o) {
        return 0;
    }

    public Parcelable A1p() {
        return null;
    }

    @Nullable
    public View A1q(int i10) {
        int iA0W = A0W();
        for (int i11 = 0; i11 < iA0W; i11++) {
            View child = A0t(i11);
            AbstractC03654r abstractC03654rA0F = E9.A0F(child);
            if (abstractC03654rA0F != null) {
                int childCount = abstractC03654rA0F.A0I();
                if (childCount == i10 && !abstractC03654rA0F.A0h() && (this.A03.A0s.A07() || !abstractC03654rA0F.A0c())) {
                    return child;
                }
            }
        }
        return null;
    }

    @Nullable
    public View A1r(View view, int i10, C03554h c03554h, C03624o c03624o) {
        return null;
    }

    public void A1t(int i10) {
    }

    public void A1u(int i10, int i11, C03624o c03624o, C4X c4x) {
    }

    public void A1v(int i10, C4X c4x) {
    }

    public void A1w(Parcelable parcelable) {
    }

    public void A1x(AccessibilityEvent accessibilityEvent) {
        A0K(this.A03.A0r, this.A03.A0s, accessibilityEvent);
    }

    public void A1y(C03554h c03554h, C03624o c03624o) {
        Log.e(A07(129, 12, 19), A07(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 67, 101));
    }

    public void A1z(C03624o c03624o) {
    }

    @CallSuper
    public void A20(E9 e10, C03554h c03554h) {
    }

    public void A21(E9 e10, C03624o c03624o, int i10) {
        Log.e(A07(129, 12, 19), A07(208, 68, 14));
    }

    public void A22(String str) {
        E9 e10 = this.A03;
        if (e10 != null) {
            e10.A1q(str);
        }
    }

    public boolean A23() {
        return false;
    }

    public boolean A24() {
        return false;
    }

    public boolean A25() {
        return false;
    }

    public boolean A26() {
        return false;
    }
}
