package cd;

import android.app.Application;
import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5098a;

    /* JADX INFO: renamed from: cd.a$a, reason: collision with other inner class name */
    public static class C0046a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f5099a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f5100b;

        public C0046a(@RecentlyNonNull Application application) {
            this.f5100b = application.getApplicationContext();
        }
    }
}
