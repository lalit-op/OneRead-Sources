package fa;

import a.m;
import alldocumentreader.office.viewer.filereader.utils.o;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11267c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f11269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f11270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f11271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f11272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f11273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<String, Integer> f11274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, Integer> f11275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f11276m;

    public d(String str, String str2, long j10, long j11, f fVar, String[] strArr, String str3, String str4, d dVar) {
        this.f11265a = str;
        this.f11266b = str2;
        this.f11272i = str4;
        this.f11269f = fVar;
        this.f11270g = strArr;
        this.f11267c = str2 != null;
        this.d = j10;
        this.f11268e = j11;
        str3.getClass();
        this.f11271h = str3;
        this.f11273j = dVar;
        this.f11274k = new HashMap<>();
        this.f11275l = new HashMap<>();
    }

    public static d a(String str) {
        return new d(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            y9.a.C0223a c0223a = new y9.a.C0223a();
            c0223a.f19065a = new SpannableStringBuilder();
            treeMap.put(str, c0223a);
        }
        CharSequence charSequence = ((y9.a.C0223a) treeMap.get(str)).f19065a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final d b(int i10) {
        ArrayList arrayList = this.f11276m;
        if (arrayList != null) {
            return (d) arrayList.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f11276m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet<Long> treeSet, boolean z10) {
        String str = this.f11265a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z10 || zEquals || (zEquals2 && this.f11272i != null)) {
            long j10 = this.d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f11268e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f11276m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f11276m.size(); i10++) {
            ((d) this.f11276m.get(i10)).d(treeSet, z10 || zEquals);
        }
    }

    public final boolean f(long j10) {
        long j11 = this.f11268e;
        long j12 = this.d;
        return (j12 == -9223372036854775807L && j11 == -9223372036854775807L) || (j12 <= j10 && j11 == -9223372036854775807L) || ((j12 == -9223372036854775807L && j10 < j11) || (j12 <= j10 && j10 < j11));
    }

    public final void g(long j10, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f11271h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j10) && "div".equals(this.f11265a) && (str2 = this.f11272i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < c(); i10++) {
            b(i10).g(j10, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01af  */
    /* JADX WARN: Code duplicated, block: B:161:0x0248  */
    /* JADX WARN: Code duplicated, block: B:164:0x0253  */
    /* JADX WARN: Code duplicated, block: B:179:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    public final void h(long j10, Map map, Map map2, String str, TreeMap treeMap) {
        int i10;
        d dVar;
        Object eVar;
        f fVarD0;
        Object absoluteSizeSpan;
        float f10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i11;
        int i12;
        if (f(j10)) {
            String str2 = this.f11271h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry<String, Integer> entry : this.f11275l.entrySet()) {
                String key = entry.getKey();
                HashMap<String, Integer> map3 = this.f11274k;
                int iIntValue = map3.containsKey(key) ? map3.get(key).intValue() : 0;
                int iIntValue2 = entry.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    y9.a.C0223a c0223a = (y9.a.C0223a) treeMap.get(key);
                    c0223a.getClass();
                    e eVar2 = (e) map2.get(str3);
                    eVar2.getClass();
                    f fVarD1 = rb.a.d0(this.f11269f, this.f11270g, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0223a.f19065a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        c0223a.f19065a = spannableStringBuilder;
                    }
                    if (fVarD1 != null) {
                        int i13 = fVarD1.f11292h;
                        int i14 = -1;
                        int i15 = 1;
                        if (((i13 == -1 && fVarD1.f11293i == -1) ? -1 : (i13 == 1 ? (char) 1 : (char) 0) | (fVarD1.f11293i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i16 = fVarD1.f11292h;
                            if (i16 != -1) {
                                if (i16 == i15) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                if (fVarD1.f11293i == i15) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                i14 = i12 | i11;
                            } else if (fVarD1.f11293i != -1) {
                                i15 = 1;
                                if (i16 == i15) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                if (fVarD1.f11293i == i15) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                i14 = i12 | i11;
                            }
                            i10 = 33;
                            spannableStringBuilder.setSpan(new StyleSpan(i14), iIntValue, iIntValue2, 33);
                        } else {
                            i10 = 33;
                        }
                        if (fVarD1.f11290f == 1) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (fVarD1.f11291g == 1) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i10);
                        }
                        if (fVarD1.f11288c) {
                            if (!fVarD1.f11288c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(fVarD1.f11287b), iIntValue, iIntValue2);
                        }
                        if (fVarD1.f11289e) {
                            if (!fVarD1.f11289e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(fVarD1.d), iIntValue, iIntValue2);
                        }
                        if (fVarD1.f11286a != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(fVarD1.f11286a), iIntValue, iIntValue2);
                        }
                        b bVar = fVarD1.f11302r;
                        if (bVar != null) {
                            if (bVar.f11249a == -1 && eVar2.f11285j != 2) {
                            }
                            o.b(spannableStringBuilder, new m(), iIntValue, iIntValue2);
                        }
                        int i17 = fVarD1.f11297m;
                        if (i17 == 2) {
                            d dVar2 = this.f11273j;
                            while (true) {
                                if (dVar2 == null) {
                                    dVar2 = null;
                                    break;
                                }
                                f fVarD2 = rb.a.d0(dVar2.f11269f, dVar2.f11270g, map);
                                if (fVarD2 != null && fVarD2.f11297m == 1) {
                                    break;
                                } else {
                                    dVar2 = dVar2.f11273j;
                                }
                            }
                            if (dVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(dVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        dVar = null;
                                        break;
                                    }
                                    d dVar3 = (d) arrayDeque.pop();
                                    f fVarD3 = rb.a.d0(dVar3.f11269f, dVar3.f11270g, map);
                                    if (fVarD3 != null && fVarD3.f11297m == 3) {
                                        dVar = dVar3;
                                        break;
                                    }
                                    for (int iC = dVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(dVar3.b(iC));
                                    }
                                }
                                if (dVar != null) {
                                    if (dVar.c() != 1 || dVar.b(0).f11266b == null) {
                                        Log.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str4 = dVar.b(0).f11266b;
                                        int i18 = z.f13456a;
                                        f fVarD4 = rb.a.d0(dVar.f11269f, dVar.f11270g, map);
                                        int i19 = fVarD4 != null ? fVarD4.f11298n : -1;
                                        if (i19 == -1 && (fVarD0 = rb.a.d0(dVar2.f11269f, dVar2.f11270g, map)) != null) {
                                            i19 = fVarD0.f11298n;
                                        }
                                        eVar = new d9.e(str4, i19);
                                        spannableStringBuilder.setSpan(eVar, iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (i17 == 3 || i17 == 4) {
                            eVar = new a();
                            spannableStringBuilder.setSpan(eVar, iIntValue, iIntValue2, 33);
                        }
                        if (fVarD1.f11301q == 1) {
                            o.b(spannableStringBuilder, new m(), iIntValue, iIntValue2);
                        }
                        int i20 = fVarD1.f11294j;
                        if (i20 == 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) fVarD1.f11295k, true);
                        } else if (i20 == 2) {
                            absoluteSizeSpan = new RelativeSizeSpan(fVarD1.f11295k);
                        } else if (i20 == 3) {
                            absoluteSizeSpan = new RelativeSizeSpan(fVarD1.f11295k / 100.0f);
                        } else if ("p".equals(this.f11265a)) {
                            f10 = fVarD1.f11303s;
                            if (f10 != Float.MAX_VALUE) {
                                c0223a.f19080q = (f10 * (-90.0f)) / 100.0f;
                            }
                            alignment = fVarD1.f11299o;
                            if (alignment != null) {
                                c0223a.f19067c = alignment;
                            }
                            alignment2 = fVarD1.f11300p;
                            if (alignment2 != null) {
                                c0223a.d = alignment2;
                            }
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, iIntValue, iIntValue2);
                        if ("p".equals(this.f11265a)) {
                            f10 = fVarD1.f11303s;
                            if (f10 != Float.MAX_VALUE) {
                                c0223a.f19080q = (f10 * (-90.0f)) / 100.0f;
                            }
                            alignment = fVarD1.f11299o;
                            if (alignment != null) {
                                c0223a.f19067c = alignment;
                            }
                            alignment2 = fVarD1.f11300p;
                            if (alignment2 != null) {
                                c0223a.d = alignment2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            for (int i21 = 0; i21 < c(); i21++) {
                b(i21).h(j10, map, map2, str3, treeMap);
            }
        }
    }

    public final void i(long j10, boolean z10, String str, TreeMap treeMap) {
        HashMap<String, Integer> map = this.f11274k;
        map.clear();
        HashMap<String, Integer> map2 = this.f11275l;
        map2.clear();
        String str2 = this.f11265a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f11271h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f11267c && z10) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.f11266b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z10) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j10)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((y9.a.C0223a) entry.getValue()).f19065a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i10 = 0; i10 < c(); i10++) {
                b(i10).i(j10, z10 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderE2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((y9.a.C0223a) entry2.getValue()).f19065a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
