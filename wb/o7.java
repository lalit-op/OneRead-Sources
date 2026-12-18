package wb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l4 f18245a;

    public o7(l4 l4Var) {
        this.f18245a = l4Var;
    }

    public final void a(String str, Bundle bundle) {
        String string;
        l4 l4Var = this.f18245a;
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.b();
        if (l4Var.c()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        w3Var.f18436u.b(string);
        l4.e(w3Var);
        l4Var.f18136n.getClass();
        w3Var.f18437v.b(System.currentTimeMillis());
    }

    public final boolean b() {
        w3 w3Var = this.f18245a.f18130h;
        l4.e(w3Var);
        return w3Var.f18437v.a() > 0;
    }

    public final boolean c() {
        if (!b()) {
            return false;
        }
        l4 l4Var = this.f18245a;
        l4Var.f18136n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        return jCurrentTimeMillis - w3Var.f18437v.a() > l4Var.f18129g.h(null, w2.T);
    }
}
