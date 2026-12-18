package g4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.google.ads.ADRequestList;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class<?> f11454a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Constructor<?> f11455b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f11456c = null;
    public static Method d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f11457e = false;

    public static boolean g(Object obj, String str, int i10, boolean z10) {
        h();
        try {
            return ((Boolean) f11456c.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static void h() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f11457e) {
            return;
        }
        f11457e = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi21Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f11455b = constructor;
        f11454a = cls;
        f11456c = method2;
        d = method;
    }

    @Override // g4.k
    public Typeface a(Context context, f4.d.b bVar, Resources resources, int i10) {
        h();
        try {
            Object objNewInstance = f11455b.newInstance(new Object[0]);
            for (f4.d.c cVar : bVar.f11017a) {
                File fileD = l.d(context);
                if (fileD == null) {
                    return null;
                }
                try {
                    if (!l.b(fileD, resources, cVar.f11022f)) {
                        fileD.delete();
                        return null;
                    }
                    boolean zG = g(objNewInstance, fileD.getPath(), cVar.f11019b, cVar.f11020c);
                    fileD.delete();
                    if (!zG) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    fileD.delete();
                    return null;
                } catch (Throwable th2) {
                    fileD.delete();
                    throw th2;
                }
            }
            h();
            try {
                Object objNewInstance2 = Array.newInstance(f11454a, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) d.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // g4.k
    public Typeface b(Context context, k4.l[] lVarArr, int i10) {
        File file;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(f(i10, lVarArr).f13244a, ADRequestList.ORDER_R, null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (ErrnoException unused) {
            }
            if (file != null && file.canRead()) {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceC = c(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceC;
            } catch (Throwable th4) {
                try {
                    fileInputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
