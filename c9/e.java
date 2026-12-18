package c9;

import a.m;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f5073a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f5074b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f5075c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static b a(String str) throws XmlPullParserException, IOException {
        String str2;
        String str3;
        boolean z10;
        long j10;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!m.h0(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        ImmutableList<b.a> immutableListOf = ImmutableList.of();
        long j11 = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (m.h0(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = f5073a;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 < 4) {
                        String strO = m.O(xmlPullParserNewPullParser, strArr[i11]);
                        if (strO != null) {
                            z10 = true;
                            if (Integer.parseInt(strO) == 1) {
                                break;
                            }
                            break;
                        }
                        i11++;
                    }
                    z10 = false;
                    break;
                }
                if (!z10) {
                    return null;
                }
                String[] strArr2 = f5074b;
                int i12 = 0;
                while (true) {
                    if (i12 < 4) {
                        String strO2 = m.O(xmlPullParserNewPullParser, strArr2[i12]);
                        if (strO2 != null) {
                            j10 = Long.parseLong(strO2);
                            if (j10 != -1) {
                                break;
                            }
                            break;
                        }
                        i12++;
                    }
                    j10 = -9223372036854775807L;
                    break;
                }
                String[] strArr3 = f5075c;
                while (true) {
                    if (i10 >= 2) {
                        immutableListOf = ImmutableList.of();
                        break;
                    }
                    String strO3 = m.O(xmlPullParserNewPullParser, strArr3[i10]);
                    if (strO3 != null) {
                        immutableListOf = ImmutableList.of(new b.a(ContentTypes.IMAGE_JPEG, 0L, 0L), new b.a("video/mp4", Long.parseLong(strO3), 0L));
                        break;
                    }
                    i10++;
                }
                j11 = j10;
            } else {
                if (m.h0(xmlPullParserNewPullParser, "Container:Directory")) {
                    str2 = "Container";
                    str3 = "Item";
                } else if (m.h0(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    str2 = "GContainer";
                    str3 = "GContainerItem";
                }
                immutableListOf = b(xmlPullParserNewPullParser, str2, str3);
            }
        } while (!m.f0(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListOf.isEmpty()) {
            return null;
        }
        return new b(j11, immutableListOf);
    }

    public static ImmutableList<b.a> b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (m.h0(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strO = m.O(xmlPullParser, strConcat3);
                String strO2 = m.O(xmlPullParser, strConcat4);
                String strO3 = m.O(xmlPullParser, strConcat5);
                String strO4 = m.O(xmlPullParser, strConcat6);
                if (strO == null || strO2 == null) {
                    return ImmutableList.of();
                }
                aVarBuilder.c(new b.a(strO, strO3 != null ? Long.parseLong(strO3) : 0L, strO4 != null ? Long.parseLong(strO4) : 0L));
            }
        } while (!m.f0(xmlPullParser, strConcat2));
        return aVarBuilder.f();
    }
}
