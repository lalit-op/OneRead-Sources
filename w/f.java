package w;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.appcompat.app.b implements View.OnClickListener {
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f17335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f17336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f17337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LottieAnimationView f17338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConstraintLayout f17339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v.a.InterfaceC0208a f17340j;

    public interface a {
        void a(boolean z10);
    }

    static {
        fd.b.t("IWEYZSBkM3QUaRlsPGc=", "p8Sto7kw");
    }

    public f(Context context) {
        super(context, R.style.CenterInDialog);
        if (context instanceof Activity) {
        } else {
            Log.e(fd.b.t("N2E7ZSFkJHR0aSxsO2c=", "unA6WZDm"), fd.b.t("JGE+ZRJkA3R0aStsPGcL5dChkr/15Iqgo4XOYSV0EXYedDEg", "MqwHWjcW"));
        }
    }

    @Override // b0.p, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            LottieAnimationView lottieAnimationView = this.f17338h;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            super.dismiss();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void f(Context context) {
        ConstraintLayout constraintLayout;
        int dimensionPixelSize;
        if (context == null || (constraintLayout = this.f17339i) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) constraintLayout.getLayoutParams();
        if (context.getResources().getConfiguration().orientation == 1) {
            this.f17339i.setMaxWidth(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
            marginLayoutParams.setMarginStart(context.getResources().getDimensionPixelSize(R.dimen.cm_dp_16));
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cm_dp_16);
        } else {
            this.f17339i.setMaxWidth((int) (((double) Math.max(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels)) * 0.6d));
            dimensionPixelSize = 0;
            marginLayoutParams.setMarginStart(0);
        }
        marginLayoutParams.setMarginEnd(dimensionPixelSize);
        this.f17339i.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_cancel) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            LottieAnimationView lottieAnimationView = this.f17338h;
            if (lottieAnimationView != null && this.f17335e != null && this.f17336f != null) {
                lottieAnimationView.f();
                this.f17338h.setVisibility(0);
                this.f17336f.setVisibility(8);
                this.f17335e.setVisibility(8);
            }
            v.a.InterfaceC0208a interfaceC0208a = this.f17340j;
            if (interfaceC0208a != null) {
                interfaceC0208a.cancel();
                return;
            }
            return;
        }
        if (id2 == R.id.tv_ok) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            LottieAnimationView lottieAnimationView2 = this.f17338h;
            if (lottieAnimationView2 != null && this.f17335e != null && this.f17336f != null) {
                lottieAnimationView2.f();
                this.f17338h.setVisibility(0);
                this.f17336f.setVisibility(8);
                this.f17335e.setVisibility(8);
            }
            v.a.InterfaceC0208a interfaceC0208a2 = this.f17340j;
            if (interfaceC0208a2 != null) {
                interfaceC0208a2.a();
            }
        }
    }

    @Override // androidx.appcompat.app.b, b0.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_save_edit);
        this.f17339i = (ConstraintLayout) findViewById(R.id.root);
        this.d = (TextView) findViewById(R.id.tv_title);
        this.f17335e = (TextView) findViewById(R.id.tv_cancel);
        this.f17337g = (LinearLayout) findViewById(R.id.ll_content);
        this.f17336f = (TextView) findViewById(R.id.tv_ok);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.save_anim);
        this.f17338h = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        this.f17336f.setVisibility(0);
        this.f17335e.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.dialog_delete, (ViewGroup) null);
        this.d.setText(getContext().getString(R.string.save_changes));
        this.f17335e.setText(getContext().getString(R.string.discard));
        this.f17336f.setText(getContext().getString(R.string.save));
        ((TextView) viewGroup.findViewById(R.id.tv_desc)).setText(getContext().getString(R.string.edit_image_tips_msg));
        this.f17337g.addView(viewGroup);
        this.f17336f.setOnClickListener(this);
        this.f17335e.setOnClickListener(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(17);
            Context context = getContext();
            Object obj = androidx.core.content.a.f3557a;
            window.setBackgroundDrawable(androidx.core.content.a.c.b(context, R.color.no_color));
        }
        setCanceledOnTouchOutside(true);
        setCancelable(true);
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            super.show();
            f(getContext());
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
