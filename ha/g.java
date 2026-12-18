package ha;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class g extends y9.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f12222m = new q();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f12223n = new b();

    /* JADX WARN: Code duplicated, block: B:128:0x021b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0226  */
    /* JADX WARN: Code duplicated, block: B:131:0x022f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0239  */
    /* JADX WARN: Code duplicated, block: B:134:0x0241  */
    /* JADX WARN: Code duplicated, block: B:136:0x0249  */
    /* JADX WARN: Code duplicated, block: B:137:0x024d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0255  */
    /* JADX WARN: Code duplicated, block: B:140:0x025a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0262  */
    /* JADX WARN: Code duplicated, block: B:148:0x0275  */
    /* JADX WARN: Code duplicated, block: B:150:0x027a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0282  */
    /* JADX WARN: Code duplicated, block: B:154:0x028a  */
    /* JADX WARN: Code duplicated, block: B:155:0x028f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0297  */
    /* JADX WARN: Code duplicated, block: B:158:0x029f  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02af  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:165:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:167:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:173:0x0303  */
    /* JADX WARN: Code duplicated, block: B:175:0x0313  */
    /* JADX WARN: Code duplicated, block: B:177:0x0317  */
    /* JADX WARN: Code duplicated, block: B:184:0x0327  */
    /* JADX WARN: Code duplicated, block: B:187:0x0330  */
    /* JADX WARN: Code duplicated, block: B:188:0x0332  */
    /* JADX WARN: Code duplicated, block: B:190:0x033a  */
    /* JADX WARN: Code duplicated, block: B:191:0x033c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0343 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0345  */
    /* JADX WARN: Code duplicated, block: B:199:0x034e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0350  */
    /* JADX WARN: Code duplicated, block: B:203:0x0361  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:244:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    @Override // y9.e
    public final y9.f h(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        int i11;
        d dVarD;
        String strSubstring;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        byte b10;
        int i12;
        boolean z11;
        g gVar = this;
        q qVar = gVar.f12222m;
        qVar.z(i10, bArr);
        ArrayList arrayList = new ArrayList();
        try {
            h.d(qVar);
            while (!TextUtils.isEmpty(qVar.d())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i13 = -1;
                int i14 = 0;
                byte b11 = -1;
                int i15 = 0;
                while (true) {
                    i11 = 1;
                    if (b11 != -1) {
                        break;
                    }
                    i15 = qVar.f13437b;
                    String strD = qVar.d();
                    if (strD == null) {
                        b11 = 0;
                    } else if ("STYLE".equals(strD)) {
                        b11 = 2;
                    } else {
                        b11 = strD.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                qVar.B(i15);
                if (b11 == 0) {
                    return new j(arrayList2);
                }
                if (b11 == 1) {
                    while (!TextUtils.isEmpty(qVar.d())) {
                    }
                } else {
                    if (b11 == 2) {
                        if (!arrayList2.isEmpty()) {
                            throw new SubtitleDecoderException("A style block was found after the first cue.");
                        }
                        qVar.d();
                        b bVar = gVar.f12223n;
                        StringBuilder sb2 = bVar.f12180b;
                        sb2.setLength(0);
                        int i16 = qVar.f13437b;
                        while (!TextUtils.isEmpty(qVar.d())) {
                        }
                        byte[] bArr2 = qVar.f13436a;
                        int i17 = qVar.f13437b;
                        q qVar2 = bVar.f12179a;
                        qVar2.z(i17, bArr2);
                        qVar2.B(i16);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            b.c(qVar2);
                            if (qVar2.f13438c - qVar2.f13437b >= 5 && "::cue".equals(qVar2.o(5))) {
                                int i18 = qVar2.f13437b;
                                String strB = b.b(qVar2, sb2);
                                if (strB == null) {
                                    strSubstring = null;
                                } else if ("{".equals(strB)) {
                                    qVar2.B(i18);
                                    strSubstring = "";
                                } else {
                                    if ("(".equals(strB)) {
                                        int i19 = qVar2.f13437b;
                                        int i20 = qVar2.f13438c;
                                        boolean z12 = false;
                                        while (i19 < i20 && !z12) {
                                            int i21 = i19 + 1;
                                            z12 = ((char) qVar2.f13436a[i19]) == ')';
                                            i19 = i21;
                                        }
                                        strSubstring = qVar2.o((i19 - 1) - qVar2.f13437b).trim();
                                    } else {
                                        strSubstring = null;
                                    }
                                    if (!")".equals(b.b(qVar2, sb2))) {
                                        strSubstring = null;
                                    }
                                }
                            } else {
                                strSubstring = null;
                            }
                            if (strSubstring == null || !"{".equals(b.b(qVar2, sb2))) {
                                break;
                            }
                            c cVar = new c();
                            if (!"".equals(strSubstring)) {
                                int iIndexOf = strSubstring.indexOf(91);
                                if (iIndexOf != i13) {
                                    Matcher matcher2 = b.f12178c.matcher(strSubstring.substring(iIndexOf));
                                    if (matcher2.matches()) {
                                        String strGroup2 = matcher2.group(i11);
                                        strGroup2.getClass();
                                        cVar.d = strGroup2;
                                    }
                                    strSubstring = strSubstring.substring(i14, iIndexOf);
                                }
                                int i22 = z.f13456a;
                                String[] strArrSplit = strSubstring.split("\\.", i13);
                                String str = strArrSplit[i14];
                                int iIndexOf2 = str.indexOf(35);
                                if (iIndexOf2 != i13) {
                                    cVar.f12182b = str.substring(i14, iIndexOf2);
                                    cVar.f12181a = str.substring(iIndexOf2 + 1);
                                } else {
                                    cVar.f12182b = str;
                                }
                                if (strArrSplit.length > i11) {
                                    int length = strArrSplit.length;
                                    ka.a.c(length <= strArrSplit.length);
                                    cVar.f12183c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i11, length)));
                                }
                            }
                            boolean z13 = false;
                            String strB2 = null;
                            while (!z13) {
                                int i23 = qVar2.f13437b;
                                strB2 = b.b(qVar2, sb2);
                                boolean z14 = strB2 == null || "}".equals(strB2);
                                if (!z14) {
                                    qVar2.B(i23);
                                    b.c(qVar2);
                                    String strA = b.a(qVar2, sb2);
                                    if (!"".equals(strA) && ":".equals(b.b(qVar2, sb2))) {
                                        b.c(qVar2);
                                        StringBuilder sb3 = new StringBuilder();
                                        boolean z15 = false;
                                        while (true) {
                                            if (z15) {
                                                string = sb3.toString();
                                                break;
                                            }
                                            int i24 = qVar2.f13437b;
                                            boolean z16 = z15;
                                            String strB3 = b.b(qVar2, sb2);
                                            if (strB3 == null) {
                                                string = null;
                                                break;
                                            }
                                            if ("}".equals(strB3) || ";".equals(strB3)) {
                                                qVar2.B(i24);
                                                z15 = true;
                                            } else {
                                                sb3.append(strB3);
                                                z15 = z16;
                                            }
                                        }
                                        if (string != null && !"".equals(string)) {
                                            int i25 = qVar2.f13437b;
                                            String strB4 = b.b(qVar2, sb2);
                                            if (";".equals(strB4)) {
                                                if ("color".equals(strA)) {
                                                    cVar.f12185f = ka.d.a(string, true);
                                                    cVar.f12186g = true;
                                                } else if ("background-color".equals(strA)) {
                                                    cVar.f12187h = ka.d.a(string, true);
                                                    cVar.f12188i = true;
                                                } else if ("ruby-position".equals(strA)) {
                                                    if ("over".equals(string)) {
                                                        cVar.f12195p = 1;
                                                    } else if ("under".equals(string)) {
                                                        cVar.f12195p = 2;
                                                    }
                                                } else if ("text-combine-upright".equals(strA)) {
                                                    if ("all".equals(string)) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    cVar.f12196q = z11;
                                                } else if ("text-decoration".equals(strA)) {
                                                    if ("underline".equals(string)) {
                                                        cVar.f12190k = 1;
                                                    }
                                                } else if ("font-family".equals(strA)) {
                                                    cVar.f12184e = a0.a.Q(string);
                                                } else if ("font-weight".equals(strA)) {
                                                    if ("bold".equals(string)) {
                                                        cVar.f12191l = 1;
                                                    }
                                                } else if ("font-style".equals(strA)) {
                                                    if ("italic".equals(string)) {
                                                        cVar.f12192m = 1;
                                                    }
                                                } else if ("font-size".equals(strA)) {
                                                    matcher = b.d.matcher(a0.a.Q(string));
                                                    if (matcher.matches()) {
                                                        strGroup = matcher.group(2);
                                                        strGroup.getClass();
                                                        iHashCode = strGroup.hashCode();
                                                        if (iHashCode != 37) {
                                                            if (iHashCode != 3240) {
                                                                if (iHashCode != 3592) {
                                                                    b10 = -1;
                                                                } else {
                                                                    b10 = 2;
                                                                }
                                                            } else if (strGroup.equals("em")) {
                                                                b10 = 1;
                                                            } else {
                                                                b10 = -1;
                                                            }
                                                        } else if (strGroup.equals("%")) {
                                                            b10 = 0;
                                                        } else {
                                                            b10 = -1;
                                                        }
                                                        if (b10 != 0) {
                                                            if (b10 != 1) {
                                                                i12 = 2;
                                                            } else {
                                                                if (b10 == 2) {
                                                                    throw new IllegalStateException();
                                                                }
                                                                cVar.f12193n = 1;
                                                            }
                                                            String strGroup3 = matcher.group(1);
                                                            strGroup3.getClass();
                                                            cVar.f12194o = Float.parseFloat(strGroup3);
                                                        } else {
                                                            i12 = 3;
                                                        }
                                                        cVar.f12193n = i12;
                                                        String strGroup4 = matcher.group(1);
                                                        strGroup4.getClass();
                                                        cVar.f12194o = Float.parseFloat(strGroup4);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(string.length() + 22);
                                                        sb4.append("Invalid font-size: '");
                                                        sb4.append(string);
                                                        sb4.append("'.");
                                                        Log.w("WebvttCssParser", sb4.toString());
                                                    }
                                                }
                                            } else if ("}".equals(strB4)) {
                                                qVar2.B(i25);
                                                if ("color".equals(strA)) {
                                                    cVar.f12185f = ka.d.a(string, true);
                                                    cVar.f12186g = true;
                                                } else if ("background-color".equals(strA)) {
                                                    cVar.f12187h = ka.d.a(string, true);
                                                    cVar.f12188i = true;
                                                } else if ("ruby-position".equals(strA)) {
                                                    if ("over".equals(string)) {
                                                        cVar.f12195p = 1;
                                                    } else if ("under".equals(string)) {
                                                        cVar.f12195p = 2;
                                                    }
                                                } else if ("text-combine-upright".equals(strA)) {
                                                    if ("all".equals(string) || string.startsWith("digits")) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    cVar.f12196q = z11;
                                                } else if ("text-decoration".equals(strA)) {
                                                    if ("underline".equals(string)) {
                                                        cVar.f12190k = 1;
                                                    }
                                                } else if ("font-family".equals(strA)) {
                                                    cVar.f12184e = a0.a.Q(string);
                                                } else if ("font-weight".equals(strA)) {
                                                    if ("bold".equals(string)) {
                                                        cVar.f12191l = 1;
                                                    }
                                                } else if ("font-style".equals(strA)) {
                                                    if ("italic".equals(string)) {
                                                        cVar.f12192m = 1;
                                                    }
                                                } else if ("font-size".equals(strA)) {
                                                    matcher = b.d.matcher(a0.a.Q(string));
                                                    if (matcher.matches()) {
                                                        StringBuilder sb5 = new StringBuilder(string.length() + 22);
                                                        sb5.append("Invalid font-size: '");
                                                        sb5.append(string);
                                                        sb5.append("'.");
                                                        Log.w("WebvttCssParser", sb5.toString());
                                                    } else {
                                                        strGroup = matcher.group(2);
                                                        strGroup.getClass();
                                                        iHashCode = strGroup.hashCode();
                                                        if (iHashCode != 37) {
                                                            if (iHashCode != 3240) {
                                                                if (iHashCode != 3592 && strGroup.equals("px")) {
                                                                    b10 = 2;
                                                                } else {
                                                                    b10 = -1;
                                                                }
                                                            } else if (strGroup.equals("em")) {
                                                                b10 = -1;
                                                            } else {
                                                                b10 = 1;
                                                            }
                                                        } else if (strGroup.equals("%")) {
                                                            b10 = -1;
                                                        } else {
                                                            b10 = 0;
                                                        }
                                                        if (b10 != 0) {
                                                            if (b10 != 1) {
                                                                i12 = 2;
                                                            } else {
                                                                if (b10 == 2) {
                                                                    throw new IllegalStateException();
                                                                }
                                                                cVar.f12193n = 1;
                                                            }
                                                            String strGroup5 = matcher.group(1);
                                                            strGroup5.getClass();
                                                            cVar.f12194o = Float.parseFloat(strGroup5);
                                                        } else {
                                                            i12 = 3;
                                                        }
                                                        cVar.f12193n = i12;
                                                        String strGroup6 = matcher.group(1);
                                                        strGroup6.getClass();
                                                        cVar.f12194o = Float.parseFloat(strGroup6);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z13 = z14;
                            }
                            if ("}".equals(strB2)) {
                                arrayList3.add(cVar);
                            }
                            i13 = -1;
                            i14 = 0;
                            i11 = 1;
                        }
                        arrayList.addAll(arrayList3);
                    } else if (b11 == 3) {
                        Pattern pattern = f.f12201a;
                        String strD2 = qVar.d();
                        if (strD2 == null) {
                            dVarD = null;
                        } else {
                            Pattern pattern2 = f.f12201a;
                            Matcher matcher3 = pattern2.matcher(strD2);
                            if (matcher3.matches()) {
                                dVarD = f.d(null, matcher3, qVar, arrayList);
                            } else {
                                String strD3 = qVar.d();
                                if (strD3 == null) {
                                    dVarD = null;
                                } else {
                                    Matcher matcher4 = pattern2.matcher(strD3);
                                    if (matcher4.matches()) {
                                        dVarD = f.d(strD2.trim(), matcher4, qVar, arrayList);
                                    } else {
                                        dVarD = null;
                                    }
                                }
                            }
                        }
                        if (dVarD != null) {
                            arrayList2.add(dVarD);
                        }
                    }
                    gVar = this;
                }
            }
        } catch (ParserException e4) {
            throw new SubtitleDecoderException(e4);
        }
    }
}
