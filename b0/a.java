package b0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    public static class C0036a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4538a;

        public C0036a() {
            super(-2, -2);
            this.f4538a = 8388627;
        }

        public C0036a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4538a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f89b);
            this.f4538a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0036a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4538a = 0;
        }

        public C0036a(C0036a c0036a) {
            super((ViewGroup.MarginLayoutParams) c0036a);
            this.f4538a = 0;
            this.f4538a = c0036a.f4538a;
        }
    }

    public interface b {
        void a();
    }

    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z10);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g();

    public void h() {
    }

    public abstract boolean i(int i10, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(ColorDrawable colorDrawable);

    public abstract void m(boolean z10);

    public abstract void n(boolean z10);

    public abstract void o(boolean z10);

    public abstract void p(CharSequence charSequence);

    public abstract void q();

    public w0.a r(j.d dVar) {
        return null;
    }
}
