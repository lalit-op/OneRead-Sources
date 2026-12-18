package kotlin.text;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class k extends j {
    public static final char s0(CharSequence charSequence) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(j.d0(charSequence));
    }
}
