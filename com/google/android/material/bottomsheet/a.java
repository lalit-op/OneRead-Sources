package com.google.android.material.bottomsheet;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.p;
import hc.c;
import hc.d;
import hc.e;
import java.util.ArrayList;
import n4.n;

/* JADX INFO: loaded from: classes2.dex */
public class a extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f7573c;
    public FrameLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0075a f7577h;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    public class C0075a extends BottomSheetBehavior.d {
        public C0075a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(View view) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(int i10, View view) {
            if (i10 == 5) {
                a.this.cancel();
            }
        }
    }

    public a(Context context, int i10) {
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            i10 = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i10);
        this.f7574e = true;
        this.f7575f = true;
        this.f7577h = new C0075a();
        c().v(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f7573c == null) {
            e();
        }
        super.cancel();
    }

    public final void e() {
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.d = frameLayout;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorY = BottomSheetBehavior.y((FrameLayout) frameLayout.findViewById(R.id.design_bottom_sheet));
            this.f7573c = bottomSheetBehaviorY;
            ArrayList<BottomSheetBehavior.d> arrayList = bottomSheetBehaviorY.I;
            C0075a c0075a = this.f7577h;
            if (!arrayList.contains(c0075a)) {
                arrayList.add(c0075a);
            }
            this.f7573c.B(this.f7574e);
        }
    }

    public final FrameLayout f(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.d.findViewById(R.id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) this.d.findViewById(R.id.design_bottom_sheet);
        frameLayout.removeAllViews();
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new c(this));
        n.m(frameLayout, new d(this));
        frameLayout.setOnTouchListener(new e());
        return this.d;
    }

    @Override // b0.p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f7573c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f7558y != 5) {
            return;
        }
        bottomSheetBehavior.D(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f7574e != z10) {
            this.f7574e = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f7573c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.B(z10);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f7574e) {
            this.f7574e = true;
        }
        this.f7575f = z10;
        this.f7576g = true;
    }

    @Override // b0.p, android.app.Dialog
    public final void setContentView(int i10) {
        super.setContentView(f(null, i10, null));
    }

    @Override // b0.p, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(f(view, 0, null));
    }

    @Override // b0.p, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(f(view, 0, layoutParams));
    }
}
