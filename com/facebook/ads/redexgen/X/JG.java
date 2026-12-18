package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(14)
public final class JG extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC0870Pr, Q5, InterfaceC0872Pt {
    public static byte[] A0N;
    public static String[] A0O = {"5i34yksohRV8hSvEB2dTOBGqhO", "V2RNkeamXobpzSRVkM4sjlG", "1HR", "8SLqGCa2wxiVkGjIaPVK9LXerY", "SSmTkZgpl4jZsKBndOsNgmbhAq5FKejN", "hgMiihLf1lx1lIiVFZ8jC", "euSTtDnbG06q2RqThlQcyR1Es6oMHQDw", "iHXqYQoKvaPWKvo"};
    public static final String A0P;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;

    @Nullable
    public Surface A07;
    public View A08;

    @Nullable
    public MediaController A09;
    public C1059Xc A0A;
    public PK A0B;

    @Nullable
    public C0873Pu A0C;
    public Q7 A0D;
    public Q7 A0E;

    @Nullable
    public Q8 A0F;

    @Nullable
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0N = new byte[]{86, 126, 126, 118, 125, 116, Field.EQ, 112, 125, 102, 112, 104, 98, Field.EQ, 101, 121, 99, 126, 102, Field.EQ, 112, 127, Field.EQ, 116, 105, 114, 116, 97, 101, 120, 126, 127, Field.EQ, 102, 120, 101, 121, Field.EQ, 98, 116, 101, Field.FORMDROPDOWN, 112, 114, 122, 118, 99, 126, 100, 127, 117, Field.DOCPROPERTY, 99, 112, 102, 112, 115, 125, 116, Field.EQ, 126, 127, Field.EQ, Field.SHAPE, 126, 100, 118, 112, 101, Field.EQ, 112, 115, 126, 103, 116, Field.BARCODE, Field.EQ, 98, 126, Field.EQ, 102, 116, Field.EQ, 98, 120, 125, 116, 127, 101, 125, 104, Field.EQ, 120, 118, 127, 126, 99, 116, Field.EQ, 120, 101, Field.BARCODE, 76, 100, 100, 108, 103, 110, 43, 106, 103, 124, 106, 114, 120, 43, 127, 99, 121, 100, 124, 43, 106, 101, 43, 110, 115, 104, 110, 123, 127, 98, 100, 101, 43, 124, 98, 127, 99, 43, 120, 110, 127, 77, 100, 121, 110, 108, 121, 100, 126, 101, 111, 43, 100, 101, 43, Field.FILESIZE, 100, 126, 108, 106, 127, 43, 106, 105, 100, 125, 110, Field.PAGEREF, 43, 120, 100, 43, 124, 110, 43, 120, 98, 103, 110, 101, 127, 103, 114, 43, 98, 108, 101, 100, 121, 110, 43, 98, 127, Field.PAGEREF, 33, 30, 19, 18, 24, Field.CONTROL, 4, 3, 22, 3, 18, Field.CONTROL, 20, 31, 22, 25, 16, 18, 19, Field.CONTROL, 3, 24, Field.CONTROL, Field.SHAPE, Field.ADDRESSBLOCK, 86, Field.ADDRESSBLOCK, 74, Field.ADDIN, Field.HTMLCONTROL};
        String[] strArr = A0O;
        if (strArr[4].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "4Rjqxy3w03hT2rk3wOaPN94qCv";
        strArr2[0] = "J56YrdEaTg6GnpCj3tljjm9xxp";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (IK.A1R(this.A0A) && this.A0D != Q7.A08) {
            long currentPosition = getCurrentPosition();
            long currentPosition2 = getCurrentPosition();
            long jCurrentTimeMillis = System.currentTimeMillis();
            float volume = getVolume();
            Q8 q10 = this.A0F;
            if (q10 != null) {
                q10.AB3(currentPosition, currentPosition2, jCurrentTimeMillis, volume);
            }
        }
    }

