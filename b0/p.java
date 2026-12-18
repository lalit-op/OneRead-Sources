package b0;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class p extends Dialog implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f4615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4616b;

    public class a implements n4.d.a {
        public a() {
        }

        @Override // n4.d.a
        public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return p.this.d(keyEvent);
        }
    }

    public p(Context context, int i10) {
        int i11;
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i11 = typedValue.resourceId;
        } else {
            i11 = i10;
        }
        super(context, i11);
        this.f4616b = new a();
        i iVarC = c();
        if (i10 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i10 = typedValue2.resourceId;
        }
        ((j) iVarC).O = i10;
        iVarC.n();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().c(view, layoutParams);
    }

    public final i c() {
        if (this.f4615a == null) {
            int i10 = i.f4549a;
            this.f4615a = new j(getContext(), getWindow(), this, this);
        }
        return this.f4615a;
    }

    final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        c().o();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return n4.d.b(this.f4616b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i10) {
        return (T) c().f(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().l();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().k();
        super.onCreate(bundle);
        c().n();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        c().t();
    }

    @Override // b0.h
    public final void onSupportActionModeFinished(w0.a aVar) {
    }

    @Override // b0.h
    public final void onSupportActionModeStarted(w0.a aVar) {
    }

    @Override // b0.h
    public final w0.a onWindowStartingSupportActionMode(w0.a.InterfaceC0213a interfaceC0213a) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        c().w(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        c().x(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().y(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i10) {
        super.setTitle(i10);
        c().C(getContext().getString(i10));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().C(charSequence);
    }
}
