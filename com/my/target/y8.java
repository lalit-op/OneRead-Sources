package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y8 f10057a = new y8();

    public static void a(w8 w8Var, Context context) {
        f10057a.b(w8Var, (Map<String, String>) null, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(w8 w8Var, Map map, Context context) {
        a(w8Var, map, null, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Context context) {
        String strA = a(str);
        if (strA != null) {
            u1.d().a(strA, null, context);
        }
    }

    public static void a(List<w8> list, Context context) {
        f10057a.b(list, (Map<String, String>) null, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, Map map, Context context) {
        u1 u1VarD = u1.d();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((w8) it.next(), map, u1VarD, context);
        }
    }

    public static void c(String str, Context context) {
        f10057a.b(str, context);
    }

    public static void c(List<w8> list, Map<String, String> map, Context context) {
        f10057a.b(list, map, context);
    }

    public String a(String str) {
        return a(str, true);
    }

    public String a(String str, boolean z10) {
        if (z10) {
            str = e9.a(str);
        }
        if (URLUtil.isNetworkUrl(str)) {
            return str;
        }
        c9.a("StatResolver: Invalid stat url: " + str);
        return null;
    }

    public final void a(w8 w8Var) {
        String str;
        if (w8Var instanceof a7) {
            str = "StatResolver: Tracking progress stat value - " + ((a7) w8Var).e() + ", url - " + w8Var.b();
        } else if (w8Var instanceof w6) {
            w6 w6Var = (w6) w8Var;
            str = "StatResolver: Tracking ovv stat percent - " + w6Var.d + ", value - " + w6Var.e() + ", ovv - " + w6Var.f() + ", url - " + w8Var.b();
        } else if (w8Var instanceof g5) {
            g5 g5Var = (g5) w8Var;
            str = "StatResolver: Tracking mrc stat percent - , percent - " + g5Var.d + ", duration - " + g5Var.f9172e + ", url - " + w8Var.b();
        } else {
            str = "StatResolver: Tracking stat type - " + w8Var.a() + ", url - " + w8Var.b();
        }
        c9.a(str);
    }

    public final void a(w8 w8Var, Map<String, String> map, u1 u1Var, Context context) {
        a(w8Var);
        String strA = a(w8Var.b(), w8Var.c());
        if (strA == null) {
            return;
        }
        if (map != null && !map.isEmpty()) {
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            StringBuilder sbH = a.a.h(strA);
            sbH.append(builder.build().toString());
            strA = sbH.toString();
        }
        Context applicationContext = context.getApplicationContext();
        if (u1Var == null) {
            u1Var = u1.d();
        }
        u1Var.a(strA, null, applicationContext);
    }

    public void b(final w8 w8Var, final Map<String, String> map, final Context context) {
        if (w8Var == null) {
            return;
        }
        z.b(new Runnable() { // from class: ye.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f19607a.a(w8Var, map, context);
            }
        });
    }

    public void b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        z.b(new r.a(4, this, str, context.getApplicationContext()));
    }

    public void b(List<w8> list, Map<String, String> map, Context context) {
        if (list == null || list.size() == 0) {
            c9.a("No stats here, nothing to send");
        } else {
            z.b(new u9.o(1, this, list, map, context));
        }
    }
}
