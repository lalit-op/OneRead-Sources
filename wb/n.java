package wb;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18212c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f18214f;

    public n(l4 l4Var, String str, String str2, String str3, long j10, long j11, q qVar) {
        com.google.android.gms.common.internal.l.e(str2);
        com.google.android.gms.common.internal.l.e(str3);
        com.google.android.gms.common.internal.l.h(qVar);
        this.f18210a = str2;
        this.f18211b = str3;
        this.f18212c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j10;
        this.f18213e = j11;
        if (j11 != 0 && j11 > j10) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.c(i3.l(str2), "Event created with reverse previous/current timestamps. appId, name", i3.l(str3));
        }
        this.f18214f = qVar;
    }

    public final n a(l4 l4Var, long j10) {
        return new n(l4Var, this.f18212c, this.f18210a, this.f18211b, this.d, j10, this.f18214f);
    }

    public final String toString() {
        return "Event{appId='" + this.f18210a + "', name='" + this.f18211b + "', params=" + this.f18214f.toString() + "}";
    }

    public n(l4 l4Var, String str, String str2, String str3, long j10, Bundle bundle) {
        q qVar;
        com.google.android.gms.common.internal.l.e(str2);
        com.google.android.gms.common.internal.l.e(str3);
        this.f18210a = str2;
        this.f18211b = str3;
        this.f18212c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j10;
        this.f18213e = 0L;
        if (bundle.isEmpty()) {
            qVar = new q(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.a("Param name can't be null");
                } else {
                    k7 k7Var = l4Var.f18134l;
                    l4.e(k7Var);
                    Object objG = k7Var.g(bundle2.get(next), next);
                    if (objG == null) {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18038i.b(l4Var.f18135m.e(next), "Param value can't be null");
                    } else {
                        k7 k7Var2 = l4Var.f18134l;
                        l4.e(k7Var2);
                        k7Var2.u(bundle2, next, objG);
                    }
                }
                it.remove();
            }
            qVar = new q(bundle2);
        }
        this.f18214f = qVar;
    }
}