    static {
        A07();
        A0P = JG.class.getSimpleName();
    }

    public JG(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c1059Xc;
    }

    public JG(C1059Xc c1059Xc, AttributeSet attributeSet) {
        super(c1059Xc, attributeSet);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c1059Xc;
    }

    public JG(C1059Xc c1059Xc, AttributeSet attributeSet, int i10) {
        super(c1059Xc, attributeSet, i10);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c1059Xc;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    private void A04() {
        this.A0C = new C0873Pu(this.A0A);
        this.A0C.A0H(this);
        this.A0C.A0G(this);
        this.A0C.A0I(false);
        if (this.A0J && !this.A0I) {
            Activity activityA0D = this.A0A.A0D();
            if (A0O[5].length() != 21) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[4] = "kOzpobq3cn2ENPvO1dz11rE9gYrdsM2t";
            strArr[6] = "XeC6T5eSgweGxN3AGx0qK1AhpVQau6BW";
            if (activityA0D != null) {
                this.A09 = new MediaController(activityA0D);
                MediaController mediaController = this.A09;
                View view = this.A08;
                if (view == null) {
                    view = this;
                }
                mediaController.setAnchorView(view);
                this.A09.setMediaPlayer(new C0878Pz(this));
                this.A09.setEnabled(true);
            } else {
                this.A09 = null;
            }
        }
        String str = this.A0G;
        String[] strArr2 = A0O;
        if (strArr2[4].charAt(4) != strArr2[6].charAt(4)) {
            A0O[1] = "7OzxCvlMe7OewOex";
            if (str != null) {
                if (str.length() != 0 || this.A0K) {
                }
            }
            setVideoState(Q7.A08);
            if (isAvailable()) {
                onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
            }
        }
        String[] strArr3 = A0O;
        strArr3[4] = "NXAVCVHzJxAz58YH1UEgH4PHy83Kp8aQ";
        strArr3[6] = "f1ODdwAOeVqSGvJpvEMDUKedn4FgojKu";
        if (str != null) {
            if (str.length() != 0) {
            }
        }
        setVideoState(Q7.A08);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
        this.A0C.A0F(this.A0A.A01(), this.A06);
        setVideoState(Q7.A08);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    private void A05() {
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu == null) {
            return;
        }
        C0871Ps c0871PsA08 = c0873Pu.A08();
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "yniwio37QFCiL85s5GWvJngxgc";
        strArr2[0] = "95HbvmBBNGyB2bovEph22CE4vZ";
        if (c0871PsA08 != null) {
            A08(c0871PsA08.A01, c0871PsA08.A00);
        }
    }

    private void A06() {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
        }
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu != null) {
            c0873Pu.A09();
            if (A0O[5].length() != 21) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[3] = "he0jjWxzFB8qDestWT3k7cDZmQ";
            strArr[0] = "YQusGxI3ZRGEiRLtvLIlZ3cCdg";
            this.A0C = null;
        }
        this.A09 = null;
        this.A0M = false;
        setVideoState(Q7.A04);
    }

    private void A08(int i10, int i11) {
        if (i10 != this.A03 || i11 != this.A02) {
            this.A03 = i10;
            this.A02 = i11;
            if (this.A03 != 0 && this.A02 != 0) {
                requestLayout();
            }
        }
    }

    public static boolean A09() {
        return C0873Pu.A03();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void A87() {
        if (!this.A0H) {
            ADO(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8I() {
        C0873Pu c0873Pu = this.A0C;
        return c0873Pu != null && c0873Pu.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8J() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8q() {
        return this.A0L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0870Pr
    public final void AC4(String str, Exception exc) {
        this.A0A.A0E().A9o(str);
        this.A0A.A0E().A2w(1);
        setVideoState(Q7.A03);
        this.A0A.A07().A9C(A03(219, 7, ShapeTypes.ELLIPSE_RIBBON), C04347s.A1N, new C04357t(exc));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0870Pr
    public final void AC5(boolean z10, int i10) {
        if (this.A0C == null) {
            return;
        }
        if (i10 == 1) {
            setVideoState(Q7.A04);
            return;
        }
        if (i10 == 2) {
            A05();
            int i11 = this.A01;
            if (A0O[1].length() == 30) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[2] = "9yr";
            strArr[7] = "mKFyaVoRgsxwFz3";
            if (i11 < 0) {
                return;
            }
            int i12 = this.A01;
            this.A01 = -1;
            Q8 q10 = this.A0F;
            if (q10 == null) {
                return;
            }
            int currentPosition = getCurrentPosition();
            String[] strArr2 = A0O;
            String str = strArr2[3];
            String str2 = strArr2[0];
            int length = str.length();
            int seekFrom = str2.length();
            if (length != seekFrom) {
                q10.ACV(i12, currentPosition);
                return;
            } else {
                A0O[5] = "bt2gfLOq6VYcjgDmYUS3R";
                q10.ACV(i12, currentPosition);
                return;
            }
        }
        if (i10 == 3) {
            A05();
            this.A04 = System.currentTimeMillis();
            setRequestedVolume(this.A00);
            long j10 = this.A05;
            if (j10 > 0 && j10 < this.A0C.A07()) {
                this.A0C.A0D(this.A05);
                this.A05 = 0L;
            }
            if (this.A0C.A06() != 0 && !z10 && this.A0M) {
                setVideoState(Q7.A05);
                return;
            }
            if (z10 || this.A0D == Q7.A06) {
                return;
            }
            setVideoState(Q7.A07);
            Q7 q11 = this.A0E;
            String[] strArr3 = A0O;
            if (strArr3[4].charAt(4) != strArr3[6].charAt(4)) {
                String[] strArr4 = A0O;
                strArr4[3] = "QOwsd8cFgtBxhwq2W5mYjt9JcX";
                strArr4[0] = "NiYGjjh9hUScPgNoOA1xOqSddN";
                if (q11 != Q7.A0A) {
                    return;
                }
            } else if (q11 != Q7.A0A) {
                return;
            }
            AFM(this.A0B, 8);
            Q7 q12 = Q7.A04;
            String[] strArr5 = A0O;
            if (strArr5[3].length() == strArr5[0].length()) {
                A0O[5] = "yetXNvPdXumqVjXfCpilY";
                this.A0E = q12;
                return;
            }
        } else {
            if (i10 != 4) {
                return;
            }
            if (z10) {
                setVideoState(Q7.A06);
            }
            C0873Pu c0873Pu = this.A0C;
            if (A0O[5].length() == 21) {
                A0O[5] = "KLjUXng8f5n9djrrPXv2F";
                if (c0873Pu != null) {
                    c0873Pu.A0I(false);
                    if (!z10) {
                        this.A0C.A0A();
                    }
                }
                this.A0M = false;
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0872Pt
    public final void AD9(int i10, int i11, int i12, float f10) {
        A08(i10, i11);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void ADO(boolean z10, int i10) {
        this.A0A.A0E().A2s(i10);
        this.A0E = Q7.A05;
        this.A0L = z10;
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu != null) {
            c0873Pu.A0I(false);
        } else {
            setVideoState(Q7.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFH(int i10) {
        this.A0A.A0E().A9p(i10);
        setVideoState(Q7.A09);
        AFT(5);
        this.A05 = 0L;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFM(PK pk, int i10) {
        this.A0A.A0E().A33(i10);
        this.A0L = false;
        this.A0E = Q7.A0A;
        this.A0B = pk;
        if (this.A0C == null) {
            setup(this.A06);
        } else {
            if (this.A0D != Q7.A07 && this.A0D != Q7.A05 && this.A0D != Q7.A06) {
                return;
            }
            this.A0C.A0I(true);
            setVideoState(Q7.A0A);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFT(int i10) {
        this.A0A.A0E().A35(i10);
        this.A0E = Q7.A04;
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu != null) {
            c0873Pu.A0B();
            this.A0C.A09();
            this.A0C = null;
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getCurrentPosition() {
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu != null) {
            return (int) c0873Pu.A06();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getDuration() {
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu == null) {
            return 0;
        }
        return (int) c0873Pu.A07();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public PK getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public Q7 getState() {
        return this.A0D;
    }

    public Q7 getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (IK.A22(getContext()) && !isHardwareAccelerated()) {
            setVideoState(Q7.A03);
            AFT(8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
        }
        this.A07 = new Surface(surfaceTexture);
        C0873Pu c0873Pu = this.A0C;
        if (c0873Pu == null) {
            return;
        }
        c0873Pu.A0E(this.A07);
        if (this.A0D == Q7.A05 && !this.A0L) {
            AFM(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
            C0873Pu c0873Pu = this.A0C;
            if (c0873Pu != null) {
                c0873Pu.A0E(null);
            }
        }
        if (this.A0D == Q7.A05) {
            return true;
        }
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[5] = "TScQzo9LVHiM3saFvXTgi";
        ADO(false, 5);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.A0C == null) {
            return;
        }
        MediaController mediaController = this.A09;
        if (mediaController != null && mediaController.isShowing()) {
            return;
        }
        if (!z10) {
            if (this.A0D != Q7.A05) {
                A87();
            }
        } else {
            if (this.A0D != Q7.A05 || this.A0L) {
                return;
            }
            AFM(this.A0B, 9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void seekTo(int i10) {
        if (this.A0C != null) {
            this.A01 = getCurrentPosition();
            this.A0C.A0D(i10);
            return;
        }
        long j10 = i10;
        String[] strArr = A0O;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0O[5] = "kfjJwAtkK1UY2s6fcoM3d";
        this.A05 = j10;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[1] = "HF5JdwiOlRNKOfaOH";
        if (!zIsDebugBuild) {
            return;
        }
        Log.w(A0P, A03(0, 102, 85));
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setBackgroundPlaybackEnabled(boolean z10) {
        this.A0H = z10;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setControlsAnchorView(View view) {
        this.A08 = view;
        view.setOnTouchListener(new Q1(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
            return;
        }
        if (!AdInternalSettings.isDebugBuild()) {
            return;
        }
        String str = A0P;
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[4] = "adR4uJi1AjYNmamYU7fKdN8LPQzpuqJY";
        strArr2[6] = "LCKmfGi2Ka9VnYBnqFwdGZK0MZJmec2m";
        Log.w(str, A03(102, 94, 79));
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setFullScreen(boolean z10) {
        this.A0J = z10;
        if (z10 && !this.A0I) {
            setOnTouchListener(new Q0(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setRequestedVolume(float f10) {
        this.A00 = f10;
        if (this.A0C != null && this.A0D != Q7.A08 && this.A0D != Q7.A04) {
            this.A0C.A0C(f10);
        }
    }

    public void setTestMode(boolean z10) {
        this.A0K = z10;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoMPD(@Nullable String str) {
        this.A0G = str;
    }

    private void setVideoState(Q7 q10) {
        if (q10 != this.A0D) {
            if (this.A0A.A04().A8f()) {
                String str = A03(196, 23, 51) + q10;
            }
            this.A0D = q10;
            if (this.A0D == Q7.A0A) {
                this.A0M = true;
            }
            Q8 q11 = this.A0F;
            if (q11 != null) {
                q11.ADB(q10);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoStateChangeListener(@Nullable Q8 q10) {
        this.A0F = q10;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setup(Uri uri) {
        this.A0A.A0E().A2v();
        if (this.A0C != null) {
            A06();
        }
        this.A06 = uri;
        setSurfaceTextureListener(this);
        A04();
    }
}
