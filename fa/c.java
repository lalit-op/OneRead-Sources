package fa;

import a.i;
import a.m;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.c0;
import com.google.common.collect.d0;
import com.google.common.collect.e0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.z;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class c extends y9.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f11250n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f11251o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f11252p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f11253q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f11254r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f11255s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern t = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f11256u = new b(1, 30.0f, 1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f11257v = new a(15);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final XmlPullParserFactory f11258m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11259a;

        public a(int i10) {
            this.f11259a = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f11260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11262c;

        public b(int i10, float f10, int i11) {
            this.f11260a = f10;
            this.f11261b = i10;
            this.f11262c = i11;
        }
    }

    /* JADX INFO: renamed from: fa.c$c, reason: collision with other inner class name */
    public static final class C0116c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11264b;

        public C0116c(int i10, int i11) {
            this.f11263a = i10;
            this.f11264b = i11;
        }
    }

    public c() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f11258m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e4) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e4);
        }
    }

    public static f i(f fVar) {
        return fVar == null ? new f() : fVar;
    }

    public static boolean j(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static Layout.Alignment k(String str) {
        String strQ = a0.a.Q(str);
        strQ.getClass();
        switch (strQ) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    public static a l(XmlPullParser xmlPullParser, a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = t.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i11 = Integer.parseInt(strGroup2);
            if (i10 != 0 && i11 != 0) {
                return new a(i11);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append(i11);
            throw new SubtitleDecoderException(sb2.toString());
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
    }

    public static void m(String str, f fVar) throws SubtitleDecoderException {
        Matcher matcher;
        int i10 = z.f13456a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = f11252p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                int length2 = strArrSplit.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length2);
                sb2.append(".");
                throw new SubtitleDecoderException(sb2.toString());
            }
            matcher = pattern.matcher(strArrSplit[1]);
            Log.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(i.f(str.length() + 36, "Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        strGroup.hashCode();
        switch (strGroup) {
            case "%":
                fVar.f11294j = 3;
                break;
            case "em":
                fVar.f11294j = 2;
                break;
            case "px":
                fVar.f11294j = 1;
                break;
            default:
                throw new SubtitleDecoderException(i.f(strGroup.length() + 30, "Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        fVar.f11295k = Float.parseFloat(strGroup2);
    }

    public static b n(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i11 = z.f13456a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f10 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f10 = 1.0f;
        }
        b bVar = f11256u;
        int i12 = bVar.f11261b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i12 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new b(i12, i10 * f10, attributeValue4 != null ? Integer.parseInt(attributeValue4) : bVar.f11262c);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x021c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0225  */
    /* JADX WARN: Code duplicated, block: B:108:0x022b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0235 A[PHI: r14
  0x0235: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v2 java.lang.String), (r14v2 java.lang.String), (r14v0 java.lang.String) binds: [B:30:0x00a7, B:49:0x0128, B:101:0x0213, B:110:0x0233] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x0248 A[PHI: r5
  0x0248: PHI (r5v8 java.lang.String) = (r5v25 java.lang.String), (r5v26 java.lang.String) binds: [B:105:0x0222, B:114:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0195  */
    /* JADX WARN: Code duplicated, block: B:70:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    public static void o(XmlPullParser xmlPullParser, HashMap map, a aVar, C0116c c0116c, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strO;
        e eVar;
        String str;
        float f10;
        float f11;
        String str2;
        String strO2;
        Matcher matcher;
        Matcher matcher2;
        float f12;
        float f13;
        String strO3;
        float f14;
        int i10;
        String strO4;
        int i11;
        String strQ;
        int iHashCode;
        byte b10;
        String strQ2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (m.h0(xmlPullParser, "style")) {
                String strO5 = m.O(xmlPullParser, "style");
                f fVarQ = q(xmlPullParser, new f());
                if (strO5 != null) {
                    String strTrim = strO5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i12 = z.f13456a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str3 : strArrSplit) {
                        fVarQ.a((f) map.get(str3));
                    }
                }
                String str4 = fVarQ.f11296l;
                if (str4 != null) {
                    map.put(str4, fVarQ);
                }
            } else if (m.h0(xmlPullParser, "region")) {
                String strO6 = m.O(xmlPullParser, FacebookMediationAdapter.KEY_ID);
                if (strO6 != null) {
                    String strO7 = m.O(xmlPullParser, "origin");
                    if (strO7 != null) {
                        Pattern pattern = f11254r;
                        Matcher matcher3 = pattern.matcher(strO7);
                        Pattern pattern2 = f11255s;
                        Matcher matcher4 = pattern2.matcher(strO7);
                        String str5 = "Ignoring region with malformed origin: ";
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                f10 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f11 = Float.parseFloat(strGroup2) / 100.0f;
                                strO2 = m.O(xmlPullParser, "extent");
                                if (strO2 != null) {
                                    matcher = pattern.matcher(strO2);
                                    matcher2 = pattern2.matcher(strO2);
                                    str5 = "Ignoring region with malformed extent: ";
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            float f15 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f12 = Float.parseFloat(strGroup4) / 100.0f;
                                            f13 = f15;
                                        } catch (NumberFormatException unused) {
                                            if (strO7.length() != 0) {
                                                str = str5.concat(strO7);
                                            } else {
                                                str = new String("Ignoring region with malformed extent: ");
                                            }
                                            Log.w("TtmlDecoder", str);
                                            eVar = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        str2 = "Ignoring region with unsupported extent: ";
                                        if (strO7.length() != 0) {
                                            str = str2.concat(strO7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                    } else if (c0116c == null) {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i13 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i14 = Integer.parseInt(strGroup6);
                                            f13 = i13 / c0116c.f11263a;
                                            f12 = i14 / c0116c.f11264b;
                                        } catch (NumberFormatException unused2) {
                                            if (strO7.length() != 0) {
                                                str = str5.concat(strO7);
                                            } else {
                                                str = new String("Ignoring region with malformed extent: ");
                                            }
                                            Log.w("TtmlDecoder", str);
                                            eVar = null;
                                        }
                                    } else if (strO7.length() != 0) {
                                        str = "Ignoring region with missing tts:extent: ".concat(strO7);
                                    } else {
                                        str = new String("Ignoring region with missing tts:extent: ");
                                    }
                                    strO3 = m.O(xmlPullParser, "displayAlign");
                                    if (strO3 != null) {
                                        strQ2 = a0.a.Q(strO3);
                                        strQ2.getClass();
                                        if (!strQ2.equals("center")) {
                                            f14 = (f12 / 2.0f) + f11;
                                            i10 = 1;
                                        } else if (strQ2.equals("after")) {
                                            f14 = f11 + f12;
                                            i10 = 2;
                                        } else {
                                            f14 = f11;
                                            i10 = 0;
                                        }
                                    } else {
                                        f14 = f11;
                                        i10 = 0;
                                    }
                                    float f16 = 1.0f / aVar.f11259a;
                                    strO4 = m.O(xmlPullParser, "writingMode");
                                    if (strO4 != null) {
                                        strQ = a0.a.Q(strO4);
                                        strQ.getClass();
                                        iHashCode = strQ.hashCode();
                                        if (iHashCode != 3694) {
                                            if (iHashCode != 3553396) {
                                                if (iHashCode != 3553576 && strQ.equals("tbrl")) {
                                                    b10 = 2;
                                                } else {
                                                    b10 = -1;
                                                }
                                            } else if (strQ.equals("tblr")) {
                                                b10 = 1;
                                            } else {
                                                b10 = -1;
                                            }
                                        } else if (strQ.equals("tb")) {
                                            b10 = 0;
                                        } else {
                                            b10 = -1;
                                        }
                                        if (b10 != 0 || b10 == 1) {
                                            i11 = 2;
                                        } else if (b10 != 2) {
                                            i11 = Integer.MIN_VALUE;
                                        } else {
                                            i11 = 1;
                                        }
                                    } else {
                                        i11 = Integer.MIN_VALUE;
                                    }
                                    eVar = new e(strO6, f10, f14, 0, i10, f13, f12, 1, f16, i11);
                                } else {
                                    str = "Ignoring region without an extent";
                                }
                            } catch (NumberFormatException unused3) {
                                if (strO7.length() != 0) {
                                    str = str5.concat(strO7);
                                } else {
                                    str = new String("Ignoring region with malformed origin: ");
                                }
                            }
                        } else if (!matcher4.matches()) {
                            str2 = "Ignoring region with unsupported origin: ";
                            if (strO7.length() != 0) {
                                str = str2.concat(strO7);
                            } else {
                                str = new String("Ignoring region with unsupported origin: ");
                            }
                        } else if (c0116c != null) {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i15 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i16 = Integer.parseInt(strGroup8);
                                float f17 = i15 / c0116c.f11263a;
                                float f18 = i16 / c0116c.f11264b;
                                f10 = f17;
                                f11 = f18;
                                strO2 = m.O(xmlPullParser, "extent");
                                if (strO2 != null) {
                                    matcher = pattern.matcher(strO2);
                                    matcher2 = pattern2.matcher(strO2);
                                    str5 = "Ignoring region with malformed extent: ";
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        float f19 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f12 = Float.parseFloat(strGroup10) / 100.0f;
                                        f13 = f19;
                                    } else if (matcher2.matches()) {
                                        str2 = "Ignoring region with unsupported extent: ";
                                        if (strO7.length() != 0) {
                                            str = str2.concat(strO7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                    } else if (c0116c == null) {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i17 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i18 = Integer.parseInt(strGroup12);
                                        f13 = i17 / c0116c.f11263a;
                                        f12 = i18 / c0116c.f11264b;
                                    } else if (strO7.length() != 0) {
                                        str = "Ignoring region with missing tts:extent: ".concat(strO7);
                                    } else {
                                        str = new String("Ignoring region with missing tts:extent: ");
                                    }
                                    strO3 = m.O(xmlPullParser, "displayAlign");
                                    if (strO3 != null) {
                                        strQ2 = a0.a.Q(strO3);
                                        strQ2.getClass();
                                        if (!strQ2.equals("center")) {
                                            f14 = (f12 / 2.0f) + f11;
                                            i10 = 1;
                                        } else if (strQ2.equals("after")) {
                                            f14 = f11;
                                            i10 = 0;
                                        } else {
                                            f14 = f11 + f12;
                                            i10 = 2;
                                        }
                                    } else {
                                        f14 = f11;
                                        i10 = 0;
                                    }
                                    float f110 = 1.0f / aVar.f11259a;
                                    strO4 = m.O(xmlPullParser, "writingMode");
                                    if (strO4 != null) {
                                        strQ = a0.a.Q(strO4);
                                        strQ.getClass();
                                        iHashCode = strQ.hashCode();
                                        if (iHashCode != 3694) {
                                            if (iHashCode != 3553396) {
                                                if (iHashCode != 3553576) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 2;
                                                }
                                            } else if (strQ.equals("tblr")) {
                                                b10 = -1;
                                            } else {
                                                b10 = 1;
                                            }
                                        } else if (strQ.equals("tb")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 0;
                                        }
                                        if (b10 != 0) {
                                            i11 = 2;
                                        } else {
                                            i11 = 2;
                                        }
                                    } else {
                                        i11 = Integer.MIN_VALUE;
                                    }
                                    eVar = new e(strO6, f10, f14, 0, i10, f13, f12, 1, f110, i11);
                                } else {
                                    str = "Ignoring region without an extent";
                                }
                            } catch (NumberFormatException unused4) {
                                if (strO7.length() != 0) {
                                    str = str5.concat(strO7);
                                } else {
                                    str = new String("Ignoring region with malformed origin: ");
                                }
                            }
                        } else if (strO7.length() != 0) {
                            str = "Ignoring region with missing tts:extent: ".concat(strO7);
                        } else {
                            str = new String("Ignoring region with missing tts:extent: ");
                        }
                    } else {
                        str = "Ignoring region without an origin";
                    }
                    Log.w("TtmlDecoder", str);
                    eVar = null;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    map2.put(eVar.f11277a, eVar);
                }
            } else if (m.h0(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (m.h0(xmlPullParser, "image") && (strO = m.O(xmlPullParser, FacebookMediationAdapter.KEY_ID)) != null) {
                        map3.put(strO, xmlPullParser.nextText());
                    }
                } while (!m.f0(xmlPullParser, "metadata"));
            }
        } while (!m.f0(xmlPullParser, "head"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0115  */
    public static d p(XmlPullParser xmlPullParser, d dVar, HashMap map, b bVar) throws SubtitleDecoderException {
        long j10;
        long j11;
        byte b10;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        f fVarQ = q(xmlPullParser, null);
        String[] strArr = null;
        String strSubstring = null;
        String str = "";
        long jR = -9223372036854775807L;
        long jR2 = -9223372036854775807L;
        long jR3 = -9223372036854775807L;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    b10 = 0;
                    break;
                case "dur":
                    b10 = 1;
                    break;
                case "end":
                    b10 = 2;
                    break;
                case "begin":
                    b10 = 3;
                    break;
                case "style":
                    b10 = 4;
                    break;
                case "backgroundImage":
                    b10 = 5;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 != 0) {
                if (b10 == 1) {
                    jR3 = r(attributeValue, bVar);
                } else if (b10 == 2) {
                    jR2 = r(attributeValue, bVar);
                } else if (b10 == 3) {
                    jR = r(attributeValue, bVar);
                } else if (b10 == 4) {
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i11 = z.f13456a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                    }
                } else if (b10 == 5 && attributeValue.startsWith("#")) {
                    strSubstring = attributeValue.substring(1);
                }
            } else if (map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (dVar != null) {
            long j12 = dVar.d;
            j10 = -9223372036854775807L;
            if (j12 != -9223372036854775807L) {
                if (jR != -9223372036854775807L) {
                    jR += j12;
                }
                if (jR2 != -9223372036854775807L) {
                    jR2 += j12;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (jR2 != j10) {
            j11 = jR2;
        } else if (jR3 != j10) {
            j11 = jR + jR3;
        } else if (dVar != null) {
            long j13 = dVar.f11268e;
            if (j13 != j10) {
                j11 = j13;
            } else {
                j11 = jR2;
            }
        } else {
            j11 = jR2;
        }
        return new d(xmlPullParser.getName(), null, jR, j11, fVarQ, strArr, str, strSubstring, dVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0357 A[PHI: r0 r5 r7
  0x0357: PHI (r0v37 fa.f) = (r0v2 fa.f), (r0v17 fa.f), (r0v39 fa.f) binds: [B:178:0x02a6, B:209:0x0355, B:76:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x0357: PHI (r5v54 java.lang.String) = (r5v1 java.lang.String), (r5v20 java.lang.String), (r5v57 java.lang.String) binds: [B:178:0x02a6, B:209:0x0355, B:76:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x0357: PHI (r7v42 java.lang.String) = (r7v16 java.lang.String), (r7v18 java.lang.String), (r7v43 java.lang.String) binds: [B:178:0x02a6, B:209:0x0355, B:76:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:252:0x03de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00de  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static f q(XmlPullParser xmlPullParser, f fVar) {
        String strValueOf;
        String str;
        String str2;
        float fMin;
        fa.b bVar;
        byte b10;
        byte b11;
        int attributeCount = xmlPullParser.getAttributeCount();
        f fVarI = fVar;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            int i11 = -1;
            byte b12 = 1;
            switch (attributeName) {
                case "fontStyle":
                    fVarI = i(fVarI);
                    fVarI.f11293i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case "fontFamily":
                    fVarI = i(fVarI);
                    fVarI.f11286a = attributeValue;
                    break;
                case "textAlign":
                    fVarI = i(fVarI);
                    fVarI.f11299o = k(attributeValue);
                    break;
                case "textDecoration":
                    String strQ = a0.a.Q(attributeValue);
                    strQ.getClass();
                    switch (strQ.hashCode()) {
                        case -1461280213:
                            if (strQ.equals("nounderline")) {
                                i11 = 0;
                            }
                            break;
                        case -1026963764:
                            if (strQ.equals("underline")) {
                                i11 = 1;
                            }
                            break;
                        case 913457136:
                            if (strQ.equals("nolinethrough")) {
                                i11 = 2;
                            }
                            break;
                        case 1679736913:
                            if (strQ.equals("linethrough")) {
                                i11 = 3;
                            }
                            break;
                    }
                    if (i11 == 0) {
                        fVarI = i(fVarI);
                        fVarI.f11291g = 0;
                        break;
                    } else {
                        if (i11 == 1) {
                            fVarI = i(fVarI);
                            fVarI.f11291g = 1;
                        } else if (i11 == 2) {
                            fVarI = i(fVarI);
                            fVarI.f11290f = 0;
                        } else if (i11 == 3) {
                            fVarI = i(fVarI);
                            fVarI.f11290f = 1;
                        }
                        break;
                    }
                    break;
                case "fontWeight":
                    fVarI = i(fVarI);
                    fVarI.f11292h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        fVarI = i(fVarI);
                        fVarI.f11296l = attributeValue;
                        break;
                    }
                    break;
                case "ruby":
                    String strQ2 = a0.a.Q(attributeValue);
                    strQ2.getClass();
                    switch (strQ2.hashCode()) {
                        case -618561360:
                            if (strQ2.equals("baseContainer")) {
                                i11 = 0;
                            }
                            break;
                        case -410956671:
                            if (strQ2.equals("container")) {
                                i11 = 1;
                            }
                            break;
                        case -250518009:
                            if (strQ2.equals("delimiter")) {
                                i11 = 2;
                            }
                            break;
                        case -136074796:
                            if (strQ2.equals("textContainer")) {
                                i11 = 3;
                            }
                            break;
                        case 3016401:
                            if (strQ2.equals("base")) {
                                i11 = 4;
                            }
                            break;
                        case 3556653:
                            if (strQ2.equals("text")) {
                                i11 = 5;
                            }
                            break;
                    }
                    if (i11 != 0) {
                        if (i11 == 1) {
                            fVarI = i(fVarI);
                            fVarI.f11297m = 1;
                        } else if (i11 == 2) {
                            fVarI = i(fVarI);
                            fVarI.f11297m = 4;
                        } else if (i11 == 3) {
                            fVarI = i(fVarI);
                            fVarI.f11297m = 3;
                        } else if (i11 == 4) {
                            fVarI = i(fVarI);
                            fVarI.f11297m = 2;
                        } else if (i11 == 5) {
                            fVarI = i(fVarI);
                            fVarI.f11297m = 3;
                        }
                        break;
                    } else {
                        fVarI = i(fVarI);
                        fVarI.f11297m = 2;
                        break;
                    }
                    break;
                case "color":
                    fVarI = i(fVarI);
                    try {
                        fVarI.f11287b = ka.d.a(attributeValue, false);
                        fVarI.f11288c = true;
                        break;
                    } catch (IllegalArgumentException unused) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing color value: ";
                        if (strValueOf.length() != 0) {
                            str2 = str.concat(strValueOf);
                        } else {
                            str2 = new String("Failed parsing color value: ");
                        }
                        Log.w("TtmlDecoder", str2);
                        break;
                    }
                    break;
                case "shear":
                    f fVarI2 = i(fVarI);
                    Matcher matcher = f11253q.matcher(attributeValue);
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                            break;
                        } catch (NumberFormatException e4) {
                            String strValueOf2 = String.valueOf(attributeValue);
                            ka.a.i("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e4);
                            fMin = Float.MAX_VALUE;
                        }
                        fVarI2.f11303s = fMin;
                        fVarI = fVarI2;
                        break;
                    } else {
                        String strValueOf3 = String.valueOf(attributeValue);
                        Log.w("TtmlDecoder", strValueOf3.length() != 0 ? "Invalid value for shear: ".concat(strValueOf3) : new String("Invalid value for shear: "));
                    }
                    fMin = Float.MAX_VALUE;
                    fVarI2.f11303s = fMin;
                    fVarI = fVarI2;
                    break;
                case "textCombine":
                    String strQ3 = a0.a.Q(attributeValue);
                    strQ3.getClass();
                    if (!strQ3.equals("all")) {
                        if (strQ3.equals("none")) {
                            fVarI = i(fVarI);
                            fVarI.f11301q = 0;
                        }
                        break;
                    } else {
                        fVarI = i(fVarI);
                        fVarI.f11301q = 1;
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        fVarI = i(fVarI);
                        m(attributeValue, fVarI);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing fontSize value: ";
                        if (strValueOf.length() != 0) {
                            str2 = str.concat(strValueOf);
                        } else {
                            str2 = new String("Failed parsing fontSize value: ");
                        }
                        Log.w("TtmlDecoder", str2);
                        break;
                    }
                    break;
                case "textEmphasis":
                    fVarI = i(fVarI);
                    Pattern pattern = fa.b.f11245b;
                    if (attributeValue == null) {
                        bVar = null;
                    } else {
                        String strQ4 = a0.a.Q(attributeValue.trim());
                        if (strQ4.isEmpty()) {
                            bVar = null;
                        } else {
                            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf(TextUtils.split(strQ4, fa.b.f11245b));
                            String str3 = (String) Iterators.d(new c0(e0.d(fa.b.f11248f, immutableSetCopyOf)), "outside");
                            int iHashCode = str3.hashCode();
                            if (iHashCode != -1392885889) {
                                if (iHashCode != -1106037339) {
                                    if (iHashCode == 92734940 && str3.equals("after")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (str3.equals("outside")) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str3.equals("before")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            int i12 = b10 != 0 ? b10 != 1 ? 1 : -2 : 2;
                            d0 d0VarD = e0.d(fa.b.f11246c, immutableSetCopyOf);
                            if (d0VarD.isEmpty()) {
                                d0 d0VarD2 = e0.d(fa.b.f11247e, immutableSetCopyOf);
                                d0 d0VarD3 = e0.d(fa.b.d, immutableSetCopyOf);
                                if (d0VarD2.isEmpty() && d0VarD3.isEmpty()) {
                                    bVar = new fa.b(-1, 0, i12);
                                } else {
                                    String str4 = (String) Iterators.d(new c0(d0VarD2), "filled");
                                    int iHashCode2 = str4.hashCode();
                                    if (iHashCode2 != -1274499742) {
                                        if (iHashCode2 == 3417674 && str4.equals("open")) {
                                            b11 = 0;
                                        } else {
                                            b11 = -1;
                                        }
                                    } else if (str4.equals("filled")) {
                                        b11 = 1;
                                    } else {
                                        b11 = -1;
                                    }
                                    int i13 = b11 != 0 ? 1 : 2;
                                    String str5 = (String) Iterators.d(new c0(d0VarD3), "circle");
                                    int iHashCode3 = str5.hashCode();
                                    if (iHashCode3 != -1360216880) {
                                        if (iHashCode3 != -905816648) {
                                            if (iHashCode3 == 99657 && str5.equals("dot")) {
                                                i11 = 0;
                                            }
                                        } else if (str5.equals("sesame")) {
                                            i11 = 1;
                                        }
                                    } else if (str5.equals("circle")) {
                                        i11 = 2;
                                    }
                                    bVar = new fa.b(i11 != 0 ? i11 != 1 ? 1 : 3 : 2, i13, i12);
                                }
                            } else {
                                String str6 = (String) new c0(d0VarD).next();
                                int iHashCode4 = str6.hashCode();
                                if (iHashCode4 != 3005871) {
                                    if (iHashCode4 == 3387192 && str6.equals("none")) {
                                        b12 = 0;
                                    } else {
                                        b12 = -1;
                                    }
                                } else if (!str6.equals("auto")) {
                                    b12 = -1;
                                }
                                bVar = new fa.b(b12 == 0 ? 0 : -1, 0, i12);
                            }
                        }
                    }
                    fVarI.f11302r = bVar;
                    break;
                case "rubyPosition":
                    String strQ5 = a0.a.Q(attributeValue);
                    strQ5.getClass();
                    if (!strQ5.equals("before")) {
                        if (strQ5.equals("after")) {
                            fVarI = i(fVarI);
                            fVarI.f11298n = 2;
                        }
                        break;
                    } else {
                        fVarI = i(fVarI);
                        fVarI.f11298n = 1;
                        break;
                    }
                    break;
                case "backgroundColor":
                    fVarI = i(fVarI);
                    try {
                        fVarI.d = ka.d.a(attributeValue, false);
                        fVarI.f11289e = true;
                        break;
                    } catch (IllegalArgumentException unused3) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing background value: ";
                        if (strValueOf.length() != 0) {
                            str2 = str.concat(strValueOf);
                        } else {
                            str2 = new String("Failed parsing background value: ");
                        }
                        Log.w("TtmlDecoder", str2);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    fVarI = i(fVarI);
                    fVarI.f11300p = k(attributeValue);
                    break;
            }
        }
        return fVarI;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    public static long r(String str, b bVar) throws SubtitleDecoderException {
        double d;
        double d10;
        Matcher matcher = f11250n.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d11 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d12 = d11 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d13 = d12 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d14 = d13 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d15 = d14 + (strGroup5 != null ? Long.parseLong(strGroup5) / bVar.f11260a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d15 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) bVar.f11261b)) / ((double) bVar.f11260a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f11251o.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw new SubtitleDecoderException(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d16 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8) {
            case "f":
                d = bVar.f11260a;
                d16 /= d;
                return (long) (d16 * 1000000.0d);
            case "h":
                d10 = 3600.0d;
                break;
            case "m":
                d10 = 60.0d;
                break;
            case "t":
                d = bVar.f11262c;
                d16 /= d;
                return (long) (d16 * 1000000.0d);
            case "ms":
                d = 1000.0d;
                d16 /= d;
                return (long) (d16 * 1000000.0d);
            default:
                return (long) (d16 * 1000000.0d);
        }
        d16 *= d10;
        return (long) (d16 * 1000000.0d);
    }

    public static C0116c s(XmlPullParser xmlPullParser) {
        String strO = m.O(xmlPullParser, "extent");
        if (strO == null) {
            return null;
        }
        Matcher matcher = f11255s.matcher(strO);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", strO.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strO) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new C0116c(i10, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", strO.length() != 0 ? "Ignoring malformed tts extent: ".concat(strO) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // y9.e
    public final y9.f h(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        a aVar;
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f11258m.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C0116c c0116cS = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarN = f11256u;
            a aVar2 = f11257v;
            g gVar = null;
            a aVarL = aVar2;
            int i11 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                d dVar = (d) arrayDeque.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarN = n(xmlPullParserNewPullParser);
                            aVarL = l(xmlPullParserNewPullParser, aVar2);
                            c0116cS = s(xmlPullParserNewPullParser);
                        }
                        a aVar3 = aVarL;
                        C0116c c0116c = c0116cS;
                        b bVar2 = bVarN;
                        if (!j(name)) {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            Log.i("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                            i11++;
                            aVar = aVar3;
                            bVar = bVar2;
                        } else if ("head".equals(name)) {
                            aVar = aVar3;
                            bVar = bVar2;
                            o(xmlPullParserNewPullParser, map, aVar3, c0116c, map2, map3);
                        } else {
                            aVar = aVar3;
                            bVar = bVar2;
                            try {
                                d dVarP = p(xmlPullParserNewPullParser, dVar, map2, bVar);
                                arrayDeque.push(dVarP);
                                if (dVar != null) {
                                    if (dVar.f11276m == null) {
                                        dVar.f11276m = new ArrayList();
                                    }
                                    dVar.f11276m.add(dVarP);
                                }
                            } catch (SubtitleDecoderException e4) {
                                ka.a.i("TtmlDecoder", "Suppressing parser error", e4);
                                i11++;
                            }
                        }
                        aVarL = aVar;
                        bVarN = bVar;
                        c0116cS = c0116c;
                    } else if (eventType == 4) {
                        dVar.getClass();
                        d dVarA = d.a(xmlPullParserNewPullParser.getText());
                        if (dVar.f11276m == null) {
                            dVar.f11276m = new ArrayList();
                        }
                        dVar.f11276m.add(dVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            d dVar2 = (d) arrayDeque.peek();
                            dVar2.getClass();
                            gVar = new g(dVar2, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (gVar != null) {
                return gVar;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e10) {
            throw new IllegalStateException("Unexpected error when reading input.", e10);
        } catch (XmlPullParserException e11) {
            throw new SubtitleDecoderException("Unable to decode source", e11);
        }
    }
}
