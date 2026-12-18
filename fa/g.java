package fa;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class g implements y9.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f11305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, f> f11306c;
    public final Map<String, e> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f11307e;

    public g(d dVar, HashMap map, HashMap map2, HashMap map3) {
        this.f11304a = dVar;
        this.d = map2;
        this.f11307e = map3;
        this.f11306c = Collections.unmodifiableMap(map);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        dVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        this.f11305b = jArr;
    }

    @Override // y9.f
    public final int a(long j10) {
        long[] jArr = this.f11305b;
        int iB = z.b(jArr, j10, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y9.f
    public final long b(int i10) {
        return this.f11305b[i10];
    }

    @Override // y9.f
    public final List<y9.a> c(long j10) {
        Map<String, f> map = this.f11306c;
        Map<String, e> map2 = this.d;
        d dVar = this.f11304a;
        dVar.getClass();
        ArrayList<Pair> arrayList = new ArrayList();
        dVar.g(j10, dVar.f11271h, arrayList);
        TreeMap treeMap = new TreeMap();
        dVar.i(j10, false, dVar.f11271h, treeMap);
        dVar.h(j10, map, map2, dVar.f11271h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = this.f11307e.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = map2.get(pair.first);
                eVar.getClass();
                y9.a.C0223a c0223a = new y9.a.C0223a();
                c0223a.f19066b = bitmapDecodeByteArray;
                c0223a.f19071h = eVar.f11278b;
                c0223a.f19072i = 0;
                c0223a.f19068e = eVar.f11279c;
                c0223a.f19069f = 0;
                c0223a.f19070g = eVar.f11280e;
                c0223a.f19075l = eVar.f11281f;
                c0223a.f19076m = eVar.f11282g;
                c0223a.f19079p = eVar.f11285j;
                arrayList2.add(c0223a.a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = map2.get(entry.getKey());
            eVar2.getClass();
            y9.a.C0223a c0223a2 = (y9.a.C0223a) entry.getValue();
            CharSequence charSequence = c0223a2.f19065a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), (CharSequence) "");
            }
            for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                        i12++;
                    }
                    int i13 = i12 - i11;
                    if (i13 > 0) {
                        spannableStringBuilder.delete(i10, i13 + i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
                if (spannableStringBuilder.charAt(i14) == '\n') {
                    int i15 = i14 + 1;
                    if (spannableStringBuilder.charAt(i15) == ' ') {
                        spannableStringBuilder.delete(i15, i14 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
                if (spannableStringBuilder.charAt(i16) == ' ') {
                    int i17 = i16 + 1;
                    if (spannableStringBuilder.charAt(i17) == '\n') {
                        spannableStringBuilder.delete(i16, i17);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c0223a2.f19068e = eVar2.f11279c;
            c0223a2.f19069f = eVar2.d;
            c0223a2.f19070g = eVar2.f11280e;
            c0223a2.f19071h = eVar2.f11278b;
            c0223a2.f19075l = eVar2.f11281f;
            c0223a2.f19074k = eVar2.f11284i;
            c0223a2.f19073j = eVar2.f11283h;
            c0223a2.f19079p = eVar2.f11285j;
            arrayList2.add(c0223a2.a());
        }
        return arrayList2;
    }

    @Override // y9.f
    public final int d() {
        return this.f11305b.length;
    }
}
