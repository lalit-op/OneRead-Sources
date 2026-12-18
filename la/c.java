package la;

import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13811a;

    public c(String str) {
        this.f13811a = str;
    }

    public static c a(q qVar) {
        String str;
        qVar.C(2);
        int iR = qVar.r();
        int i10 = iR >> 1;
        int iR2 = ((qVar.r() >> 3) & 31) | ((iR & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iR2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 24);
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(iR2);
        return new c(sb2.toString());
    }
}
