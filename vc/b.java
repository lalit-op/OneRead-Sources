package vc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f17183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17184b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f17183a;
            f10 += ((b) cVar).f17184b;
        }
        this.f17183a = cVar;
        this.f17184b = f10;
    }

    @Override // vc.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f17183a.a(rectF) + this.f17184b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f17183a.equals(bVar.f17183a) && this.f17184b == bVar.f17184b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17183a, Float.valueOf(this.f17184b)});
    }
}
