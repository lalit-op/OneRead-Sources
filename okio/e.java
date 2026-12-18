package okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractList<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString[] f15102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f15103b;

    public e(ByteString[] byteStringArr, int[] iArr) {
        this.f15102a = byteStringArr;
        this.f15103b = iArr;
    }

    public static void a(long j10, a aVar, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
        int iIntValue;
        int i13;
        int i14;
        int i15;
        if (i11 >= i12) {
            throw new AssertionError();
        }
        for (int i16 = i11; i16 < i12; i16++) {
            if (((ByteString) arrayList.get(i16)).size() < i10) {
                throw new AssertionError();
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i11);
        ByteString byteString2 = (ByteString) arrayList.get(i12 - 1);
        if (i10 == byteString.size()) {
            int i17 = i11 + 1;
            i13 = i17;
            iIntValue = ((Integer) arrayList2.get(i11)).intValue();
            byteString = (ByteString) arrayList.get(i17);
        } else {
            iIntValue = -1;
            i13 = i11;
        }
        long j11 = 4;
        if (byteString.getByte(i10) == byteString2.getByte(i10)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i18 = 0;
            for (int i19 = i10; i19 < iMin && byteString.getByte(i19) == byteString2.getByte(i19); i19++) {
                i18++;
            }
            long j12 = 1 + j10 + ((long) ((int) (aVar.f15098b / 4))) + 2 + ((long) i18);
            aVar.M(-i18);
            aVar.M(iIntValue);
            int i20 = i10;
            while (true) {
                i14 = i10 + i18;
                if (i20 >= i14) {
                    break;
                }
                aVar.M(byteString.getByte(i20) & 255);
                i20++;
            }
            if (i13 + 1 == i12) {
                if (i14 != ((ByteString) arrayList.get(i13)).size()) {
                    throw new AssertionError();
                }
                aVar.M(((Integer) arrayList2.get(i13)).intValue());
                return;
            } else {
                a aVar2 = new a();
                aVar.M((int) ((((long) ((int) (aVar2.f15098b / 4))) + j12) * (-1)));
                a(j12, aVar2, i14, arrayList, i13, i12, arrayList2);
                aVar.I(aVar2, aVar2.f15098b);
                return;
            }
        }
        int i21 = 1;
        for (int i22 = i13 + 1; i22 < i12; i22++) {
            if (((ByteString) arrayList.get(i22 - 1)).getByte(i10) != ((ByteString) arrayList.get(i22)).getByte(i10)) {
                i21++;
            }
        }
        long j13 = j10 + ((long) ((int) (aVar.f15098b / 4))) + 2 + ((long) (i21 * 2));
        aVar.M(i21);
        aVar.M(iIntValue);
        for (int i23 = i13; i23 < i12; i23++) {
            byte b10 = ((ByteString) arrayList.get(i23)).getByte(i10);
            if (i23 == i13 || b10 != ((ByteString) arrayList.get(i23 - 1)).getByte(i10)) {
                aVar.M(b10 & 255);
            }
        }
        a aVar3 = new a();
        int i24 = i13;
        while (i24 < i12) {
            byte b11 = ((ByteString) arrayList.get(i24)).getByte(i10);
            int i25 = i24 + 1;
            int i26 = i25;
            while (true) {
                if (i26 >= i12) {
                    i15 = i12;
                    break;
                } else {
                    if (b11 != ((ByteString) arrayList.get(i26)).getByte(i10)) {
                        i15 = i26;
                        break;
                    }
                    i26++;
                }
            }
            if (i25 == i15 && i10 + 1 == ((ByteString) arrayList.get(i24)).size()) {
                aVar.M(((Integer) arrayList2.get(i24)).intValue());
            } else {
                aVar.M((int) ((((long) ((int) (aVar3.f15098b / j11))) + j13) * (-1)));
                a(j13, aVar3, i10 + 1, arrayList, i24, i15, arrayList2);
            }
            aVar3 = aVar3;
            i24 = i15;
            j11 = 4;
        }
        a aVar4 = aVar3;
        aVar.I(aVar4, aVar4.f15098b);
    }

    public static e b(ByteString... byteStringArr) {
        int iH;
        if (byteStringArr.length == 0) {
            return new e(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList2.add(-1);
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i11]), Integer.valueOf(i11));
        }
        if (((ByteString) arrayList.get(0)).size() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i12 = 0;
        while (i12 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i12);
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i14);
                if (!byteString2.startsWith(byteString)) {
                    break;
                }
                if (byteString2.size() == byteString.size()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                }
                if (((Integer) arrayList2.get(i14)).intValue() > ((Integer) arrayList2.get(i12)).intValue()) {
                    arrayList.remove(i14);
                    arrayList2.remove(i14);
                } else {
                    i14++;
                }
            }
            i12 = i13;
        }
        a aVar = new a();
        a(0L, aVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i15 = (int) (aVar.f15098b / 4);
        int[] iArr = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            long j10 = aVar.f15098b;
            if (j10 < 4) {
                throw new IllegalStateException("size < 4: " + aVar.f15098b);
            }
            g gVar = aVar.f15097a;
            int i17 = gVar.f15108b;
            int i18 = gVar.f15109c;
            if (i18 - i17 < 4) {
                iH = ((aVar.h() & 255) << 24) | ((aVar.h() & 255) << 16) | ((aVar.h() & 255) << 8) | (aVar.h() & 255);
            } else {
                int i19 = i17 + 1;
                byte[] bArr = gVar.f15107a;
                int i20 = i19 + 1;
                int i21 = ((bArr[i17] & 255) << 24) | ((bArr[i19] & 255) << 16);
                int i22 = i20 + 1;
                int i23 = i21 | ((bArr[i20] & 255) << 8);
                int i24 = i22 + 1;
                int i25 = i23 | (bArr[i22] & 255);
                aVar.f15098b = j10 - 4;
                if (i24 == i18) {
                    aVar.f15097a = gVar.a();
                    h.a(gVar);
                } else {
                    gVar.f15108b = i24;
                }
                iH = i25;
            }
            iArr[i16] = iH;
        }
        if (aVar.f15098b == 0) {
            return new e((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return this.f15102a[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15102a.length;
    }
}
