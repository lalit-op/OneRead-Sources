package b8;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatEditText;
import defpackage.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4728a;

    public a(AppCompatEditText appCompatEditText) {
        this.f4728a = appCompatEditText;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        if (z10) {
            View view = this.f4728a;
            view.post(new b(view, 17));
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
        }
    }
}
