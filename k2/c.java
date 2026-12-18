package k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;
import c7.l;
import com.airbnb.lottie.network.FileExtension;
import com.google.android.gms.ads.nonagon.signalgeneration.u;
import j7.n;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import w2.g;
import wb.d7;
import wb.i3;
import wb.j7;
import wb.l4;
import zb.x;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g2.d, o7.b, l8.b, j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13208a;

    public /* synthetic */ c() {
    }

    public /* synthetic */ c(Context context) {
        this.f13208a = context.getApplicationContext();
    }

    public /* synthetic */ c(Resources resources) {
        this.f13208a = resources;
    }

    public /* synthetic */ c(ViewGroup viewGroup) {
        this.f13208a = viewGroup.getOverlay();
    }

    public static String e(String str, FileExtension fileExtension, boolean z10) {
        StringBuilder sb2 = new StringBuilder("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        sb2.append(z10 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb2.toString();
    }

    @Override // g2.d
    public final a2.b a(int i10) {
        return null;
    }

    @Override // g2.d
    public final Rectangle b(long j10, Rectangle rectangle) {
        return null;
    }

    public final void c(Canvas canvas) {
        int i10;
        int i11;
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        canvas.save();
        n2.d dVar = ((g) this.f13208a).f17472a;
        s2.d dVar2 = dVar.f14675a.f14705k;
        ArrayList arrayList = dVar.x;
        s2.a[] aVarArr = arrayList != null ? (s2.a[]) arrayList.toArray(new s2.a[arrayList.size()]) : null;
        if (aVarArr != null && dVar2 != null) {
            for (s2.a aVar : aVarArr) {
                if (aVar.f15961b && ((i11 = aVar.f15968j) >= 0 || aVar.f15969k >= 0)) {
                    n2.e eVar = ((g) this.f13208a).f17472a.f14675a;
                    l2.a aVar2 = aVar.f15960a;
                    r2.e eVarA = dVar2.a(i11);
                    r2.e eVarA2 = dVar2.a(aVar.f15969k);
                    RectF rectFC = u2.a.f16410b.c((g) this.f13208a, aVar2.f13709a, aVar2.f13710b, aVar2.d);
                    if (eVarA != null) {
                        d(canvas, paintA, eVar, eVarA, rectFC);
                    }
                    if (eVarA2 != null) {
                        d(canvas, paintA, eVar, eVarA2, rectFC);
                    }
                }
                if (aVar.f15962c && ((i10 = aVar.f15970l) >= 0 || aVar.f15971m >= 0)) {
                    n2.e eVar2 = ((g) this.f13208a).f17472a.f14675a;
                    l2.a aVar3 = aVar.f15960a;
                    r2.e eVarA3 = dVar2.a(i10);
                    r2.e eVarA4 = dVar2.a(aVar.f15971m);
                    RectF rectFC2 = u2.a.f16410b.c((g) this.f13208a, aVar3.f13711c, aVar3.f13710b, aVar3.d);
                    if (eVarA3 != null) {
                        d(canvas, paintA, eVar2, eVarA3, rectFC2);
                    }
                    if (eVarA4 != null) {
                        d(canvas, paintA, eVar2, eVarA4, rectFC2);
                    }
                }
                if (aVar.f15967i >= 0) {
                    d(canvas, paintA, ((g) this.f13208a).f17472a.f14675a, dVar2.a(aVar.f15967i), u2.a.f16410b.e((g) this.f13208a, aVar.f15960a));
                }
            }
        }
        paintA.setColor(color);
        canvas.restore();
    }

    public final void d(Canvas canvas, Paint paint, n2.e eVar, r2.e eVar2, RectF rectF) {
        if (rectF.left > ((g) this.f13208a).f17473b.f17466b && eVar2.e() != 0) {
            eVar2.b();
            paint.setColor(eVar.g(eVar2.d.f15690a.f15688b, false));
            float f10 = rectF.left;
            canvas.drawRect(f10, rectF.top, f10 + 1.0f, rectF.bottom, paint);
        }
        if (rectF.top > ((g) this.f13208a).f17474c.f17463b && eVar2.g() != 0) {
            eVar2.b();
            paint.setColor(eVar.g(eVar2.d.f15691b.f15688b, false));
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.drawRect(f11, f12, rectF.right, f12 + 1.0f, paint);
        }
        if (rectF.right > ((g) this.f13208a).f17473b.f17466b && eVar2.f() != 0) {
            eVar2.b();
            paint.setColor(eVar.g(eVar2.d.f15692c.f15688b, false));
            float f13 = rectF.right;
            canvas.drawRect(f13, rectF.top, f13 + 1.0f, rectF.bottom, paint);
        }
        if (rectF.bottom <= ((g) this.f13208a).f17474c.f17463b || eVar2.d() == 0) {
            return;
        }
        eVar2.b();
        paint.setColor(eVar.g(eVar2.d.d.f15688b, false));
        float f14 = rectF.left;
        float f15 = rectF.bottom;
        canvas.drawRect(f14, f15, rectF.right, f15 + 1.0f, paint);
    }

    @Override // wb.j7
    public final void f(Bundle bundle, String str) {
        if (!TextUtils.isEmpty(str)) {
            ((d7) this.f13208a).zzaB().k(new u(this, str, bundle));
            return;
        }
        l4 l4Var = ((d7) this.f13208a).f17936l;
        if (l4Var != null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.b("_err", "AppId not known when logging event");
        }
    }

    public final File g() {
        File file = new File(((Context) this.f13208a).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // dh.a
    public final Object get() {
        String packageName = ((Context) ((dh.a) this.f13208a).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // g2.d
    public final androidx.appcompat.widget.wps.system.g getControl() {
        return ((Spreadsheet) this.f13208a).getControl();
    }

    @Override // g2.d
    public final i2.f getDocument() {
        return null;
    }

    @Override // g2.d
    public final byte getEditType() {
        return (byte) 1;
    }

    @Override // g2.d
    public final g2.c getHighlight() {
        return null;
    }

    @Override // g2.d
    public final w1.g getTextBox() {
        return null;
    }

    public final File h(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(g(), e(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStream.close();
            throw th3;
        }
    }

    @Override // o7.b
    public final l i(l lVar, a7.e eVar) {
        Resources resources = (Resources) this.f13208a;
        if (lVar == null) {
            return null;
        }
        return new n(resources, lVar);
    }

    public c(int i10) {
        Handler handler;
        Handler handlerCreateAsync;
        if (i10 == 9) {
            this.f13208a = new x();
            return;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (Build.VERSION.SDK_INT >= 28) {
            handlerCreateAsync = Handler.createAsync(mainLooper);
        } else {
            try {
                handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
            } catch (IllegalAccessException e4) {
                e = e4;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
            } catch (InstantiationException e10) {
                e = e10;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
            } catch (NoSuchMethodException e11) {
                e = e11;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
            } catch (InvocationTargetException e12) {
                Throwable cause = e12.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (!(cause instanceof Error)) {
                    throw new RuntimeException(cause);
                }
                throw ((Error) cause);
            }
            handlerCreateAsync = handler;
        }
        this.f13208a = handlerCreateAsync;
    }

    public /* synthetic */ c(Object obj) {
        this.f13208a = obj;
    }
}
