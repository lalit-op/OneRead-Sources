package com.my.target;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.my.target.o;
import com.my.target.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l<T extends o> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f9375f = "ad.mail.ru";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f9376g = "https://";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<T> f9377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y4.a f9379c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b<T> f9380e;

    public interface a<T extends o> {
        q a();

        boolean b();

        n<T> c();

        m<T> d();
    }

    public interface b<T extends o> {
        void a(T t, String str);
    }

    public l(a<T> aVar, j jVar, y4.a aVar2) {
        this.f9377a = aVar;
        this.f9378b = jVar;
        this.f9379c = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(b bVar, y4 y4Var, List list, q qVar, Context context, z6 z6Var, p pVar, String str) {
        long j10;
        String str2;
        p pVar2;
        String str3;
        if (pVar == null) {
            bVar.a(null, "no ad service");
            return;
        }
        q1 q1VarD = q1.d();
        y4Var.b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        int size = list.size() - 1;
        p pVarA = pVar;
        int i10 = 0;
        while (true) {
            if (i10 <= size) {
                String str4 = (String) list.get(i10);
                j10 = jCurrentTimeMillis;
                pVarA = qVar.a(f9376g + str4 + "/mobile/", this.f9378b, pVarA);
                String strA = a(pVarA, q1VarD, map, context);
                if (m.a(strA)) {
                    str2 = strA;
                    pVar2 = pVarA;
                    break;
                } else if (i10 != size) {
                    if (sb2.length() != 0) {
                        sb2.append(",");
                    }
                    sb2.append(str4);
                    map.put("X-Failed-Hosts", sb2.toString());
                    i10++;
                    jCurrentTimeMillis = j10;
                }
            } else {
                j10 = jCurrentTimeMillis;
            }
            pVar2 = pVarA;
            str2 = null;
            break;
        }
        if (str2 == null) {
            bVar.a(null, "no data");
            return;
        }
        long jB = b(y4Var, 1, j10);
        ArrayList arrayList = new ArrayList();
        m<T> mVarD = this.f9377a.d();
        o oVarA = mVarD.a(str2, pVar2, null, this.f9378b, this.f9379c, y4Var, arrayList, context);
        b(y4Var, 2, jB);
        z6Var.f(arrayList.isEmpty() ? null : TextUtils.join(",", arrayList));
        if (this.f9377a.b()) {
            str3 = null;
            oVarA = a(pVar2.D(), oVarA, mVarD, q1VarD, y4Var, context);
        } else {
            str3 = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        o oVarA2 = a(oVarA, context);
        b(y4Var, 3, jCurrentTimeMillis2);
        bVar.a(oVarA2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(o oVar, String str) {
        b<T> bVar = this.f9380e;
        if (bVar != null) {
            bVar.a(oVar, str);
            this.f9380e = null;
        }
    }

    public static void a(y4 y4Var, int i10, long j10) {
        y4Var.a(i10, System.currentTimeMillis() - j10);
    }

    public static long b(y4 y4Var, int i10, long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        y4Var.b(i10, jCurrentTimeMillis - j10);
        return jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(y4 y4Var, Context context) {
        a(y4Var, context, new ye.b(this, y4Var, context));
    }

    public final l<T> a(b<T> bVar) {
        this.f9380e = bVar;
        return this;
    }

    public l<T> a(y4 y4Var, Context context) {
        z.a(new u9.p(2, this, y4Var, context.getApplicationContext()));
        return this;
    }

    public T a(T t, Context context) {
        n<T> nVarC;
        return (t == null || (nVarC = this.f9377a.c()) == null) ? t : (T) nVarC.a(t, this.f9378b, context);
    }

    public T a(p pVar, T t, m<T> mVar, q1 q1Var, y4 y4Var, Context context) {
        T t10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        q1Var.a(pVar.f9564b, null, context);
        a(y4Var, 1, jCurrentTimeMillis);
        if (!q1Var.c()) {
            return t;
        }
        y8.a(pVar.a("serviceRequested"), context);
        int iA = t != null ? t.a() : 0;
        String strB = q1Var.b();
        if (strB != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            o oVarA = mVar.a(strB, pVar, t, this.f9378b, this.f9379c, y4Var, null, context);
            a(y4Var, 2, jCurrentTimeMillis2);
            t10 = (T) a(pVar.D(), oVarA, mVar, q1Var, y4Var, context);
        } else {
            t10 = t;
        }
        if (iA != (t10 != null ? t10.a() : 0)) {
            return t10;
        }
        y8.a(pVar.a("serviceAnswerEmpty"), context);
        p pVarW = pVar.w();
        return pVarW != null ? (T) a(pVarW, t10, mVar, q1Var, y4Var, context) : t10;
    }

    public T a(List<p> list, T t, m<T> mVar, q1 q1Var, y4 y4Var, Context context) {
        if (list.size() <= 0) {
            return t;
        }
        Iterator<p> it = list.iterator();
        o oVarA = t;
        while (it.hasNext()) {
            oVarA = a(it.next(), oVarA, mVar, q1Var, y4Var, context);
        }
        return (T) oVarA;
    }

    public String a(p pVar, q1 q1Var, Map<String, String> map, Context context) {
        q1Var.b(pVar.f9564b, pVar.f9563a, map, context);
        if (q1Var.c()) {
            return q1Var.b();
        }
        this.d = q1Var.a();
        return null;
    }

    public void a(T t, String str, y4 y4Var, Context context) {
        y4Var.b(context);
        if (this.f9380e == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            z.c(new a5.n(4, this, t, str));
        } else {
            this.f9380e.a(t, str);
            this.f9380e = null;
        }
    }

    public void a(final y4 y4Var, final Context context, final b<T> bVar) {
        j4.c(context);
        final z6 z6VarA = z6.a(context);
        final q qVarA = this.f9377a.a();
        j1.c().a(y4Var);
        final ArrayList arrayList = new ArrayList();
        String strF = z6VarA.f();
        if (!TextUtils.isEmpty(strF)) {
            Collections.addAll(arrayList, strF.split(","));
        }
        arrayList.add(f9375f);
        qVarA.a((String) arrayList.get(0), this.f9378b, context, new q.b() { // from class: ye.h
            @Override // com.my.target.q.b
            public final void a(p pVar, String str) {
                this.f19585a.a(bVar, y4Var, arrayList, qVarA, context, z6VarA, pVar, str);
            }
        });
    }
}
