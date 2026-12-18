package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.my.target.common.menu.MenuFactory;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class q5 extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f9710h;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int paddingLeft;
            int paddingTop;
            int paddingTop2;
            int paddingRight;
            int paddingBottom;
            WeakReference<i> weakReference = q5.this.f8931f;
            i iVar = weakReference != null ? weakReference.get() : null;
            if (iVar == null) {
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth2 = iVar.getMeasuredWidth();
            int measuredHeight2 = iVar.getMeasuredHeight();
            int i18 = q5.this.f9709g;
            if (i18 != 1) {
                if (i18 == 2) {
                    int paddingLeft2 = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingTop = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft2;
                } else if (i18 == 3) {
                    int paddingLeft3 = view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    int paddingLeft4 = measuredWidth2 + view.getPaddingLeft();
                    paddingTop = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft3;
                    paddingRight = paddingLeft4;
                } else {
                    if (i18 == 4 || i18 == 5) {
                        return;
                    }
                    paddingLeft = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingTop2 = view.getPaddingTop();
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingTop = view.getPaddingTop() + measuredHeight2;
                }
                paddingTop2 = paddingBottom;
            } else {
                paddingLeft = view.getPaddingLeft();
                int paddingTop3 = view.getPaddingTop();
                int paddingLeft5 = measuredWidth2 + view.getPaddingLeft();
                paddingTop = view.getPaddingTop() + measuredHeight2;
                paddingTop2 = paddingTop3;
                paddingRight = paddingLeft5;
            }
            iVar.layout(paddingLeft, paddingTop2, paddingRight, paddingTop);
        }
    }

    public q5(c cVar, MenuFactory menuFactory, d2.a aVar) {
        super(cVar, menuFactory, aVar);
        if (cVar == null) {
            return;
        }
        this.f9710h = new a();
    }

    public static q5 b(c cVar, MenuFactory menuFactory, d2.a aVar) {
        return new q5(cVar, menuFactory, aVar);
    }

    public void a(ViewGroup viewGroup, i iVar, d.a aVar, int i10) {
        this.f9709g = i10;
        if (i10 == 5) {
            f fVar = this.f8928b;
            if (fVar != null) {
                fVar.a(aVar);
            }
            c9.a("NativeAdChoicesController: No need to add AdChoicesView, adChoicesPlacement is DRAWING_MANUAL");
            return;
        }
        if (this.f8927a == null) {
            if (iVar != null) {
                a(iVar);
                return;
            }
            return;
        }
        if (iVar == null) {
            Context context = viewGroup.getContext();
            i iVar2 = new i(context);
            d9.b(iVar2, "ad_choices");
            int iA = d9.a(2, context);
            iVar2.setPadding(iA, iA, iA, iA);
            iVar = iVar2;
        }
        if (iVar.getParent() == null) {
            try {
                viewGroup.addView(iVar);
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("NativeAdChoicesController: Unable to add AdChoices View - "));
            }
        }
        if (i10 != 4) {
            viewGroup.addOnLayoutChangeListener(this.f9710h);
        }
        super.a(iVar, aVar);
    }

    public void b(View view) {
        super.a();
        a aVar = this.f9710h;
        if (aVar == null) {
            return;
        }
        view.removeOnLayoutChangeListener(aVar);
    }
}
