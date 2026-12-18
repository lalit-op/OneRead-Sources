package a;

import android.graphics.Path;
import android.graphics.Rect;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.HashMap;
import qd.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements qd.f, ka.l.a {
    public /* synthetic */ i() {
    }

    public /* synthetic */ i(u8.b.a aVar, int i10, int i11) {
    }

    public static double a(double d, double d10, double d11, double d12) {
        return ((d - d10) * d11) + d12;
    }

    public static float b(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static int c(float f10, float f11, Path path, float f12, Rect rect) {
        path.lineTo(f12, f10 + f11);
        return rect.centerX();
    }

    public static int d(Path path, float f10, float f11, Rect rect, int i10) {
        path.lineTo(f10, f11);
        return rect.centerX() + i10;
    }

    public static int e(Float f10, float f11) {
        return Math.round(f10.floatValue() * f11);
    }

    public static String f(int i10, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String h(String str, int i10, String str2, int i11, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static String i(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String j(String str, String str2, String str3, String str4, String str5, String str6) {
        String strT = fd.b.t(str, str2);
        fd.b.t(str3, str4);
        fd.b.t(str5, str6);
        return strT;
    }

    public static sb.a k(Parcel parcel) {
        sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
        parcel.recycle();
        return aVarR;
    }

    public static void l(int i10, HashMap map, String str, int i11, String str2, int i12, String str3, int i13, String str4) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
        map.put(str3, Integer.valueOf(i12));
        map.put(str4, Integer.valueOf(i13));
    }

    public static /* bridge */ /* synthetic */ void m(Object obj, int i10, int i11, int i12) {
        throw null;
    }

    public static void n(String str, String str2, v6.a aVar, String str3, String str4) {
        String strT = fd.b.t(str, str2);
        aVar.getClass();
        v6.a.a(str3, str4, strT);
    }

    public static void o(StringBuilder sb2, int i10, String str, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(str2);
    }

    @Override // qd.f
    public Object g(s sVar) {
        return ExecutorsRegistrar.f8389a.get();
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        ((u8.b) obj).j();
    }
}
