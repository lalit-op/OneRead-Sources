package yh;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Toast;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Toast {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f19616b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toast f19617a;

    public b(Context context, Toast toast) {
        super(context);
        this.f19617a = toast;
    }

    @Override // android.widget.Toast
    public final int getDuration() {
        return this.f19617a.getDuration();
    }

    @Override // android.widget.Toast
    public final int getGravity() {
        return this.f19617a.getGravity();
    }

    @Override // android.widget.Toast
    public final float getHorizontalMargin() {
        return this.f19617a.getHorizontalMargin();
    }

    @Override // android.widget.Toast
    public final float getVerticalMargin() {
        return this.f19617a.getVerticalMargin();
    }

    @Override // android.widget.Toast
    public final View getView() {
        return this.f19617a.getView();
    }

    @Override // android.widget.Toast
    public final int getXOffset() {
        return this.f19617a.getXOffset();
    }

    @Override // android.widget.Toast
    public final int getYOffset() {
        return this.f19617a.getYOffset();
    }

    @Override // android.widget.Toast
    public final void setDuration(int i10) {
        this.f19617a.setDuration(i10);
    }

    @Override // android.widget.Toast
    public final void setGravity(int i10, int i11, int i12) {
        this.f19617a.setGravity(i10, i11, i12);
    }

    @Override // android.widget.Toast
    public final void setMargin(float f10, float f11) {
        this.f19617a.setMargin(f10, f11);
    }

    @Override // android.widget.Toast
    public final void setText(int i10) {
        this.f19617a.setText(i10);
    }

    @Override // android.widget.Toast
    public final void setText(CharSequence charSequence) {
        this.f19617a.setText(charSequence);
    }

    @Override // android.widget.Toast
    public final void setView(View view) {
        this.f19617a.setView(view);
        a aVar = new a(view.getContext(), this);
        if (Build.VERSION.SDK_INT == 25) {
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                declaredField.setAccessible(true);
                declaredField.set(view, aVar);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // android.widget.Toast
    public final void show() {
        this.f19617a.show();
    }
}
