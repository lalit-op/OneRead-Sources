package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.internal.h;
import kotlinx.coroutines.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {
    @Override // kotlinx.coroutines.internal.h
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.h
    public t0 b(List<? extends h> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new d(f.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // kotlinx.coroutines.internal.h
    public int c() {
        return 1073741823;
    }
}
