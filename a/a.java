package a;

import android.os.Process;
import android.util.Log;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.ArrayList;
import qd.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements qd.f, ka.l.a {
    public /* synthetic */ a() {
    }

    public /* synthetic */ a(u8.b.a aVar, long j10) {
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 * f11) / f12) * f13;
    }

    public static c1.b b(ArrayList arrayList, c1.b bVar) {
        arrayList.add(bVar);
        return new c1.b();
    }

    public static RuntimeException c(int i10, String str) {
        Process.killProcess(Process.myPid());
        System.exit(i10);
        return new RuntimeException(str);
    }

    public static String d(String str, String str2) {
        return str + str2;
    }

    public static String e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        kotlin.jvm.internal.f.f(str3, fd.b.t(str, str2));
        String strT = fd.b.t(str4, str5);
        fd.b.t(str6, str7);
        fd.b.t(str8, str9);
        return strT;
    }

    public static StringBuilder f(int i10, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2;
    }

    public static StringBuilder h(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static StringBuilder i(String str, int i10, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder j(String str, int i10, String str2, int i11, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder k(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder l(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static void m(int i10, String str, int i11, String str2) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        Log.w(str2, sb2.toString());
    }

    @Override // qd.f
    public Object g(s sVar) {
        return ExecutorsRegistrar.f8390b.get();
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        ((u8.b) obj).h();
    }
}
