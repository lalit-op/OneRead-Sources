package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.redexgen.X.AbstractC0758Li;
import com.facebook.ads.redexgen.X.C02741b;
import com.facebook.ads.redexgen.X.C0685Ii;
import com.facebook.ads.redexgen.X.C0756Lg;
import com.facebook.ads.redexgen.X.C0808Ng;
import com.facebook.ads.redexgen.X.C0839Om;
import com.facebook.ads.redexgen.X.C1059Xc;
import com.facebook.ads.redexgen.X.C1L;
import com.facebook.ads.redexgen.X.C1V;
import com.facebook.ads.redexgen.X.InterfaceC0757Lh;
import com.facebook.ads.redexgen.X.InterfaceC0759Lj;
import com.facebook.ads.redexgen.X.Kk;
import com.facebook.ads.redexgen.X.LL;
import com.facebook.ads.redexgen.X.LT;
import com.facebook.ads.redexgen.X.M4;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC0764Lo;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC0931Sa;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC0758Li {
    public static byte[] A08;
    public static String[] A09 = {"elaUgpg", "xyZ5KhWZZkOCw26QnbyRE89VYXYHkT38", "j2Hg99bd5kkvFLrtwtqoGvtE7T", "FtK0h2Y990QReQxCoMrwn7Y", "09p430KvfvIa5D7TMMbG57be7BWhVuc0", "4K9Dg6G4rdQDm1ubILJxRl9GbBVTjarc", "MQsbPX4", "ODYsITK"};
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;

    @Nullable
    public C0756Lg A00;

    @Nullable
    public InterfaceC0757Lh A01;
    public boolean A02;
    public final RelativeLayout A03;
    public final C0685Ii A04;
    public final InterfaceC0759Lj A05;
    public final M4 A06;
    public final C0839Om A07;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-26, 15, 18, 22, 8, -61, -28, 7, 56, Field.MERGESEQ, 86, Field.DOCPROPERTY, Field.HYPERLINK, Field.LISTNUM, 6, Field.FILLIN, 74, 77, Field.NOTEREF, Field.NOTEREF, Field.FILESIZE, 59, 58, Field.MERGESEQ};
    }

    static {
        A03();
        A0A = (int) (Kk.A02 * 10.0f);
        A0E = (int) (Kk.A02 * 16.0f);
        int i10 = A0E;
        int i11 = A0A;
        A0C = i10 - i11;
        A0D = (i10 * 2) - i11;
        A0B = (int) (Kk.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C1059Xc c1059Xc, InterfaceC0759Lj interfaceC0759Lj, C0685Ii c0685Ii, @ToolbarActionView$ToolbarActionMode int i10) {
        super(c1059Xc);
        this.A02 = true;
        this.A05 = interfaceC0759Lj;
        this.A04 = c0685Ii;
        setGravity(16);
        this.A06 = new M4(c1059Xc, i10);
        this.A06.setContentDescription(A02(0, 8, 50));
        this.A06.setActionClickListener(new ViewOnClickListenerC0764Lo(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i11 = A0C;
        layoutParams.setMargins(i11, i11, A0D, i11);
        addView(this.A06, layoutParams);
        this.A03 = new RelativeLayout(c1059Xc);
        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(0, -2);
        containerParams.weight = 1.0f;
        this.A07 = new C0839Om(c1059Xc);
        LinearLayout.LayoutParams pageDetailsParams = new LinearLayout.LayoutParams(-2, -2);
        pageDetailsParams.gravity = 17;
        this.A07.setLayoutParams(pageDetailsParams);
        this.A03.addView(this.A07);
        addView(this.A03, containerParams);
    }

    public FullScreenAdToolbar(C1059Xc c1059Xc, InterfaceC0759Lj interfaceC0759Lj, C0685Ii c0685Ii, @ToolbarActionView$ToolbarActionMode int i10, int i11) {
        this(c1059Xc, interfaceC0759Lj, c0685Ii, i10);
        A07(c1059Xc, i11);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public final void A04(C1L c1l, boolean z10) {
        boolean z11 = this.A02;
        int iA04 = c1l.A04(z11);
        this.A07.A01(c1l.A0A(z11), iA04);
        this.A00.setIconColors(iA04);
        this.A00.setContentDescription(A02(8, 9, ShapeTypes.WEDGE_RECT_CALLOUT));
        this.A06.A02(c1l, z11, z10);
        if (z11) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            LL.A0S(this, gradientDrawable);
            LL.A0Q(this.A00, 0, -16777216, A0B);
            return;
        }
        LL.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public final boolean A05() {
        return this.A06.A03();
    }

    public final void A06(C1V c1v, String str, int i10) {
        this.A06.setInitialUnskippableSeconds(i10);
        C0756Lg c0756Lg = this.A00;
        if (c0756Lg != null) {
            c0756Lg.setAdDetails(c1v, str, this.A04, this.A05);
        }
    }

    public final void A07(C1059Xc c1059Xc, int i10) {
        C0756Lg c0756Lg = this.A00;
        if (c0756Lg != null) {
            LL.A0J(c0756Lg);
            this.A00.removeAllViews();
        }
        this.A00 = new C0756Lg(c1059Xc, i10);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i11 = A0E;
        layoutParams.setMargins(0, i11 / 2, i11 / 2, i11 / 2);
        addView(this.A00, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public View getDetailsContainer() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    @ToolbarActionView$ToolbarActionMode
    public int getToolbarActionMode() {
        return this.A06.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public int getToolbarHeight() {
        return AbstractC0758Li.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    @Nullable
    public InterfaceC0757Lh getToolbarListener() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setAdReportingVisible(boolean z10) {
        this.A00.setVisibility(z10 ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A07.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setCTAClickListener(ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa) {
        this.A07.setOnClickListener(C0808Ng.A03(viewOnClickListenerC0931Sa, A02(17, 7, 104)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setFullscreen(boolean z10) {
        this.A02 = z10;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setPageDetails(C1V c1v, String str, int i10, C02741b c02741b) {
        this.A06.setInitialUnskippableSeconds(i10);
        this.A07.setPageDetails(c1v);
        C0756Lg c0756Lg = this.A00;
        if (c0756Lg != null) {
            c0756Lg.setAdDetails(c1v, str, this.A04, this.A05);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setPageDetailsVisible(boolean z10) {
        this.A03.removeAllViews();
        if (z10) {
            RelativeLayout relativeLayout = this.A03;
            C0839Om c0839Om = this.A07;
            if (A09[4].charAt(4) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A09;
            strArr[2] = "uYrc95dj4mq6YR3RipRhNZPjST";
            strArr[3] = "ufyXPPKrvmASdIniU0CJIS9";
            relativeLayout.addView(c0839Om);
        }
        M4 m10 = this.A06;
        String[] strArr2 = A09;
        if (strArr2[2].length() == strArr2[3].length()) {
            m10.setToolbarMessageEnabled(!z10);
        } else {
            A09[1] = "RoBBOPMqmB8G6B1FErbRchWOJuWn3pgq";
            m10.setToolbarMessageEnabled(!z10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setProgress(float f10) {
        this.A06.setProgress(f10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setProgressClickListener(@Nullable View.OnClickListener onClickListener) {
        this.A06.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setProgressImage(@Nullable LT lt) {
        this.A06.setProgressImage(lt);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setProgressImmediate(float f10) {
        this.A06.setProgressImmediate(f10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setProgressSpinnerInvisible(boolean z10) {
        this.A06.setProgressSpinnerInvisible(z10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setToolbarActionMessage(String str) {
        this.A06.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setToolbarActionMode(@ToolbarActionView$ToolbarActionMode int i10) {
        this.A06.setToolbarActionMode(i10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0758Li
    public void setToolbarListener(@Nullable InterfaceC0757Lh interfaceC0757Lh) {
        this.A01 = interfaceC0757Lh;
    }
}
