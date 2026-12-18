package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class LoadingView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f1104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f1105c;
    public final ProgressBar d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RotateAnimation f1106e;

    public LoadingView(Context context) {
        f.f(context, b.t("B28jdAF4dA==", "r42LKePr"));
        new LinkedHashMap();
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_loading_view, (ViewGroup) this, true);
        this.f1103a = viewInflate;
        this.f1104b = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.tv_page_num) : null;
        this.f1105c = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.tv_sum_page) : null;
        this.d = viewInflate != null ? (ProgressBar) viewInflate.findViewById(R.id.progress) : null;
    }
}
