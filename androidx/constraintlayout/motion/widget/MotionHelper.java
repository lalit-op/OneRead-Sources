package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View[] f2995k;

    public MotionHelper(Context context) {
        super(context);
        this.f2992h = false;
        this.f2993i = false;
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2992h = false;
        this.f2993i = false;
        k(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2992h = false;
        this.f2993i = false;
        k(attributeSet);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
    public final void a() {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
    public final void b() {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
    public final void c() {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
    public final void d() {
    }

    public float getProgress() {
        return this.f2994j;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18518p);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f2992h = typedArrayObtainStyledAttributes.getBoolean(index, this.f2992h);
                } else if (index == 0) {
                    this.f2993i = typedArrayObtainStyledAttributes.getBoolean(index, this.f2993i);
                }
            }
        }
    }

    public void setProgress(float f10) {
        this.f2994j = f10;
        int i10 = 0;
        if (this.f3365b > 0) {
            this.f2995k = j((ConstraintLayout) getParent());
            while (i10 < this.f3365b) {
                View view = this.f2995k[i10];
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            boolean z10 = viewGroup.getChildAt(i10) instanceof MotionHelper;
            i10++;
        }
    }
}
