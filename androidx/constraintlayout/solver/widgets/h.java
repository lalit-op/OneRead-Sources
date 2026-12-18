package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class h extends x3.b {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3299j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3300k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3301l0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3302m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3303n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f3304o0 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3305p0 = false;
    public int q0 = 0;
    public int r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final y3.b.a f3306s0 = new y3.b.a();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public y3.b.InterfaceC0220b f3307t0 = null;

    public void E(int i10, int i11, int i12, int i13) {
    }

    public final void F(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        y3.b.InterfaceC0220b interfaceC0220b;
        ConstraintWidget constraintWidget2;
        while (true) {
            interfaceC0220b = this.f3307t0;
            if (interfaceC0220b != null || (constraintWidget2 = this.K) == null) {
                break;
            } else {
                this.f3307t0 = ((d) constraintWidget2).f3261k0;
            }
        }
        y3.b.a aVar = this.f3306s0;
        aVar.f18848a = dimensionBehaviour;
        aVar.f18849b = dimensionBehaviour2;
        aVar.f18850c = i10;
        aVar.d = i11;
        ((ConstraintLayout.c) interfaceC0220b).a(constraintWidget, aVar);
        constraintWidget.B(aVar.f18851e);
        constraintWidget.y(aVar.f18852f);
        constraintWidget.f3205w = aVar.f18854h;
        int i12 = aVar.f18853g;
        constraintWidget.R = i12;
        constraintWidget.f3205w = i12 > 0;
    }

    @Override // x3.b, x3.a
    public final void c() {
        for (int i10 = 0; i10 < this.f18702i0; i10++) {
            ConstraintWidget constraintWidget = this.f18701h0[i10];
        }
    }
}
