package mb;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    void f(String str, LifecycleCallback lifecycleCallback);

    LifecycleCallback l(Class cls, String str);

    Activity n();

    void startActivityForResult(Intent intent, int i10);
}
