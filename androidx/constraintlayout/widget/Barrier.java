package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.d;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.a f3355j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    public int getMargin() {
        return this.f3355j.f3213l0;
    }

    public int getType() {
        return this.f3353h;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.f3355j = new androidx.constraintlayout.solver.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18506c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f3355j.f3212k0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f3355j.f3213l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.d = this.f3355j;
        p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(a.C0021a c0021a, b bVar, Constraints.a aVar, SparseArray sparseArray) {
        super.l(c0021a, bVar, aVar, sparseArray);
        if (bVar instanceof androidx.constraintlayout.solver.widgets.a) {
            androidx.constraintlayout.solver.widgets.a aVar2 = (androidx.constraintlayout.solver.widgets.a) bVar;
            boolean z10 = ((d) bVar.K).f3262l0;
            a.b bVar2 = c0021a.d;
            q(aVar2, bVar2.f3456b0, z10);
            aVar2.f3212k0 = bVar2.f3470j0;
            aVar2.f3213l0 = bVar2.c0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(ConstraintWidget constraintWidget, boolean z10) {
        q(constraintWidget, this.f3353h, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0016, code lost:
    
        if (r4 == 6) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
    
        if (r4 == 6) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(androidx.constraintlayout.solver.widgets.ConstraintWidget r2, int r3, boolean r4) {
        /*
            r1 = this;
            r1.f3354i = r3
            r3 = 6
            r0 = 5
            if (r4 == 0) goto Le
            int r4 = r1.f3353h
            if (r4 != r0) goto Lb
            goto L18
        Lb:
            if (r4 != r3) goto L1a
            goto L12
        Le:
            int r4 = r1.f3353h
            if (r4 != r0) goto L16
        L12:
            r3 = 0
        L13:
            r1.f3354i = r3
            goto L1a
        L16:
            if (r4 != r3) goto L1a
        L18:
            r3 = 1
            goto L13
        L1a:
            boolean r3 = r2 instanceof androidx.constraintlayout.solver.widgets.a
            if (r3 == 0) goto L24
            androidx.constraintlayout.solver.widgets.a r2 = (androidx.constraintlayout.solver.widgets.a) r2
            int r3 = r1.f3354i
            r2.f3211j0 = r3
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.Barrier.q(androidx.constraintlayout.solver.widgets.ConstraintWidget, int, boolean):void");
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f3355j.f3212k0 = z10;
    }

    public void setDpMargin(int i10) {
        this.f3355j.f3213l0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f3355j.f3213l0 = i10;
    }

    public void setType(int i10) {
        this.f3353h = i10;
    }
}
