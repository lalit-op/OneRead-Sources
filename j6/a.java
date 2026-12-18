package j6;

import android.graphics.PointF;
import c6.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.j<PointF, PointF> f12851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.e f12852c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12853e;

    public a(String str, i6.j<PointF, PointF> jVar, i6.e eVar, boolean z10, boolean z11) {
        this.f12850a = str;
        this.f12851b = jVar;
        this.f12852c = eVar;
        this.d = z10;
        this.f12853e = z11;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new e6.e(kVar, aVar, this);
    }
}
