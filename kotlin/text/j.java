package kotlin.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import lh.p;

/* JADX INFO: loaded from: classes2.dex */
public class j extends i {
    public static boolean c0(String str, CharSequence other) {
        kotlin.jvm.internal.f.f(str, "<this>");
        kotlin.jvm.internal.f.f(other, "other");
        if (other instanceof String) {
            if (g0(str, (String) other, 0, false, 2) < 0) {
                return false;
            }
        } else if (f0(str, other, 0, str.length(), false, false) < 0) {
            return false;
        }
        return true;
    }

    public static final int d0(CharSequence charSequence) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int e0(int i10, CharSequence charSequence, String string, boolean z10) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        kotlin.jvm.internal.f.f(string, "string");
        return (z10 || !(charSequence instanceof String)) ? f0(charSequence, string, i10, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i10);
    }

    public static final int f0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        ph.a aVar;
        if (z11) {
            int iD0 = d0(charSequence);
            if (i10 > iD0) {
                i10 = iD0;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            aVar = new ph.a(i10, i11, -1);
        } else {
            if (i10 < 0) {
                i10 = 0;
            }
            int length = charSequence.length();
            if (i11 > length) {
                i11 = length;
            }
            aVar = new ph.c(i10, i11);
        }
        boolean z12 = charSequence instanceof String;
        int i12 = aVar.f15372a;
        int i13 = aVar.f15374c;
        int i14 = aVar.f15373b;
        if (z12 && (charSequence2 instanceof String)) {
            if ((i13 > 0 && i12 <= i14) || (i13 < 0 && i14 <= i12)) {
                while (!i.Z(0, i, charSequence2.length(), (String) charSequence2, (String) charSequence, z10)) {
                    if (i12 != i14) {
                        i12 += i13;
                    }
                }
                return i12;
            }
        } else if ((i13 > 0 && i12 <= i14) || (i13 < 0 && i14 <= i12)) {
            while (!k0(charSequence2, charSequence, i12, charSequence2.length(), z10)) {
                if (i12 != i14) {
                    i12 += i13;
                }
            }
            return i12;
        }
        return -1;
    }

    public static /* synthetic */ int g0(CharSequence charSequence, String str, int i10, boolean z10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return e0(i10, charSequence, str, z10);
    }

    public static int h0(String str, char c4, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return str.indexOf(c4, i10);
    }

    public static int i0(CharSequence charSequence, char c4) {
        int iD0 = d0(charSequence);
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c4, iD0);
        }
        char[] cArr = {c4};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(fh.b.Z(cArr), iD0);
        }
        int iD1 = d0(charSequence);
        if (iD0 > iD1) {
            iD0 = iD1;
        }
        while (-1 < iD0) {
            if (fd.b.w(cArr[0], charSequence.charAt(iD0), false)) {
                return iD0;
            }
            iD0--;
        }
        return -1;
    }

    public static int j0(String str, String string, int i10) {
        int iD0 = (i10 & 2) != 0 ? d0(str) : 0;
        kotlin.jvm.internal.f.f(str, "<this>");
        kotlin.jvm.internal.f.f(string, "string");
        return str.lastIndexOf(string, iD0);
    }

    public static final boolean k0(CharSequence charSequence, CharSequence other, int i10, int i11, boolean z10) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        kotlin.jvm.internal.f.f(other, "other");
        if (i10 < 0 || charSequence.length() - i11 < 0 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!fd.b.w(charSequence.charAt(0 + i12), other.charAt(i10 + i12), z10)) {
                return false;
            }
        }
        return true;
    }

    public static final void l0(int i10) {
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Limit must be non-negative, but was ", i10).toString());
        }
    }

    public static List m0(CharSequence charSequence, String[] strArr) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        final boolean z10 = false;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                l0(0);
                int iE0 = e0(0, charSequence, str, false);
                if (iE0 == -1) {
                    return fd.b.M(charSequence.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                int length = 0;
                do {
                    arrayList.add(charSequence.subSequence(length, iE0).toString());
                    length = str.length() + iE0;
                    iE0 = e0(length, charSequence, str, false);
                } while (iE0 != -1);
                arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
                return arrayList;
            }
        }
        l0(0);
        final List listAsList = Arrays.asList(strArr);
        kotlin.jvm.internal.f.e(listAsList, "asList(this)");
        rh.i<ph.c> iVar = new rh.i(new b(charSequence, 0, 0, new p<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // lh.p
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            /* JADX WARN: Code duplicated, block: B:66:0x0104 A[EDGE_INSN: B:66:0x0104->B:67:0x0105 BREAK  A[LOOP:0: B:38:0x0092->B:49:0x00c8]] */
            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i10) {
                Object next;
                Pair pair;
                String str2;
                Object next2;
                String str3;
                Object obj;
                kotlin.jvm.internal.f.f($receiver, "$this$$receiver");
                List<String> list = listAsList;
                boolean z11 = z10;
                if (z11 || list.size() != 1) {
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    ph.c cVar = new ph.c(i10, $receiver.length());
                    boolean z12 = $receiver instanceof String;
                    int i11 = cVar.f15374c;
                    int i12 = cVar.f15373b;
                    if (!z12) {
                        if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                            while (true) {
                                Iterator<T> it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    str2 = (String) next;
                                } while (!j.k0(str2, $receiver, i10, str2.length(), z11));
                                String str4 = (String) next;
                                if (str4 == null) {
                                    if (i10 == i12) {
                                        break;
                                    }
                                    i10 += i11;
                                } else {
                                    pair = new Pair(Integer.valueOf(i10), str4);
                                }
                            }
                            pair = null;
                            break;
                        }
                        pair = null;
                        break;
                    }
                    if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                        while (true) {
                            Iterator<T> it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                str3 = (String) next2;
                            } while (!i.Z(0, i10, str3.length(), str3, (String) $receiver, z11));
                            String str5 = (String) next2;
                            if (str5 == null) {
                                if (i10 == i12) {
                                    pair = null;
                                    break;
                                }
                                i10 += i11;
                            } else {
                                pair = new Pair(Integer.valueOf(i10), str5);
                                break;
                            }
                        }
                    } else {
                        pair = null;
                        break;
                    }
                } else {
                    List<String> list2 = list;
                    if (list2 instanceof List) {
                        List<String> list3 = list2;
                        int size = list3.size();
                        if (size == 0) {
                            throw new NoSuchElementException("List is empty.");
                        }
                        if (size != 1) {
                            throw new IllegalArgumentException("List has more than one element.");
                        }
                        obj = list3.get(0);
                    } else {
                        Iterator<T> it3 = list2.iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                        Object next3 = it3.next();
                        if (it3.hasNext()) {
                            throw new IllegalArgumentException("Collection has more than one element.");
                        }
                        obj = next3;
                    }
                    String str6 = (String) obj;
                    int iG0 = j.g0($receiver, str6, i10, false, 4);
                    if (iG0 < 0) {
                        pair = null;
                        break;
                    }
                    pair = new Pair(Integer.valueOf(iG0), str6);
                }
                if (pair != null) {
                    return new Pair<>(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
            }
        }));
        ArrayList arrayList2 = new ArrayList(fh.c.Y(iVar));
        for (ph.c range : iVar) {
            kotlin.jvm.internal.f.f(range, "range");
            arrayList2.add(charSequence.subSequence(Integer.valueOf(range.f15372a).intValue(), Integer.valueOf(range.f15373b).intValue() + 1).toString());
        }
        return arrayList2;
    }

    public static boolean n0(CharSequence charSequence, String prefix) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        kotlin.jvm.internal.f.f(prefix, "prefix");
        return charSequence instanceof String ? i.b0((String) charSequence, prefix) : k0(charSequence, prefix, 0, prefix.length(), false);
    }

    public static final String o0(String str, String missingDelimiterValue) {
        kotlin.jvm.internal.f.f(str, "<this>");
        kotlin.jvm.internal.f.f(missingDelimiterValue, "missingDelimiterValue");
        int iI0 = i0(str, '.');
        if (iI0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iI0 + 1, str.length());
        kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final CharSequence p0(CharSequence charSequence) {
        kotlin.jvm.internal.f.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zK = fd.b.K(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zK) {
                    break;
                }
                length--;
            } else if (zK) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final CharSequence q0(String str) {
        kotlin.jvm.internal.f.f(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!fd.b.K(str.charAt(length))) {
                    return str.subSequence(0, length + 1);
                }
                if (i10 >= 0) {
                    length = i10;
                }
            }
        }
        return "";
    }

    public static final CharSequence r0(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!fd.b.K(str.charAt(i10))) {
                return str.subSequence(i10, str.length());
            }
        }
        return "";
    }
}
