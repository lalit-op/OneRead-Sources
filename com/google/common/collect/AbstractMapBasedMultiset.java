package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractMapBasedMultiset<E> extends d<E> implements Serializable {
    private static final long serialVersionUID = 0;
    transient z<E> backingMap;
    transient long size;

    public class a extends AbstractMapBasedMultiset<E>.c<E> {
        public a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        public final E a(int i10) {
            z<E> zVar = AbstractMapBasedMultiset.this.backingMap;
            com.google.common.base.f.e(i10, zVar.f8379c);
            return (E) zVar.f8377a[i10];
        }
    }

    public class b extends AbstractMapBasedMultiset<E>.c<y.a<E>> {
        public b() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        public final Object a(int i10) {
            z<E> zVar = AbstractMapBasedMultiset.this.backingMap;
            com.google.common.base.f.e(i10, zVar.f8379c);
            return new z.a(i10);
        }
    }

    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8212c;

        public c() {
            z<E> zVar = AbstractMapBasedMultiset.this.backingMap;
            this.f8210a = zVar.f8379c == 0 ? -1 : 0;
            this.f8211b = -1;
            this.f8212c = zVar.d;
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (AbstractMapBasedMultiset.this.backingMap.d == this.f8212c) {
                return this.f8210a >= 0;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f8210a);
            int i10 = this.f8210a;
            this.f8211b = i10;
            int i11 = i10 + 1;
            if (i11 >= AbstractMapBasedMultiset.this.backingMap.f8379c) {
                i11 = -1;
            }
            this.f8210a = i11;
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            AbstractMapBasedMultiset abstractMapBasedMultiset = AbstractMapBasedMultiset.this;
            if (abstractMapBasedMultiset.backingMap.d != this.f8212c) {
                throw new ConcurrentModificationException();
            }
            rb.a.k(this.f8211b != -1);
            abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.h(this.f8211b);
            z<E> zVar = abstractMapBasedMultiset.backingMap;
            int i10 = this.f8210a;
            zVar.getClass();
            this.f8210a = i10 - 1;
            this.f8211b = -1;
            this.f8212c = abstractMapBasedMultiset.backingMap.d;
        }
    }

    public AbstractMapBasedMultiset(int i10) {
        this.backingMap = newBackingMap(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        for (int i11 = 0; i11 < i10; i11++) {
            add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(entrySet().size());
        for (y.a<E> aVar : entrySet()) {
            objectOutputStream.writeObject(aVar.getElement());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final int add(E e4, int i10) {
        if (i10 == 0) {
            return count(e4);
        }
        com.google.common.base.f.b(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iD = this.backingMap.d(e4);
        if (iD == -1) {
            this.backingMap.f(i10, e4);
            this.size += (long) i10;
            return 0;
        }
        int iC = this.backingMap.c(iD);
        long j10 = i10;
        long j11 = ((long) iC) + j10;
        if (!(j11 <= 2147483647L)) {
            throw new IllegalArgumentException(com.google.common.base.k.a("too many occurrences: %s", Long.valueOf(j11)));
        }
        z<E> zVar = this.backingMap;
        com.google.common.base.f.e(iD, zVar.f8379c);
        zVar.f8378b[iD] = (int) j11;
        this.size += j10;
        return iC;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x000a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:? A[LOOP:0: B:6:0x000d->B:14:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0029 -> B:4:0x000a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x000a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public void addTo(com.google.common.collect.y<? super E> r5) {
        /*
            r4 = this;
            r5.getClass()
            com.google.common.collect.z<E> r0 = r4.backingMap
            int r0 = r0.f8379c
            r1 = -1
            if (r0 != 0) goto Lc
        La:
            r0 = -1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 < 0) goto L2c
            com.google.common.collect.z<E> r2 = r4.backingMap
            int r3 = r2.f8379c
            com.google.common.base.f.e(r0, r3)
            java.lang.Object[] r2 = r2.f8377a
            r2 = r2[r0]
            com.google.common.collect.z<E> r3 = r4.backingMap
            int r3 = r3.c(r0)
            r5.add(r2, r3)
            com.google.common.collect.z<E> r2 = r4.backingMap
            int r0 = r0 + 1
            int r2 = r2.f8379c
            if (r0 >= r2) goto La
            goto Ld
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.AbstractMapBasedMultiset.addTo(com.google.common.collect.y):void");
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        z<E> zVar = this.backingMap;
        zVar.d++;
        Arrays.fill(zVar.f8377a, 0, zVar.f8379c, (Object) null);
        Arrays.fill(zVar.f8378b, 0, zVar.f8379c, 0);
        Arrays.fill(zVar.f8380e, -1);
        Arrays.fill(zVar.f8381f, -1L);
        zVar.f8379c = 0;
        this.size = 0L;
    }

    @Override // com.google.common.collect.y
    public final int count(@CheckForNull Object obj) {
        return this.backingMap.b(obj);
    }

    @Override // com.google.common.collect.d
    public final int distinctElements() {
        return this.backingMap.f8379c;
    }

    @Override // com.google.common.collect.d
    public final Iterator<E> elementIterator() {
        return new a();
    }

    @Override // com.google.common.collect.d
    public final Iterator<y.a<E>> entryIterator() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new Multisets.d(this, entrySet().iterator());
    }

    public abstract z<E> newBackingMap(int i10);

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final int remove(@CheckForNull Object obj, int i10) {
        if (i10 == 0) {
            return count(obj);
        }
        com.google.common.base.f.b(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iD = this.backingMap.d(obj);
        if (iD == -1) {
            return 0;
        }
        int iC = this.backingMap.c(iD);
        if (iC > i10) {
            z<E> zVar = this.backingMap;
            com.google.common.base.f.e(iD, zVar.f8379c);
            zVar.f8378b[iD] = iC - i10;
        } else {
            this.backingMap.h(iD);
            i10 = iC;
        }
        this.size -= (long) i10;
        return iC;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final int setCount(E e4, int i10) {
        int iF;
        rb.a.j(i10, "count");
        z<E> zVar = this.backingMap;
        if (i10 == 0) {
            zVar.getClass();
            iF = zVar.g(e4, l.b(e4));
        } else {
            iF = zVar.f(i10, e4);
        }
        this.size += (long) (i10 - iF);
        return iF;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public final int size() {
        return Ints.J(this.size);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final boolean setCount(E e4, int i10, int i11) {
        long j10;
        rb.a.j(i10, "oldCount");
        rb.a.j(i11, "newCount");
        int iD = this.backingMap.d(e4);
        if (iD == -1) {
            if (i10 != 0) {
                return false;
            }
            if (i11 > 0) {
                this.backingMap.f(i11, e4);
                this.size += (long) i11;
            }
            return true;
        }
        if (this.backingMap.c(iD) != i10) {
            return false;
        }
        z<E> zVar = this.backingMap;
        if (i11 == 0) {
            zVar.h(iD);
            j10 = this.size - ((long) i10);
        } else {
            com.google.common.base.f.e(iD, zVar.f8379c);
            zVar.f8378b[iD] = i11;
            j10 = this.size + ((long) (i11 - i10));
        }
        this.size = j10;
        return true;
    }
}
