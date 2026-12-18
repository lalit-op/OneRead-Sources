package a;

import android.graphics.Path;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import com.google.android.exoplayer2.n0;
import com.my.target.c9;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import u8.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements com.google.common.base.c, ka.l.a {
    public /* synthetic */ j() {
    }

    public /* synthetic */ j(u8.b.a aVar, n0 n0Var, int i10) {
    }

    public static int a(int i10, int i11, int i12) {
        return i10 | i11 | i12 | 0 | 128;
    }

    public static float b(Float f10, float f11, float f12) {
        return (f10.floatValue() * f11) + f12;
    }

    public static int c(float f10, float f11, Path path, float f12, Rect rect) {
        path.lineTo(f12, f10 - f11);
        return rect.centerX();
    }

    public static int d(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static int e(Path path, float f10, float f11, Rect rect, int i10) {
        path.lineTo(f10, f11);
        return rect.centerX() - i10;
    }

    public static int f(String str, int i10) {
        return String.valueOf(str).length() + i10;
    }

    public static int g(String str, int i10, int i11) {
        return (str.hashCode() + i10) * i11;
    }

    public static String h(String str, int i10, String str2) {
        return str + i10 + str2;
    }

    public static String i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        fd.b.t(str, str2);
        String strT = fd.b.t(str3, str4);
        fd.b.t(str5, str6);
        fd.b.t(str7, str8);
        return strT;
    }

    public static String j(StringBuilder sb2, int i10, String str) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static /* synthetic */ Iterator k() {
        try {
            return Arrays.asList(new kotlinx.coroutines.android.b()).iterator();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public static /* bridge */ /* synthetic */ void l(int i10, int i11, Class cls) {
        throw null;
    }

    public static void m(int i10, StringBuffer stringBuffer, String str) {
        stringBuffer.append(HexDump.shortToHex(i10));
        stringBuffer.append(str);
    }

    public static void n(Throwable th2, StringBuilder sb2) {
        sb2.append(th2.getMessage());
        c9.a(sb2.toString());
    }

    @Override // com.google.common.base.c
    public Object apply(Object obj) {
        return new w((ka.c) obj);
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        ((u8.b) obj).s();
    }
}
