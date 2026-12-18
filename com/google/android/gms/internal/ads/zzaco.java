package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzaco {
    private static final String[] zza = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] zzb = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] zzc = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static zzack zza(String str) {
        long j10;
        String str2;
        String str3;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!zzex.zzc(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw zzbu.zza("Couldn't find xmp metadata", null);
            }
            zzfqk zzfqkVarZzo = zzfqk.zzo();
            long j11 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (zzex.zzc(xmlPullParserNewPullParser, "rdf:Description")) {
                    String[] strArr = zza;
                    int i10 = 0;
                    for (int i11 = 0; i11 < 4; i11++) {
                        String strZza = zzex.zza(xmlPullParserNewPullParser, strArr[i11]);
                        if (strZza != null) {
                            if (Integer.parseInt(strZza) != 1) {
                                return null;
                            }
                            String[] strArr2 = zzb;
                            int i12 = 0;
                            while (true) {
                                if (i12 < 4) {
                                    String strZza2 = zzex.zza(xmlPullParserNewPullParser, strArr2[i12]);
                                    if (strZza2 != null) {
                                        j10 = Long.parseLong(strZza2);
                                        if (j10 != -1) {
                                            break;
                                        }
                                    } else {
                                        i12++;
                                    }
                                }
                                j10 = -9223372036854775807L;
                                break;
                            }
                            String[] strArr3 = zzc;
                            while (true) {
                                if (i10 >= 2) {
                                    zzfqkVarZzo = zzfqk.zzo();
                                    break;
                                }
                                String strZza3 = zzex.zza(xmlPullParserNewPullParser, strArr3[i10]);
                                if (strZza3 != null) {
                                    zzfqkVarZzo = zzfqk.zzq(new zzacj(ContentTypes.IMAGE_JPEG, "Primary", 0L, 0L), new zzacj("video/mp4", "MotionPhoto", Long.parseLong(strZza3), 0L));
                                    break;
                                }
                                i10++;
                            }
                            j11 = j10;
                        }
                    }
                    return null;
                }
                if (zzex.zzc(xmlPullParserNewPullParser, "Container:Directory")) {
                    str2 = "Container";
                    str3 = "Item";
                } else if (zzex.zzc(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    str2 = "GContainer";
                    str3 = "GContainerItem";
                }
                zzfqkVarZzo = zzb(xmlPullParserNewPullParser, str2, str3);
            } while (!zzex.zzb(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (zzfqkVarZzo.isEmpty()) {
                return null;
            }
            return new zzack(j11, zzfqkVarZzo);
        } catch (zzbu | NumberFormatException | XmlPullParserException unused) {
            zzee.zze("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static zzfqk zzb(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        zzfqh zzfqhVarZzi = zzfqk.zzi();
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (zzex.zzc(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strZza = zzex.zza(xmlPullParser, strConcat2);
                String strZza2 = zzex.zza(xmlPullParser, strConcat3);
                String strZza3 = zzex.zza(xmlPullParser, strConcat4);
                String strZza4 = zzex.zza(xmlPullParser, strConcat5);
                if (strZza == null || strZza2 == null) {
                    return zzfqk.zzo();
                }
                zzfqhVarZzi.zzf(new zzacj(strZza, strZza2, strZza3 != null ? Long.parseLong(strZza3) : 0L, strZza4 != null ? Long.parseLong(strZza4) : 0L));
            }
        } while (!zzex.zzb(xmlPullParser, str.concat(":Directory")));
        return zzfqhVarZzi.zzi();
    }
}
