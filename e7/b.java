package e7;

import a.m;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10701a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0108b f10702b = new C0108b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f10703a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10704b;
    }

    /* JADX INFO: renamed from: e7.b$b, reason: collision with other inner class name */
    public static class C0108b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque f10705a = new ArrayDeque();

        public final a a() {
            a aVar;
            synchronized (this.f10705a) {
                aVar = (a) this.f10705a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        public final void b(a aVar) {
            synchronized (this.f10705a) {
                if (this.f10705a.size() < 10) {
                    this.f10705a.offer(aVar);
                }
            }
        }
    }

    public final void a(String str) {
        a aVar;
        synchronized (this) {
            Object obj = this.f10701a.get(str);
            m.q(obj);
            aVar = (a) obj;
            int i10 = aVar.f10704b;
            if (i10 < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f10704b);
            }
            int i11 = i10 - 1;
            aVar.f10704b = i11;
            if (i11 == 0) {
                a aVar2 = (a) this.f10701a.remove(str);
                if (!aVar2.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                }
                this.f10702b.b(aVar2);
            }
        }
        aVar.f10703a.unlock();
    }
}
