package vc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17182a;

    public a(float f10) {
        this.f17182a = f10;
    }

    @Override // vc.c
    public final float a(RectF rectF) {
        return this.f17182a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f17182a == ((a) obj).f17182a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f17182a)});
    }
}
