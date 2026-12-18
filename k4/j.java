package k4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3.f<String, Typeface> f13237a = new t3.f<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f13238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13239c;
    public static final t3.h<String, ArrayList<m4.a<a>>> d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f13240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13241b;

        public a(int i10) {
            this.f13240a = null;
            this.f13241b = i10;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f13240a = typeface;
            this.f13241b = 0;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, Constants.CP_MAC_ROMAN, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new m());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f13238b = threadPoolExecutor;
        f13239c = new Object();
        d = new t3.h<>();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034 A[EDGE_INSN: B:21:0x0034->B:25:0x003c BREAK  A[LOOP:0: B:17:0x002a->B:23:0x0038]] */
    public static a a(String str, Context context, e eVar, int i10) {
        int i11;
        t3.f<String, Typeface> fVar = f13237a;
        Typeface typeface = fVar.get(str);
        if (typeface != null) {
            return new a(typeface);
        }
        try {
            k kVarA = d.a(context, eVar);
            int i12 = 1;
            l[] lVarArr = kVarA.f13243b;
            int i13 = kVarA.f13242a;
            if (i13 != 0) {
                if (i13 != 1) {
                    i11 = -3;
                    break;
                }
                i11 = -2;
            } else {
                if (lVarArr == null || lVarArr.length == 0) {
                    i11 = i12;
                    break;
                }
                int length = lVarArr.length;
                i12 = 0;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        i11 = i12;
                        break;
                    }
                    int i15 = lVarArr[i14].f13247e;
                    if (i15 != 0) {
                        if (i15 >= 0) {
                            i11 = i15;
                            break;
                        }
                        i11 = -3;
                        break;
                    }
                    i14++;
                }
            }
            if (i11 != 0) {
                return new a(i11);
            }
            Typeface typefaceB = g4.d.f11452a.b(context, lVarArr, i10);
            if (typefaceB == null) {
                return new a(-3);
            }
            fVar.put(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }
}
