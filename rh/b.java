package rh;

import java.util.Iterator;
import java.util.NoSuchElementException;
import lh.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lh.a<T> f15887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<T, T> f15888b;

    public static final class a implements Iterator<T>, mh.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f15889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15890b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b<T> f15891c;

        public a(b<T> bVar) {
            this.f15891c = bVar;
        }

        public final void a() {
            T tInvoke;
            int i10 = this.f15890b;
            b<T> bVar = this.f15891c;
            if (i10 == -2) {
                tInvoke = bVar.f15887a.invoke();
            } else {
                l<T, T> lVar = bVar.f15888b;
                T t = this.f15889a;
                kotlin.jvm.internal.f.c(t);
                tInvoke = lVar.invoke(t);
            }
            this.f15889a = tInvoke;
            this.f15890b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f15890b < 0) {
                a();
            }
            return this.f15890b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f15890b < 0) {
                a();
            }
            if (this.f15890b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.f15889a;
            kotlin.jvm.internal.f.d(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f15890b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(lh.a<? extends T> aVar, l<? super T, ? extends T> lVar) {
        this.f15887a = aVar;
        this.f15888b = lVar;
    }

    @Override // rh.c
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
