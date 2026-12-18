package ha;

import java.util.regex.Pattern;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f12178c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12179a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f12180b = new StringBuilder();

    public static String a(q qVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int i10 = qVar.f13437b;
        int i11 = qVar.f13438c;
        while (i10 < i11 && !z10) {
            char c4 = (char) qVar.f13436a[i10];
            if ((c4 < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !((c4 >= '0' && c4 <= '9') || c4 == '#' || c4 == '-' || c4 == '.' || c4 == '_'))) {
                z10 = true;
            } else {
                i10++;
                sb2.append(c4);
            }
        }
        qVar.C(i10 - qVar.f13437b);
        return sb2.toString();
    }

    public static String b(q qVar, StringBuilder sb2) {
        c(qVar);
        if (qVar.f13438c - qVar.f13437b == 0) {
            return null;
        }
        String strA = a(qVar, sb2);
        if (!"".equals(strA)) {
            return strA;
        }
        char cR = (char) qVar.r();
        StringBuilder sb3 = new StringBuilder(1);
        sb3.append(cR);
        return sb3.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    public static void c(q qVar) {
        boolean z10;
        boolean z11;
        while (true) {
            boolean z12 = true;
            while (true) {
                int i10 = qVar.f13438c;
                int i11 = qVar.f13437b;
                if (i10 - i11 > 0 && z12) {
                    char c4 = (char) qVar.f13436a[i11];
                    if (c4 == '\t' || c4 == '\n' || c4 == '\f' || c4 == '\r' || c4 == ' ') {
                        qVar.C(1);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    int i12 = qVar.f13437b;
                    int i13 = qVar.f13438c;
                    byte[] bArr = qVar.f13436a;
                    if (i12 + 2 <= i13) {
                        int i14 = i12 + 1;
                        if (bArr[i12] == 47) {
                            int i15 = i14 + 1;
                            if (bArr[i14] == 42) {
                                while (true) {
                                    int i16 = i15 + 1;
                                    if (i16 >= i13) {
                                        break;
                                    }
                                    if (((char) bArr[i15]) == '*' && ((char) bArr[i16]) == '/') {
                                        i13 = i16 + 1;
                                        i15 = i13;
                                    } else {
                                        i15 = i16;
                                    }
                                }
                                qVar.C(i13 - qVar.f13437b);
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    } else {
                        z12 = false;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
