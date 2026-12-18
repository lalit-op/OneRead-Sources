package xa;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.util.Map;
import wa.u2;
import ya.h1;
import ya.v;

/* JADX INFO: loaded from: classes.dex */
public final class i extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.b f18757a;

    public /* synthetic */ i(com.google.android.gms.ads.internal.overlay.b bVar) {
        this.f18757a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0079  */
    @Override // ya.v
    public final void zza() {
        BitmapDrawable bitmapDrawable;
        androidx.appcompat.widget.r rVar = va.q.B.f17177v;
        com.google.android.gms.ads.internal.overlay.b bVar = this.f18757a;
        Bitmap bitmap = (Bitmap) ((Map) rVar.f2473a).get(Integer.valueOf(bVar.f7060b.f7046o.f17138f));
        if (bitmap != null) {
            va.i iVar = bVar.f7060b.f7046o;
            boolean z10 = iVar.d;
            Activity activity = bVar.f7059a;
            if (z10) {
                float f10 = iVar.f17137e;
                if (f10 <= 0.0f || f10 > 25.0f) {
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                } else {
                    try {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                        RenderScript renderScriptCreate = RenderScript.create(activity);
                        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                        scriptIntrinsicBlurCreate.setRadius(f10);
                        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                        bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapCreateBitmap);
                    } catch (RuntimeException unused) {
                        bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
                    }
                }
            } else {
                bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmap);
            }
            h1.f19160i.post(new u2(this, bitmapDrawable));
        }
    }
}
