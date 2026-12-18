package x3;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends ConstraintWidget implements a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ConstraintWidget[] f18701h0 = new ConstraintWidget[4];

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f18702i0 = 0;

    @Override // x3.a
    public final void a(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i10 = this.f18702i0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f18701h0;
        if (i10 > constraintWidgetArr.length) {
            this.f18701h0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f18701h0;
        int i11 = this.f18702i0;
        constraintWidgetArr2[i11] = constraintWidget;
        this.f18702i0 = i11 + 1;
    }

    @Override // x3.a
    public final void b() {
        this.f18702i0 = 0;
        Arrays.fill(this.f18701h0, (Object) null);
    }

    public void c() {
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void i(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.i(constraintWidget, map);
        b bVar = (b) constraintWidget;
        this.f18702i0 = 0;
        int i10 = bVar.f18702i0;
        for (int i11 = 0; i11 < i10; i11++) {
            a(map.get(bVar.f18701h0[i11]));
        }
    }
}
