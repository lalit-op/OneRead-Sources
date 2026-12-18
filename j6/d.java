package j6;

import android.graphics.Path;
import c6.k;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientType f12856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f12857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.c f12858c;
    public final i6.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i6.e f12859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i6.e f12860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12862h;

    public d(String str, GradientType gradientType, Path.FillType fillType, i6.c cVar, i6.d dVar, i6.e eVar, i6.e eVar2, boolean z10) {
        this.f12856a = gradientType;
        this.f12857b = fillType;
        this.f12858c = cVar;
        this.d = dVar;
        this.f12859e = eVar;
        this.f12860f = eVar2;
        this.f12861g = str;
        this.f12862h = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new e6.g(kVar, aVar, this);
    }
}
