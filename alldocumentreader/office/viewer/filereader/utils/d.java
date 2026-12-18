package alldocumentreader.office.viewer.filereader.utils;

import com.google.firebase.storage.StorageRegistrar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements qd.f, ka.l.a {
    public /* synthetic */ d() {
    }

    public /* synthetic */ d(int i10, long j10, u8.b.a aVar) {
    }

    public static String a(int i10, String str, int i11) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String b(String str, int i10) {
        return str + i10;
    }

    public static String c(String str, int i10, String str2, int i11) {
        return str + i10 + str2 + i11;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String e(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static StringBuilder f(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static void h(Class cls, StringBuffer stringBuffer, String str) {
        stringBuffer.append(cls.getName());
        stringBuffer.append(str);
    }

    @Override // qd.f
    public Object g(qd.s sVar) {
        return StorageRegistrar.lambda$getComponents$0(sVar);
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        ((u8.b) obj).d();
    }
}
