package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.e;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.VirtualLayout;
import wc.a;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f2975j;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.f2975j = new e();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f18506c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f2975j.M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    e eVar = this.f2975j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar.f3299j0 = dimensionPixelSize;
                    eVar.f3300k0 = dimensionPixelSize;
                    eVar.f3301l0 = dimensionPixelSize;
                    eVar.f3302m0 = dimensionPixelSize;
                } else if (index == 11) {
                    e eVar2 = this.f2975j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    eVar2.f3301l0 = dimensionPixelSize2;
                    eVar2.f3303n0 = dimensionPixelSize2;
                    eVar2.f3304o0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f2975j.f3302m0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f2975j.f3303n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f2975j.f3299j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f2975j.f3304o0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f2975j.f3300k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f2975j.K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f2975j.u0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f2975j.f3270v0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f2975j.f3271w0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f2975j.f3273y0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f2975j.f3272x0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f2975j.f3274z0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f2975j.A0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f2975j.C0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f2975j.E0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f2975j.D0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f2975j.F0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f2975j.B0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f2975j.I0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f2975j.J0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f2975j.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f2975j.H0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f2975j.L0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.d = this.f2975j;
        p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(androidx.constraintlayout.widget.a.C0021a c0021a, b bVar, Constraints.a aVar, SparseArray sparseArray) {
        super.l(c0021a, bVar, aVar, sparseArray);
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            int i10 = aVar.R;
            if (i10 != -1) {
                eVar.M0 = i10;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(ConstraintWidget constraintWidget, boolean z10) {
        e eVar = this.f2975j;
        int i10 = eVar.f3301l0;
        if (i10 > 0 || eVar.f3302m0 > 0) {
            if (z10) {
                eVar.f3303n0 = eVar.f3302m0;
                eVar.f3304o0 = i10;
            } else {
                eVar.f3303n0 = i10;
                eVar.f3304o0 = eVar.f3302m0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    public final void onMeasure(int i10, int i11) {
        q(this.f2975j, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void q(h hVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (hVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            hVar.E(mode, size, mode2, size2);
            setMeasuredDimension(hVar.q0, hVar.r0);
        }
    }

    public void setFirstHorizontalBias(float f10) {
        this.f2975j.C0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f2975j.f3271w0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f2975j.D0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f2975j.f3272x0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f2975j.I0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f2975j.A0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f2975j.G0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f2975j.u0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f2975j.L0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f2975j.M0 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        e eVar = this.f2975j;
        eVar.f3299j0 = i10;
        eVar.f3300k0 = i10;
        eVar.f3301l0 = i10;
        eVar.f3302m0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f2975j.f3300k0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f2975j.f3303n0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f2975j.f3304o0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f2975j.f3299j0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f2975j.J0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f2975j.B0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f2975j.H0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f2975j.f3270v0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f2975j.K0 = i10;
        requestLayout();
    }
}
