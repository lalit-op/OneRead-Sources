package b0;

import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f4625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f4626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f4627c;
    public static boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f4628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f4629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f4630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f4631h;

    public static void a(Object obj) {
        LongSparseArray longSparseArray;
        if (!d) {
            try {
                f4627c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e4) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e4);
            }
            d = true;
        }
        Class<?> cls = f4627c;
        if (cls == null) {
            return;
        }
        if (!f4629f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f4628e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e10);
            }
            f4629f = true;
        }
        Field field = f4628e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e11) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e11);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
