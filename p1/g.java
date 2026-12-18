package p1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1.a f15147c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f15148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15151h;

    public g(u1.a aVar, int i10, float f10, float f11) {
        this.f15147c = aVar;
        this.d = i10;
        this.f15148e = f10;
        this.f15149f = f11;
    }

    public g(u1.a aVar, int i10, float f10, float f11, int i11, int i12) {
        this(aVar, i10, f10, f11);
        this.f15150g = i11;
        this.f15151h = i12;
    }

    public static Bitmap b(androidx.appcompat.widget.wps.system.g gVar, int i10, u1.a aVar, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmapDecodeStream;
        try {
            String str = aVar.f16388c;
            synchronized (gVar.c().g()) {
                bitmapDecodeStream = (Bitmap) u1.e.f16400g.get(str);
            }
            if (bitmapDecodeStream == null) {
                byte b10 = aVar.f16386a;
                bitmapDecodeStream = (b10 == 3 || b10 == 2) ? BitmapFactory.decodeStream(new FileInputStream(gVar.c().g().h(i10, b10, str, rect.width(), rect.height(), true)), null, options) : BitmapFactory.decodeStream(new FileInputStream(str), null, options);
                if (bitmapDecodeStream == null) {
                    return null;
                }
                gVar.c().g().a(str, bitmapDecodeStream);
            }
            return bitmapDecodeStream;
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            gVar.c().g().getClass();
            if (u1.e.f16400g.size() > 0) {
                gVar.c().g().g();
                return b(gVar, i10, aVar, rect, options);
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                options.inSampleSize = 2;
            } else {
                options.inSampleSize *= 2;
            }
            return b(gVar, i10, aVar, rect, options);
        }
    }

    @Override // p1.a
    public final Shader a(androidx.appcompat.widget.wps.system.g gVar, int i10, Rect rect) {
        try {
            Bitmap bitmapB = b(gVar, i10, this.f15147c, rect, null);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapB, Math.round(bitmapB.getWidth() * this.f15148e), Math.round(bitmapB.getHeight() * this.f15149f), true);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            int i11 = this.d;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                    }
                    BitmapShader bitmapShader = new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode);
                    this.f15135b = bitmapShader;
                    return bitmapShader;
                }
                tileMode = Shader.TileMode.MIRROR;
                BitmapShader bitmapShader2 = new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode);
                this.f15135b = bitmapShader2;
                return bitmapShader2;
            }
            Shader.TileMode tileMode2 = Shader.TileMode.MIRROR;
            Shader.TileMode tileMode3 = Shader.TileMode.MIRROR;
            tileMode = Shader.TileMode.MIRROR;
            BitmapShader bitmapShader3 = new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode);
            this.f15135b = bitmapShader3;
            return bitmapShader3;
        } catch (Exception unused) {
            return null;
        }
    }
}
