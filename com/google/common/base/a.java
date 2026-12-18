package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements g<Character> {

    /* JADX INFO: renamed from: com.google.common.base.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0086a extends a {
        @Override // com.google.common.base.g
        @Deprecated
        public final boolean apply(Character ch2) {
            return b(ch2.charValue());
        }
    }

    public static final class b extends AbstractC0086a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f8155a;

        public b(char c4) {
            this.f8155a = c4;
        }

        @Override // com.google.common.base.a
        public final boolean b(char c4) {
            return c4 == this.f8155a;
        }

        public final String toString() {
            char[] cArr = {'\\', 'u', 0, 0, 0, 0};
            char c4 = this.f8155a;
            for (int i10 = 0; i10 < 4; i10++) {
                cArr[5 - i10] = "0123456789ABCDEF".charAt(c4 & 15);
                c4 = (char) (c4 >> 4);
            }
            String strCopyValueOf = String.copyValueOf(cArr);
            return a.i.f(a.j.f(strCopyValueOf, 18), "CharMatcher.is('", strCopyValueOf, "')");
        }
    }

    public static abstract class c extends AbstractC0086a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8156a = "CharMatcher.none()";

        public final String toString() {
            return this.f8156a;
        }
    }

    public static final class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f8157b = new d();

        @Override // com.google.common.base.a
        public final int a(int i10, CharSequence charSequence) {
            f.g(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.a
        public final boolean b(char c4) {
            return false;
        }
    }

    public int a(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        f.g(i10, length);
        while (i10 < length) {
            if (b(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean b(char c4);
}
