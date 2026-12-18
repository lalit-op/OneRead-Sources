package h4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f11760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f11761c;
    public PorterDuff.Mode d;

    public g(g gVar) {
        this.f11761c = null;
        this.d = e.f11752g;
        if (gVar != null) {
            this.f11759a = gVar.f11759a;
            this.f11760b = gVar.f11760b;
            this.f11761c = gVar.f11761c;
            this.d = gVar.d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i10 = this.f11759a;
        Drawable.ConstantState constantState = this.f11760b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new f(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new f(this, resources);
    }
}
