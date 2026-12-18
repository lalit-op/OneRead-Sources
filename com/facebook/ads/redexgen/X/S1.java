package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.common.api.a;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class S1 extends N0 {
    public static byte[] A01;
    public final /* synthetic */ OM A00;

    static {
        A04();
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, Field.USERADDRESS, 18, 5, 10, Field.USERADDRESS, 13, 0, 24, 4, 19, Field.USERADDRESS, 2, 14, 15, 21, 4, 15, 21, Field.USERADDRESS, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, Field.IMPORT, Field.NUMWORDS, 12, 3, Field.IMPORT, 4, 9, 17, 13, 26, Field.IMPORT, 11, 7, 6, Field.NUMCHARS, 13, 6, Field.NUMCHARS, Field.IMPORT, 31, 1, 12, Field.NUMCHARS, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int dynamicWebViewWidth = getDynamicWebViewWidth();
        int dynamicWebViewHeight = getDynamicWebViewHeight();
        if (dynamicWebViewWidth <= 0 || dynamicWebViewHeight <= 0) {
            super.onMeasure(i10, i11);
            return;
        }
        float f10 = dynamicWebViewWidth / dynamicWebViewHeight;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        boolean z10 = mode != 1073741824;
        boolean z11 = mode2 != 1073741824;
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int width2 = viewGroup.getWidth();
            height = a.d.API_PRIORITY_OTHER;
            width = width2 != 0 ? viewGroup.getWidth() : a.d.API_PRIORITY_OTHER;
            if (viewGroup.getHeight() != 0) {
                height = viewGroup.getHeight();
            }
        }
        int iA01 = A01(dynamicWebViewWidth, width, i10);
        int iA02 = A01(dynamicWebViewHeight, height, i11);
        if ((z11 || z10) && Math.abs((iA01 / iA02) - f10) > 1.0E-7d) {
            boolean z12 = false;
            if (z11) {
                iA02 = (int) (iA01 / f10);
                z12 = true;
            }
            if (!z12 && z10) {
                iA01 = (int) (iA02 * f10);
            }
        }
        setMeasuredDimension(iA01, iA02);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(OM om, C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A00 = om;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A01(int i10, int i11, int i12) {
        int specSize = View.MeasureSpec.getMode(i12);
        int specMode = View.MeasureSpec.getSize(i12);
        if (specSize == Integer.MIN_VALUE) {
            int result = Math.min(i10, specMode);
            return Math.min(result, i11);
        }
        if (specSize == 0) {
            return Math.min(i10, i11);
        }
        if (specSize != 1073741824) {
            return i10;
        }
        return specMode;
    }

    @Override // com.facebook.ads.redexgen.X.N0
    public final WebChromeClient A0D() {
        return new OH(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.N0
    public final WebViewClient A0E() {
        return new OI(this.A00);
    }

    private int getDynamicWebViewHeight() {
        return this.A00.A09.A0N().optInt(A03(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        return this.A00.A09.A0N().optInt(A03(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A00.A02 != null) {
            this.A00.A02.ACm(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
