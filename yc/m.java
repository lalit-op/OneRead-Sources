package yc;

import android.graphics.drawable.Drawable;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends k {
    public m(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // yc.k
    public final void a() {
        TextInputLayout textInputLayout = this.f19271a;
        textInputLayout.setEndIconOnClickListener(null);
        textInputLayout.setEndIconDrawable((Drawable) null);
        textInputLayout.setEndIconContentDescription((CharSequence) null);
    }
}
