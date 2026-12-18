package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0758Li extends LinearLayout {
    public static int A00 = (int) (Kk.A02 * 56.0f);

    public abstract void A04(C1L c1l, boolean z10);

    public abstract boolean A05();

    public abstract View getDetailsContainer();

    @ToolbarActionView$ToolbarActionMode
    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    @Nullable
    public abstract InterfaceC0757Lh getToolbarListener();

    public abstract void setAdReportingVisible(boolean z10);

    public abstract void setCTAClickListener(View.OnClickListener onClickListener);

    public abstract void setCTAClickListener(ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa);

    public abstract void setFullscreen(boolean z10);

    public abstract void setPageDetails(C1V c1v, String str, int i10, C02741b c02741b);

    public abstract void setPageDetailsVisible(boolean z10);

    public abstract void setProgress(float f10);

    public abstract void setProgressClickListener(@Nullable View.OnClickListener onClickListener);

    public abstract void setProgressImage(@Nullable LT lt);

    public abstract void setProgressImmediate(float f10);

    public abstract void setProgressSpinnerInvisible(boolean z10);

    public abstract void setToolbarActionMessage(String str);

    public abstract void setToolbarActionMode(@ToolbarActionView$ToolbarActionMode int i10);

    public abstract void setToolbarListener(@Nullable InterfaceC0757Lh interfaceC0757Lh);

    public AbstractC0758Li(Context context) {
        super(context);
    }
}
