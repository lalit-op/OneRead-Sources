package j6;

import c6.k;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f12880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12881c;

    public i(List list, String str, boolean z10) {
        this.f12879a = str;
        this.f12880b = list;
        this.f12881c = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new e6.c(kVar, aVar, this);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f12879a + "' Shapes: " + Arrays.toString(this.f12880b.toArray()) + '}';
    }
}
