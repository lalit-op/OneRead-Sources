package k6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import c6.k;
import c6.m;
import com.airbnb.lottie.model.layer.Layer;
import f6.p;
import java.io.IOException;
import java.util.HashSet;
import m6.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.airbnb.lottie.model.layer.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d6.a f13337w;
    public final Rect x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f13338y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public p f13339z;

    public b(k kVar, Layer layer) {
        super(kVar, layer);
        this.f13337w = new d6.a(3);
        this.x = new Rect();
        this.f13338y = new Rect();
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        Bitmap bitmapP = p();
        if (bitmapP != null) {
            rectF.set(0.0f, 0.0f, g.c() * bitmapP.getWidth(), g.c() * bitmapP.getHeight());
            this.f5297l.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        super.g(cVar, obj);
        if (obj == c6.p.C) {
            if (cVar == null) {
                this.f13339z = null;
            } else {
                this.f13339z = new p(cVar, null);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapP = p();
        if (bitmapP == null || bitmapP.isRecycled()) {
            return;
        }
        float fC = g.c();
        d6.a aVar = this.f13337w;
        aVar.setAlpha(i10);
        p pVar = this.f13339z;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        canvas.save();
        canvas.concat(matrix);
        int width = bitmapP.getWidth();
        int height = bitmapP.getHeight();
        Rect rect = this.x;
        rect.set(0, 0, width, height);
        int width2 = (int) (bitmapP.getWidth() * fC);
        int height2 = (int) (bitmapP.getHeight() * fC);
        Rect rect2 = this.f13338y;
        rect2.set(0, 0, width2, height2);
        canvas.drawBitmap(bitmapP, rect, rect2, aVar);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public final Bitmap p() {
        g6.b bVar;
        String str;
        Bitmap bitmapDecodeStream;
        HashSet hashSet;
        String str2 = this.f5299n.f5270g;
        k kVar = this.f5298m;
        if (kVar.getCallback() == null) {
            bVar = null;
        } else {
            g6.b bVar2 = kVar.f4938i;
            if (bVar2 != null) {
                Drawable.Callback callback = kVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                Context context2 = bVar2.f11472a;
                if (!((context == null && context2 == null) || context2.equals(context))) {
                    kVar.f4938i = null;
                }
            }
            if (kVar.f4938i == null) {
                kVar.f4938i = new g6.b(kVar.getCallback(), kVar.f4939j, kVar.f4932b.d);
            }
            bVar = kVar.f4938i;
        }
        if (bVar == null) {
            return null;
        }
        String str3 = bVar.f11473b;
        m mVar = bVar.f11474c.get(str2);
        if (mVar == null) {
            return null;
        }
        Bitmap bitmap = mVar.d;
        if (bitmap != null) {
            return bitmap;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        String str4 = mVar.f4977c;
        if (!str4.startsWith("data:") || str4.indexOf("base64,") <= 0) {
            try {
                if (TextUtils.isEmpty(str3)) {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
                bitmapDecodeStream = BitmapFactory.decodeStream(bVar.f11472a.getAssets().open(str3 + str4), null, options);
                int i10 = mVar.f4975a;
                int i11 = mVar.f4976b;
                g.a aVar = g.f14383a;
                if (bitmapDecodeStream.getWidth() != i10 || bitmapDecodeStream.getHeight() != i11) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                    bitmapDecodeStream.recycle();
                    bitmapDecodeStream = bitmapCreateScaledBitmap;
                }
            } catch (IOException e4) {
                e = e4;
                str = "Unable to open asset.";
                m6.c.f14372a.getClass();
                hashSet = m6.b.f14371a;
                if (hashSet.contains(str)) {
                    return null;
                }
                Log.w("LOTTIE", str, e);
                hashSet.add(str);
                return null;
            }
        } else {
            try {
                byte[] bArrDecode = Base64.decode(str4.substring(str4.indexOf(44) + 1), 0);
                bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            } catch (IllegalArgumentException e10) {
                e = e10;
                str = "data URL did not have correct base64 format.";
                m6.c.f14372a.getClass();
                hashSet = m6.b.f14371a;
                if (hashSet.contains(str)) {
                    return null;
                }
                Log.w("LOTTIE", str, e);
                hashSet.add(str);
                return null;
            }
        }
        Bitmap bitmap2 = bitmapDecodeStream;
        synchronized (g6.b.d) {
            bVar.f11474c.get(str2).d = bitmap2;
        }
        return bitmap2;
    }
}
