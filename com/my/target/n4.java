package com.my.target;

import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class n4 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final boolean f9494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final boolean f9495b;

        static {
            boolean z10;
            try {
                Class.forName(h1.class.getName());
                z10 = true;
            } catch (Throwable unused) {
                c9.a("ExoPlayer doesn't exist, add ExoPlayer dependency to play video");
                z10 = false;
            }
            f9494a = z10;
            f9495b = true;
        }
    }

    public static t a(boolean z10, Context context) {
        if (z10) {
            try {
                if (a()) {
                    return h1.a(context);
                }
            } catch (Throwable th2) {
                c9.b("MediaUtils error: exception occurred while creating ExoVideoPlayer: " + th2.getMessage());
            }
        }
        return c1.c();
    }

    public static boolean a() {
        return a.f9494a;
    }

    public static float[] a(float f10, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = (f10 / 100.0f) * fArr[i10];
        }
        return fArr2;
    }

    public static <T extends l4> float[] a(m4<T> m4Var, float f10) {
        float fY;
        TreeSet treeSet = new TreeSet();
        for (k4<T> k4Var : m4Var.d()) {
            float point = k4Var.getPoint();
            float pointP = k4Var.getPointP();
            if (pointP >= 0.0f && pointP <= 100.0f) {
                point = (pointP / 100.0f) * f10;
            } else if (point < 0.0f || point > f10) {
                c9.a("MediaUtils: Midroll banner " + k4Var.getId() + " excluded, had point=" + point + ", pointP=" + pointP + ", content duration=" + f10);
            }
            float fRound = Math.round(point * 10.0f) / 10.0f;
            k4Var.setPoint(fRound);
            treeSet.add(Float.valueOf(fRound));
        }
        for (p pVar : m4Var.g()) {
            float fY2 = pVar.y();
            float fZ = pVar.z();
            if (fZ >= 0.0f && fZ <= 100.0f) {
                fY = (fZ / 100.0f) * f10;
            } else if (fY2 < 0.0f || fY2 > f10) {
                c9.a("MediaUtils: Midroll service " + pVar.s() + " excluded, had point=" + fY2 + ", pointP=" + fZ + ", content duration=" + f10);
            } else {
                fY = pVar.y();
            }
            float fRound2 = Math.round(fY * 10.0f) / 10.0f;
            pVar.b(fRound2);
            treeSet.add(Float.valueOf(fRound2));
        }
        float[] fArr = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = ((Float) it.next()).floatValue();
            i10++;
        }
        return fArr;
    }

    public static <T extends l4> float[] a(m4<T> m4Var, float[] fArr, float f10) {
        return (fArr == null || fArr.length == 0) ? a(m4Var, f10) : b(m4Var, fArr, f10);
    }

    public static boolean b() {
        return a.f9495b;
    }

    public static <T extends l4> float[] b(m4<T> m4Var, float[] fArr, float f10) {
        String str;
        String str2;
        Arrays.sort(fArr);
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        int i11 = 0;
        for (k4<T> k4Var : m4Var.d()) {
            if (i11 >= fArr.length) {
                str2 = "MediaUtils: Midroll mediabanner missing - not enough user midPoints";
            } else {
                float f11 = fArr[i11];
                if (f11 > f10) {
                    str2 = "MediaUtils: Cannot set midPoint " + f11 + " - out of duration";
                } else {
                    k4Var.setPoint(f11);
                    treeSet.add(Float.valueOf(f11));
                    if (!"statistics".equals(k4Var.getType())) {
                        i11++;
                    }
                }
            }
            c9.a(str2);
            k4Var.setPoint(-1.0f);
        }
        for (p pVar : m4Var.g()) {
            if (i11 >= fArr.length) {
                str = "MediaUtils: Midroll service missing - not enough user midPoints";
            } else {
                float f12 = fArr[i11];
                if (f12 > f10) {
                    str = "MediaUtils: Cannot set midPoint " + f12 + " - out of duration";
                } else {
                    pVar.b(f12);
                    treeSet.add(Float.valueOf(f12));
                    i11++;
                }
            }
            c9.a(str);
            pVar.b(-1.0f);
        }
        float[] fArr2 = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            fArr2[i10] = ((Float) it.next()).floatValue();
            i10++;
        }
        return fArr2;
    }
}
