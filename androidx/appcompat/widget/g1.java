package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f2305c;
    public final WindowManager.LayoutParams d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f2306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f2308g;

    public g1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.f2306e = new Rect();
        this.f2307f = new int[2];
        this.f2308g = new int[2];
        this.f2303a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f2304b = viewInflate;
        this.f2305c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(g1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
