package vc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17229a;

    public i(float f10) {
        this.f17229a = f10;
    }

    @Override // vc.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f17229a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f17229a == ((i) obj).f17229a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f17229a)});
    }
}
