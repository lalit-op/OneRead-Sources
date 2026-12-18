package g4;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.ads.ADRequestList;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f11461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Constructor<?> f11462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f11463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f11464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f11465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f11466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f11467l;

    public g() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodM;
        Method methodN;
        Method method2;
        Method methodO;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodM = m(cls);
            methodN = n(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodO = o(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e4.getClass().getName()), e4);
            cls = null;
            method = null;
            constructor = null;
            methodM = null;
            methodN = null;
            method2 = null;
            methodO = null;
        }
        this.f11461f = cls;
        this.f11462g = constructor;
        this.f11463h = methodM;
        this.f11464i = methodN;
        this.f11465j = method2;
        this.f11466k = method;
        this.f11467l = methodO;
    }

    public static Method m(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method n(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    @Override // g4.e, g4.k
    public final Typeface a(Context context, f4.d.b bVar, Resources resources, int i10) {
        Object objNewInstance;
        if (!l()) {
            return super.a(context, bVar, resources, i10);
        }
        try {
            objNewInstance = this.f11462g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (f4.d.c cVar : bVar.f11017a) {
            if (!i(context, objNewInstance, cVar.f11018a, cVar.f11021e, cVar.f11019b, cVar.f11020c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.d))) {
                try {
                    this.f11466k.invoke(objNewInstance, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (k(objNewInstance)) {
            return j(objNewInstance);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    @Override // g4.e, g4.k
    public final Typeface b(Context context, k4.l[] lVarArr, int i10) {
        Object objNewInstance;
        Typeface typefaceJ;
        boolean zBooleanValue;
        if (lVarArr.length < 1) {
            return null;
        }
        if (!l()) {
            k4.l lVarF = f(i10, lVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarF.f13244a, ADRequestList.ORDER_R, null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarF.f13246c).setItalic(lVarF.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (k4.l lVar : lVarArr) {
            if (lVar.f13247e == 0) {
                Uri uri = lVar.f13244a;
                if (!map.containsKey(uri)) {
                    map.put(uri, l.e(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        try {
            objNewInstance = this.f11462g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        int length = lVarArr.length;
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            Method method = this.f11466k;
            if (i11 >= length) {
                if (!z10) {
                    try {
                        method.invoke(objNewInstance, new Object[0]);
                        return null;
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        return null;
                    }
                }
                if (k(objNewInstance) && (typefaceJ = j(objNewInstance)) != null) {
                    return Typeface.create(typefaceJ, i10);
                }
                return null;
            }
            k4.l lVar2 = lVarArr[i11];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f13244a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f11464i.invoke(objNewInstance, byteBuffer, Integer.valueOf(lVar2.f13245b), null, Integer.valueOf(lVar2.f13246c), Integer.valueOf(lVar2.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused4) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    try {
                        method.invoke(objNewInstance, new Object[0]);
                        return null;
                    } catch (IllegalAccessException | InvocationTargetException unused5) {
                        return null;
                    }
                }
                z10 = true;
            }
            i11++;
        }
    }

    @Override // g4.k
    public final Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        Object objNewInstance;
        if (!l()) {
            return super.d(context, resources, i10, str, i11);
        }
        try {
            objNewInstance = this.f11462g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        if (!i(context, objNewInstance, str, 0, -1, -1, null)) {
            try {
                this.f11466k.invoke(objNewInstance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (k(objNewInstance)) {
            return j(objNewInstance);
        }
        return null;
    }

    public final boolean i(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f11463h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f11461f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f11467l.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.f11465j.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean l() {
        Method method = this.f11463h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public Method o(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
