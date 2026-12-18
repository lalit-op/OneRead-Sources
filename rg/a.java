package rg;

import android.app.Activity;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15883a = new Object();

    /* JADX INFO: renamed from: rg.a$a, reason: collision with other inner class name */
    public interface InterfaceC0190a {
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.length() < 5 ? str : str.substring(str.length() - 5);
    }

    public abstract void a(Activity activity);

    public abstract String b();

    public abstract void d(Activity activity, og.c cVar, pg.b.a aVar);
}
