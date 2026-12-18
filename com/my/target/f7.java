package com.my.target;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public class f7 extends FrameLayout implements e7, p0.a, z4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z4 f9098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutManager f9099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p1 f9100c;
    public e7.a d;

    public f7(Context context) {
        super(context);
        z4 z4Var = new z4(context);
        this.f9098a = z4Var;
        p0 p0Var = new p0(context);
        p0Var.a(this);
        z4Var.setLayoutManager(p0Var);
        this.f9099b = p0Var;
        p1 p1Var = new p1(17);
        this.f9100c = p1Var;
        p1Var.attachToRecyclerView(z4Var);
        z4Var.setHasFixedSize(true);
        z4Var.setMoveStopListener(this);
        addView(z4Var, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.my.target.p0.a
    public void a() {
        p1 p1Var;
        int i10;
        int iFindFirstCompletelyVisibleItemPosition = this.f9099b.findFirstCompletelyVisibleItemPosition();
        View viewFindViewByPosition = iFindFirstCompletelyVisibleItemPosition >= 0 ? this.f9099b.findViewByPosition(iFindFirstCompletelyVisibleItemPosition) : null;
        if (this.f9098a.getChildCount() == 0 || viewFindViewByPosition == null || getWidth() > ((double) viewFindViewByPosition.getWidth()) * 1.7d) {
            p1Var = this.f9100c;
            i10 = 8388611;
        } else {
            p1Var = this.f9100c;
            i10 = 17;
        }
        p1Var.a(i10);
        c();
    }

    @Override // com.my.target.e7
    public boolean a(int i10) {
        return i10 >= this.f9099b.findFirstCompletelyVisibleItemPosition() && i10 <= this.f9099b.findLastCompletelyVisibleItemPosition();
    }

    public final boolean a(View view) {
        return n9.a(view) < 50.0d;
    }

    @Override // com.my.target.z4.a
    public void b() {
        c();
    }

    @Override // com.my.target.e7
    public void b(int i10) {
        this.f9100c.b(i10);
    }

    public final void c() {
        int[] iArr;
        if (this.d != null) {
            int iFindFirstVisibleItemPosition = this.f9099b.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.f9099b.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
                return;
            }
            if (a(this.f9099b.findViewByPosition(iFindFirstVisibleItemPosition))) {
                iFindFirstVisibleItemPosition++;
            }
            if (a(this.f9099b.findViewByPosition(iFindLastVisibleItemPosition))) {
                iFindLastVisibleItemPosition--;
            }
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                iArr = new int[]{iFindFirstVisibleItemPosition};
            } else {
                int i10 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
                int[] iArr2 = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr2[i11] = iFindFirstVisibleItemPosition;
                    iFindFirstVisibleItemPosition++;
                }
                iArr = iArr2;
            }
            this.d.a(iArr);
        }
    }

    public void setAdapter(j0 j0Var) {
        this.f9098a.setAdapter(j0Var);
    }

    @Override // com.my.target.e7
    public void setListener(e7.a aVar) {
        this.d = aVar;
    }
}
