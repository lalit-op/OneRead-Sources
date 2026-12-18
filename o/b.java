package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f14928e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderScript f14929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScriptIntrinsicBlur f14930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Allocation f14931c;
    public Allocation d;

    @Override // o.c
    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.f14931c.copyFrom(bitmap);
        this.f14930b.setInput(this.f14931c);
        this.f14930b.forEach(this.d);
        this.d.copyTo(bitmap2);
    }

    @Override // o.c
    public final boolean g(Context context, Bitmap bitmap, float f10) {
        if (this.f14929a == null) {
            try {
                RenderScript renderScriptCreate = RenderScript.create(context);
                this.f14929a = renderScriptCreate;
                this.f14930b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            } catch (RSRuntimeException e4) {
                if (f14928e == null && context != null) {
                    f14928e = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
                }
                if (f14928e.equals(Boolean.TRUE)) {
                    throw e4;
                }
                release();
                return false;
            }
        }
        this.f14930b.setRadius(f10);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.f14929a, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        this.f14931c = allocationCreateFromBitmap;
        this.d = Allocation.createTyped(this.f14929a, allocationCreateFromBitmap.getType());
        return true;
    }

    @Override // o.c
    public final void release() {
        Allocation allocation = this.f14931c;
        if (allocation != null) {
            allocation.destroy();
            this.f14931c = null;
        }
        Allocation allocation2 = this.d;
        if (allocation2 != null) {
            allocation2.destroy();
            this.d = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f14930b;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f14930b = null;
        }
        RenderScript renderScript = this.f14929a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f14929a = null;
        }
    }
}
