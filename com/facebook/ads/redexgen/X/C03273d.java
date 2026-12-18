package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03273d {
    public static byte[] A02;
    public static String[] A03 = {"IVmNZ4K5ijrEy03SUyZllrwYfGsSidsw", "uaVeZCSsPKZMiFLhWQ93bkOuh7Bkr", "fj8UDgC4HzdO2kuBNBPUB7GtanmKKm25", "SYZpn4btE2JdKC0jqJVDdFV7Ab7Ex928", "9XKyAy0QwW2RAbyuAC0HJ7gQU9o6NjRH", "LWQKQsADjd8kwxodkBq3bJfZv3R2tuNQ", "ttD9SROXIamLqNqjpH0jHeP07ZacbL3Q", "0sQtHWJTsFmoyuVwvJXQHcjInEg1c"};
    public static final C3Z A04;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int A00 = -1;
    public final AccessibilityNodeInfo A01;

    public static String A08(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.RIBBON_2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A02 = new byte[]{107, 103, Field.LISTNUM, Field.SECTION, 58, Field.AUTONUMLGL, Field.DDEAUTO, 108, 97, 123, 96, 106, 125, Field.FORMCHECKBOX, 96, Field.GREETINGLINE, 111, 124, 107, 96, 122, Field.AUTONUMOUT, Field.DDEAUTO, 43, 48, 114, 127, 101, 126, 116, 99, Field.AUTOTEXTLIST, 126, Field.INCLUDEPICTURE, 115, 98, 117, 117, 126, 42, 48, Field.AUTONUMOUT, Field.GLOSSARY, 108, 103, 106, 108, 100, 110, 109, 99, 106, Field.AUTONUMLGL, Field.GLOSSARY, 56, Field.QUOTE, 96, 107, 102, 96, 104, 102, 103, Field.SYMBOL, Field.QUOTE, 59, 32, 99, 108, 97, 115, 115, 78, 97, 109, 101, 58, 32, Field.GOTOBUTTON, 41, 106, 101, 96, 106, 98, 104, 107, 101, 108, Field.MACROBUTTON, 41, Field.HYPERLINK, Field.INCLUDEPICTURE, 0, 12, 13, 23, 6, 13, 23, Field.FILLIN, 6, 16, 0, 17, 10, 19, 23, 10, 12, 13, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, Field.EQ, 42, 111, 100, 107, 104, 102, 111, 110, 48, 42, 64, Field.HTMLCONTROL, 29, 20, 24, 14, 8, 26, 25, 23, 30, Field.SECTION, Field.HTMLCONTROL, Field.AUTONUMOUT, Field.GLOSSARY, 105, 96, 108, 122, 124, 106, 107, Field.AUTONUMLGL, Field.GLOSSARY, 60, Field.FILLIN, 107, 104, 105, 96, Field.INCLUDETEXT, 107, 110, 100, 108, 102, 101, 107, 98, 61, Field.FILLIN, 36, Field.BARCODE, 111, 126, 124, 116, 126, 120, 122, Field.ADDIN, 126, 114, 122, Field.PAGEREF, Field.BARCODE, 7, Field.NUMCHARS, 76, Field.ADDRESSBLOCK, Field.AUTOTEXT, Field.AUTOTEXT, Field.MERGESEQ, Field.FORMDROPDOWN, 78, Field.HYPERLINK, 6, Field.NUMCHARS, 22, 13, Field.GREETINGLINE, 78, Field.SHAPE, Field.SECTIONPAGES, Field.SECTION, Field.SECTION, 76, Field.AUTOTEXT, Field.SECTION, Field.NOTEREF, 23, 13, 29, 6, Field.DOCPROPERTY, Field.INCLUDEPICTURE, 74, Field.INCLUDEPICTURE, Field.FILESIZE, 82, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.NUMCHARS, 6, 80, Field.MERGESEQ, 31, 14, 19, 31, Field.ADDIN, Field.MERGESEQ, 127, 100, Field.GOTOBUTTON, Field.DDE, 33, Field.MACROBUTTON, 13, 32, 126, 100, 33, Field.QUOTE, Field.AUTONUMOUT, 41, Field.GLOSSARY, Field.DDEAUTO, Field.BARCODE, 33, Field.QUOTE, Field.QUOTE, Field.PAGEREF, Field.MACROBUTTON, Field.MACROBUTTON, 41, 34, 41, 44, 41, Field.AUTONUMOUT, Field.SYMBOL, Field.BARCODE, Field.ASK, Field.GLOSSARY, Field.QUOTE, Field.AUTONUMLGL, Field.MACROBUTTON, 109, 111, 120, 101, 99, 98, 115, 111, 96, 105, 109, 126, 115, 109, 111, 111, 105, 127, 127, 101, 110, 101, 96, 101, 120, 117, 115, 106, 99, 111, 121, 127, 32, 34, Field.AUTONUMLGL, Field.DATA, Field.DDEAUTO, Field.GLOSSARY, Field.USERADDRESS, 34, Field.DDE, 36, 32, Field.MACROBUTTON, Field.USERADDRESS, Field.FILLIN, Field.DDEAUTO, 34, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.MACROBUTTON, Field.EQ, Field.ASK, 59, 61, 60, Field.DDE, Field.EQ, Field.USERADDRESS, Field.IMPORT, Field.MACROBUTTON, 32, Field.DDE, 33, Field.IMPORT, Field.USERADDRESS, Field.IMPORT, Field.EQ, Field.ASK, 59, 61, 60, 25, Field.NUMWORDS, 12, 17, 23, 22, 7, Field.NUMWORDS, 20, 17, Field.NUMWORDS, 19, Field.FILESIZE, Field.FORMCHECKBOX, 80, 77, Field.MERGESEQ, 74, Field.HTMLCONTROL, Field.FORMCHECKBOX, Field.MERGESEQ, Field.ADVANCE, Field.ADDRESSBLOCK, 107, 105, 126, 99, 101, 100, 117, 105, 127, 126, 8, 10, 29, 0, 6, 7, 22, 15, 6, 10, Field.NUMCHARS, 26, Field.BARCODE, 61, 42, Field.IMPORT, Field.EQ, 48, 33, Field.GOTOBUTTON, Field.EQ, 48, Field.SYMBOL, 33, 61, Field.GOTOBUTTON, Field.IMPORT, 61, Field.AUTONUMLGL, Field.LISTNUM, Field.HYPERLINK, Field.AUTOTEXT, 82, Field.ADVANCE, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.DOCPROPERTY, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.INCLUDETEXT, Field.LISTNUM, Field.AUTOTEXT, Field.INCLUDETEXT, 86, Field.ADVANCE, 77, Field.GREETINGLINE, 86, Field.GREETINGLINE, Field.DOCPROPERTY, Field.AUTOTEXT, Field.INCLUDETEXT, Field.BIDIOUTLINE, Field.TOA, Field.LISTNUM, Field.DOCPROPERTY, 78, Field.CONTROL, Field.LISTNUM, Field.TOA, 82, Field.AUTOTEXT, Field.SECTIONPAGES, 78, 76, Field.HTMLCONTROL, Field.FORMTEXT, 64, Field.SECTION, 80, Field.SECTION, 74, Field.CONTROL, Field.HTMLCONTROL, 80, Field.FORMCHECKBOX, Field.HTMLCONTROL, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 80, 74, Field.INCLUDEPICTURE, 74, Field.SECTIONPAGES, 74, Field.SECTION, Field.HTMLCONTROL, 34, 32, Field.IMPORT, 42, 44, Field.DDE, 60, Field.MACROBUTTON, 34, 48, Field.IMPORT, Field.ASK, 21, 23, 0, 29, Field.NUMWORDS, 26, 11, 4, 6, 17, 2, 29, Field.NUMWORDS, 1, 7, 11, 21, 0, 11, 25, Field.NUMWORDS, 2, 17, 25, 17, 26, 0, 11, 19, 6, 21, 26, 1, 24, 21, 6, 29, 0, 13, Field.DDE, Field.GLOSSARY, 56, Field.PAGEREF, Field.QUOTE, 34, Field.MACROBUTTON, 60, Field.USERADDRESS, 41, 58, Field.PAGEREF, Field.QUOTE, Field.SYMBOL, Field.BARCODE, Field.MACROBUTTON, 36, 56, 33, 32, Field.MACROBUTTON, 41, 32, 41, 33, 41, 34, 56, 14, 12, Field.NUMWORDS, 6, 0, 1, 16, Field.NUMCHARS, 12, 29, 0, 3, 3, 16, 13, 14, 12, 4, 24, 14, 29, 11, 4, 6, 17, 12, 10, 11, 26, 22, 6, 23, 10, 9, 9, 26, 3, 10, 23, 18, 4, 23, 1, 34, 32, Field.IMPORT, 42, 44, Field.DDE, 60, 48, Field.ASK, Field.GLOSSARY, Field.ASK, 32, Field.IMPORT, Field.AUTONUMOUT, Field.AUTONUM, 33, 60, 58, 59, 42, Field.ASK, 48, 33, 42, Field.ASK, 48, Field.SYMBOL, 48, Field.AUTONUM, 33, 60, 58, 59, 24, 26, 13, 16, 22, 23, 6, 12, 23, 18, 23, 22, 14, 23, Field.CONTROL};
    }

    static {
        A09();
        if (Build.VERSION.SDK_INT >= 24) {
            A04 = new C0P() { // from class: com.facebook.ads.redexgen.X.05
            };
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            A04 = new C0P();
            return;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            A04 = new C0Z();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            A04 = new C02490b();
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            A04 = new C02781f();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            A04 = new C3Y();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            A04 = new EF();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A04 = new C1094Yl();
        } else {
            A04 = new C3Z();
        }
    }

    public C03273d(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.A01 = accessibilityNodeInfo;
    }

    private final int A00() {
        return this.A01.getActions();
    }

    public static C03273d A01(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C03273d(accessibilityNodeInfo);
    }

    private final CharSequence A02() {
        return this.A01.getClassName();
    }

    private final CharSequence A03() {
        return this.A01.getContentDescription();
    }

    private final CharSequence A04() {
        return this.A01.getPackageName();
    }

    private final CharSequence A05() {
        return this.A01.getText();
    }

    private final String A06() {
        return A04.A02(this.A01);
    }

    public static String A07(int i10) {
        if (i10 == 1) {
            return A08(367, 12, 50);
        }
        if (i10 != 2) {
            switch (i10) {
                case 4:
                    return A08(577, 13, 24);
                case 8:
                    return A08(312, 22, 9);
                case 16:
                    return A08(334, 12, 35);
                case 32:
                    return A08(379, 17, 5);
                case 64:
                    return A08(236, 26, 27);
                case 128:
                    String[] strArr = A03;
                    if (strArr[2].charAt(30) == strArr[6].charAt(30)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A03;
                    strArr2[0] = "Wsn1vJkw9zMZ1dCIcpdhA48NRIlsHibC";
                    strArr2[3] = "yyZsxnBpb3hGEtLyBJQzoNk7OwP5So5E";
                    return A08(262, 32, 87);
                case 256:
                    return A08(396, 35, 96);
                case 512:
                    return A08(467, 39, 47);
                case 1024:
                    return A08(431, 24, ShapeTypes.ACCENT_BORDER_CALLOUT_3);
                case 2048:
                    return A08(506, 28, 23);
                case 4096:
                    return A08(556, 21, 62);
                case 8192:
                    return A08(534, 22, 52);
                case 16384:
                    return A08(346, 11, ShapeTypes.VERTICAL_SCROLL);
                case Variant.VT_RESERVED /* 32768 */:
                    return A08(455, 12, 24);
                case 65536:
                    return A08(357, 10, 81);
                case 131072:
                    return A08(590, 20, 14);
                default:
                    return A08(610, 14, 34);
            }
        }
        return A08(294, 18, 26);
    }

    private final void A0A(Rect rect) {
        this.A01.getBoundsInParent(rect);
    }

    private final void A0B(Rect rect) {
        this.A01.getBoundsInScreen(rect);
    }

    private final boolean A0C() {
        return this.A01.isCheckable();
    }

    private final boolean A0D() {
        return this.A01.isChecked();
    }

    private final boolean A0E() {
        return this.A01.isClickable();
    }

    private final boolean A0F() {
        return this.A01.isEnabled();
    }

    private final boolean A0G() {
        return this.A01.isFocusable();
    }

    private final boolean A0H() {
        return this.A01.isFocused();
    }

    private final boolean A0I() {
        return this.A01.isLongClickable();
    }

    private final boolean A0J() {
        return this.A01.isPassword();
    }

    private final boolean A0K() {
        return this.A01.isScrollable();
    }

    private final boolean A0L() {
        return this.A01.isSelected();
    }

    public final AccessibilityNodeInfo A0M() {
        return this.A01;
    }

    public final void A0N(int i10) {
        this.A01.addAction(i10);
    }

    public final void A0O(CharSequence charSequence) {
        this.A01.setClassName(charSequence);
    }

    public final void A0P(Object obj) {
        A04.A03(this.A01, ((C03243a) obj).A00);
    }

    public final void A0Q(Object obj) {
        A04.A04(this.A01, ((C03253b) obj).A00);
    }

    public final void A0R(boolean z10) {
        this.A01.setScrollable(z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C03273d c03273d = (C03273d) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A01;
        if (accessibilityNodeInfo == null) {
            if (c03273d.A01 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c03273d.A01)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.A01;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        A0A(rect);
        sb2.append(A08(5, 18, ShapeTypes.WEDGE_RECT_CALLOUT) + rect);
        A0B(rect);
        sb2.append(A08(23, 18, 107) + rect);
        sb2.append(A08(ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, 15, 100));
        sb2.append(A04());
        sb2.append(A08(65, 13, ShapeTypes.RIBBON_2));
        sb2.append(A02());
        sb2.append(A08(218, 8, 16));
        sb2.append(A05());
        sb2.append(A08(91, 22, 24));
        sb2.append(A03());
        sb2.append(A08(226, 10, 63));
        sb2.append(A06());
        sb2.append(A08(41, 13, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        sb2.append(A0C());
        sb2.append(A08(54, 11, ShapeTypes.CLOUD_CALLOUT));
        sb2.append(A0D());
        sb2.append(A08(ShapeTypes.ELLIPSE_RIBBON, 13, 0));
        sb2.append(A0G());
        sb2.append(A08(ShapeTypes.FLOW_CHART_DOCUMENT, 11, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        sb2.append(A0H());
        sb2.append(A08(206, 12, 93));
        sb2.append(A0L());
        sb2.append(A08(78, 13, ShapeTypes.ACCENT_BORDER_CALLOUT_1));
        sb2.append(A0E());
        sb2.append(A08(148, 17, ShapeTypes.ELLIPSE_RIBBON));
        sb2.append(A0I());
        sb2.append(A08(ShapeTypes.BORDER_CALLOUT_3, 11, ShapeTypes.BORDER_CALLOUT_3));
        sb2.append(A0F());
        sb2.append(A08(ShapeTypes.MATH_EQUAL, 12, 71));
        sb2.append(A0J());
        sb2.append(A08(192, 14, 86) + A0K());
        sb2.append(A08(2, 3, 26));
        int action = A00();
        while (action != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(action);
            action &= iNumberOfTrailingZeros ^ (-1);
            sb2.append(A07(iNumberOfTrailingZeros));
            if (action != 0) {
                sb2.append(A08(0, 2, 60));
            }
        }
        sb2.append(A08(624, 1, ShapeTypes.BORDER_CALLOUT_3));
        return sb2.toString();
    }
}
