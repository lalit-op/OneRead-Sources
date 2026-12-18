package da;

import a.i;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.q;
import ka.z;
import y9.e;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f10323r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f10324m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f10325n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedHashMap f10326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10327p = -3.4028235E38f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10328q = -3.4028235E38f;

    public a(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f10324m = false;
            this.f10325n = null;
            return;
        }
        this.f10324m = true;
        byte[] bArr = list.get(0);
        int i10 = z.f13456a;
        String str = new String(bArr, com.google.common.base.b.f8160c);
        ka.a.c(str.startsWith("Format:"));
        b bVarA = b.a(str);
        bVarA.getClass();
        this.f10325n = bVarA;
        j(new q(list.get(1)));
    }

    public static int i(long j10, ArrayList arrayList, ArrayList arrayList2) {
        int i10;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
        }
        arrayList.add(i10, Long.valueOf(j10));
        arrayList2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i10 - 1)));
        return i10;
    }

    public static long k(String str) {
        Matcher matcher = f10323r.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i10 = z.f13456a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(strGroup) * 60 * 60 * 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ca  */
    @Override // y9.e
    public final f h(byte[] bArr, int i10, boolean z10) {
        q qVar;
        b bVar;
        Layout.Alignment alignment;
        int i11;
        float f10;
        float f11;
        int i12;
        int i13;
        StyleSpan styleSpan;
        int iA;
        int i14;
        String str;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        q qVar2 = new q(bArr, i10);
        boolean z11 = aVar.f10324m;
        if (!z11) {
            aVar.j(qVar2);
        }
        b bVarA = z11 ? aVar.f10325n : null;
        while (true) {
            String strD = qVar2.d();
            if (strD == null) {
                return new d(arrayList, arrayList2);
            }
            if (strD.startsWith("Format:")) {
                bVarA = b.a(strD);
            } else {
                if (strD.startsWith("Dialogue:")) {
                    if (bVarA == null) {
                        Log.w("SsaDecoder", strD.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strD) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        ka.a.c(strD.startsWith("Dialogue:"));
                        String strSubstring = strD.substring(9);
                        int i15 = bVarA.f10332e;
                        String[] strArrSplit = strSubstring.split(",", i15);
                        if (strArrSplit.length != i15) {
                            str = strD.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(strD) : new String("Skipping dialogue line with fewer columns than format: ");
                        } else {
                            long jK = k(strArrSplit[bVarA.f10329a]);
                            if (jK != -9223372036854775807L) {
                                long jK2 = k(strArrSplit[bVarA.f10330b]);
                                if (jK2 != -9223372036854775807L) {
                                    LinkedHashMap linkedHashMap = aVar.f10326o;
                                    c cVar = (linkedHashMap == null || (i14 = bVarA.f10331c) == -1) ? null : (c) linkedHashMap.get(strArrSplit[i14].trim());
                                    String str2 = strArrSplit[bVarA.d];
                                    Matcher matcher = c.b.f10348a.matcher(str2);
                                    int i16 = -1;
                                    PointF pointF = null;
                                    while (true) {
                                        qVar = qVar2;
                                        if (matcher.find()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            try {
                                                PointF pointFA = c.b.a(strGroup);
                                                if (pointFA != null) {
                                                    pointF = pointFA;
                                                }
                                            } catch (RuntimeException unused) {
                                            }
                                            try {
                                                Matcher matcher2 = c.b.d.matcher(strGroup);
                                                if (matcher2.find()) {
                                                    String strGroup2 = matcher2.group(1);
                                                    strGroup2.getClass();
                                                    iA = c.a(strGroup2);
                                                } else {
                                                    iA = -1;
                                                }
                                                if (iA != -1) {
                                                    i16 = iA;
                                                }
                                            } catch (RuntimeException unused2) {
                                            }
                                            qVar2 = qVar;
                                        } else {
                                            String strReplace = c.b.f10348a.matcher(str2).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                            float f12 = aVar.f10327p;
                                            float f13 = aVar.f10328q;
                                            SpannableString spannableString = new SpannableString(strReplace);
                                            y9.a.C0223a c0223a = new y9.a.C0223a();
                                            c0223a.f19065a = spannableString;
                                            float f14 = -3.4028235E38f;
                                            if (cVar != null) {
                                                Integer num = cVar.f10335c;
                                                bVar = bVarA;
                                                if (num != null) {
                                                    spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                                }
                                                float f15 = cVar.d;
                                                if (f15 != -3.4028235E38f && f13 != -3.4028235E38f) {
                                                    c0223a.f19074k = f15 / f13;
                                                    c0223a.f19073j = 1;
                                                }
                                                boolean z12 = cVar.f10337f;
                                                boolean z13 = cVar.f10336e;
                                                if (z13 && z12) {
                                                    styleSpan = new StyleSpan(3);
                                                } else if (z13) {
                                                    styleSpan = new StyleSpan(1);
                                                } else {
                                                    if (z12) {
                                                        styleSpan = new StyleSpan(2);
                                                    } else {
                                                        i12 = 33;
                                                        i13 = 0;
                                                    }
                                                    if (cVar.f10338g) {
                                                        spannableString.setSpan(new UnderlineSpan(), i13, spannableString.length(), i12);
                                                    }
                                                    if (cVar.f10339h) {
                                                        spannableString.setSpan(new StrikethroughSpan(), i13, spannableString.length(), i12);
                                                    }
                                                }
                                                i12 = 33;
                                                i13 = 0;
                                                spannableString.setSpan(styleSpan, 0, spannableString.length(), 33);
                                                if (cVar.f10338g) {
                                                    spannableString.setSpan(new UnderlineSpan(), i13, spannableString.length(), i12);
                                                }
                                                if (cVar.f10339h) {
                                                    spannableString.setSpan(new StrikethroughSpan(), i13, spannableString.length(), i12);
                                                }
                                            } else {
                                                bVar = bVarA;
                                                jK2 = jK2;
                                            }
                                            if (i16 == -1) {
                                                i16 = cVar != null ? cVar.f10334b : -1;
                                            }
                                            switch (i16) {
                                                case 0:
                                                default:
                                                    a.a.m(30, "Unknown alignment: ", i16, "SsaDecoder");
                                                case -1:
                                                    alignment = null;
                                                    break;
                                                case 1:
                                                case 4:
                                                case 7:
                                                    alignment = Layout.Alignment.ALIGN_NORMAL;
                                                    break;
                                                case 2:
                                                case 5:
                                                case 8:
                                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                                    break;
                                                case 3:
                                                case 6:
                                                case 9:
                                                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                    break;
                                            }
                                            c0223a.f19067c = alignment;
                                            int i17 = Integer.MIN_VALUE;
                                            switch (i16) {
                                                case 0:
                                                default:
                                                    a.a.m(30, "Unknown alignment: ", i16, "SsaDecoder");
                                                case -1:
                                                    i11 = Integer.MIN_VALUE;
                                                    break;
                                                case 1:
                                                case 4:
                                                case 7:
                                                    i11 = 0;
                                                    break;
                                                case 2:
                                                case 5:
                                                case 8:
                                                    i11 = 1;
                                                    break;
                                                case 3:
                                                case 6:
                                                case 9:
                                                    i11 = 2;
                                                    break;
                                            }
                                            c0223a.f19072i = i11;
                                            switch (i16) {
                                                case -1:
                                                    break;
                                                case 0:
                                                default:
                                                    a.a.m(30, "Unknown alignment: ", i16, "SsaDecoder");
                                                    break;
                                                case 1:
                                                case 2:
                                                case 3:
                                                    i17 = 2;
                                                    break;
                                                case 4:
                                                case 5:
                                                case 6:
                                                    i17 = 1;
                                                    break;
                                                case 7:
                                                case 8:
                                                case 9:
                                                    i17 = 0;
                                                    break;
                                            }
                                            c0223a.f19070g = i17;
                                            if (pointF == null || f13 == -3.4028235E38f || f12 == -3.4028235E38f) {
                                                int i18 = c0223a.f19072i;
                                                if (i18 == 0) {
                                                    f10 = 0.05f;
                                                } else if (i18 != 1) {
                                                    f10 = i18 != 2 ? -3.4028235E38f : 0.95f;
                                                } else {
                                                    f10 = 0.5f;
                                                }
                                                c0223a.f19071h = f10;
                                                if (i17 == 0) {
                                                    f14 = 0.05f;
                                                } else if (i17 == 1) {
                                                    f14 = 0.5f;
                                                } else if (i17 == 2) {
                                                    f14 = 0.95f;
                                                }
                                                f11 = f14;
                                            } else {
                                                c0223a.f19071h = pointF.x / f12;
                                                f11 = pointF.y / f13;
                                            }
                                            c0223a.f19068e = f11;
                                            c0223a.f19069f = 0;
                                            y9.a aVarA = c0223a.a();
                                            int i19 = i(jK2, arrayList2, arrayList);
                                            for (int i20 = i(jK, arrayList2, arrayList); i20 < i19; i20++) {
                                                ((List) arrayList.get(i20)).add(aVarA);
                                            }
                                        }
                                    }
                                } else if (strD.length() != 0) {
                                    str = "Skipping invalid timing: ".concat(strD);
                                } else {
                                    str = new String("Skipping invalid timing: ");
                                }
                            } else if (strD.length() != 0) {
                                str = "Skipping invalid timing: ".concat(strD);
                            } else {
                                str = new String("Skipping invalid timing: ");
                            }
                        }
                        Log.w("SsaDecoder", str);
                    }
                    qVar = qVar2;
                    bVar = bVarA;
                } else {
                    qVar = qVar2;
                    bVar = bVarA;
                }
                aVar = this;
                bVarA = bVar;
                qVar2 = qVar;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:148:0x029f  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    public final void j(q qVar) {
        c cVar;
        float f10;
        while (true) {
            String strD = qVar.d();
            if (strD == null) {
                return;
            }
            char c4 = '[';
            char c10 = 2;
            char c11 = 0;
            if ("[Script Info]".equalsIgnoreCase(strD)) {
                while (true) {
                    String strD2 = qVar.d();
                    if (strD2 == null) {
                        break;
                    }
                    int i10 = qVar.f13438c;
                    int i11 = qVar.f13437b;
                    if (i10 - i11 != 0 && (qVar.f13436a[i11] & 255) == 91) {
                        break;
                    }
                    String[] strArrSplit = strD2.split(":");
                    if (strArrSplit.length == 2) {
                        String strQ = a0.a.Q(strArrSplit[0].trim());
                        strQ.getClass();
                        if (strQ.equals("playresx")) {
                            this.f10327p = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strQ.equals("playresy")) {
                            try {
                                this.f10328q = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strD)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    char c12 = c4;
                    c.a aVar = null;
                    char c13 = c12;
                    while (true) {
                        String strD3 = qVar.d();
                        if (strD3 != null) {
                            int i12 = qVar.f13438c;
                            int i13 = qVar.f13437b;
                            if (i12 - i13 == 0 || (qVar.f13436a[i13] & 255) != c13) {
                                if (strD3.startsWith("Format:")) {
                                    String[] strArrSplit2 = TextUtils.split(strD3.substring(7), ",");
                                    int i14 = -1;
                                    int i15 = -1;
                                    int i16 = -1;
                                    int i17 = -1;
                                    int i18 = -1;
                                    int i19 = -1;
                                    int i20 = -1;
                                    int i21 = -1;
                                    for (int i22 = 0; i22 < strArrSplit2.length; i22++) {
                                        String strQ2 = a0.a.Q(strArrSplit2[i22].trim());
                                        strQ2.getClass();
                                        switch (strQ2) {
                                            case "italic":
                                                i19 = i22;
                                                break;
                                            case "underline":
                                                i20 = i22;
                                                break;
                                            case "strikeout":
                                                i21 = i22;
                                                break;
                                            case "primarycolour":
                                                i16 = i22;
                                                break;
                                            case "bold":
                                                i18 = i22;
                                                break;
                                            case "name":
                                                i14 = i22;
                                                break;
                                            case "fontsize":
                                                i17 = i22;
                                                break;
                                            case "alignment":
                                                i15 = i22;
                                                break;
                                        }
                                    }
                                    if (i14 != -1) {
                                        aVar = new c.a(i14, i15, i16, i17, i18, i19, i20, i21, strArrSplit2.length);
                                        c13 = '[';
                                    } else {
                                        c4 = '[';
                                    }
                                } else {
                                    if (strD3.startsWith("Style:")) {
                                        if (aVar == null) {
                                            Log.w("SsaDecoder", strD3.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strD3) : new String("Skipping 'Style:' line before 'Format:' line: "));
                                        } else {
                                            ka.a.c(strD3.startsWith("Style:"));
                                            String[] strArrSplit3 = TextUtils.split(strD3.substring(6), ",");
                                            int length = strArrSplit3.length;
                                            int i23 = aVar.f10347i;
                                            if (length != i23) {
                                                Object[] objArr = new Object[3];
                                                objArr[c11] = Integer.valueOf(i23);
                                                objArr[1] = Integer.valueOf(strArrSplit3.length);
                                                objArr[c10] = strD3;
                                                Log.w("SsaStyle", z.l("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
                                            } else {
                                                try {
                                                    String strTrim = strArrSplit3[aVar.f10340a].trim();
                                                    int i24 = aVar.f10341b;
                                                    int iA = i24 != -1 ? c.a(strArrSplit3[i24].trim()) : -1;
                                                    int i25 = aVar.f10342c;
                                                    Integer numC = i25 != -1 ? c.c(strArrSplit3[i25].trim()) : null;
                                                    int i26 = aVar.d;
                                                    if (i26 != -1) {
                                                        String strTrim2 = strArrSplit3[i26].trim();
                                                        try {
                                                            f10 = Float.parseFloat(strTrim2);
                                                        } catch (NumberFormatException e4) {
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(strTrim2).length() + 29);
                                                            sb2.append("Failed to parse font size: '");
                                                            sb2.append(strTrim2);
                                                            sb2.append("'");
                                                            ka.a.i("SsaStyle", sb2.toString(), e4);
                                                            f10 = -3.4028235E38f;
                                                        }
                                                    } else {
                                                        f10 = -3.4028235E38f;
                                                    }
                                                    int i27 = aVar.f10343e;
                                                    boolean z10 = i27 != -1 && c.b(strArrSplit3[i27].trim());
                                                    int i28 = aVar.f10344f;
                                                    boolean z11 = i28 != -1 && c.b(strArrSplit3[i28].trim());
                                                    int i29 = aVar.f10345g;
                                                    boolean z12 = i29 != -1 && c.b(strArrSplit3[i29].trim());
                                                    int i30 = aVar.f10346h;
                                                    cVar = new c(strTrim, iA, numC, f10, z10, z11, z12, i30 != -1 && c.b(strArrSplit3[i30].trim()));
                                                } catch (RuntimeException e10) {
                                                    ka.a.i("SsaStyle", i.f(strD3.length() + 36, "Skipping malformed 'Style:' line: '", strD3, "'"), e10);
                                                    cVar = null;
                                                }
                                                if (cVar != null) {
                                                    linkedHashMap.put(cVar.f10333a, cVar);
                                                }
                                            }
                                            cVar = null;
                                            if (cVar != null) {
                                                linkedHashMap.put(cVar.f10333a, cVar);
                                            }
                                        }
                                    }
                                    c13 = '[';
                                    c10 = 2;
                                    c11 = 0;
                                }
                            }
                        }
                    }
                }
                this.f10326o = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strD)) {
                Log.i("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strD)) {
                return;
            }
        }
    }
}
