package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WeakHashMap<ImageView, ImageData> f8941f = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ImageData> f8942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f8943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8944c;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8945e;

    public interface a {
        void a(boolean z10);
    }

    public d2(List<ImageData> list) {
        this.f8942a = list;
    }

    public static d2 a(ImageData imageData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageData);
        return new d2(arrayList);
    }

    public static d2 a(List<ImageData> list) {
        return new d2(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        c(context);
        a();
    }

    public static void a(Bitmap bitmap, ImageView imageView) {
        if (imageView instanceof k8) {
            ((k8) imageView).setImageBitmap(bitmap, true);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public static void a(ImageData imageData, ImageView imageView) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            c9.b("ImageLoader: Method cancel called from worker thread");
            return;
        }
        WeakHashMap<ImageView, ImageData> weakHashMap = f8941f;
        if (weakHashMap.get(imageView) == imageData) {
            weakHashMap.remove(imageView);
        }
    }

    public static void a(ImageData imageData, ImageView imageView, a aVar) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            c9.b("ImageLoader: Method loadAndDisplay called from worker thread");
            return;
        }
        WeakHashMap<ImageView, ImageData> weakHashMap = f8941f;
        if (weakHashMap.get(imageView) == imageData) {
            return;
        }
        weakHashMap.remove(imageView);
        if (imageData.getBitmap() != null) {
            a(imageData.getBitmap(), imageView);
            return;
        }
        weakHashMap.put(imageView, imageData);
        a(imageData).a(new ye.b(new WeakReference(imageView), imageData, aVar)).b(imageView.getContext());
    }

    public static /* synthetic */ void a(WeakReference weakReference, ImageData imageData, a aVar, boolean z10) {
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView != null) {
            WeakHashMap<ImageView, ImageData> weakHashMap = f8941f;
            if (imageData == weakHashMap.get(imageView)) {
                weakHashMap.remove(imageView);
                Bitmap bitmap = imageData.getBitmap();
                if (bitmap != null) {
                    a(bitmap, imageView);
                }
            }
        }
        if (aVar != null) {
            aVar.a(imageData.getBitmap() != null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        a aVar = this.f8943b;
        if (aVar != null) {
            aVar.a(true);
            this.f8943b = null;
        }
    }

    public static void b(ImageData imageData, ImageView imageView) {
        a(imageData, imageView, (a) null);
    }

    public d2 a(int i10, String str) {
        this.d = i10;
        this.f8945e = str;
        return this;
    }

    public d2 a(a aVar) {
        this.f8943b = aVar;
        return this;
    }

    public final void a() {
        if (this.f8943b == null) {
            return;
        }
        z.c(new defpackage.a(this, 17));
    }

    public void a(String str, String str2, Context context) {
        i4 i4VarB = i4.a("Bad value").e(str).a(Math.max(this.d, 0)).b(str2);
        String str3 = this.f8945e;
        if (str3 == null) {
            str3 = null;
        }
        i4VarB.c(str3).b(context);
    }

    public void b(Context context) {
        if (this.f8942a.isEmpty()) {
            a();
        } else {
            z.a(new androidx.appcompat.app.d.a(6, this, context.getApplicationContext()));
        }
    }

    public void c(Context context) {
        String url;
        Bitmap bitmapA;
        if (z.a()) {
            c9.b("ImageLoader: Method loadSync called from main thread");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        r1 r1VarD = this.f8944c ? r1.d() : r1.e();
        for (ImageData imageData : this.f8942a) {
            if (imageData.getBitmap() == null && (bitmapA = r1VarD.a((url = imageData.getUrl()), (String) null, applicationContext)) != null) {
                imageData.setData(bitmapA);
                int width = bitmapA.getWidth();
                int height = bitmapA.getHeight();
                if (imageData.getHeight() == 0 || imageData.getWidth() == 0) {
                    imageData.setHeight(height);
                    imageData.setWidth(width);
                }
                int width2 = imageData.getWidth();
                int height2 = imageData.getHeight();
                if (width2 != width || height2 != height) {
                    String str = String.format(Locale.getDefault(), "JSON image params (%d x %d) differ than loaded bitmap params (%d x %d)", Integer.valueOf(width2), Integer.valueOf(height2), Integer.valueOf(width), Integer.valueOf(height));
                    c9.d(str);
                    a(str, url, context);
                }
            }
        }
    }
}
