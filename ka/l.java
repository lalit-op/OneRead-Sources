package ka;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.c f13394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f13395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<T> f13396c;
    public final CopyOnWriteArraySet<c<T>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque<Runnable> f13397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<Runnable> f13398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13399g;

    public interface a<T> {
        void invoke(T t);
    }

    public interface b<T> {
        void a(T t, h hVar);
    }

    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f13400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h.a f13401b = new h.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13402c;
        public boolean d;

        public c(T t) {
            this.f13400a = t;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f13400a.equals(((c) obj).f13400a);
        }

        public final int hashCode() {
            return this.f13400a.hashCode();
        }
    }

    public l(Looper looper, ka.c cVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, cVar, bVar);
    }

    public l(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, ka.c cVar, b<T> bVar) {
        this.f13394a = cVar;
        this.d = copyOnWriteArraySet;
        this.f13396c = bVar;
        this.f13397e = new ArrayDeque<>();
        this.f13398f = new ArrayDeque<>();
        this.f13395b = cVar.c(looper, new Handler.Callback() { // from class: ka.k
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                l lVar = this.f13393a;
                Iterator it = lVar.d.iterator();
                while (it.hasNext()) {
                    l.c cVar2 = (l.c) it.next();
                    if (!cVar2.d && cVar2.f13402c) {
                        h hVarB = cVar2.f13401b.b();
                        cVar2.f13401b = new h.a();
                        cVar2.f13402c = false;
                        lVar.f13396c.a(cVar2.f13400a, hVarB);
                    }
                    if (lVar.f13395b.a()) {
                        return true;
                    }
                }
                return true;
            }
        });
    }

    public final void a() {
        ArrayDeque<Runnable> arrayDeque = this.f13398f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        j jVar = this.f13395b;
        if (!jVar.a()) {
            jVar.j(jVar.e(0));
        }
        ArrayDeque<Runnable> arrayDeque2 = this.f13397e;
        boolean z10 = !arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (z10) {
            return;
        }
        while (!arrayDeque2.isEmpty()) {
            arrayDeque2.peekFirst().run();
            arrayDeque2.removeFirst();
        }
    }

    public final void b(int i10, a<T> aVar) {
        this.f13398f.add(new h.b(new CopyOnWriteArraySet(this.d), i10, 1, aVar));
    }

    public final void c() {
        CopyOnWriteArraySet<c<T>> copyOnWriteArraySet = this.d;
        for (c<T> cVar : copyOnWriteArraySet) {
            cVar.d = true;
            if (cVar.f13402c) {
                h hVarB = cVar.f13401b.b();
                this.f13396c.a(cVar.f13400a, hVarB);
            }
        }
        copyOnWriteArraySet.clear();
        this.f13399g = true;
    }

    public final void d(int i10, a<T> aVar) {
        b(i10, aVar);
        a();
    }
}
