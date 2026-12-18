package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U1 extends C5K implements DefaultMediaViewVideoRendererApi {
    public static byte[] A0F;
    public static String[] A0G = {"mcYgxpLQMmIwsDd5yEmcOVEUvqtoI", "GHoJM0N9xHnxy27wJlEicj6316JJBG", "sAgmez8xlBVRjdgohc9cPNZKpCHjl", "UXd4O0RMEZeMz8rPKuZc9Jx8", "lkMSGOb1N9f2znZPpxO7v43dGPgWn", "ZJq7h5cFUWj9FCmvTSQNl6xA6rnC8", "yifDfgH7QVrqMR4w0vNHSMY9h4Ewh", "QZpfE8IVFABXRQwraZ"};
    public static final String A0H;
    public MediaViewVideoRenderer A00;
    public C1059Xc A01;

    @Nullable
    public InterfaceC0694Ir A02;

    @Nullable
    public AB A04;
    public C04036g A05;
    public C6Y A06;

    @DoNotStrip
    public Q9 A07;
    public QA A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final PG A0C = new U7(this);
    public final AtomicBoolean A0D = new AtomicBoolean(false);
    public final AtomicBoolean A0E = new AtomicBoolean(false);
    public J3 A03 = J3.A03;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.VERTICAL_SCROLL);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0F = new byte[]{7, 32, 56, Field.GLOSSARY, 34, Field.FILLIN, 42, 110, 60, 43, 32, 42, 43, 60, 43, 60, 110, Field.DDE, Field.ASK, Field.FILLIN, 34, 42, 110, Field.DDE, 33, 32, Field.DATA, Field.FILLIN, 41, 96, 14, Field.ASK, Field.FILLIN, 42, 34, 21, 42, Field.ASK, Field.AUTONUMOUT, 21, 42, Field.FILLIN, Field.ASK, 44, 99, 42, 48, 99, Field.DDE, Field.AUTONUM, Field.GLOSSARY, Field.GLOSSARY, 120, 99, Field.AUTONUM, Field.DDE, 34, 33, Field.GLOSSARY, Field.ASK, 99, Field.IMPORT, 44, 99, Field.PAGEREF, 42, Field.DDE, Field.FILLIN, 99, 42, Field.IMPORT, 109, 16, 43, 36, Field.FILLIN, 41, 32, 101, Field.EQ, 42, 101, Field.QUOTE, 44, 43, 33, 101, 8, 32, 33, 44, 36, 19, 44, 32, Field.GOTOBUTTON, 19, 44, 33, 32, 42, 101, Field.ASK, Field.DDE, 44, 41, 33, 107};
    }

    static {
        A0E();
        A0H = U1.class.getSimpleName();
    }

    private InterfaceC0696It A01(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        return new U6(this, mediaViewVideoRendererApi);
    }

    private InterfaceC0696It A02(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        InterfaceC0696It mediaViewVideoRendererChild = new U5(this, mediaViewVideoRendererApi);
        return mediaViewVideoRendererChild;
    }

    private Q9 A04() {
        return new U3(this);
    }

    private QA A05() {
        return new QA(this.A00, 50, true, new WeakReference(this.A07), this.A01);
    }

    private void A09() {
        AB ab2 = this.A04;
        if (ab2 != null) {
            PH ph2 = (PH) ab2.getVideoView();
            if (A0G[3].length() != 24) {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[2] = "uL1T6UePNJ7Kw1irCYcqiA1GlgiEZ";
            strArr[0] = "2BZHbySyGqLzqR4K5b7TQMpiAd64K";
            ph2.setViewImplInflationListener(this.A0C);
        }
    }

    private void A0A() {
        AB ab2 = this.A04;
        if (ab2 != null) {
            ab2.getVideoView().setOnTouchListener(new ViewOnTouchListenerC0693Iq(this));
        }
    }

    private void A0B() {
        AB ab2 = this.A04;
        if (ab2 != null) {
            PH ph2 = (PH) ab2.getVideoView();
            String[] strArr = A0G;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A0G[7] = "MUEPyY1MJMWvhU3XHu";
            ph2.setViewImplInflationListener(null);
        }
    }

    private void A0C() {
        if (this.A00.getVisibility() == 0 && this.A09) {
            MediaViewVideoRenderer mediaViewVideoRenderer = this.A00;
            String[] strArr = A0G;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[4] = "vtumVYeB8x7vkBeCNzRl37Vgwgf5m";
            strArr2[1] = "l5c2Nb35iHyego1JNAmcVzJY15xyfp";
            if (mediaViewVideoRenderer.hasWindowFocus()) {
                this.A08.A0U();
                return;
            }
        }
        AB ab2 = this.A04;
        if (ab2 != null && ab2.getState() == Q7.A05) {
            this.A0B = true;
        }
        this.A08.A0V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        this.A03 = J3.A03;
        A0B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    public void A0I(C0971Tp c0971Tp, @Nullable InterfaceC0694Ir interfaceC0694Ir) {
        String url;
        this.A0A = false;
        this.A0B = false;
        this.A02 = interfaceC0694Ir;
        A09();
        C04036g c04036g = this.A05;
        if (c0971Tp != null) {
            C0701Iy adCoverImage = c0971Tp.getAdCoverImage();
            String[] strArr = A0G;
            if (strArr[2].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            A0G[3] = "zpp3cHPhluFOPvL30kkcY8af";
            if (adCoverImage != null) {
                url = c0971Tp.getAdCoverImage().getUrl();
            } else {
                url = null;
            }
        } else {
            url = null;
        }
        c04036g.setImage(url, new U4(this));
        this.A03 = c0971Tp.A18();
        this.A06.setPlayAccessibilityLabel(c0971Tp.A1E());
        this.A06.setPauseAccessibilityLabel(c0971Tp.A1D());
        this.A08.A0U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(PK pk) {
        AB ab2 = this.A04;
        if (ab2 != null) {
            ab2.A0b(pk, 24);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.e(A0H, A06(30, 42, 60));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0K() {
        AB ab2 = this.A04;
        if (ab2 == null || ab2.getState() == Q7.A06) {
            return false;
        }
        return this.A03 == J3.A05 || this.A03 == J3.A03;
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void initialize(Context context, MediaViewVideoRenderer mediaViewVideoRenderer, MediaViewVideoRendererApi mediaViewVideoRendererApi, int i10) {
        InterfaceC0696It interfaceC0696ItA02;
        ((C5K) mediaViewVideoRendererApi.getAdComponentViewApi()).A00(this);
        if (i10 == 0) {
            interfaceC0696ItA02 = A02(mediaViewVideoRendererApi);
        } else if (i10 == 1) {
            interfaceC0696ItA02 = A01(mediaViewVideoRendererApi);
        } else {
            throw new IllegalArgumentException(A06(0, 30, 49));
        }
        ((C5R) mediaViewVideoRendererApi).A06(interfaceC0696ItA02);
        this.A01 = C5M.A02(context);
        this.A00 = mediaViewVideoRenderer;
        this.A05 = new C04036g(this.A01);
        this.A07 = A04();
        this.A08 = A05();
        float density = Kk.A02;
        int bigPadding = (int) (2.0f * density);
        int smallPadding = (int) (25.0f * density);
        this.A06 = new C6Y(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(12);
        this.A06.setPadding(bigPadding, smallPadding, smallPadding, bigPadding);
        this.A06.setLayoutParams(layoutParams);
        int bigPadding2 = 0;
        while (true) {
            int childCount = this.A00.getChildCount();
            if (A0G[3].length() == 24) {
                String[] strArr = A0G;
                strArr[2] = "oEzbzrDqpY4LpZuK9aeaZZijHYv0V";
                strArr[0] = "65U2aK7TrzSKlLOXQMMYyslcv3rZK";
                if (bigPadding2 >= childCount) {
                    break;
                }
                View childAt = this.A00.getChildAt(0);
                if (childAt instanceof AB) {
                    this.A04 = (AB) childAt;
                    break;
                }
                bigPadding2++;
            } else {
                throw new RuntimeException();
            }
        }
        AB ab2 = this.A04;
        if (ab2 == null) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0H, A06(72, 36, 58));
            }
        } else {
            ab2.A0c(this.A05);
            this.A04.A0c(this.A06);
        }
        this.A08.A0W(0);
        this.A08.A0X(250);
        interfaceC0696ItA02.AEx();
        String[] strArr2 = A0G;
        if (strArr2[4].length() != strArr2[1].length()) {
            String[] strArr3 = A0G;
            strArr3[4] = "NjD77g9sbns6FUonJskLzorZMVzfs";
            strArr3[1] = "sF6jyMJNRDvSJleY8k7g51skJQqlgl";
        } else {
            String[] strArr4 = A0G;
            strArr4[2] = "irNdkufru0tgAA9z3l7YlJhRv0dZK";
            strArr4[0] = "zN5wNlZvELtjdUjcESL7VUEU7ru13";
        }
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09 = true;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A09 = false;
        A0C();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void onPrepared() {
        this.A00.setOnTouchListener(new ViewOnTouchListenerC0692Ip(this));
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentView
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        A0C();
    }
}
