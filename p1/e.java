package p1;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1.a f15144c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15145e;

    public e(u1.a aVar, int i10, int i11) {
        this.f15144c = aVar;
        this.d = i10;
        this.f15145e = i11;
    }

    @Override // p1.a
    public final Shader a(androidx.appcompat.widget.wps.system.g gVar, int i10, Rect rect) {
        try {
            Bitmap bitmapB = g.b(gVar, i10, this.f15144c, rect, null);
            if (bitmapB != null) {
                int width = bitmapB.getWidth();
                int height = bitmapB.getHeight();
                int i11 = width * height;
                int[] iArr = new int[i11];
                bitmapB.getPixels(iArr, 0, width, 0, 0, width, height);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((iArr[i12] & 16777215) == 0) {
                        iArr[i12] = this.d;
                    } else {
                        iArr[i12] = this.f15145e;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                this.f15135b = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            }
            return this.f15135b;
        } catch (Exception unused) {
            return null;
        }
    }
}
