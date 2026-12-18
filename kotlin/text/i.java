package kotlin.text;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class i extends h {
    public static final boolean W(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final boolean Y(CharSequence charSequence) {
        boolean z10;
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable cVar = new ph.c(0, charSequence.length() - 1);
        if ((cVar instanceof Collection) && ((Collection) cVar).isEmpty()) {
            z10 = true;
        } else {
            Iterator it = cVar.iterator();
            while (it.hasNext()) {
                if (!fd.b.K(charSequence.charAt(((fh.h) it).nextInt()))) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public static final boolean Z(int i10, int i11, int i12, String str, String other, boolean z10) {
        kotlin.jvm.internal.f.f(str, "<this>");
        kotlin.jvm.internal.f.f(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }

    public static String a0(String str, String str2, String str3) {
        int iE0 = j.e0(0, str, str2, false);
        if (iE0 < 0) {
            return str;
        }
        int length = str2.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb2.append((CharSequence) str, i11, iE0);
            sb2.append(str3);
            i11 = iE0 + length;
            if (iE0 >= str.length()) {
                break;
            }
            iE0 = j.e0(iE0 + i10, str, str2, false);
        } while (iE0 > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.f.e(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static boolean b0(String str, String prefix) {
        kotlin.jvm.internal.f.f(str, "<this>");
        kotlin.jvm.internal.f.f(prefix, "prefix");
        return str.startsWith(prefix);
    }
}
