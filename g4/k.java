package g4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class k {

    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public k() {
        new ConcurrentHashMap();
    }

    public static <T> T e(T[] tArr, int i10, a<T> aVar) {
        int i11 = (i10 & 1) == 0 ? 400 : 700;
        boolean z10 = (i10 & 2) != 0;
        T t = null;
        int i12 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        for (T t10 : tArr) {
            int iAbs = (Math.abs(aVar.a(t10) - i11) * 2) + (aVar.b(t10) == z10 ? 0 : 1);
            if (t == null || i12 > iAbs) {
                t = t10;
                i12 = iAbs;
            }
        }
        return t;
    }

    public Typeface a(Context context, f4.d.b bVar, Resources resources, int i10) {
        throw null;
    }

    public Typeface b(Context context, k4.l[] lVarArr, int i10) {
        throw null;
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.b(fileD, resources, i10)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public k4.l f(int i10, k4.l[] lVarArr) {
        return (k4.l) e(lVarArr, i10, new j());
    }
}
