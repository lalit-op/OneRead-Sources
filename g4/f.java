package g4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f11458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor<?> f11459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f11460c;
    public static final Method d;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi24Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f11459b = constructor;
        f11458a = cls;
        f11460c = method2;
        d = method;
    }

    public static boolean g(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) f11460c.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // g4.k
    public final Typeface a(Context context, f4.d.b bVar, Resources resources, int i10) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f11459b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (f4.d.c cVar : bVar.f11017a) {
            int i11 = cVar.f11022f;
            File fileD = l.d(context);
            if (fileD == null) {
                map = null;
            } else {
                try {
                    if (l.b(fileD, resources, i11)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileD);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                        fileD.delete();
                    } else {
                        fileD.delete();
                        map = null;
                    }
                } catch (Throwable th4) {
                    fileD.delete();
                    throw th4;
                }
            }
            if (map == null || !g(objNewInstance, map, cVar.f11021e, cVar.f11019b, cVar.f11020c)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(f11458a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            return (Typeface) d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    @Override // g4.k
    public final Typeface b(Context context, k4.l[] lVarArr, int i10) {
        Object objNewInstance;
        Typeface typeface;
        try {
            objNewInstance = f11459b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        t3.h hVar = new t3.h();
        for (k4.l lVar : lVarArr) {
            Uri uri = lVar.f13244a;
            ByteBuffer byteBufferE = (ByteBuffer) hVar.getOrDefault(uri, null);
            if (byteBufferE == null) {
                byteBufferE = l.e(context, uri);
                hVar.put(uri, byteBufferE);
            }
            if (byteBufferE == null || !g(objNewInstance, byteBufferE, lVar.f13245b, lVar.f13246c, lVar.d)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(f11458a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            typeface = (Typeface) d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            typeface = null;
        }
        if (typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i10);
    }
}
