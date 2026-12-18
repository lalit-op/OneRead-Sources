package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.widget.a f3427a;

    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final float f3428m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f3429n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final float f3430o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final float f3431p0;
        public final float q0;
        public final float r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final float f3432s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final float f3433t0;
        public final float u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final float f3434v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final float f3435w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final float f3436x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final float f3437y0;

        public a() {
            super(-2, -2);
            this.f3428m0 = 1.0f;
            this.f3429n0 = false;
            this.f3430o0 = 0.0f;
            this.f3431p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 0.0f;
            this.f3432s0 = 1.0f;
            this.f3433t0 = 1.0f;
            this.u0 = 0.0f;
            this.f3434v0 = 0.0f;
            this.f3435w0 = 0.0f;
            this.f3436x0 = 0.0f;
            this.f3437y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3428m0 = 1.0f;
            this.f3429n0 = false;
            this.f3430o0 = 0.0f;
            this.f3431p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 0.0f;
            this.f3432s0 = 1.0f;
            this.f3433t0 = 1.0f;
            this.u0 = 0.0f;
            this.f3434v0 = 0.0f;
            this.f3435w0 = 0.0f;
            this.f3436x0 = 0.0f;
            this.f3437y0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18507e);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    this.f3428m0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3428m0);
                } else if (index == 28) {
                    this.f3430o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3430o0);
                    this.f3429n0 = true;
                } else if (index == 23) {
                    this.q0 = typedArrayObtainStyledAttributes.getFloat(index, this.q0);
                } else if (index == 24) {
                    this.r0 = typedArrayObtainStyledAttributes.getFloat(index, this.r0);
                } else if (index == 22) {
                    this.f3431p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3431p0);
                } else if (index == 20) {
                    this.f3432s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3432s0);
                } else if (index == 21) {
                    this.f3433t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3433t0);
                } else if (index == 16) {
                    this.u0 = typedArrayObtainStyledAttributes.getFloat(index, this.u0);
                } else if (index == 17) {
                    this.f3434v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3434v0);
                } else if (index == 18) {
                    this.f3435w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3435w0);
                } else if (index == 19) {
                    this.f3436x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3436x0);
                } else if (index == 27) {
                    this.f3437y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f3437y0);
                }
            }
        }
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public androidx.constraintlayout.widget.a getConstraintSet() {
        if (this.f3427a == null) {
            this.f3427a = new androidx.constraintlayout.widget.a();
        }
        androidx.constraintlayout.widget.a aVar = this.f3427a;
        aVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, androidx.constraintlayout.widget.a.C0021a> map = aVar.f3446c;
        map.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            a aVar2 = (a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (aVar.f3445b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new androidx.constraintlayout.widget.a.C0021a());
            }
            androidx.constraintlayout.widget.a.C0021a c0021a = map.get(Integer.valueOf(id2));
            if (childAt instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                c0021a.c(id2, aVar2);
                if (constraintHelper instanceof Barrier) {
                    androidx.constraintlayout.widget.a.b bVar = c0021a.d;
                    bVar.f3458d0 = 1;
                    Barrier barrier = (Barrier) constraintHelper;
                    bVar.f3456b0 = barrier.getType();
                    bVar.f3460e0 = barrier.getReferencedIds();
                    bVar.c0 = barrier.getMargin();
                }
            }
            c0021a.c(id2, aVar2);
        }
        return this.f3427a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public Constraints(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }
}
