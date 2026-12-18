package alldocumentreader.office.viewer.filereader.utils;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends com.google.android.material.bottomsheet.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1038i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f1039j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Activity activity) {
        super(activity, R.style.BottomDialogStyle);
        kotlin.jvm.internal.f.f(activity, "activity");
        this.f1039j = activity;
    }

    @Override // b0.p, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        switch (this.f1038i) {
            case 0:
                try {
                    super.dismiss();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                break;
            default:
                try {
                    super.dismiss();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
        }
    }

    public abstract int g();

    public abstract void h();

    public abstract void i();

    public final void j() {
        Context context = this.f1039j;
        try {
            Activity context2 = (Activity) context;
            kotlin.jvm.internal.f.f(context2, "context");
            float f10 = (int) (((double) (context2.getResources().getDisplayMetrics().widthPixels / context2.getResources().getDisplayMetrics().density)) + 0.5d);
            if (f10 > 480.0f) {
                f10 = 480.0f;
            }
            Window window = getWindow();
            if (window == null) {
                return;
            }
            Activity context3 = (Activity) context;
            kotlin.jvm.internal.f.f(context3, "context");
            window.setLayout((int) (((double) (f10 * context3.getResources().getDisplayMetrics().density)) + 0.5d), -1);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void k() {
        switch (this.f1038i) {
            case 0:
                h();
                setContentView(g());
                i();
                break;
            default:
                h();
                setContentView(g());
                i();
                break;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        int measuredHeight;
        int i10 = this.f1038i;
        Context context = this.f1039j;
        switch (i10) {
            case 0:
                if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                    try {
                        super.show();
                        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.design_bottom_sheet);
                        if (frameLayout != null) {
                            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout);
                            kotlin.jvm.internal.f.e(bottomSheetBehaviorY, fd.b.t("FHIBbU1pLik=", "IsmTiHZ0"));
                            bottomSheetBehaviorY.D(3);
                            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                            if (layoutParams != null) {
                                Context context2 = getContext();
                                kotlin.jvm.internal.f.e(context2, fd.b.t("B28jdAF4dA==", "y8uRMIcJ"));
                                int i11 = context2.getResources().getDisplayMetrics().widthPixels;
                                Context context3 = getContext();
                                kotlin.jvm.internal.f.e(context3, fd.b.t("Im80dCF4dA==", "iOAZDRqq"));
                                int i12 = context3.getResources().getDisplayMetrics().heightPixels;
                                if (i11 > i12) {
                                    i11 = i12;
                                }
                                layoutParams.width = i11;
                            }
                            Integer numValueOf = null;
                            Activity activity = context instanceof Activity ? (Activity) context : null;
                            View viewFindViewById = activity != null ? activity.findViewById(android.R.id.content) : null;
                            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                            if (layoutParams2 != null) {
                                if ((viewFindViewById != null ? viewFindViewById.getMeasuredHeight() : 0) != 0) {
                                    if (viewFindViewById != null) {
                                        measuredHeight = viewFindViewById.getMeasuredHeight();
                                    }
                                    layoutParams2.height = numValueOf.intValue();
                                } else {
                                    Context context4 = getContext();
                                    kotlin.jvm.internal.f.e(context4, fd.b.t("AG8HdDF4dA==", "H4ciTBLo"));
                                    measuredHeight = context4.getResources().getDisplayMetrics().heightPixels;
                                }
                                numValueOf = Integer.valueOf(measuredHeight);
                                layoutParams2.height = numValueOf.intValue();
                                break;
                            }
                        }
                    } catch (Error | Exception e4) {
                        e4.printStackTrace();
                    }
                }
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        super.show();
                        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.design_bottom_sheet);
                        if (frameLayout2 != null) {
                            BottomSheetBehavior bottomSheetBehaviorY2 = BottomSheetBehavior.y(frameLayout2);
                            kotlin.jvm.internal.f.e(bottomSheetBehaviorY2, "from(it)");
                            bottomSheetBehaviorY2.D(3);
                        }
                        Activity activity2 = (Activity) context;
                        kotlin.jvm.internal.f.f(activity2, "activity");
                        if ((activity2.getResources().getConfiguration().orientation == 1 ? 1 : 0) == 0) {
                            j();
                        }
                    } catch (Error | Exception e10) {
                        e10.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context, R.style.BottomDialogStyle);
        kotlin.jvm.internal.f.f(context, fd.b.t("E2MaaRNpLnk=", "5GFOrr7q"));
        this.f1039j = context;
    }
}
