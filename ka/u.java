package ka;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import u9.b0;

/* JADX INFO: loaded from: classes.dex */
public final class u implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f13446b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f13447a;

    public static final class a implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Message f13448a;

        public final void a() {
            Message message = this.f13448a;
            message.getClass();
            message.sendToTarget();
            this.f13448a = null;
            ArrayList arrayList = u.f13446b;
            synchronized (arrayList) {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            }
        }
    }

    public u(Handler handler) {
        this.f13447a = handler;
    }

    public static a l() {
        a aVar;
        ArrayList arrayList = f13446b;
        synchronized (arrayList) {
            aVar = arrayList.isEmpty() ? new a() : (a) arrayList.remove(arrayList.size() - 1);
        }
        return aVar;
    }

    @Override // ka.j
    public final boolean a() {
        return this.f13447a.hasMessages(0);
    }

    @Override // ka.j
    public final a b(b0 b0Var, int i10) {
        a aVarL = l();
        aVarL.f13448a = this.f13447a.obtainMessage(20, 0, i10, b0Var);
        return aVarL;
    }

    @Override // ka.j
    public final void c() {
        this.f13447a.removeMessages(2);
    }

    @Override // ka.j
    public final boolean d(Runnable runnable) {
        return this.f13447a.post(runnable);
    }

    @Override // ka.j
    public final a e(int i10) {
        a aVarL = l();
        aVarL.f13448a = this.f13447a.obtainMessage(i10);
        return aVarL;
    }

    @Override // ka.j
    public final void f() {
        this.f13447a.removeCallbacksAndMessages(null);
    }

    @Override // ka.j
    public final boolean g(long j10) {
        return this.f13447a.sendEmptyMessageAtTime(2, j10);
    }

    @Override // ka.j
    public final a h(int i10, int i11) {
        a aVarL = l();
        aVarL.f13448a = this.f13447a.obtainMessage(1, i10, i11);
        return aVarL;
    }

    @Override // ka.j
    public final boolean i(int i10) {
        return this.f13447a.sendEmptyMessage(i10);
    }

    @Override // ka.j
    public final boolean j(j.a aVar) {
        a aVar2 = (a) aVar;
        Message message = aVar2.f13448a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = this.f13447a.sendMessageAtFrontOfQueue(message);
        aVar2.f13448a = null;
        ArrayList arrayList = f13446b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(aVar2);
            }
        }
        return zSendMessageAtFrontOfQueue;
    }

    @Override // ka.j
    public final a k(int i10, Object obj) {
        a aVarL = l();
        aVarL.f13448a = this.f13447a.obtainMessage(i10, obj);
        return aVarL;
    }
}
