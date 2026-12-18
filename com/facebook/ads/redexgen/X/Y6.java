package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.DefaultMediaViewVideoRenderer;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.AdComponentView;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewParentApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y6 extends C5K implements MediaViewApi, Repairable, C7L {
    public static byte[] A0E;
    public static String[] A0F = {"5egxRyJvv3hsImr6xVPVZGZzS", "S92E58UIdGCmPOb4LYA51SRur0tU5vPU", "gB2LJBWgacco1yi3dwEv6yCRJyLib4yq", "IRYDxixZynQ1VjnPzR0JfxvjieAE", "Yx6PPUM30uHFy3rHO75LIsUaVykI", "YSQgGTlHzzB", "fqdcFq1cD4m6uZ0nLvDLKOa7nCA9CaYH", "MqJIv4BM2hfR6AMSoGkEEGT8SPZgcE8o"};
    public static final String A0G;
    public View A00;
    public View A01;
    public ImageView A02;
    public MediaView A03;

    @Nullable
    public MediaViewListener A04;
    public MediaViewVideoRenderer A05;
    public AdComponentViewParentApi A06;
    public C1059Xc A07;
    public AnonymousClass19 A08;
    public N7 A09;

    @Nullable
    public C04628v A0A;

    @Nullable
    public C0848Ov A0B;
    public boolean A0C;
    public boolean A0D;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0E = new byte[]{56, 26, 9, 20, 14, 8, 30, 23, Field.HTMLCONTROL, 9, 30, 21, 31, 30, 9, 30, 9, Field.HTMLCONTROL, 22, 14, 8, 15, Field.HTMLCONTROL, 25, 30, Field.HTMLCONTROL, 8, 30, 15, Field.HTMLCONTROL, 25, 30, 29, 20, 9, 30, Field.HTMLCONTROL, 21, 26, 15, 18, 13, 30, 58, 31, Field.DOCPROPERTY, 26, 30, 29, 41, 56, Field.AUTONUMLGL, Field.SYMBOL, Field.GOTOBUTTON, Field.BARCODE, Field.SYMBOL, 18, Field.SYMBOL, Field.DATA, 43, Field.MACROBUTTON, Field.DDEAUTO, Field.IMPORT, 64, 100, 104, 110, 108, 41, 123, 108, 103, 109, 108, 123, 108, 123, 41, 100, 124, 122, 125, 41, 107, 108, 41, 122, 108, 125, 41, 107, 108, 111, 102, 123, 108, 41, 103, 104, 125, 96, 127, 108, Field.NOTEREF, 109, Field.FILLIN, 96, Field.INCLUDETEXT, Field.NOTEREF, 78, 76, 9, Field.HTMLCONTROL, 76, Field.FORMCHECKBOX, 77, 76, Field.HTMLCONTROL, 76, Field.HTMLCONTROL, 9, Field.INCLUDETEXT, Field.BIDIOUTLINE, Field.LISTNUM, Field.ADDRESSBLOCK, 9, Field.MERGESEQ, 76, 9, Field.LISTNUM, 76, Field.ADDRESSBLOCK, 9, Field.MERGESEQ, 76, Field.AUTOTEXT, Field.FORMTEXT, Field.HTMLCONTROL, 76, 9, Field.FORMCHECKBOX, Field.NOTEREF, Field.ADDRESSBLOCK, 64, Field.SHAPE, 76, 107, Field.NOTEREF, Field.FORMCHECKBOX, Field.FORMCHECKBOX, 76, Field.HTMLCONTROL, 104, 77, 7, 18, Field.AUTONUMLGL, Field.DDE, 58, Field.IMPORT, Field.GOTOBUTTON, Field.BARCODE, 123, 13, Field.GOTOBUTTON, Field.USERADDRESS, 44, 123, 56, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.DATA, Field.GLOSSARY, 41, Field.DDEAUTO, 56, Field.GLOSSARY, Field.AUTONUMOUT, 41, 123, 43, 58, 41, 58, Field.AUTONUM, Field.DATA, 123, Field.GLOSSARY, 34, 43, Field.USERADDRESS, 117, 1, Field.DDEAUTO, 59, Field.ASK, Field.SYMBOL, 42, 111, 14, 43, 111, 6, 44, 32, 33, 111, Field.ASK, 60, 111, 33, 58, Field.QUOTE, Field.QUOTE, 97, 11, Field.AUTONUMOUT, Field.SYMBOL, 56, Field.GOTOBUTTON, 125, Field.GLOSSARY, 56, Field.MACROBUTTON, Field.SYMBOL, 56, Field.GLOSSARY, 56, Field.GLOSSARY, 125, 48, Field.DATA, Field.DDEAUTO, 41, 125, Field.BARCODE, 56, 125, Field.DDEAUTO, 56, 41, 125, Field.BARCODE, 56, 59, Field.GOTOBUTTON, Field.GLOSSARY, 56, 125, Field.MACROBUTTON, 60, 41, Field.AUTONUMOUT, 43, 56, Field.NUMCHARS, Field.SYMBOL, 115, 26, 11, 18, 96, 108, 110, Field.DDE, 101, 98, 96, 102, 97, 108, 108, 104, Field.DDE, 98, 103, 112, Field.DDE, 109, 98, 119, 106, 117, 102, Field.DDE, 96, 111, 106, 96, 104, 102, 103, 117, 106, 103, 102, 108, 86, 113, 111, Field.USERADDRESS};
    }

    static {
        A08();
        A0G = MediaView.class.getSimpleName();
    }

    private void A05() {
        C04628v c04628v = this.A0A;
        if (c04628v != null) {
            c04628v.setVisibility(8);
            C3E.A0A(this.A0A.getDynamicWebViewController().A0O(), new ColorDrawable(0));
            this.A03.removeView(this.A0A);
            this.A0A = null;
        }
    }

    private void A06() {
        if (!this.A0D) {
            View view = this.A01;
            String[] strArr = A0F;
            if (strArr[4].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[5] = "HiqmuX4YAHl";
            strArr2[0] = "JtgDxExoVYEb5OmxUIRsQ7gjV";
            if (view != null) {
                LL.A0J(this.A08);
            }
            float f10 = Kk.A02;
            float density = 4.0f * f10;
            int hPadding = Math.round(density);
            float density2 = 12.0f * f10;
            int vPadding = Math.round(density2);
            this.A08.setChildSpacing(hPadding);
            this.A08.setPadding(0, vPadding, 0, vPadding);
            this.A08.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A01 = this.A08;
            this.A03.addView(this.A01, layoutParams);
            return;
        }
        throw new IllegalStateException(A04(0, 46, 84));
    }

    private void A07() {
        EnumC0739Kp.A04(this.A03, EnumC0739Kp.A0A);
        EnumC0739Kp.A04(this.A09, EnumC0739Kp.A0A);
        EnumC0739Kp.A04(this.A05, EnumC0739Kp.A0A);
        EnumC0739Kp.A04(this.A01, EnumC0739Kp.A0A);
    }

    private final void A09(View view, ViewGroup.LayoutParams layoutParams) {
        A01(false);
        this.A03.addView(view, layoutParams);
        A01(true);
    }

    private void A0A(View view, C0971Tp c0971Tp) {
        C0848Ov c0848Ov = this.A0B;
        if (c0848Ov != null) {
            MediaView mediaView = this.A03;
            String[] strArr = A0F;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[6] = "tYahJlzELN2bWoIKGOvNb4V2q4om3tal";
            strArr2[2] = "knO8IZUpKtredd0Q2IkvjJrJQGpJW1Qq";
            mediaView.removeView(c0848Ov);
        }
        if (!c0971Tp.A1d()) {
            return;
        }
        String strA1C = c0971Tp.A1C();
        Context context = this.A03.getContext();
        String[] strArr3 = A0F;
        String str = strArr3[5];
        String mediationData = strArr3[0];
        if (str.length() != mediationData.length()) {
            String[] strArr4 = A0F;
            strArr4[4] = "LedcnhOkj71a4gNr9a9uwwPVwkpS";
            strArr4[3] = "bOPNktfa058vxRDYU7HJ2aiUk3a2";
            if (context == null) {
                return;
            }
        } else if (context == null) {
            return;
        }
        C0848Ov c0848OvA01 = C0847Ou.A01(this.A07, strA1C);
        if (A0F[7].charAt(21) != 'L') {
            A0F[1] = "IBU68ioTGuVBWJ1dkmCJ7UK76Osi7EVF";
            this.A0B = c0848OvA01;
            if (this.A0B == null) {
                return;
            }
        } else {
            this.A0B = c0848OvA01;
            if (this.A0B == null) {
                return;
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(5, view.getId());
        layoutParams.addRule(7, view.getId());
        layoutParams.addRule(6, view.getId());
        layoutParams.addRule(8, view.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(16, view.getId());
            layoutParams.addRule(17, view.getId());
        }
        A09(this.A0B, layoutParams);
        this.A06.bringChildToFront(this.A0B);
    }

    private void A0B(ImageView imageView) {
        if (!this.A0D) {
            ImageView imageView2 = this.A02;
            String[] strArr = A0F;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[6] = "9onWrVOda1qlu0pAvyXYf5LKITz29A5r";
            strArr2[2] = "G6pev0JETY7bhqmEZOziJsmCoQM1bBBX";
            if (imageView2 != null) {
                LL.A0J(imageView2);
            }
            imageView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A03.addView(imageView, layoutParams);
            imageView.setId(LL.A00());
            this.A02 = imageView;
            return;
        }
        throw new IllegalStateException(A04(106, 49, 6));
    }

    @TargetApi(21)
    private final void A0C(C1059Xc c1059Xc, AttributeSet attributeSet, int i10, int i11, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c1059Xc, attributeSet, i10, i11));
        A0H(new N7(c1059Xc, attributeSet, i10, i11));
        this.A08 = new AnonymousClass19(c1059Xc, attributeSet, i10);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c1059Xc, attributeSet, i10, i11));
        A07();
    }

    private final void A0D(C1059Xc c1059Xc, AttributeSet attributeSet, int i10, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c1059Xc, attributeSet, i10));
        A0H(new N7(c1059Xc, attributeSet, i10));
        this.A08 = new AnonymousClass19(c1059Xc, attributeSet, i10);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c1059Xc, attributeSet, i10));
        A07();
    }

    private final void A0E(C1059Xc c1059Xc, AttributeSet attributeSet, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c1059Xc, attributeSet));
        A0H(new N7(c1059Xc, attributeSet));
        this.A08 = new AnonymousClass19(c1059Xc, attributeSet);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c1059Xc, attributeSet));
        A07();
    }

    private final void A0F(C1059Xc c1059Xc, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c1059Xc));
        A0H(new N7(c1059Xc));
        this.A08 = new AnonymousClass19(c1059Xc);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c1059Xc));
        A07();
    }

    private void A0G(C0971Tp c0971Tp, boolean z10, C0701Iy c0701Iy) {
        AsyncTaskC0936Sf asyncTaskC0936SfA04 = new AsyncTaskC0936Sf(this.A02, this.A07).A04();
        if (z10) {
            asyncTaskC0936SfA04.A06(new YD(this, c0971Tp));
        }
        asyncTaskC0936SfA04.A07(c0701Iy.getUrl());
    }

    private void A0H(N7 n10) {
        if (!this.A0D) {
            N7 n11 = this.A09;
            if (n11 != null) {
                this.A03.removeView(n11);
            }
            n10.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A03.addView(n10, layoutParams);
            this.A09 = n10;
            return;
        }
        throw new IllegalStateException(A04(63, 43, 38));
    }

    private boolean A0I(NativeAd nativeAd) {
        List<NativeAd> carousel = ((C5S) nativeAd.getNativeAdApi()).A03();
        if (carousel == null) {
            return false;
        }
        Iterator<NativeAd> it = carousel.iterator();
        while (it.hasNext()) {
            if (it.next().getAdCoverImage() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0J(NativeAd nativeAd) {
        return Build.VERSION.SDK_INT >= 14 && !TextUtils.isEmpty(((C5S) nativeAd.getNativeAdApi()).A02());
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0366 A[PHI: r1
  0x0366: PHI (r1v14 android.view.View) = (r1v11 android.view.View), (r1v17 android.view.View) binds: [B:69:0x03b9, B:65:0x0364] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x03bc A[PHI: r1
  0x03bc: PHI (r1v12 android.view.View) = (r1v11 android.view.View), (r1v17 android.view.View) binds: [B:69:0x03b9, B:65:0x0364] A[DONT_GENERATE, DONT_INLINE]] */
    public final void A0L(NativeAd nativeAd) {
        View view;
        AbstractC1125Zt f10;
        C1059Xc adObjectContext = ((C0971Tp) nativeAd.getInternalNativeAd()).A11();
        adObjectContext.A0H(this);
        this.A07.A0G(adObjectContext);
        this.A07.A0F(adObjectContext.A0E());
        this.A0D = true;
        C0971Tp c0971TpA0L = C0971Tp.A0L(nativeAd.getInternalNativeAd());
        c0971TpA0L.A1Q(this.A03);
        this.A02.setVisibility(8);
        this.A02.setImageDrawable(null);
        if (c0971TpA0L.A0z() != null) {
            boolean zA0a = c0971TpA0L.A0z().A0a();
            if (A0F[7].charAt(21) == 'L') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[4] = "CvXrj9TTP1W52m7bIbynzmDbx8Ql";
            strArr[3] = "OGerX4RrBYJpkLXwbXTHIjvyoHPN";
            if (zA0a) {
                if (!TextUtils.isEmpty(c0971TpA0L.A0z().A0h().A0D().A08())) {
                    c0971TpA0L.A11().A0E().AFA(EnumC02500c.A06);
                } else {
                    c0971TpA0L.A11().A0E().AFA(EnumC02500c.A05);
                }
                A05();
                this.A09.setVisibility(8);
                this.A09.setImage(null, null);
                this.A05.setVisibility(8);
                this.A05.unsetNativeAd();
                ((C5R) this.A05.getMediaViewVideoRendererApi()).A03();
                View view2 = this.A01;
                if (view2 != null) {
                    view2.setVisibility(8);
                    View view3 = this.A01;
                    if (view3 instanceof C0800My) {
                        C0800My c0800My = (C0800My) view3;
                        if (A0F[1].charAt(24) != 't') {
                            String[] strArr2 = A0F;
                            strArr2[4] = "rVZQRbya12lyykx5Eq2uFJ3JGH4l";
                            strArr2[3] = "XRSLHysRpGcYp4QaXPRJ4K4uNDdg";
                            c0800My.A04();
                        } else {
                            c0800My.A04();
                        }
                    } else {
                        ((E9) view3).setAdapter(null);
                    }
                }
                A01(false);
                YB yb2 = new YB(this, c0971TpA0L, nativeAd);
                C1059Xc c1059Xc = this.A07;
                this.A0A = new C04628v(c1059Xc, c1059Xc.A09(), yb2, c0971TpA0L.A0z(), A04(261, 31, 44), 4, c0971TpA0L.A19());
                EnumC0739Kp.A04(this.A0A, EnumC0739Kp.A0A);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(13);
                this.A03.addView(this.A0A, layoutParams);
                C04628v c04628v = this.A0A;
                this.A00 = c04628v;
                bringChildToFront(c04628v);
                this.A0A.setVisibility(0);
                A0A(this.A0A, c0971TpA0L);
                A01(true);
                return;
            }
        }
        if (!A0I(nativeAd)) {
            if (A0J(nativeAd)) {
                c0971TpA0L.A11().A0E().AFA(EnumC02500c.A09);
                c0971TpA0L.A1b(this.A0C);
                this.A00 = this.A05.getMediaViewVideoRendererApi().getVideoView();
                A05();
                this.A09.setVisibility(8);
                this.A09.setImage(null, null);
                View view4 = this.A01;
                if (view4 != null) {
                    view4.setVisibility(8);
                    View view5 = this.A01;
                    if (view5 instanceof C0800My) {
                        ((C0800My) view5).A04();
                    } else {
                        ((E9) view5).setAdapter(null);
                    }
                }
                bringChildToFront(this.A05);
                this.A05.setNativeAd(nativeAd);
                ((C5R) this.A05.getMediaViewVideoRendererApi()).A04(nativeAd);
                this.A05.setVisibility(0);
                if (c0971TpA0L.getAdCoverImage() != null) {
                    new AsyncTaskC0936Sf(this.A03, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new Y9(this, c0971TpA0L)).A07(c0971TpA0L.getAdCoverImage().getUrl());
                }
                if (BuildConfigApi.isDebug()) {
                    Log.i(A0G, A04(292, 9, 44) + ((C5S) nativeAd.getNativeAdApi()).A02());
                }
                A0A(this.A05, c0971TpA0L);
                return;
            }
            if (nativeAd.getAdCoverImage() == null) {
                return;
            }
            c0971TpA0L.A11().A0E().AFA(EnumC02500c.A07);
            this.A00 = this.A09.getBodyImageView();
            A05();
            this.A05.setVisibility(8);
            this.A05.unsetNativeAd();
            ((C5R) this.A05.getMediaViewVideoRendererApi()).A03();
            View view6 = this.A01;
            if (view6 != null) {
                view6.setVisibility(8);
                String[] strArr3 = A0F;
                if (strArr3[6].charAt(12) != strArr3[2].charAt(12)) {
                    A0F[7] = "Dgm0JyWXySbfCdb16XoSe7MN32Vp1QVj";
                    view = this.A01;
                    if (view instanceof C0800My) {
                        ((C0800My) view).A04();
                    } else {
                        ((E9) view).setAdapter(null);
                    }
                } else {
                    String[] strArr4 = A0F;
                    strArr4[6] = "D0GPDFfrMR6XieFyYC2vHynCiCjpaNUA";
                    strArr4[2] = "H5HDOQyqBcm6nNekaOStoZQ6HlGjXfWv";
                    view = this.A01;
                    if (view instanceof C0800My) {
                        ((C0800My) view).A04();
                    } else {
                        ((E9) view).setAdapter(null);
                    }
                }
            }
            bringChildToFront(this.A09);
            this.A09.setVisibility(0);
            new AsyncTaskC0936Sf(this.A09, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new Y8(this, c0971TpA0L)).A07(c0971TpA0L.getAdCoverImage().getUrl());
            A0A(this.A09, c0971TpA0L);
            return;
        }
        c0971TpA0L.A11().A0E().AFA(EnumC02500c.A03);
        boolean z10 = c0971TpA0L.A17() == J1.A0B;
        if (!IK.A2B(this.A07) || z10) {
            this.A01 = this.A08;
            ((AnonymousClass19) this.A01).setCurrentPosition(0);
            ((AnonymousClass19) this.A01).setShowTextInCarousel(z10);
            if (!z10) {
                f10 = new F4((AnonymousClass19) this.A01, c0971TpA0L.A1H(), this.A07);
            } else {
                f10 = new F5(this.A07, (AnonymousClass19) this.A01, c0971TpA0L.A1H(), c0971TpA0L.A16());
            }
            f10.A0G(new YA(this, c0971TpA0L));
            ((E9) this.A01).setAdapter(f10);
        } else {
            A01(false);
            int width = this.A03.getWidth();
            for (ViewGroup viewGroup = (ViewGroup) this.A03.getParent(); width == 0 && viewGroup != null; viewGroup = (ViewGroup) viewGroup.getParent()) {
                width = viewGroup.getWidth();
            }
            LL.A0J(this.A01);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(13);
            this.A01 = new C0800My(this.A07);
            this.A03.addView(this.A01, layoutParams2);
            ((C0800My) this.A01).A05(c0971TpA0L, width);
            LL.A0K(this.A01);
            A01(true);
        }
        this.A00 = this.A01;
        A05();
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C5R) this.A05.getMediaViewVideoRendererApi()).A03();
        bringChildToFront(this.A01);
        this.A01.setVisibility(0);
        A0A(this.A01, c0971TpA0L);
    }

    public final void A0M(NativeAdBaseApi nativeAdBaseApi, boolean z10) {
        C1059Xc c1059XcA11 = ((C0971Tp) nativeAdBaseApi).A11();
        C1059Xc adObjectContext = this.A07;
        adObjectContext.A0G(c1059XcA11);
        c1059XcA11.A0H(this);
        this.A0D = true;
        C0971Tp c0971TpA0L = C0971Tp.A0L(nativeAdBaseApi);
        c0971TpA0L.A1P(this.A03);
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C5R) this.A05.getMediaViewVideoRendererApi()).A03();
        View view = this.A01;
        if (view != null) {
            view.setVisibility(8);
            View view2 = this.A01;
            if (view2 instanceof C0800My) {
                ((C0800My) view2).A04();
            } else {
                ((E9) view2).setAdapter(null);
            }
        }
        this.A02.setVisibility(0);
        bringChildToFront(this.A02);
        this.A00 = this.A02;
        C0701Iy adIcon = c0971TpA0L.getAdIcon();
        if (adIcon != null) {
            Bitmap bitmapA0M = c0971TpA0L.A10().A0M(adIcon.getUrl());
            if (bitmapA0M != null) {
                this.A02.setImageBitmap(bitmapA0M);
                if (z10) {
                    this.A03.post(new YE(this, c0971TpA0L));
                }
            } else {
                A0G(c0971TpA0L, z10, adIcon);
            }
        } else {
            InterfaceC0970To interfaceC0970ToA15 = c0971TpA0L.A15();
            AdErrorType adErrorType = AdErrorType.NATIVE_AD_IS_NOT_LOADED;
            c1059XcA11.A0E().A2b(c0971TpA0L.A0x(), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
            if (interfaceC0970ToA15 != null) {
                interfaceC0970ToA15.AAv(JA.A00(adErrorType));
            }
            Log.e(A04(46, 17, ShapeTypes.ACCENT_BORDER_CALLOUT_2), adErrorType.getDefaultErrorMessage());
            if (nativeAdBaseApi.isAdLoaded()) {
                C1059Xc adObjectContext2 = this.A07;
                adObjectContext2.A07().A9C(A04(258, 3, 84), C04347s.A0W, new C04357t(A04(192, 23, 96)));
            }
        }
        A0A(this.A02, c0971TpA0L);
    }

    public final boolean A0N() {
        View view = this.A01;
        return view != null && view.getVisibility() == 0;
    }

    @Override // com.facebook.ads.redexgen.X.C7L
    public final C1059Xc A5d() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void bringChildToFront(View view) {
        if (view == this.A01 || view == this.A05 || view == this.A09 || view == this.A02) {
            this.A06.bringChildToFront(view);
            C0848Ov c0848Ov = this.A0B;
            if (c0848Ov != null) {
                this.A06.bringChildToFront(c0848Ov);
            }
        }
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void destroy() {
        this.A05.pause(false);
        this.A05.getMediaViewVideoRendererApi().destroy();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final View getAdContentsView() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final int getMediaHeight() {
        if (this.A09.getVisibility() == 0) {
            return this.A09.getImageHeight();
        }
        if (this.A05.getVisibility() == 0) {
            return this.A05.getMediaViewVideoRendererApi().getVideoView().getHeight();
        }
        if (this.A03.getVisibility() == 0) {
            return this.A03.getHeight();
        }
        if (A0F[1].charAt(24) == 't') {
            throw new RuntimeException();
        }
        A0F[7] = "3C5Zne3gt6SFfa7y1AnuQltffgpI3Oh8";
        return 0;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final int getMediaWidth() {
        if (this.A09.getVisibility() == 0) {
            return this.A09.getImageWidth();
        }
        if (this.A05.getVisibility() == 0) {
            return this.A05.getMediaViewVideoRendererApi().getVideoView().getWidth();
        }
        if (this.A03.getVisibility() == 0) {
            return this.A03.getWidth();
        }
        String[] strArr = A0F;
        if (strArr[6].charAt(12) == strArr[2].charAt(12)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[5] = "pFreRfYdfw1";
        strArr2[0] = "pVUprXCJsnglf8IlGtX2XFBaJ";
        return 0;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaView mediaView) {
        Context context = adViewConstructorParams.getContext();
        if (context instanceof C1059Xc) {
            this.A07 = (C1059Xc) context;
        } else {
            this.A07 = C5M.A02(context);
        }
        this.A07.A0H(this);
        int initializationType = adViewConstructorParams.getInitializationType();
        if (initializationType == 0) {
            A0F(this.A07, mediaView);
        } else if (initializationType == 1) {
            A0E(this.A07, adViewConstructorParams.getAttributeSet(), mediaView);
        } else if (initializationType == 2) {
            A0D(this.A07, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr(), mediaView);
        } else if (initializationType == 3) {
            A0C(this.A07, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr(), adViewConstructorParams.getDefStyleRes(), mediaView);
        } else {
            throw new IllegalArgumentException(A04(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 37, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        }
        A01(true);
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewApi
    public final void onAttachedToView(AdComponentView adComponentView, AdComponentViewParentApi adComponentViewParentApi) {
        super.onAttachedToView(adComponentView, adComponentViewParentApi);
        this.A06 = adComponentViewParentApi;
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th2) {
        int currentHeight = this.A03.getWidth();
        int height = this.A03.getHeight();
        if (currentHeight > 0 && height > 0) {
            this.A03.repair(th2);
            this.A03.getLayoutParams().width = currentHeight;
            MediaView mediaView = this.A03;
            if (A0F[1].charAt(24) == 116) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[5] = "Mgb6bOJjyiN";
            strArr[0] = "MTEeDXbdwkPsq4eW7ABfM3WBi";
            mediaView.getLayoutParams().height = height;
            this.A03.setBackgroundColor(-3355444);
            return;
        }
        this.A03.repair(th2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setListener(MediaViewListener mediaViewListener) {
        this.A04 = mediaViewListener;
        if (mediaViewListener == null) {
            ((C5R) this.A05.getMediaViewVideoRendererApi()).A07(null);
        } else {
            ((C5R) this.A05.getMediaViewVideoRendererApi()).A07(new Y7(this, mediaViewListener));
        }
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setVideoRenderer(MediaViewVideoRenderer mediaViewVideoRenderer) {
        if (!this.A0D) {
            MediaViewVideoRenderer mediaViewVideoRenderer2 = this.A05;
            if (A0F[7].charAt(21) == 'L') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[6] = "ifAS5bhxfK6Gg4eu5Yemnhg9EBEfp9jT";
            strArr[2] = "R5YDbsM1msNnvJcIFydw3DY2O0brJ9d9";
            if (mediaViewVideoRenderer2 != null) {
                this.A03.removeView(mediaViewVideoRenderer2);
                this.A05.getMediaViewVideoRendererApi().destroy();
            }
            ((C5R) mediaViewVideoRenderer.getMediaViewVideoRendererApi()).A05(this.A07.A09());
            mediaViewVideoRenderer.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            ((Y6) this.A03.getMediaViewApi()).A09(mediaViewVideoRenderer, layoutParams);
            this.A05 = mediaViewVideoRenderer;
            this.A0C = !(this.A05 instanceof DefaultMediaViewVideoRenderer);
            mediaViewVideoRenderer.setId(LL.A00());
            return;
        }
        throw new IllegalStateException(A04(215, 43, ShapeTypes.ACCENT_BORDER_CALLOUT_1));
    }
}
