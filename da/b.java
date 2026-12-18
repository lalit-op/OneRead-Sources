package da;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10331c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10332e;

    public b(int i10, int i11, int i12, int i13, int i14) {
        this.f10329a = i10;
        this.f10330b = i11;
        this.f10331c = i12;
        this.d = i13;
        this.f10332e = i14;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    public static b a(String str) {
        byte b10;
        ka.a.c(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String strQ = a0.a.Q(strArrSplit[i14].trim());
            strQ.getClass();
            switch (strQ) {
                case "end":
                    b10 = 0;
                    break;
                case "text":
                    b10 = 1;
                    break;
                case "start":
                    b10 = 2;
                    break;
                case "style":
                    b10 = 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                i11 = i14;
            } else if (b10 == 1) {
                i13 = i14;
            } else if (b10 == 2) {
                i10 = i14;
            } else if (b10 == 3) {
                i12 = i14;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new b(i10, i11, i12, i13, strArrSplit.length);
    }
}
