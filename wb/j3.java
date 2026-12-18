package wb;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18073c;
    public final Bundle d;

    public j3(String str, String str2, Bundle bundle, long j10) {
        this.f18071a = str;
        this.f18072b = str2;
        this.d = bundle;
        this.f18073c = j10;
    }

    public static j3 b(s sVar) {
        return new j3(sVar.f18297a, sVar.f18299c, sVar.f18298b.s(), sVar.d);
    }

    public final s a() {
        return new s(this.f18071a, new q(new Bundle(this.d)), this.f18072b, this.f18073c);
    }

    public final String toString() {
        return "origin=" + this.f18072b + ",name=" + this.f18071a + ",params=" + this.d.toString();
    }
}
