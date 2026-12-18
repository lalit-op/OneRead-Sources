package z9;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import ka.z;
import w8.f;
import y9.g;
import y9.i;
import y9.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f19898a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<j> f19899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue<a> f19900c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19902f;

    public static final class a extends i implements Comparable<a> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f19903j;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (f(4) == aVar2.f(4)) {
                long j10 = this.f5992e - aVar2.f5992e;
                if (j10 == 0) {
                    j10 = this.f19903j - aVar2.f19903j;
                    if (j10 == 0) {
                        return 0;
                    }
                }
                if (j10 <= 0) {
                    return -1;
                }
            } else if (!f(4)) {
                return -1;
            }
            return 1;
        }
    }

    public static final class b extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final f.a<b> f19904e;

        public b(s6.b bVar) {
            this.f19904e = bVar;
        }

        @Override // w8.f
        public final void h() {
            d dVar = (d) ((s6.b) this.f19904e).f16017b;
            dVar.getClass();
            this.f17580a = 0;
            this.f19091c = null;
            dVar.f19899b.add(this);
        }
    }

    public d() {
        int i10;
        int i11 = 0;
        while (true) {
            i10 = 10;
            if (i11 >= 10) {
                break;
            }
            this.f19898a.add(new a());
            i11++;
        }
        this.f19899b = new ArrayDeque<>();
        for (int i12 = 0; i12 < 2; i12++) {
            this.f19899b.add(new b(new s6.b(this, i10)));
        }
        this.f19900c = new PriorityQueue<>();
    }

    @Override // y9.g
    public final void a(long j10) {
        this.f19901e = j10;
    }

    @Override // w8.d
    public final i c() {
        ka.a.e(this.d == null);
        ArrayDeque<a> arrayDeque = this.f19898a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        a aVarPollFirst = arrayDeque.pollFirst();
        this.d = aVarPollFirst;
        return aVarPollFirst;
    }

    @Override // w8.d
    public final void d(i iVar) {
        ka.a.c(iVar == this.d);
        a aVar = (a) iVar;
        if (aVar.g()) {
            aVar.h();
            this.f19898a.add(aVar);
        } else {
            long j10 = this.f19902f;
            this.f19902f = 1 + j10;
            aVar.f19903j = j10;
            this.f19900c.add(aVar);
        }
        this.d = null;
    }

    public abstract e e();

    public abstract void f(a aVar);

    @Override // w8.d
    public void flush() {
        ArrayDeque<a> arrayDeque;
        this.f19902f = 0L;
        this.f19901e = 0L;
        while (true) {
            PriorityQueue<a> priorityQueue = this.f19900c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f19898a;
            if (zIsEmpty) {
                break;
            }
            a aVarPoll = priorityQueue.poll();
            int i10 = z.f13456a;
            aVarPoll.h();
            arrayDeque.add(aVarPoll);
        }
        a aVar = this.d;
        if (aVar != null) {
            aVar.h();
            arrayDeque.add(aVar);
            this.d = null;
        }
    }

    @Override // w8.d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public j b() {
        j jVarPollFirst;
        ArrayDeque<j> arrayDeque = this.f19899b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue<a> priorityQueue = this.f19900c;
            if (!priorityQueue.isEmpty()) {
                a aVarPeek = priorityQueue.peek();
                int i10 = z.f13456a;
                if (aVarPeek.f5992e > this.f19901e) {
                    break;
                }
                a aVarPoll = priorityQueue.poll();
                boolean zF = aVarPoll.f(4);
                ArrayDeque<a> arrayDeque2 = this.f19898a;
                if (zF) {
                    jVarPollFirst = arrayDeque.pollFirst();
                    jVarPollFirst.e(4);
                } else {
                    f(aVarPoll);
                    if (h()) {
                        e eVarE = e();
                        jVarPollFirst = arrayDeque.pollFirst();
                        jVarPollFirst.i(aVarPoll.f5992e, eVarE, Long.MAX_VALUE);
                    } else {
                        aVarPoll.h();
                        arrayDeque2.add(aVarPoll);
                    }
                }
                aVarPoll.h();
                arrayDeque2.add(aVarPoll);
                return jVarPollFirst;
            }
            break;
        }
        return null;
    }

    public abstract boolean h();

    @Override // w8.d
    public void release() {
    }
}
