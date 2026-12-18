package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public interface y<E> extends Collection<E> {

    public interface a<E> {
        int getCount();

        E getElement();
    }

    int add(E e4, int i10);

    boolean contains(@CheckForNull Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(@CheckForNull Object obj);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    int remove(@CheckForNull Object obj, int i10);

    boolean remove(@CheckForNull Object obj);

    int setCount(E e4, int i10);

    boolean setCount(E e4, int i10, int i11);

    int size();
}
