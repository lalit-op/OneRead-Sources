package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1865c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f1867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m.a f1870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f1871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f1872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f1873l;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            l.this.c();
        }
    }

    public l(int i10, int i11, Context context, View view, g gVar, boolean z10) {
        this.f1868g = 8388611;
        this.f1873l = new a();
        this.f1863a = context;
        this.f1864b = gVar;
        this.f1867f = view;
        this.f1865c = z10;
        this.d = i10;
        this.f1866e = i11;
    }

    public l(Context context, g gVar, View view, boolean z10) {
        this(R.attr.actionOverflowMenuStyle, 0, context, view, gVar, z10);
    }

    public final k a() {
        k qVar;
        if (this.f1871j == null) {
            Context context = this.f1863a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                qVar = new d(this.f1863a, this.f1867f, this.d, this.f1866e, this.f1865c);
            } else {
                qVar = new q(this.d, this.f1866e, this.f1863a, this.f1867f, this.f1864b, this.f1865c);
            }
            qVar.m(this.f1864b);
            qVar.s(this.f1873l);
            qVar.o(this.f1867f);
            qVar.e(this.f1870i);
            qVar.p(this.f1869h);
            qVar.q(this.f1868g);
            this.f1871j = qVar;
        }
        return this.f1871j;
    }

    public final boolean b() {
        k kVar = this.f1871j;
        return kVar != null && kVar.a();
    }

    public void c() {
        this.f1871j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1872k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z10, boolean z11) {
        k kVarA = a();
        kVarA.t(z11);
        if (z10) {
            int i12 = this.f1868g;
            View view = this.f1867f;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if ((Gravity.getAbsoluteGravity(i12, n4.n.d.d(view)) & 7) == 5) {
                i10 -= this.f1867f.getWidth();
            }
            kVarA.r(i10);
            kVarA.u(i11);
            int i13 = (int) ((this.f1863a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarA.f1862a = new Rect(i10 - i13, i11 - i13, i10 + i13, i11 + i13);
        }
        kVarA.show();
    }
}
