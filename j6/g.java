package j6;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f12872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12873c;

    public g() {
        this.f12871a = new ArrayList();
    }

    public g(PointF pointF, boolean z10, List<h6.a> list) {
        this.f12872b = pointF;
        this.f12873c = z10;
        this.f12871a = new ArrayList(list);
    }

    public final String toString() {
        return "ShapeData{numCurves=" + this.f12871a.size() + "closed=" + this.f12873c + '}';
    }
}
