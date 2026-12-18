package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Predicates {

    public static class AndPredicate<T> implements g<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends g<? super T>> components;

        public AndPredicate() {
            throw null;
        }

        public AndPredicate(List list, a aVar) {
            this.components = list;
        }

        @Override // com.google.common.base.g
        public boolean apply(T t) {
            for (int i10 = 0; i10 < this.components.size(); i10++) {
                if (!this.components.get(i10).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            List<? extends g<? super T>> list = this.components;
            StringBuilder sb2 = new StringBuilder("Predicates.and(");
            boolean z10 = true;
            for (T t : list) {
                if (!z10) {
                    sb2.append(',');
                }
                sb2.append(t);
                z10 = false;
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    public static <T> g<T> a(g<? super T> gVar, g<? super T> gVar2) {
        gVar.getClass();
        return new AndPredicate(Arrays.asList(gVar, gVar2), null);
    }
}
