package fh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import lh.l;

/* JADX INFO: loaded from: classes2.dex */
public class f extends e {
    public static final Object a0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return arrayList.get(0);
    }

    public static String b0(Iterable iterable, String separator, String str, String str2, l lVar, int i10) {
        CharSequence charSequenceValueOf;
        if ((i10 & 1) != 0) {
            separator = ", ";
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        int i11 = 0;
        int i12 = (i10 & 8) != 0 ? -1 : 0;
        String truncated = (i10 & 16) != 0 ? "..." : null;
        if ((i10 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.f.f(iterable, "<this>");
        kotlin.jvm.internal.f.f(separator, "separator");
        kotlin.jvm.internal.f.f(truncated, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) separator);
            }
            if (i12 >= 0 && i11 > i12) {
                break;
            }
            if (lVar != null) {
                next = lVar.invoke(next);
            } else {
                if (!(next != null ? next instanceof CharSequence : true)) {
                    if (next instanceof Character) {
                        sb2.append(((Character) next).charValue());
                    } else {
                        charSequenceValueOf = String.valueOf(next);
                        sb2.append(charSequenceValueOf);
                    }
                }
            }
            charSequenceValueOf = (CharSequence) next;
            sb2.append(charSequenceValueOf);
        }
        if (i12 >= 0 && i11 > i12) {
            sb2.append((CharSequence) truncated);
        }
        sb2.append((CharSequence) str2);
        String string = sb2.toString();
        kotlin.jvm.internal.f.e(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }
}
