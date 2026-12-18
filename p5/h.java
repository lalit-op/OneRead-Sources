package p5;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f15208a;

    public static class a extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15209b;

        public a(int i10) {
            this.f15209b = i10;
        }

        @Override // p5.h
        public final void a(String str, String str2, Throwable... thArr) {
            if (this.f15209b <= 3) {
                if (thArr.length >= 1) {
                    Log.d(str, str2, thArr[0]);
                } else {
                    Log.d(str, str2);
                }
            }
        }

        @Override // p5.h
        public final void b(String str, String str2, Throwable... thArr) {
            if (this.f15209b <= 6) {
                if (thArr.length >= 1) {
                    Log.e(str, str2, thArr[0]);
                } else {
                    Log.e(str, str2);
                }
            }
        }

        @Override // p5.h
        public final void d(String str, String str2, Throwable... thArr) {
            if (this.f15209b <= 4) {
                if (thArr.length >= 1) {
                    Log.i(str, str2, thArr[0]);
                } else {
                    Log.i(str, str2);
                }
            }
        }

        @Override // p5.h
        public final void f(String str, String str2, Throwable... thArr) {
            if (this.f15209b <= 5) {
                if (thArr.length >= 1) {
                    Log.w(str, str2, thArr[0]);
                } else {
                    Log.w(str, str2);
                }
            }
        }
    }

    public static synchronized h c() {
        if (f15208a == null) {
            f15208a = new a(3);
        }
        return f15208a;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            str = str.substring(0, 20);
        }
        sb2.append(str);
        return sb2.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void f(String str, String str2, Throwable... thArr);
}
