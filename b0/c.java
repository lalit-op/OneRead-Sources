package b0;

import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements NestedScrollView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4540b;

    public c(View view, View view2) {
        this.f4539a = view;
        this.f4540b = view2;
    }

    @Override // androidx.core.widget.NestedScrollView.b
    public final void a(NestedScrollView nestedScrollView) {
        AlertController.b(nestedScrollView, this.f4539a, this.f4540b);
    }
}
