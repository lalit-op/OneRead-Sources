package x3;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public class c extends ConstraintWidget {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ArrayList<ConstraintWidget> f18703h0 = new ArrayList<>();

    public void E() {
        ArrayList<ConstraintWidget> arrayList = this.f18703h0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f18703h0.get(i10);
            if (constraintWidget instanceof c) {
                ((c) constraintWidget).E();
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void v() {
        this.f18703h0.clear();
        super.v();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void x(g gVar) {
        super.x(gVar);
        int size = this.f18703h0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f18703h0.get(i10).x(gVar);
        }
    }
}
