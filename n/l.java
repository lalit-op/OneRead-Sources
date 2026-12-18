package n;

import a.m;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.wps.fc.util.ViewUtil;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Toast f14646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f14647b;

    @SuppressLint({"StringFormatInvalid"})
    public static void a(Context context, Integer num) {
        kotlin.jvm.internal.f.f(context, fd.b.t("B28jdAF4dA==", "JDDWLIwB"));
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_toast_favorite, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxjIm5EZTV0fS4jbgBsN3QnKCEuqYDfbz50FXQLYT50O2Ysdl9yJHQxLGpuE2w6KQ==", "IGMnKyKJ"));
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(R.id.iv_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(R.id.tv_text);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.ic_more_favorites);
        }
        int i10 = 1;
        if (appCompatTextView != null) {
            appCompatTextView.setText(context.getString(R.string.added_to_x, context.getString(R.string.favorites)));
        }
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        int iIntValue = num != null ? num.intValue() : ViewUtil.dip2px(context, 55.0f);
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(48, 0, iIntValue);
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new h(i10), 100L);
        }
    }

    public static void b(boolean z10, b0.g gVar) {
        kotlin.jvm.internal.f.f(gVar, fd.b.t("E2MaaRNpLnk=", "oY1Yf3aq"));
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(gVar).inflate(R.layout.layout_toast_delete_complete, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxhLnRZdiR0LSlkaQhmOmE2ZVtSr4DxczZfImUIZTllO2MibUBsKHQxLGpuE2w6KQ==", "wkvvMWBF"));
        ((AppCompatTextView) viewInflate.findViewById(R.id.tv_text)).setText(gVar.getString(z10 ? R.string.deleted_success : R.string.all_reader1_delete_failed));
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(80, 0, gVar.getResources().getDimensionPixelOffset(R.dimen.cm_dp_16));
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: n.j
                @Override // java.lang.Runnable
                public final void run() {
                    Toast toast5 = l.f14646a;
                    if (toast5 != null) {
                        toast5.show();
                    }
                }
            }, 100L);
        }
    }

    public static void c(b0.g gVar) {
        kotlin.jvm.internal.f.f(gVar, fd.b.t("OGM8aSZpNnk=", "gbYHPBLW"));
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(gVar).inflate(R.layout.layout_toast_recycle_fail, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxhLnRZdiR0LSlkaQhmOmE2ZVtSt4D8dAJhQnQ7cihjHWMhZW9mLGk4LGpuE2w6KQ==", "TI8UUZm1"));
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(80, 0, gVar.getResources().getDimensionPixelOffset(R.dimen.cm_dp_16));
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new i(0), 100L);
        }
    }

    public static void d(Activity activity, lh.a aVar) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "jlgEve4J"));
        fd.b.t("HW4iaQtrGWw5Y2s=", "HXFSmDaI");
        try {
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content);
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.layout_toast_recycle_success, viewGroup, false);
            kotlin.jvm.internal.f.e(viewInflate, fd.b.t("MnIbbRFhJnRZdiN0KikfaTRmG2EEZR5SpIDNczNjG2Unc1ggS28qdGZpL3d/IFdhNnMSKQ==", "9TTt9E1s"));
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(R.id.tv_text);
            if (appCompatTextView != null) {
                String string = activity.getString(R.string.all_reader1_moved_to_trash_gpt);
                kotlin.jvm.internal.f.e(string, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyg4DcYVxlJDEtbQF2AGQFdD9fDHIycwBfVHBGKQ==", "az8VjYEq"));
                m.u0(appCompatTextView, string);
            }
            if (appCompatTextView != null) {
                appCompatTextView.setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.list.b(1, viewInflate, aVar));
            }
            if (activity instanceof MainActivity) {
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = ((MainActivity) activity).getResources().getDimensionPixelSize(R.dimen.cm_dp_70);
                    viewInflate.setLayoutParams(marginLayoutParams);
                }
            }
            viewGroup.addView(viewInflate);
            Handler handler = f14647b;
            if (handler != null) {
                handler.postDelayed(new a.b(3, activity, viewInflate), 2000L);
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("DGghcgd0", "JqxRtYxX"), th2);
        }
    }

    public static void e(Context context, Integer num) {
        kotlin.jvm.internal.f.f(context, fd.b.t("B28jdAF4dA==", "tbcMcgbm"));
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_toast_favorite, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxjIm5EZTV0fS4jbgBsN3QnKCEuiYD+bxh0GnQLYT50O2Ysdl9yJHQxLGpuE2w6KQ==", "tNXDkXmE"));
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(R.id.iv_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(R.id.tv_text);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.ic_more_favorites_cancel);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setText(context.getText(R.string.cancel_favorite_success));
        }
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        int iIntValue = num != null ? num.intValue() : ViewUtil.dip2px(context, 55.0f);
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(48, 0, iIntValue);
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new i(1), 100L);
        }
    }

    public static void f(boolean z10, b0.g gVar) {
        kotlin.jvm.internal.f.f(gVar, fd.b.t("BmMTaU5pLnk=", "eigg8ZHb"));
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(gVar).inflate(R.layout.layout_toast_rename_complete, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxhLnRZdiR0LSlkaQhmOmE2ZVtS0YD8cz5fC2UKYSBlO2MibUBsKHQxLGpuE2w6KQ==", "AYZJ3ZJy"));
        ((AppCompatTextView) viewInflate.findViewById(R.id.tv_text)).setText(gVar.getString(z10 ? R.string.lock2_rename_successful : R.string.pdf_reader3_rename_failed));
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(80, 0, gVar.getResources().getDimensionPixelOffset(R.dimen.cm_dp_16));
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: n.k
                @Override // java.lang.Runnable
                public final void run() {
                    Toast toast5 = l.f14646a;
                    if (toast5 != null) {
                        toast5.show();
                    }
                }
            }, 100L);
        }
    }

    public static void g(Context context, String str) {
        kotlin.jvm.internal.f.f(context, fd.b.t("Bm9XdDV4dA==", "MKe9PXYT"));
        int i10 = 0;
        if (str == null || str.length() == 0) {
            return;
        }
        Toast toast = f14646a;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_toast_normal, (ViewGroup) null);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("AnIibUxjIm5EZTV0fS4jbgBsN3QnKCEusID2YUhvDHQ7dCJhF3QSbl9yIGE4LGpuE2w6KQ==", "JJ4rRP1y"));
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(R.id.iv_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(R.id.tv_text);
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        }
        Toast toast2 = f14646a;
        if (toast2 != null) {
            toast2.setView(viewInflate);
        }
        Toast toast3 = f14646a;
        if (toast3 != null) {
            toast3.setGravity(80, 0, ViewUtil.dip2px(context, 23.0f));
        }
        Toast toast4 = f14646a;
        if (toast4 != null) {
            toast4.setDuration(0);
        }
        Handler handler = f14647b;
        if (handler != null) {
            handler.postDelayed(new h(i10), 100L);
        }
    }
}
