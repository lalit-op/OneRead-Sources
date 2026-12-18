package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Op, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0842Op extends FrameLayout {
    public static final int A08 = (int) (Kk.A02 * 16.0f);
    public AA A00;

    @Nullable
    public PB A01;

    @Nullable
    public AnonymousClass75 A02;
    public C0714Jn A03;
    public C04036g A04;
    public C6G A05;
    public final C1059Xc A06;
    public final C0685Ii A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(InterfaceC0677Ia interfaceC0677Ia, String str, Map<String, String> map) {
        A02();
        this.A02 = new AnonymousClass75(this.A06, interfaceC0677Ia, this.A00, str, map);
        if (IK.A1R(this.A06)) {
            this.A01 = new PB(this.A06, interfaceC0677Ia, this.A00, str, map);
        } else {
            this.A01 = null;
        }
    }

    public C0842Op(C1059Xc c1059Xc, C0685Ii c0685Ii) {
        super(c1059Xc);
        this.A07 = c0685Ii;
        this.A06 = c1059Xc;
        setUpView(c1059Xc);
    }

    public final void A01() {
        this.A00.A0e(true, 10);
    }

    public final void A02() {
        PB pb2 = this.A01;
        if (pb2 != null) {
            pb2.A0A();
            this.A01 = null;
        }
        AnonymousClass75 anonymousClass75 = this.A02;
        if (anonymousClass75 != null) {
            anonymousClass75.A0g();
            this.A02 = null;
        }
    }

    public final void A03(C8V c8v) {
        this.A00.getEventBus().A05(c8v);
    }

    public final void A05(PK pk) {
        this.A00.A0b(pk, 13);
    }

    public final boolean A06() {
        return this.A00.A0k();
    }

    public RA getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C1059Xc c1059Xc) {
        this.A00.A0X();
        this.A04 = new C04036g(c1059Xc);
        this.A00.A0c(this.A04);
        this.A03 = new C0714Jn(c1059Xc, this.A07);
        this.A00.A0c(new C04096o(c1059Xc));
        this.A00.A0c(this.A03);
        this.A05 = new C6G(c1059Xc, true, this.A07);
        this.A00.A0c(this.A05);
        this.A00.A0c(new C0717Jq(this.A05, PX.A03, true, true));
        if (!this.A00.A0g() && !IK.A2A(c1059Xc)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        int i10 = A08;
        layoutParams.setMargins(i10, i10, i10, i10);
        this.A03.setLayoutParams(layoutParams);
        this.A00.addView(this.A03);
    }

    private void setUpVideo(C1059Xc c1059Xc) {
        this.A00 = new AA(c1059Xc);
        this.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        LL.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC0841Oo(this));
    }

    private void setUpView(C1059Xc c1059Xc) {
        setUpVideo(c1059Xc);
        setUpPlugins(c1059Xc);
    }

    public void setVideoURI(String str) {
        this.A00.setVideoURI(str);
    }

    public void setVolume(float f10) {
        this.A00.setVolume(f10);
        this.A03.A09();
    }
}
