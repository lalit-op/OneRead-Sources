package se;

import android.content.Context;
import qd.m;
import qd.s;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    public interface a<T> {
        String a(Context context);
    }

    public static qd.c<?> a(String str, String str2) {
        se.a aVar = new se.a(str, str2);
        qd.c.a aVarA = qd.c.a(d.class);
        aVarA.f15601e = 1;
        aVarA.f15602f = new qd.a(aVar, 0);
        return aVarA.b();
    }

    public static qd.c<?> b(final String str, final a<Context> aVar) {
        qd.c.a aVarA = qd.c.a(d.class);
        aVarA.f15601e = 1;
        aVarA.a(m.a(Context.class));
        aVarA.f15602f = new qd.f() { // from class: se.e
            @Override // qd.f
            public final Object g(s sVar) {
                return new a(str, aVar.a((Context) sVar.a(Context.class)));
            }
        };
        return aVarA.b();
    }
}
