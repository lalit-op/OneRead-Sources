package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class II {
    public static byte[] A06;
    public Messenger A00;
    public boolean A01 = false;
    public final ServiceConnection A02 = new IH(this);
    public final C1059Xc A03;
    public final String A04;
    public final String A05;

    static {
        A06();
    }

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{-35, -50, -33, -50, -38, -20, -50, -37, -20, -30, -30, -42, -47, -18, -33, -16, -33, -21, -3, -18, -16, -19, -14, -19, -31, -19, -22, -3, -12, -29, -16, -15, -25, -19, -20, 6, -9, 8, -9, 3, 21, 8, -5, 7, 11, -5, 9, 10, 21, -1, -6, -67, -50, -48, -40, -50, -44, -46, -100, -48, -36, -38, -35, -36, -37, -46, -37, -31, -115, -37, -36, -31, -115, -45, -36, -30, -37, -47, -115, -36, -33, -115, -38, -42, -32, -32, -42, -37, -44, -115, -35, -46, -33, -38, -42, -32, -32, -42, -36, -37, -32, -12, 22, 19, 7, 9, 23, 23, 13, 18, 11, -60, 22, 9, 21, 25, 9, 23, 24, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -15, -32, -27, -31, -22, -33, -31, -22, -31, -16, -13, -21, -18, -25, -86, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -49, -31, -18, -14, -27, -33, -31, Field.SECTIONPAGES, 78, 76, 13, Field.FILESIZE, 64, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.SECTION, 78, 78, 74, 13, 74, 64, Field.FORMDROPDOWN, 64, 77, 64, 21, Field.NUMCHARS, 15, 11, 34, 13, 24, 21, 16, 13, 32, 21, Field.NUMWORDS, 26};
    }

    public II(C1059Xc c1059Xc, String str, String str2) {
        this.A03 = c1059Xc;
        this.A05 = str;
        this.A04 = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle A00() {
        Bundle bundle = new Bundle();
        bundle.putInt(A05(13, 22, 60), 1);
        bundle.putString(A05(0, 13, 43), this.A04);
        bundle.putString(A05(35, 16, 84), this.A05);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(int i10, C04357t c04357t) {
        this.A03.A07().A9C(A05(189, 14, 74), i10, c04357t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(int i10, C04357t c04357t) {
        c04357t.A03(1);
        this.A03.A07().A9D(A05(189, 14, 74), i10, c04357t);
    }

    public final void A0C() {
        A08(C04347s.A1s, new C04357t(A05(101, 18, 66), this.A05));
        Intent intent = new Intent();
        intent.setClassName(A05(ShapeTypes.ACTION_BUTTON_DOCUMENT, 19, ShapeTypes.ELLIPSE_RIBBON_2), A05(ShapeTypes.WEDGE_ELLIPSE_CALLOUT, 51, 26));
        try {
            if (!this.A03.bindService(intent, this.A02, 1)) {
                A08(C04347s.A1o, new C04357t(A05(51, 50, 11)));
                this.A03.unbindService(this.A02);
            }
        } catch (Exception e4) {
            A07(C04347s.A1n, new C04357t(e4));
        }
    }
}
