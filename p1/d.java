package p1;

import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15143f;

    public d(float f10, int[] iArr, float[] fArr) {
        super(fArr, iArr);
        this.f15143f = f10;
    }

    @Override // p1.a
    public final Shader a(androidx.appcompat.widget.wps.system.g gVar, int i10, Rect rect) {
        try {
            int[] iArrB = b();
            LinearGradient linearGradient = new LinearGradient(iArrB[0], iArrB[1], iArrB[2], iArrB[3], this.f15141c, this.d, Shader.TileMode.MIRROR);
            this.f15135b = linearGradient;
            return linearGradient;
        } catch (Exception unused) {
            return null;
        }
    }

    public final int[] b() {
        switch (Math.round(((this.f15143f + 22.0f) % 360.0f) / 45.0f)) {
            case 0:
                return new int[]{0, 0, 100, 0};
            case 1:
                return new int[]{0, 0, 100, 100};
            case 2:
                return new int[]{0, 0, 0, 100};
            case 3:
                return new int[]{100, 0, 0, 100};
            case 4:
                return new int[]{100, 0, 0, 0};
            case 5:
                return new int[]{100, 100, 0, 0};
            case 6:
                return new int[]{0, 100, 0, 0};
            default:
                return new int[]{0, 100, 100, 0};
        }
    }
}
