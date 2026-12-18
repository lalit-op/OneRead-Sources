package mb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends Fragment implements f {
    public static final WeakHashMap c0 = new WeakHashMap();
    public final Map Z = Collections.synchronizedMap(new t3.b());

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f14476a0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Bundle f14477b0;

    @Override // androidx.fragment.app.Fragment
    public final void O(int i10, int i11, Intent intent) {
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).c(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Q(Bundle bundle) {
        super.Q(bundle);
        this.f14476a0 = 1;
        this.f14477b0 = bundle;
        for (Map.Entry entry : this.Z.entrySet()) {
            ((LifecycleCallback) entry.getValue()).d(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        this.B = true;
        this.f14476a0 = 5;
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.B = true;
        this.f14476a0 = 3;
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.Z.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).f(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void a0() {
        this.B = true;
        this.f14476a0 = 2;
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void b0() {
        this.B = true;
        this.f14476a0 = 4;
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // mb.f
    public final void f(String str, LifecycleCallback lifecycleCallback) {
        Map map = this.Z;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.i("LifecycleCallback with tag ", str, " already added to this fragment."));
        }
        map.put(str, lifecycleCallback);
        if (this.f14476a0 > 0) {
            new zzi(Looper.getMainLooper()).post(new ya.a1(2, str, this, lifecycleCallback));
        }
    }

    @Override // mb.f
    public final LifecycleCallback l(Class cls, String str) {
        return (LifecycleCallback) cls.cast(this.Z.get(str));
    }

    @Override // mb.f
    public final /* synthetic */ Activity n() {
        return A();
    }

    @Override // androidx.fragment.app.Fragment
    public final void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.s(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).getClass();
        }
    }
}
