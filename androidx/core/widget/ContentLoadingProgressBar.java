package androidx.core.widget;

import a.h;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import defpackage.b;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3568c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3570b;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3569a = new b(this, 13);
        this.f3570b = new h(this, 11);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f3569a);
        removeCallbacks(this.f3570b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3569a);
        removeCallbacks(this.f3570b);
    }
}
