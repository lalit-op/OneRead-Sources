package kotlin.collections;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> implements Iterator<T>, mh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public State f13496a = State.NotReady;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f13497b;

    /* JADX INFO: renamed from: kotlin.collections.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0152a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13498a;

        static {
            int[] iArr = new int[State.values().length];
            iArr[State.Done.ordinal()] = 1;
            iArr[State.Ready.ordinal()] = 2;
            f13498a = iArr;
        }
    }

    public final void a() {
        this.f13496a = State.Done;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(File file) {
        this.f13497b = file;
        this.f13496a = State.Ready;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        File file;
        State state = this.f13496a;
        State state2 = State.Failed;
        if (!(state != state2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i10 = C0152a.f13498a[state.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            this.f13496a = state2;
            kh.a.b bVar = (kh.a.b) this;
            while (true) {
                ArrayDeque<kh.a.c> arrayDeque = bVar.f13484c;
                kh.a.c cVarPeek = arrayDeque.peek();
                if (cVarPeek == null) {
                    file = null;
                    break;
                }
                File fileA = cVarPeek.a();
                if (fileA == null) {
                    arrayDeque.pop();
                } else {
                    if (f.a(fileA, cVarPeek.f13494a) || !fileA.isDirectory() || arrayDeque.size() >= kh.a.this.f13483c) {
                        file = fileA;
                        break;
                    }
                    arrayDeque.push(bVar.c(fileA));
                }
            }
            if (file != null) {
                bVar.b(file);
            } else {
                bVar.f13496a = State.Done;
            }
            if (this.f13496a != State.Ready) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f13496a = State.NotReady;
        return this.f13497b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
