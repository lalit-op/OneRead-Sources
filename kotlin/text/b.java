package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import lh.p;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements rh.c<ph.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f13525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13527c;
    public final p<CharSequence, Integer, Pair<Integer, Integer>> d;

    public static final class a implements Iterator<ph.c>, mh.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13528a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13530c;
        public ph.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13531e;

        public a() {
            int i10 = b.this.f13526b;
            int length = b.this.f13525a.length();
            if (length < 0) {
                throw new IllegalArgumentException(a.j.h("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
            }
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 > length) {
                i10 = length;
            }
            this.f13529b = i10;
            this.f13530c = i10;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x002e  */
        /* JADX WARN: Code duplicated, block: B:14:0x003e  */
        /* JADX WARN: Code duplicated, block: B:16:0x004f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0069  */
        /* JADX WARN: Code duplicated, block: B:19:0x006c  */
        /* JADX WARN: Code duplicated, block: B:22:0x007b  */
        /* JADX WARN: Code duplicated, block: B:9:0x001c  */
        public final void a() {
            Pair<Integer, Integer> pairInvoke;
            int iIntValue;
            int i10;
            ph.c cVar;
            ph.c cVar2;
            int i11 = this.f13530c;
            if (i11 < 0) {
                this.f13528a = 0;
                this.d = null;
                return;
            }
            b bVar = b.this;
            int i12 = bVar.f13527c;
            CharSequence charSequence = bVar.f13525a;
            if (i12 > 0) {
                int i13 = this.f13531e + 1;
                this.f13531e = i13;
                if (i13 < i12) {
                    if (i11 > charSequence.length()) {
                        cVar2 = new ph.c(this.f13529b, j.d0(charSequence));
                    } else {
                        pairInvoke = bVar.d.invoke(charSequence, Integer.valueOf(this.f13530c));
                        if (pairInvoke == null) {
                            cVar2 = new ph.c(this.f13529b, j.d0(charSequence));
                        } else {
                            iIntValue = pairInvoke.component1().intValue();
                            int iIntValue2 = pairInvoke.component2().intValue();
                            i10 = this.f13529b;
                            if (iIntValue <= Integer.MIN_VALUE) {
                                cVar = ph.c.d;
                            } else {
                                cVar = new ph.c(i10, iIntValue - 1);
                            }
                            this.d = cVar;
                            int i14 = iIntValue + iIntValue2;
                            this.f13529b = i14;
                            this.f13530c = i14 + (iIntValue2 == 0 ? 1 : 0);
                        }
                    }
                    this.d = cVar2;
                    this.f13530c = -1;
                } else {
                    cVar2 = new ph.c(this.f13529b, j.d0(charSequence));
                    this.d = cVar2;
                    this.f13530c = -1;
                }
            } else {
                if (i11 > charSequence.length()) {
                    cVar2 = new ph.c(this.f13529b, j.d0(charSequence));
                } else {
                    pairInvoke = bVar.d.invoke(charSequence, Integer.valueOf(this.f13530c));
                    if (pairInvoke == null) {
                        cVar2 = new ph.c(this.f13529b, j.d0(charSequence));
                    } else {
                        iIntValue = pairInvoke.component1().intValue();
                        int iIntValue3 = pairInvoke.component2().intValue();
                        i10 = this.f13529b;
                        if (iIntValue <= Integer.MIN_VALUE) {
                            cVar = ph.c.d;
                        } else {
                            cVar = new ph.c(i10, iIntValue - 1);
                        }
                        this.d = cVar;
                        int i15 = iIntValue + iIntValue3;
                        this.f13529b = i15;
                        this.f13530c = i15 + (iIntValue3 == 0 ? 1 : 0);
                    }
                }
                this.d = cVar2;
                this.f13530c = -1;
            }
            this.f13528a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f13528a == -1) {
                a();
            }
            return this.f13528a == 1;
        }

        @Override // java.util.Iterator
        public final ph.c next() {
            if (this.f13528a == -1) {
                a();
            }
            if (this.f13528a == 0) {
                throw new NoSuchElementException();
            }
            ph.c cVar = this.d;
            kotlin.jvm.internal.f.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.f13528a = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence input, int i10, int i11, p<? super CharSequence, ? super Integer, Pair<Integer, Integer>> pVar) {
        kotlin.jvm.internal.f.f(input, "input");
        this.f13525a = input;
        this.f13526b = i10;
        this.f13527c = i11;
        this.d = pVar;
    }

    @Override // rh.c
    public final Iterator<ph.c> iterator() {
        return new a();
    }
}
