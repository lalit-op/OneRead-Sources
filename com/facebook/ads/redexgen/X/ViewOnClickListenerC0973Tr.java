package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0973Tr implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, C7L {
    public static byte[] A02;
    public final C1059Xc A00;
    public final /* synthetic */ C0971Tp A01;

    static {
        A03();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{43, 14, 74, 9, 11, 4, 4, 5, 30, 74, 8, 15, 74, 9, 6, 3, 9, 1, 15, 14, 74, 8, 15, 12, 5, 24, 15, 74, 3, 30, 74, 3, 25, 74, Field.NUMCHARS, 3, 15, 29, 15, 14, Field.INCLUDETEXT, Field.SECTIONPAGES, 109, 104, 98, 106, 114, 33, 105, 96, 113, 113, 100, 111, 100, 101, 33, 117, 110, 110, 33, 103, 96, 114, 117, Field.GLOSSARY, 20, 16, 19, Field.FILLIN, Field.AUTONUM, 59, Field.IMPORT, 60, Field.EQ, Field.IMPORT, Field.NUMCHARS, Field.IMPORT, Field.ASK, Field.PAGEREF, 61, 32, Field.SYMBOL, 56, 25, 86, 2, 25, 3, 21, 30, 86, 18, 23, 2, 23, 86, 4, 19, 21, 25, 4, 18, 19, 18, Field.LISTNUM, 86, 6, 26, 19, 23, 5, 19, 86, 19, 24, 5, 3, 4, 19, 86, 2, 25, 3, 21, 30, 86, 19, 0, 19, 24, 2, 5, 86, 4, 19, 23, 21, 30, 86, 2, 30, 19, 86, 23, 18, 86, 32, 31, 19, 1, 86, 20, 15, 86, 4, 19, 2, 3, 4, 24, 31, 24, 17, 86, 16, 23, 26, 5, 19, 86, 31, 16, 86, 15, 25, 3, 86, 31, 24, 2, 19, 4, 21, 19, 6, 2, 86, 2, 30, 19, 86, 19, 0, 19, 24, 2, Field.HYPERLINK, 33, Field.FILLIN, 60, Field.GREETINGLINE, Field.INCLUDETEXT, Field.AUTOTEXTLIST};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            boolean zA08 = this.A01.A0f.A08();
            String strA00 = A00(66, 17, 105);
            if (!zA08) {
                Log.e(strA00, A00(83, ShapeTypes.ACCENT_BORDER_CALLOUT_2, 77));
            }
            int iA0F = IK.A0F(this.A01.A0c);
            if (iA0F >= 0 && this.A01.A0f.A03() < iA0F) {
                if (this.A01.A0f.A07()) {
                    Log.e(strA00, A00(41, 25, 58));
                    return;
                } else {
                    Log.e(strA00, A00(0, 41, 81));
                    return;
                }
            }
            if (this.A01.A0f.A09(this.A01.A0c)) {
                if (this.A01.A0a != null) {
                    this.A01.A0a.A0N(A01());
                }
            } else {
                if (!IK.A1B(this.A01.A0c)) {
                    A05(A01());
                    return;
                }
                if (this.A01.A0a != null) {
                    this.A01.A0a.A0Q(A01());
                }
                Kj.A00(new DialogInterfaceOnClickListenerC0697Iu(this), new DialogInterfaceOnClickListenerC0698Iv(this), ActivityUtils.A00());
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }

    public ViewOnClickListenerC0973Tr(C0971Tp c0971Tp, C1059Xc c1059Xc) {
        this.A01 = c0971Tp;
        this.A00 = c1059Xc;
    }

    public /* synthetic */ ViewOnClickListenerC0973Tr(C0971Tp c0971Tp, C1059Xc c1059Xc, U0 u0) {
        this(c0971Tp, c1059Xc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01() {
        Map<String, String> mapA05 = new NA().A03(this.A01.A0R).A02(this.A01.A0f).A05();
        if (this.A01.A0I != null) {
            mapA05.put(A00(201, 3, 11), String.valueOf(this.A01.A0I.A04()));
        }
        if (this.A01.A0W) {
            mapA05.put(A00(198, 3, ShapeTypes.ACCENT_BORDER_CALLOUT_3), String.valueOf(this.A01.A0W));
        }
        return mapA05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(Map<String, String> extraData) {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0M(extraData);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C7L
    public final C1059Xc A5d() {
        return this.A00;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A01.A04 == null || this.A01.A0L == null) {
            return false;
        }
        this.A01.A0L.setBounds(0, 0, this.A01.A04.getWidth(), this.A01.A04.getHeight());
        this.A01.A0L.A0D(!this.A01.A0L.A0E());
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A01.A0f.A06(this.A01.A0c, motionEvent, this.A01.A04, view);
        return this.A01.A02 != null && this.A01.A02.onTouch(view, motionEvent);
    }
}
