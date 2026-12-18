package yc;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f19271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f19272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f19273c;

    public k(TextInputLayout textInputLayout) {
        this.f19271a = textInputLayout;
        this.f19272b = textInputLayout.getContext();
        this.f19273c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i10) {
        return true;
    }

    public void c(boolean z10) {
    }
}
