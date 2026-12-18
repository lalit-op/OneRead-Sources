package u9;

import android.os.Bundle;
import com.google.android.exoplayer2.j0;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.exoplayer2.a0 f16566e = new com.google.android.exoplayer2.a0(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0[] f16569c;
    public int d;

    public e0(String str, j0... j0VarArr) {
        String binaryString;
        String binaryString2;
        String str2;
        ka.a.c(j0VarArr.length > 0);
        this.f16568b = str;
        this.f16569c = j0VarArr;
        this.f16567a = j0VarArr.length;
        String str3 = j0VarArr[0].f6175c;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i10 = j0VarArr[0].f6176e | 16384;
        for (int i11 = 1; i11 < j0VarArr.length; i11++) {
            String str4 = j0VarArr[i11].f6175c;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                binaryString = j0VarArr[0].f6175c;
                binaryString2 = j0VarArr[i11].f6175c;
                str2 = "languages";
            } else if (i10 != (j0VarArr[i11].f6176e | 16384)) {
                binaryString = Integer.toBinaryString(j0VarArr[0].f6176e);
                binaryString2 = Integer.toBinaryString(j0VarArr[i11].f6176e);
                str2 = "role flags";
            }
            StringBuilder sbF = a.a.f(a.j.f(binaryString2, a.j.f(binaryString, str2.length() + 78)), "Different ", str2, " combined in one TrackGroup: '", binaryString);
            sbF.append("' (track 0) and '");
            sbF.append(binaryString2);
            sbF.append("' (track ");
            sbF.append(i11);
            sbF.append(")");
            ka.a.g("TrackGroup", "", new IllegalStateException(sbF.toString()));
            return;
        }
    }

    public final int a(j0 j0Var) {
        int i10 = 0;
        while (true) {
            j0[] j0VarArr = this.f16569c;
            if (i10 >= j0VarArr.length) {
                return -1;
            }
            if (j0Var == j0VarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f16567a == e0Var.f16567a && this.f16568b.equals(e0Var.f16568b) && Arrays.equals(this.f16569c, e0Var.f16569c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = a.j.g(this.f16568b, 527, 31) + Arrays.hashCode(this.f16569c);
        }
        return this.d;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        String string = Integer.toString(0, 36);
        j0[] j0VarArr = this.f16569c;
        j0VarArr.getClass();
        int length = j0VarArr.length;
        rb.a.j(length, "arraySize");
        ArrayList arrayList = new ArrayList(Ints.J(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, j0VarArr);
        bundle.putParcelableArrayList(string, ka.b.d(arrayList));
        bundle.putString(Integer.toString(1, 36), this.f16568b);
        return bundle;
    }
}
