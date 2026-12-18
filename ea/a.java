package ea;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.q;
import y9.e;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f10760o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f10761p = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final StringBuilder f10762m = new StringBuilder();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<String> f10763n = new ArrayList<>();

    public static long i(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L;
        String strGroup2 = matcher.group(i10 + 2);
        strGroup2.getClass();
        long j11 = (Long.parseLong(strGroup2) * 60 * 1000) + j10;
        String strGroup3 = matcher.group(i10 + 3);
        strGroup3.getClass();
        long j12 = (Long.parseLong(strGroup3) * 1000) + j11;
        String strGroup4 = matcher.group(i10 + 4);
        if (strGroup4 != null) {
            j12 += Long.parseLong(strGroup4);
        }
        return j12 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01da  */
    /* JADX WARN: Code duplicated, block: B:133:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01df  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:148:0x0202  */
    /* JADX WARN: Code duplicated, block: B:149:0x0206  */
    /* JADX WARN: Code duplicated, block: B:158:0x0237 A[PHI: r5 r6 r16
  0x0237: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String) binds: [B:157:0x0235, B:153:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x0237: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v3 java.lang.String) binds: [B:157:0x0235, B:153:0x0224] A[DONT_GENERATE, DONT_INLINE]
  0x0237: PHI (r16v1 ka.q) = (r16v0 ka.q), (r16v4 ka.q) binds: [B:157:0x0235, B:153:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    @Override // y9.e
    public final f h(byte[] bArr, int i10, boolean z10) {
        String str;
        String str2;
        String str3;
        byte b10;
        byte b11;
        int i11;
        int i12;
        float f10;
        float f11;
        int i13;
        y9.a aVarA;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        d9.e eVar = new d9.e(2);
        q qVar = new q(bArr, i10);
        while (true) {
            String strD = qVar.d();
            if (strD != null) {
                if (strD.length() != 0) {
                    try {
                        Integer.parseInt(strD);
                        strD = qVar.d();
                        if (strD == null) {
                            Log.w("SubripDecoder", "Unexpected end");
                        } else {
                            Matcher matcher = f10760o.matcher(strD);
                            if (matcher.matches()) {
                                eVar.a(i(matcher, 1));
                                eVar.a(i(matcher, 6));
                                StringBuilder sb2 = aVar.f10762m;
                                sb2.setLength(0);
                                ArrayList<String> arrayList2 = aVar.f10763n;
                                arrayList2.clear();
                                for (String strD2 = qVar.d(); !TextUtils.isEmpty(strD2); strD2 = qVar.d()) {
                                    if (sb2.length() > 0) {
                                        sb2.append("<br>");
                                    }
                                    String strTrim = strD2.trim();
                                    StringBuilder sb3 = new StringBuilder(strTrim);
                                    Matcher matcher2 = f10761p.matcher(strTrim);
                                    int i14 = 0;
                                    while (matcher2.find()) {
                                        String strGroup = matcher2.group();
                                        arrayList2.add(strGroup);
                                        int iStart = matcher2.start() - i14;
                                        int length = strGroup.length();
                                        sb3.replace(iStart, iStart + length, "");
                                        i14 += length;
                                    }
                                    sb2.append(sb3.toString());
                                }
                                Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                                int i15 = 0;
                                while (true) {
                                    if (i15 < arrayList2.size()) {
                                        str3 = arrayList2.get(i15);
                                        if (!str3.matches("\\{\\\\an[1-9]\\}")) {
                                            i15++;
                                        }
                                    } else {
                                        str3 = null;
                                    }
                                }
                                y9.a.C0223a c0223a = new y9.a.C0223a();
                                c0223a.f19065a = spannedFromHtml;
                                if (str3 == null) {
                                    aVarA = c0223a.a();
                                } else {
                                    switch (str3) {
                                        case "{\an1}":
                                            b10 = 0;
                                            break;
                                        case "{\an2}":
                                            b10 = 6;
                                            break;
                                        case "{\an3}":
                                            b10 = 3;
                                            break;
                                        case "{\an4}":
                                            b10 = 1;
                                            break;
                                        case "{\an5}":
                                            b10 = 7;
                                            break;
                                        case "{\an6}":
                                            b10 = 4;
                                            break;
                                        case "{\an7}":
                                            b10 = 2;
                                            break;
                                        case "{\an8}":
                                            b10 = 8;
                                            break;
                                        case "{\an9}":
                                            b10 = 5;
                                            break;
                                        default:
                                            b10 = -1;
                                            break;
                                    }
                                    c0223a.f19072i = (b10 == 0 || b10 == 1 || b10 == 2) ? 0 : (b10 == 3 || b10 == 4 || b10 == 5) ? 2 : 1;
                                    switch (str3) {
                                        case "{\an1}":
                                            b11 = 0;
                                            break;
                                        case "{\an2}":
                                            b11 = 1;
                                            break;
                                        case "{\an3}":
                                            b11 = 2;
                                            break;
                                        case "{\an4}":
                                            b11 = 6;
                                            break;
                                        case "{\an5}":
                                            b11 = 7;
                                            break;
                                        case "{\an6}":
                                            b11 = 8;
                                            break;
                                        case "{\an7}":
                                            b11 = 3;
                                            break;
                                        case "{\an8}":
                                            b11 = 4;
                                            break;
                                        case "{\an9}":
                                            b11 = 5;
                                            break;
                                        default:
                                            b11 = -1;
                                            break;
                                    }
                                    if (b11 == 0 || b11 == 1) {
                                        i11 = 2;
                                    } else {
                                        i11 = 2;
                                        if (b11 != 2) {
                                            c0223a.f19070g = (b11 == 3 || b11 == 4 || b11 == 5) ? 0 : 1;
                                            i11 = 2;
                                        }
                                        i12 = c0223a.f19072i;
                                        f10 = 0.92f;
                                        if (i12 != 0) {
                                            f11 = 0.08f;
                                        } else if (i12 != 1) {
                                            f11 = 0.5f;
                                        } else {
                                            if (i12 == i11) {
                                                throw new IllegalArgumentException();
                                            }
                                            f11 = 0.92f;
                                        }
                                        c0223a.f19071h = f11;
                                        i13 = c0223a.f19070g;
                                        if (i13 != 0) {
                                            f10 = 0.08f;
                                        } else if (i13 != 1) {
                                            f10 = 0.5f;
                                        } else if (i13 != 2) {
                                            throw new IllegalArgumentException();
                                        }
                                        c0223a.f19068e = f10;
                                        c0223a.f19069f = 0;
                                        aVarA = c0223a.a();
                                    }
                                    c0223a.f19070g = i11;
                                    i12 = c0223a.f19072i;
                                    f10 = 0.92f;
                                    if (i12 != 0) {
                                        f11 = 0.08f;
                                    } else if (i12 != 1) {
                                        f11 = 0.5f;
                                    } else {
                                        if (i12 == i11) {
                                            throw new IllegalArgumentException();
                                        }
                                        f11 = 0.92f;
                                    }
                                    c0223a.f19071h = f11;
                                    i13 = c0223a.f19070g;
                                    if (i13 != 0) {
                                        f10 = 0.08f;
                                    } else if (i13 != 1) {
                                        f10 = 0.5f;
                                    } else if (i13 != 2) {
                                        throw new IllegalArgumentException();
                                    }
                                    c0223a.f19068e = f10;
                                    c0223a.f19069f = 0;
                                    aVarA = c0223a.a();
                                }
                                arrayList.add(aVarA);
                                arrayList.add(y9.a.f19047r);
                            } else {
                                qVar = qVar;
                                str = "Skipping invalid timing: ";
                                if (strD.length() != 0) {
                                    str2 = str.concat(strD);
                                } else {
                                    str2 = new String("Skipping invalid timing: ");
                                }
                                Log.w("SubripDecoder", str2);
                            }
                            aVar = this;
                            qVar = qVar;
                        }
                    } catch (NumberFormatException unused) {
                        qVar = qVar;
                        str = "Skipping invalid index: ";
                        if (strD.length() != 0) {
                            str2 = str.concat(strD);
                        } else {
                            str2 = new String("Skipping invalid index: ");
                        }
                    }
                }
            }
        }
        return new b((y9.a[]) arrayList.toArray(new y9.a[0]), Arrays.copyOf((long[]) eVar.f10319b, eVar.f10318a));
    }
}
