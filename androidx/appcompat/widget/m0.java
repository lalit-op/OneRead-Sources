package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static m0 f2455i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, t3.i<ColorStateList>> f2457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t3.h<String, d> f2458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t3.i<String> f2459c;
    public final WeakHashMap<Context, t3.e<WeakReference<Drawable.ConstantState>>> d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f2460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f2462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f2454h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f2456j = new c();

    public static class a implements d {
        @Override // androidx.appcompat.widget.m0.d
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return t0.a.g(context, theme, context.getResources(), attributeSet, xmlResourceParser);
            } catch (Exception e4) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e4);
                return null;
            }
        }
    }

    public static class b implements d {
        @Override // androidx.appcompat.widget.m0.d
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                k5.b bVar = new k5.b(context);
                bVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return bVar;
            } catch (Exception e4) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e4);
                return null;
            }
        }
    }

    public static class c extends t3.f<Integer, PorterDuffColorFilter> {
        public c() {
            super(6);
        }
    }

    public interface d {
        Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface e {
    }

    public static class f implements d {
        @Override // androidx.appcompat.widget.m0.d
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                k5.f fVar = new k5.f();
                fVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return fVar;
            } catch (Exception e4) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e4);
                return null;
            }
        }
    }

    public static synchronized m0 d() {
        if (f2455i == null) {
            m0 m0Var = new m0();
            f2455i = m0Var;
            if (Build.VERSION.SDK_INT < 24) {
                m0Var.a("vector", new f());
                m0Var.a("animated-vector", new b());
                m0Var.a("animated-selector", new a());
            }
        }
        return f2455i;
    }

    public static synchronized PorterDuffColorFilter h(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        c cVar = f2456j;
        cVar.getClass();
        int i11 = (i10 + 31) * 31;
        porterDuffColorFilter = cVar.get(Integer.valueOf(mode.hashCode() + i11));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i10, mode);
            cVar.put(Integer.valueOf(mode.hashCode() + i11), porterDuffColorFilter);
        }
        return porterDuffColorFilter;
    }

    public final void a(String str, d dVar) {
        if (this.f2458b == null) {
            this.f2458b = new t3.h<>();
        }
        this.f2458b.put(str, dVar);
    }

    public final synchronized void b(Context context, long j10, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            t3.e<WeakReference<Drawable.ConstantState>> eVar = this.d.get(context);
            if (eVar == null) {
                eVar = new t3.e<>();
                this.d.put(context, eVar);
            }
            eVar.f(j10, new WeakReference<>(constantState));
        }
    }

    public final Drawable c(Context context, int i10) {
        if (this.f2460e == null) {
            this.f2460e = new TypedValue();
        }
        TypedValue typedValue = this.f2460e;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j10);
        if (drawableE != null) {
            return drawableE;
        }
        LayerDrawable layerDrawable = (this.f2462g != null && i10 == R.drawable.abc_cab_background_top_material) ? new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)}) : null;
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j10, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j10) {
        t3.e<WeakReference<Drawable.ConstantState>> eVar = this.d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j10, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iN = a.m.n(eVar.f16192b, eVar.d, j10);
            if (iN >= 0) {
                Object[] objArr = eVar.f16193c;
                Object obj = objArr[iN];
                Object obj2 = t3.e.f16190e;
                if (obj != obj2) {
                    objArr[iN] = obj2;
                    eVar.f16191a = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i10) {
        return g(context, i10, false);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0199  */
    /* JADX WARN: Code duplicated, block: B:93:0x019a A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:16:0x002d, B:18:0x0032, B:20:0x0038, B:22:0x003e, B:25:0x004c, B:29:0x005d, B:31:0x0061, B:32:0x0068, B:60:0x00ea, B:62:0x00f0, B:64:0x00f8, B:66:0x00fe, B:68:0x0104, B:69:0x0108, B:76:0x011d, B:74:0x0119, B:78:0x0123, B:82:0x013a, B:89:0x0170, B:93:0x019a, B:100:0x01a7, B:35:0x0082, B:37:0x0086, B:39:0x0092, B:40:0x009a, B:45:0x00a6, B:47:0x00b9, B:49:0x00c3, B:52:0x00cf, B:53:0x00d6, B:55:0x00d8, B:57:0x00e1, B:28:0x0056, B:6:0x0008, B:8:0x0013, B:10:0x0017, B:103:0x01ac, B:104:0x01b5), top: B:108:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (((r0 instanceof k5.f) || "android.graphics.drawable.VectorDrawable".equals(r0.getClass().getName())) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized android.graphics.drawable.Drawable g(android.content.Context r13, int r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.m0.g(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    public final synchronized ColorStateList i(Context context, int i10) {
        ColorStateList colorStateList;
        t3.i<ColorStateList> iVar;
        try {
            WeakHashMap<Context, t3.i<ColorStateList>> weakHashMap = this.f2457a;
            ColorStateList colorStateListC = null;
            colorStateList = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : (ColorStateList) iVar.d(i10, null);
            if (colorStateList == null) {
                e eVar = this.f2462g;
                if (eVar != null) {
                    colorStateListC = ((g.a) eVar).c(context, i10);
                }
                if (colorStateListC != null) {
                    if (this.f2457a == null) {
                        this.f2457a = new WeakHashMap<>();
                    }
                    t3.i<ColorStateList> iVar2 = this.f2457a.get(context);
                    if (iVar2 == null) {
                        iVar2 = new t3.i<>();
                        this.f2457a.put(context, iVar2);
                    }
                    iVar2.a(i10, colorStateListC);
                }
                colorStateList = colorStateListC;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return colorStateList;
    }

    public final synchronized void j(Context context) {
        t3.e<WeakReference<Drawable.ConstantState>> eVar = this.d.get(context);
        if (eVar != null) {
            eVar.b();
        }
    }

    public final synchronized void k(g.a aVar) {
        this.f2462g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public final boolean l(Context context, int i10, Drawable drawable) {
        int iRound;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        e eVar = this.f2462g;
        if (eVar == null) {
            return false;
        }
        g.a aVar = (g.a) eVar;
        PorterDuff.Mode mode = g.f2292b;
        if (g.a.a(aVar.f2295a, i10)) {
            i12 = R.attr.colorControlNormal;
        } else if (g.a.a(aVar.f2297c, i10)) {
            i12 = R.attr.colorControlActivated;
        } else {
            if (!g.a.a(aVar.d, i10)) {
                if (i10 == R.drawable.abc_list_divider_mtrl_alpha) {
                    iRound = Math.round(40.8f);
                    i11 = android.R.attr.colorForeground;
                    z10 = true;
                } else if (i10 != R.drawable.abc_dialog_material_background) {
                    iRound = -1;
                    i11 = 0;
                    z10 = false;
                }
                if (z10) {
                    if (g0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(g.c(v0.c(context, i11), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return true;
                }
                return false;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i12 = android.R.attr.colorBackground;
        }
        i11 = i12;
        iRound = -1;
        z10 = true;
        if (z10) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(g.c(v0.c(context, i11), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return true;
        }
        return false;
    }
}
