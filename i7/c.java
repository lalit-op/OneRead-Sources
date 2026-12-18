package i7;

import a7.e;
import a7.f;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import j7.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements f<ImageDecoder.Source, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f12395a;

    public c() {
        if (l.f12902j == null) {
            synchronized (l.class) {
                if (l.f12902j == null) {
                    l.f12902j = new l();
                }
            }
        }
        this.f12395a = l.f12902j;
    }

    @Override // a7.f
    public final /* bridge */ /* synthetic */ boolean a(ImageDecoder.Source source, e eVar) {
        return true;
    }

    @Override // a7.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final j7.d b(ImageDecoder.Source source, int i10, int i11, e eVar) throws IOException {
        DecodeFormat decodeFormat = (DecodeFormat) eVar.c(com.bumptech.glide.load.resource.bitmap.a.f5570f);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) eVar.c(DownsampleStrategy.d);
        a7.d<Boolean> dVar = com.bumptech.glide.load.resource.bitmap.a.f5573i;
        j7.c cVar = (j7.c) this;
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new b(this, i10, i11, eVar.c(dVar) != null && ((Boolean) eVar.c(dVar)).booleanValue(), decodeFormat, downsampleStrategy, (PreferredColorSpace) eVar.c(com.bumptech.glide.load.resource.bitmap.a.f5571g)));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new j7.d(bitmapDecodeBitmap, cVar.f12890b);
    }
}
