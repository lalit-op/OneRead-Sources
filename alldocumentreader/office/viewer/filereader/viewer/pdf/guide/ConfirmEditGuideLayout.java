package alldocumentreader.office.viewer.filereader.viewer.pdf.guide;

import a.c;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.d;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class ConfirmEditGuideLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f1370v = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Activity f1371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f1372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1373s;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f1374u;

    public interface a {
    }

    public ConfirmEditGuideLayout(Activity activity) {
        f.f(activity, b.t("BWM5aRJpOXk=", "b4Kw2bcB"));
        new LinkedHashMap();
        super(activity);
        this.f1371q = activity;
        try {
            setLayerType(1, null);
            setWillNotDraw(false);
        } catch (Throwable th2) {
            b.P(b.t("CGYqbGk=", "u6RboNnu"), th2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            removeAllViews();
            LayoutInflater.from(getContext()).inflate(R.layout.layout_guide_confirm_edit, (ViewGroup) this, true);
            this.t = findViewById(R.id.cl_hint);
            View viewFindViewById = findViewById(R.id.view_select_over_guide);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new d(this, 17));
            }
            View view = this.t;
            if (view != null) {
                view.post(new c(this, 9));
            }
        } catch (Throwable th2) {
            b.P(b.t("HmYJbAphLnc=", "6aJKAmco"), th2);
        }
    }

    public final void p() {
        try {
            this.f1373s = false;
            setVisibility(8);
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        } catch (Throwable th2) {
            b.P(b.t("CGYzbEIy", "9ndT1plL"), th2);
        }
    }

    public final void setHighLight(View view) {
        this.f1372r = view;
    }

    public final void setOnEditConfirmClickListener(a aVar) {
        f.f(aVar, b.t("CGk+dAFuKHI=", "YkWBMuBv"));
        this.f1374u = aVar;
    }

    public final void setShowing(boolean z10) {
        this.f1373s = z10;
    }
}
