package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(19)
public final class C0788Mm extends LinearLayout {
    public static byte[] A0A;
    public static String[] A0B = {"knq4crm7fvqQP", "POuWJNR6FFtqsTvB6KeDXgsqVDDrfXB5", "10LYd3PkBnL3JTlwXO74lkb8laVhyfxM", "yGvyB2PsIdOlgSHN7xWAdIyeKrkcUuSJ", "30OsfDGqNeLBXhmKwxFpv8WuoKRgKdOB", "v4mwmIuaROl", "LuFvPWZsJ2RrZ", "py7QobRXpH9AZVstdVJJOkEIejHuBaN9"};
    public static final int A0C;
    public static final int A0D;
    public static final Uri A0E;
    public static final View.OnTouchListener A0F;

    @Nullable
    public ImageView A00;
    public ImageView A01;

    @Nullable
    public ImageView A02;
    public ImageView A03;
    public InterfaceC0787Ml A04;
    public C0794Ms A05;
    public String A06;
    public boolean A07;
    public final WebView A08;
    public final InterfaceC0797Mv A09;

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 39);
            String[] strArr = A0B;
            if (strArr[3].charAt(13) == strArr[1].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "2vQcPj1ELj1bu";
            strArr2[0] = "7aOELiI6quiDs";
            bArrCopyOfRange[i13] = b10;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{80, 115, 113, 121, Field.NUMWORDS, Field.AUTONUMOUT, Field.IMPORT, 43, 61, Field.FILLIN, 14, 19, 22, 0, 19, 5, 14, Field.EQ, 36, Field.GLOSSARY, 97, Field.GLOSSARY, 32, Field.AUTONUMLGL, Field.DATA, Field.IMPORT, 36, 97, Field.QUOTE, Field.MACROBUTTON, Field.DDEAUTO, Field.AUTONUM, Field.GOTOBUTTON, 36, Field.MACROBUTTON, 5, 6, 11, 17, 16, Field.GREETINGLINE, 6, 8, 5, 10, 15, 18, 29, 23, 1, Field.NUMCHARS, 26, 23, Field.ADDRESSBLOCK, 26, 29, 7, 22, 29, 7, Field.ADDRESSBLOCK, 18, 16, 7, 26, Field.NUMCHARS, 29, Field.ADDRESSBLOCK, Field.PAGEREF, 58, Field.AUTONUM, 36, Field.NUMWORDS, 23, 21, 86, 25, 22, Field.NUMCHARS, 10, 23, 17, Field.NUMCHARS, 86, Field.NUMWORDS, 16, 10, 23, 21, 29, 80, 76, 76, Field.NOTEREF, 2, 23, 23, Field.AUTOTEXT, Field.AUTOTEXT, Field.AUTOTEXT, 22, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.LISTNUM, Field.CONTROL, Field.CONTROL, Field.FORMDROPDOWN, 22, Field.HTMLCONTROL, Field.CONTROL, Field.DOCPROPERTY};
    }

    static {
        A07();
        A0C = Color.rgb(224, 224, 224);
        A0E = KT.A00(A05(90, 23, 31));
        A0F = new ViewOnTouchListenerC0782Mg();
        A0D = Color.argb(34, 0, 0, 0);
    }

    public C0788Mm(C1059Xc c1059Xc, WebView webView) {
        super(c1059Xc);
        this.A09 = new C0948Sr(this);
        this.A08 = webView;
        this.A07 = IL.A06(c1059Xc);
        A08(c1059Xc);
    }

    private void A08(C1059Xc c1059Xc) {
        float density = 50.0f * getResources().getDisplayMetrics().density;
        int i10 = (int) density;
        LL.A0M(this, -1);
        setGravity(16);
        this.A01 = new ImageView(c1059Xc);
        this.A01.setContentDescription(A05(4, 5, ShapeTypes.VERTICAL_SCROLL));
        ViewGroup.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(i10, i10);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(LU.A01(LT.BROWSER_CLOSE));
        this.A01.setOnTouchListener(A0F);
        this.A01.setOnClickListener(new ViewOnClickListenerC0783Mh(this));
        addView(this.A01, closeButtonParams);
        if (this.A07) {
            this.A00 = new ImageView(c1059Xc);
            this.A00.setEnabled(false);
            this.A00.setAlpha(0.3f);
            this.A00.setContentDescription(A05(0, 4, 53));
            ViewGroup.LayoutParams closeButtonParams2 = new LinearLayout.LayoutParams(i10, i10);
            this.A00.setScaleType(ImageView.ScaleType.CENTER);
            this.A00.setImageBitmap(LU.A01(LT.BACK_ARROW));
            this.A00.setOnTouchListener(A0F);
            this.A00.setOnClickListener(new ViewOnClickListenerC0784Mi(this));
            addView(this.A00, closeButtonParams2);
        }
        this.A05 = new C0794Ms(c1059Xc);
        LinearLayout.LayoutParams closeButtonParams3 = new LinearLayout.LayoutParams(0, -2);
        float density2 = this.A07 ? 0.5f : 1.0f;
        closeButtonParams3.weight = density2;
        this.A05.setGravity(17);
        addView(this.A05, closeButtonParams3);
        if (this.A07) {
            this.A02 = new ImageView(c1059Xc);
            this.A02.setEnabled(false);
            this.A02.setAlpha(0.3f);
            this.A02.setContentDescription(A05(9, 7, 70));
            ViewGroup.LayoutParams closeButtonParams4 = new LinearLayout.LayoutParams(i10, i10);
            this.A02.setScaleType(ImageView.ScaleType.CENTER);
            this.A02.setImageBitmap(LU.A02(LT.BACK_ARROW));
            this.A02.setOnTouchListener(A0F);
            this.A02.setOnClickListener(new ViewOnClickListenerC0785Mj(this));
            addView(this.A02, closeButtonParams4);
        }
        this.A03 = new ImageView(c1059Xc);
        ViewGroup.LayoutParams nativeButtonParams = new LinearLayout.LayoutParams(i10, i10);
        this.A03.setContentDescription(A05(16, 19, 102));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(A0F);
        this.A03.setOnClickListener(new ViewOnClickListenerC0786Mk(this, c1059Xc));
        addView(this.A03, nativeButtonParams);
        setupDefaultNativeBrowser(c1059Xc);
    }

    public InterfaceC0797Mv getBrowserNavigationListener() {
        return this.A09;
    }

    public void setListener(InterfaceC0787Ml interfaceC0787Ml) {
        this.A04 = interfaceC0787Ml;
    }

    public void setTitle(String str) {
        this.A05.setTitle(str);
    }

    public void setUrl(String str) {
        this.A06 = str;
        if (TextUtils.isEmpty(str) || A05(35, 11, 67).equals(str)) {
            this.A05.setSubtitle(null);
            this.A03.setEnabled(false);
            this.A03.setColorFilter(new PorterDuffColorFilter(A0C, PorterDuff.Mode.SRC_IN));
        } else {
            this.A05.setSubtitle(str);
            this.A03.setEnabled(true);
            this.A03.setColorFilter((ColorFilter) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0071  */
    private void setupDefaultNativeBrowser(C1059Xc c1059Xc) {
        Bitmap bitmapA01;
        List<ResolveInfo> listQueryIntentActivities = c1059Xc.getPackageManager().queryIntentActivities(new Intent(A05(46, 26, 84), A0E), 65536);
        if (listQueryIntentActivities.size() == 0) {
            this.A03.setVisibility(8);
            bitmapA01 = null;
        } else if (listQueryIntentActivities.size() == 1) {
            if (A05(72, 18, 95).equals(listQueryIntentActivities.get(0).activityInfo.packageName)) {
                LT lt = LT.BROWSER_LAUNCH_CHROME;
                if (A0B[5].length() == 31) {
                    throw new RuntimeException();
                }
                String[] strArr = A0B;
                strArr[6] = "ER9o4D5KfsgKq";
                strArr[0] = "PVCMoHz4n3Ffn";
                bitmapA01 = LU.A01(lt);
            } else {
                bitmapA01 = LU.A01(LT.BROWSER_LAUNCH_NATIVE);
            }
        } else {
            bitmapA01 = LU.A01(LT.BROWSER_LAUNCH_NATIVE);
        }
        this.A03.setImageBitmap(bitmapA01);
    }
}
