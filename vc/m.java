package vc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends n.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f17262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f17263c;

    public m(ArrayList arrayList, Matrix matrix) {
        this.f17262b = arrayList;
        this.f17263c = matrix;
    }

    @Override // vc.n.f
    public final void a(Matrix matrix, uc.a aVar, int i10, Canvas canvas) {
        Iterator it = this.f17262b.iterator();
        while (it.hasNext()) {
            ((n.f) it.next()).a(this.f17263c, aVar, i10, canvas);
        }
    }
}
