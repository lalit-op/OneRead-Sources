package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.BinaryFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterTocFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.GeobFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.PrivFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.UrlLinkFrame;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VO implements D9 {
    public static byte[] A01;
    public static String[] A02 = {"mDpfQ0Mg1qMGU0sRUyB4w0yHI9AflFxL", "HrWFAZbBmLlJHBGWXoy88PVYdiXTIEfW", "ZQEIpFlmPj9dChjEJf3cuXBCToBvQGIn", "RQPpjxLwn1F2LqLyPS6YhTLdMSPVP9VK", "XPMzSAYF2Koz19PEH34p5", "swwfqTWHhic8XQtgs9vSQ", "6JbQXNgGm6Rlu9UTMBxnLLi5Rd7F6qFb", "jePmV9Iz"};
    public static final int A03;
    public static final DL A04;

    @Nullable
    public final DL A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static ChapterFrame A06(C0655Hc c0655Hc, int i10, int i11, boolean z10, int i12, @Nullable DL dl) throws UnsupportedEncodingException {
        int iA06 = c0655Hc.A06();
        int iA02 = A02(c0655Hc.A00, iA06);
        String str = new String(c0655Hc.A00, iA06, iA02 - iA06, A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32));
        c0655Hc.A0Y(iA02 + 1);
        int iA08 = c0655Hc.A08();
        int iA09 = c0655Hc.A08();
        long jA0M = c0655Hc.A0M();
        if (jA0M == 4294967295L) {
            jA0M = -1;
        }
        long jA0M2 = c0655Hc.A0M();
        if (jA0M2 == 4294967295L) {
            jA0M2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        int i13 = iA06 + i10;
        while (c0655Hc.A06() < i13) {
            Id3Frame id3FrameA0B = A0B(i11, c0655Hc, z10, i12, dl);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, iA08, iA09, jA0M, jA0M2, id3FrameArr);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static GeobFrame A09(C0655Hc c0655Hc, int i10) throws UnsupportedEncodingException {
        int iA0E = c0655Hc.A0E();
        String strA0H = A0H(iA0E);
        byte[] bArr = new byte[i10 - 1];
        c0655Hc.A0c(bArr, 0, i10 - 1);
        int iA02 = A02(bArr, 0);
        String str = new String(bArr, 0, iA02, A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32));
        int i11 = iA02 + 1;
        int iA03 = A03(bArr, i11, iA0E);
        String strA0K = A0K(bArr, i11, iA03, strA0H);
        int iA00 = A00(iA0E) + iA03;
        int iA04 = A03(bArr, iA00, iA0E);
        return new GeobFrame(str, strA0K, A0K(bArr, iA00, iA04, strA0H), A0N(bArr, A00(iA0E) + iA04, bArr.length));
    }

    public static String A0I(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0L() {
        A01 = new byte[]{78, 8, 78, 8, 78, 8, 44, 106, 44, 106, 44, 106, 44, 106, Field.AUTOTEXTLIST, Field.DOCPROPERTY, 19, 7, 20, 24, 16, Field.ASK, Field.NUMCHARS, 15, 16, Field.NOTEREF, Field.HTMLCONTROL, 126, 107, 126, Field.BARCODE, 107, 112, 112, Field.BARCODE, 108, 119, 112, 109, 107, Field.BARCODE, 107, 112, Field.BARCODE, 125, 122, Field.BARCODE, 126, 113, Field.BARCODE, 86, Field.HTMLCONTROL, 44, Field.BARCODE, 107, 126, 120, 22, Field.EQ, Field.SYMBOL, 60, Field.AUTONUMLGL, Field.AUTONUMOUT, 112, 36, Field.BARCODE, 112, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.MACROBUTTON, Field.BARCODE, Field.AUTONUMOUT, Field.AUTONUMLGL, 112, Field.AUTONUM, 34, Field.EQ, 61, Field.AUTONUMLGL, 106, 112, Field.SYMBOL, Field.AUTONUMOUT, 109, 119, 80, Field.HYPERLINK, Field.ADDRESSBLOCK, Field.ADVANCE, Field.DOCPROPERTY, 17, Field.FILESIZE, Field.GREETINGLINE, 17, Field.FORMCHECKBOX, 80, Field.ADDRESSBLOCK, Field.HYPERLINK, Field.DOCPROPERTY, 80, Field.FILESIZE, Field.ADVANCE, 17, 120, 117, 2, 17, Field.FILESIZE, 80, 86, 17, Field.FORMTEXT, Field.HYPERLINK, Field.FILESIZE, Field.AUTOTEXTLIST, 17, Field.BIDIOUTLINE, 80, Field.HTMLCONTROL, Field.GREETINGLINE, Field.INCLUDEPICTURE, 103, Field.ADVANCE, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.HYPERLINK, Field.GREETINGLINE, Field.SHAPE, 12, 4, 48, Field.QUOTE, Field.GLOSSARY, Field.FILLIN, 98, Field.EQ, 43, 56, Field.FILLIN, 98, Field.FILLIN, 58, 33, Field.FILLIN, Field.FILLIN, Field.ASK, Field.EQ, 98, 48, Field.FILLIN, Field.GLOSSARY, Field.QUOTE, 43, 44, 43, 44, Field.PAGEREF, 98, Field.AUTONUM, Field.QUOTE, Field.PAGEREF, 98, Field.ASK, Field.QUOTE, Field.AUTONUM, Field.QUOTE, Field.FORMCHECKBOX, 74, 61, 107, 113, 109, 15, 26, 26, 23, Field.NUMWORDS, 15, 19, Field.HYPERLINK, 117, 34, Field.DOCPROPERTY, 116, 114, 126, 117, 116, 99, 97, Field.AUTOTEXTLIST, Field.HTMLCONTROL, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.CONTROL, 86, 18, 123, 118, 1, 18, Field.FORMTEXT, Field.FORMDROPDOWN, Field.DOCPROPERTY, 18, Field.FILESIZE, Field.HTMLCONTROL, Field.FORMTEXT, Field.LISTNUM, 18, Field.SHAPE, Field.FORMDROPDOWN, Field.HYPERLINK, Field.ADDRESSBLOCK, 64, 100, Field.CONTROL, 64, Field.SECTION, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, 15, 0, 18, Field.FORMDROPDOWN, Field.BIDIOUTLINE, 86, 18, Field.FORMCHECKBOX, Field.BIDIOUTLINE, 86, Field.CONTROL, Field.ADVANCE, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.CONTROL, 86, 18, Field.ADDIN, Field.ADDRESSBLOCK, Field.SHAPE, Field.SECTIONPAGES, 64, Field.CONTROL, Field.SECTION, Field.SECTION, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, 18, Field.SECTION, Field.ADDIN, Field.LISTNUM, Field.CONTROL, Field.SHAPE, Field.CONTROL, 116, 76, 78, Field.CONTROL, Field.CONTROL, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 7, 110, 99, 20, 7, Field.FORMDROPDOWN, Field.FORMTEXT, 64, 7, 80, 78, Field.FORMDROPDOWN, Field.AUTOTEXT, 7, 82, Field.TOA, Field.ADVANCE, 82, Field.CONTROL, Field.CONTROL, Field.NOTEREF, Field.DOCPROPERTY, Field.FORMDROPDOWN, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 7, 74, Field.FORMTEXT, 77, Field.NOTEREF, Field.DOCPROPERTY, 113, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.ADVANCE, 78, Field.NOTEREF, Field.TOA, 26, Field.NUMCHARS, 36, Field.ASK, Field.BARCODE, Field.BARCODE, Field.ASK, 33, Field.DATA, 111, 58, 33, 60, 58, Field.BARCODE, Field.BARCODE, 32, 61, 59, 42, 43, 111, 44, 32, 34, Field.BARCODE, 61, 42, 60, 60, 42, 43, 111, 32, 61, 111, 42, 33, 44, 61, Field.AUTONUM, Field.BARCODE, 59, 42, 43, 111, 41, 61, Field.DDEAUTO, 34, 42, Field.USERADDRESS, Field.GOTOBUTTON, Field.GOTOBUTTON, Field.GOTOBUTTON, 31, 30, 12, 103, 123, 124, Field.USERADDRESS, Field.BARCODE, Field.DDE, Field.FORMTEXT, Field.LISTNUM, Field.ADDRESSBLOCK, 41, Field.DDEAUTO, Field.AUTONUM, Field.IMPORT, Field.PAGEREF, 78, Field.HTMLCONTROL, Field.INCLUDETEXT, 127, 116, 105, 97, 116, 114, 101, 116, 117, Field.EQ, 119, 120, 99, 98, 101, Field.EQ, 101, 121, 99, 116, 116, Field.EQ, 115, 104, 101, 116, 98, Field.EQ, 126, 119, Field.EQ, Field.HYPERLINK, Field.DOCPROPERTY, 34, Field.EQ, 101, 112, 118, Field.EQ, 121, 116, 112, 117, 116, 99, 43, Field.EQ, 19, Field.DATA, Field.AUTONUMLGL, Field.MACROBUTTON, Field.AUTONUM, Field.AUTONUM, 41, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.QUOTE, 34, 102, Field.PAGEREF, Field.DDEAUTO, Field.FILLIN, Field.AUTONUMOUT, Field.FILLIN, Field.PAGEREF, Field.GOTOBUTTON, Field.QUOTE, Field.AUTONUMOUT, 102, Field.QUOTE, Field.DATA, Field.PAGEREF, 41, 34, Field.GLOSSARY, Field.DATA, 33, 97, 110, 110, 110, Field.FORMTEXT, Field.SECTIONPAGES, 78, Field.NOTEREF, 74, 0, 21, 17, 29, Field.NUMWORDS, 25, Field.FORMDROPDOWN, 22, 12, 25, Field.NUMWORDS, Field.ADDIN, Field.DOCPROPERTY, Field.AUTOTEXTLIST, Field.SHAPE, Field.ADDRESSBLOCK, 23, 82, Field.NOTEREF, Field.SHAPE};
    }

    static {
        A0L();
        A04 = new VP();
        A03 = C0671Hs.A08(A0I(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 3, 12));
    }

    public VO() {
        this(null);
    }

    public VO(@Nullable DL dl) {
        this.A00 = dl;
    }

    public static int A00(int i10) {
        if (i10 == 0 || i10 == 3) {
            return 1;
        }
        return 2;
    }

    public static int A01(C0655Hc c0655Hc, int i10) {
        byte[] bArr = c0655Hc.A00;
        for (int iA06 = c0655Hc.A06(); iA06 + 1 < i10; iA06++) {
            int i11 = bArr[iA06];
            if ((i11 & FunctionEval.FunctionID.EXTERNAL_FUNC) == 255 && bArr[iA06 + 1] == 0) {
                int i12 = iA06 + 2;
                int i13 = iA06 + 1;
                int i14 = (i10 - iA06) - 2;
                String[] strArr = A02;
                String str = strArr[0];
                String str2 = strArr[6];
                int i15 = str.charAt(4);
                if (i15 == str2.charAt(4)) {
                    throw new RuntimeException();
                }
                A02[1] = "GmDFLtMXmPbGQOJzrAUGcq8JFdShu0kr";
                System.arraycopy(bArr, i12, bArr, i13, i14);
                i10--;
            }
        }
        return i10;
    }

    public static int A02(byte[] bArr, int i10) {
        while (i10 < i) {
            int i11 = bArr[i10];
            if (i11 == 0) {
                return i10;
            }
            i10++;
        }
        int i12 = bArr.length;
        return i12;
    }

    public static int A03(byte[] bArr, int i10, int i11) {
        int iA02 = A02(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iA02;
        }
        while (iA02 < terminationPos - 1) {
            int terminationPos = iA02 % 2;
            if (terminationPos == 0) {
                int terminationPos2 = iA02 + 1;
                if (bArr[terminationPos2] == 0) {
                    return iA02;
                }
            }
            int terminationPos3 = iA02 + 1;
            iA02 = A02(bArr, terminationPos3);
        }
        int terminationPos4 = bArr.length;
        return terminationPos4;
    }

    public static ApicFrame A04(C0655Hc c0655Hc, int i10, int i11) throws UnsupportedEncodingException {
        int iA02;
        String strA0M;
        int descriptionEndIndex = c0655Hc.A0E();
        String strA0H = A0H(descriptionEndIndex);
        int encoding = i10 - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i10 - 1;
        c0655Hc.A0c(bArr, 0, encoding2);
        String description = A0I(458, 6, 45);
        String strA0I = A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32);
        if (i11 == 2) {
            iA02 = 2;
            strA0M = description + C0671Hs.A0M(new String(bArr, 0, 3, strA0I));
            if (A0I(474, 9, 58).equals(strA0M)) {
                strA0M = A0I(464, 10, ShapeTypes.LEFT_RIGHT_RIBBON);
            }
        } else {
            iA02 = A02(bArr, 0);
            strA0M = C0671Hs.A0M(new String(bArr, 0, iA02, strA0I));
            if (strA0M.indexOf(47) == -1) {
                strA0M = description + strA0M;
            }
        }
        int encoding3 = iA02 + 1;
        int i12 = bArr[encoding3] & FunctionEval.FunctionID.EXTERNAL_FUNC;
        int i13 = iA02 + 2;
        int pictureType = A03(bArr, i13, descriptionEndIndex);
        int encoding4 = pictureType - i13;
        String mimeType = new String(bArr, i13, encoding4, strA0H);
        int iA00 = A00(descriptionEndIndex) + pictureType;
        int encoding5 = bArr.length;
        return new ApicFrame(strA0M, mimeType, i12, A0N(bArr, iA00, encoding5));
    }

    public static BinaryFrame A05(C0655Hc c0655Hc, int i10, String str) {
        byte[] bArr = new byte[i10];
        c0655Hc.A0c(bArr, 0, i10);
        return new BinaryFrame(str, bArr);
    }

    public static ChapterTocFrame A07(C0655Hc c0655Hc, int i10, int i11, boolean z10, int framePosition, @Nullable DL dl) throws UnsupportedEncodingException {
        int iA06 = c0655Hc.A06();
        int iA02 = A02(c0655Hc.A00, iA06);
        String strA0I = A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32);
        String str = new String(c0655Hc.A00, iA06, iA02 - iA06, strA0I);
        c0655Hc.A0Y(iA02 + 1);
        int framePosition2 = c0655Hc.A0E();
        boolean z11 = (framePosition2 & 2) != 0;
        boolean z12 = (framePosition2 & 1) != 0;
        int iA0E = c0655Hc.A0E();
        String[] strArr = new String[iA0E];
        for (int i12 = 0; i12 < iA0E; i12++) {
            int startIndex = c0655Hc.A06();
            int i13 = A02(c0655Hc.A00, startIndex);
            int framePosition3 = i13 - startIndex;
            strArr[i12] = new String(c0655Hc.A00, startIndex, framePosition3, strA0I);
            c0655Hc.A0Y(i13 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iA06 + i10;
        while (c0655Hc.A06() < i14) {
            String[] strArr2 = A02;
            String str2 = strArr2[4];
            String str3 = strArr2[5];
            int framePosition4 = str2.length();
            if (framePosition4 != str3.length()) {
                throw new RuntimeException();
            }
            String[] strArr3 = A02;
            strArr3[4] = "YQsr0udxa6AlS4ZOrNFlw";
            strArr3[5] = "dBU8ocTiI6WLc8wZTOIXb";
            Id3Frame id3FrameA0B = A0B(i11, c0655Hc, z10, framePosition, dl);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z11, z12, strArr, id3FrameArr);
    }

    public static CommentFrame A08(C0655Hc c0655Hc, int i10) throws UnsupportedEncodingException {
        if (i10 < 4) {
            return null;
        }
        int textStartIndex = c0655Hc.A0E();
        String strA0H = A0H(textStartIndex);
        byte[] bArr = new byte[3];
        c0655Hc.A0c(bArr, 0, 3);
        String description = new String(bArr, 0, 3);
        int encoding = i10 - 4;
        byte[] data = new byte[encoding];
        int encoding2 = i10 - 4;
        c0655Hc.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, textStartIndex);
        String language = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(textStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, textStartIndex);
        String charset = A0K(data, iA00, encoding4, strA0H);
        return new CommentFrame(description, language, charset);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    public static DM A0A(C0655Hc c0655Hc) {
        int iA04 = c0655Hc.A04();
        String strA0I = A0I(ShapeTypes.MATH_DIVIDE, 10, 19);
        if (iA04 < 10) {
            Log.w(strA0I, A0I(26, 31, 29));
            return null;
        }
        int iA0G = c0655Hc.A0G();
        int id2 = A03;
        if (iA0G != id2) {
            Log.w(strA0I, A0I(376, 48, 19) + iA0G);
            return null;
        }
        int iA0E = c0655Hc.A0E();
        boolean z10 = true;
        c0655Hc.A0Z(1);
        int framesSize = c0655Hc.A0E();
        int extendedHeaderSize = c0655Hc.A0D();
        if (iA0E == 2) {
            int id3 = framesSize & 64;
            int id4 = id3 != 0 ? 1 : 0;
            if (id4 != 0) {
                Log.w(strA0I, A0I(189, 68, 48));
                return null;
            }
        } else if (iA0E == 3) {
            int id5 = framesSize & 64;
            int id6 = id5 != 0 ? 1 : 0;
            if (id6 != 0) {
                int id7 = c0655Hc.A08();
                c0655Hc.A0Z(id7);
                extendedHeaderSize -= id7 + 4;
            }
        } else if (iA0E == 4) {
            int id8 = framesSize & 64;
            int id9 = id8 != 0 ? 1 : 0;
            if (id9 != 0) {
                int iA0D = c0655Hc.A0D();
                int id10 = iA0D - 4;
                c0655Hc.A0Z(id10);
                extendedHeaderSize -= iA0D;
            }
            int id11 = framesSize & 16;
            int id12 = id11 != 0 ? 1 : 0;
            if (id12 != 0) {
                extendedHeaderSize -= 10;
            }
        } else {
            Log.w(strA0I, A0I(257, 46, 37) + iA0E);
            return null;
        }
        if (iA0E < 4) {
            int id13 = framesSize & 128;
            if (id13 == 0) {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return new DM(iA0E, z10, extendedHeaderSize);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:102:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x019c  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a0 A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x022d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0231  */
    /* JADX WARN: Code duplicated, block: B:165:0x0267  */
    /* JADX WARN: Code duplicated, block: B:166:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x027c A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0286 A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }, TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:98:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0180 A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:172:0x0286, please report this as an issue */
    public static Id3Frame A0B(int frameId3, C0655Hc c0655Hc, boolean z10, int i10, @Nullable DL dl) {
        int iA0E;
        int iA0G;
        int frameSize;
        Id3Frame id3FrameA05;
        int frameId2 = c0655Hc.A0E();
        int frameId1 = c0655Hc.A0E();
        int frameId0 = c0655Hc.A0E();
        if (frameId3 >= 3) {
            iA0E = c0655Hc.A0E();
        } else {
            iA0E = 0;
        }
        if (frameId3 == 4) {
            int iA0H = c0655Hc.A0H();
            if (!z10) {
                int frameSize2 = iA0H >> 8;
                int i11 = (iA0H & FunctionEval.FunctionID.EXTERNAL_FUNC) | ((frameSize2 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 7);
                int frameSize3 = iA0H >> 16;
                int i12 = i11 | ((frameSize3 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 14);
                int frameSize4 = iA0H >> 24;
                iA0G = i12 | ((frameSize4 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 21);
            } else {
                iA0G = iA0H;
            }
        } else if (frameId3 == 3) {
            iA0G = c0655Hc.A0H();
        } else {
            iA0G = c0655Hc.A0G();
        }
        if (frameId3 >= 3) {
            frameSize = c0655Hc.A0I();
        } else {
            frameSize = 0;
        }
        if (frameId2 == 0 && frameId1 == 0 && frameId0 == 0 && iA0E == 0 && iA0G == 0 && frameSize == 0) {
            c0655Hc.A0Y(c0655Hc.A07());
            return null;
        }
        int flags = c0655Hc.A06() + iA0G;
        int iA07 = c0655Hc.A07();
        String strA0I = A0I(ShapeTypes.MATH_DIVIDE, 10, 19);
        if (flags > iA07) {
            Log.w(strA0I, A0I(129, 37, 64));
            c0655Hc.A0Y(c0655Hc.A07());
            return null;
        }
        if (dl != null && !dl.A5I(frameId3, frameId2, frameId1, frameId0, iA0E)) {
            c0655Hc.A0Y(flags);
            return null;
        }
        boolean z11 = false;
        int frameSize5 = 0;
        int nextFramePosition = 0;
        boolean hasDataLength = false;
        boolean isCompressed = false;
        if (frameId3 == 3) {
            hasDataLength = (frameSize & 128) != 0;
            frameSize5 = (frameSize & 64) != 0 ? 1 : 0;
            isCompressed = (frameSize & 32) != 0;
            z11 = hasDataLength;
        } else {
            if (frameId3 == 4) {
                isCompressed = (frameSize & 64) != 0;
                int nextFramePosition2 = frameSize & 8;
                if (A02[7].length() != 9) {
                    A02[1] = "HxLFBObUGoObUPku8sA9h7LrWEHKW34t";
                    z11 = nextFramePosition2 != 0;
                    frameSize5 = (frameSize & 4) != 0 ? 1 : 0;
                    nextFramePosition = (frameSize & 2) != 0 ? 1 : 0;
                    hasDataLength = (frameSize & 1) != 0;
                    if (A02[7].length() == 9) {
                        throw new RuntimeException();
                    }
                    A02[1] = "76YFuh7tw8gcxzUEh5emTmdExIUmXPMQ";
                }
            }
            throw new RuntimeException();
        }
        if (z11 || frameSize5 != 0) {
            Log.w(strA0I, A0I(303, 50, 77));
            c0655Hc.A0Y(flags);
            return null;
        }
        if (isCompressed) {
            iA0G--;
            c0655Hc.A0Z(1);
        }
        if (hasDataLength) {
            iA0G -= 4;
            c0655Hc.A0Z(4);
        }
        if (nextFramePosition != 0) {
            iA0G = A01(c0655Hc, iA0G);
            String[] strArr = A02;
            if (strArr[3].charAt(18) != strArr[2].charAt(18)) {
                String[] strArr2 = A02;
                strArr2[3] = "dIhvSLGJl8O3rcL7YTqEi54kkSJTpWBQ";
                strArr2[2] = "OHSHzbSYn697ho2omEP1pyKPk3tXqgth";
                try {
                    if (frameId2 != 84 && frameId1 == 88 && frameId0 == 88 && (frameId3 == 2 || iA0E == 88)) {
                        id3FrameA05 = A0D(c0655Hc, iA0G);
                    } else if (frameId2 == 84) {
                        String id2 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A0E(c0655Hc, iA0G, id2);
                    } else if (frameId2 != 87 && frameId1 == 88 && frameId0 == 88 && (frameId3 == 2 || iA0E == 88)) {
                        id3FrameA05 = A0F(c0655Hc, iA0G);
                    } else if (frameId2 == 87) {
                        String id3 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A0G(c0655Hc, iA0G, id3);
                    } else if (frameId2 != 80 && frameId1 == 82 && frameId0 == 73 && iA0E == 86) {
                        id3FrameA05 = A0C(c0655Hc, iA0G);
                    } else if (frameId2 != 71 && frameId1 == 69 && frameId0 == 79 && (iA0E == 66 || frameId3 == 2)) {
                        id3FrameA05 = A09(c0655Hc, iA0G);
                    } else if (frameId3 == 2) {
                        if (frameId2 != 80 && frameId1 == 73 && frameId0 == 67) {
                            id3FrameA05 = A04(c0655Hc, iA0G, frameId3);
                        } else if (frameId2 != 67 && frameId1 == 79) {
                            String[] strArr3 = A02;
                            String str = strArr3[4];
                            String str2 = strArr3[5];
                            int frameSize6 = str.length();
                            if (frameSize6 == str2.length()) {
                                A02[1] = "XurFqz0ym5jqNnDtpyM0dKfpjr6GTNw3";
                                if (frameId0 != 77 || (iA0E != 77 && frameId3 != 2)) {
                                    if (frameId2 != 67) {
                                        if (frameId2 != 67) {
                                            String id4 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id4);
                                        } else {
                                            String id5 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id5);
                                        }
                                    } else if (frameId2 != 67) {
                                        String id6 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id6);
                                    } else {
                                        String id7 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id7);
                                    }
                                } else {
                                    id3FrameA05 = A08(c0655Hc, iA0G);
                                }
                            }
                        } else if (frameId2 != 67 && frameId1 == 72) {
                            String[] strArr4 = A02;
                            if (strArr4[4].length() != strArr4[5].length()) {
                                throw new RuntimeException();
                            }
                            A02[7] = "aGadhG5";
                            if (frameId0 == 65 && iA0E == 80) {
                                id3FrameA05 = A06(c0655Hc, iA0G, frameId3, z10, i10, dl);
                            } else if (frameId2 != 67) {
                                String id8 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id8);
                            } else {
                                String id9 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id9);
                            }
                        } else if (frameId2 != 67 && frameId1 == 84 && frameId0 == 79 && iA0E == 67) {
                            id3FrameA05 = A07(c0655Hc, iA0G, frameId3, z10, i10, dl);
                        } else {
                            String id10 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id10);
                        }
                    } else if (frameId2 != 65 && frameId1 == 80 && frameId0 == 73 && iA0E == 67) {
                        id3FrameA05 = A04(c0655Hc, iA0G, frameId3);
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11);
                            } else {
                                String id12 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id12);
                            }
                        } else if (frameId2 != 67) {
                            String id13 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id13);
                        } else {
                            String id14 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id14);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id15 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id15);
                        } else {
                            String id16 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id16);
                        }
                    } else if (frameId2 != 67) {
                        String id17 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id17);
                    } else {
                        String id18 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id18);
                    }
                    if (id3FrameA05 == null) {
                        Log.w(strA0I, A0I(57, 27, 82) + A0J(frameId3, frameId2, frameId1, frameId0, iA0E) + A0I(14, 12, ShapeTypes.WEDGE_ELLIPSE_CALLOUT) + iA0G);
                    }
                    c0655Hc.A0Y(flags);
                    return id3FrameA05;
                } catch (UnsupportedEncodingException unused) {
                    Log.w(strA0I, A0I(424, 30, 68));
                    return null;
                } finally {
                    c0655Hc.A0Y(flags);
                }
            }
        } else {
            if (frameId2 != 84) {
                if (frameId2 == 84) {
                    String id19 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A0E(c0655Hc, iA0G, id19);
                } else if (frameId2 != 87) {
                    if (frameId2 == 87) {
                        String id20 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A0G(c0655Hc, iA0G, id20);
                    } else if (frameId2 != 80) {
                        if (frameId2 != 71) {
                            if (frameId3 == 2) {
                                if (frameId2 != 80) {
                                }
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        if (frameId2 != 67) {
                                            String id110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id110);
                                        } else {
                                            String id111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id111);
                                        }
                                    } else if (frameId2 != 67) {
                                        String id112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id112);
                                    } else {
                                        String id113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id113);
                                    }
                                } else if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id114);
                                    } else {
                                        String id115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id115);
                                    }
                                } else if (frameId2 != 67) {
                                    String id116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id116);
                                } else {
                                    String id117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id117);
                                }
                            } else {
                                if (frameId2 != 65) {
                                }
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        if (frameId2 != 67) {
                                            String id118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id118);
                                        } else {
                                            String id119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                            id3FrameA05 = A05(c0655Hc, iA0G, id119);
                                        }
                                    } else if (frameId2 != 67) {
                                        String id1110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1110);
                                    } else {
                                        String id1111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111);
                                    }
                                } else if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id1112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1112);
                                    } else {
                                        String id1113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1113);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1114);
                                } else {
                                    String id1115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1115);
                                }
                            }
                        } else if (frameId3 == 2) {
                            if (frameId2 != 80) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id1116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1116);
                                    } else {
                                        String id1117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1117);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1118);
                                } else {
                                    String id1119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1119);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11110);
                                } else {
                                    String id11111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111);
                                }
                            } else if (frameId2 != 67) {
                                String id11112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11112);
                            } else {
                                String id11113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11113);
                            }
                        } else {
                            if (frameId2 != 65) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id11114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id11114);
                                    } else {
                                        String id11115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id11115);
                                    }
                                } else if (frameId2 != 67) {
                                    String id11116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11116);
                                } else {
                                    String id11117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11117);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11118);
                                } else {
                                    String id11119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11119);
                                }
                            } else if (frameId2 != 67) {
                                String id111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111110);
                            } else {
                                String id111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111);
                            }
                        }
                    } else if (frameId2 != 71) {
                        if (frameId3 == 2) {
                            if (frameId2 != 80) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111112);
                                    } else {
                                        String id111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111113);
                                    }
                                } else if (frameId2 != 67) {
                                    String id111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111114);
                                } else {
                                    String id111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111115);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111116);
                                } else {
                                    String id111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111117);
                                }
                            } else if (frameId2 != 67) {
                                String id111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111118);
                            } else {
                                String id111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111119);
                            }
                        } else {
                            if (frameId2 != 65) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id1111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111110);
                                    } else {
                                        String id1111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111112);
                                } else {
                                    String id1111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111113);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111114);
                                } else {
                                    String id1111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111115);
                                }
                            } else if (frameId2 != 67) {
                                String id1111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111116);
                            } else {
                                String id1111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111117);
                            }
                        }
                    } else if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111118);
                                } else {
                                    String id1111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111119);
                                }
                            } else if (frameId2 != 67) {
                                String id11111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111110);
                            } else {
                                String id11111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111112);
                            } else {
                                String id11111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111113);
                            }
                        } else if (frameId2 != 67) {
                            String id11111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111114);
                        } else {
                            String id11111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111115);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111116);
                                } else {
                                    String id11111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111117);
                                }
                            } else if (frameId2 != 67) {
                                String id11111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111118);
                            } else {
                                String id11111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111119);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111110);
                            } else {
                                String id111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111);
                            }
                        } else if (frameId2 != 67) {
                            String id111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111112);
                        } else {
                            String id111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111113);
                        }
                    }
                } else if (frameId2 == 87) {
                    String id21 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A0G(c0655Hc, iA0G, id21);
                } else if (frameId2 != 80) {
                    if (frameId2 != 71) {
                        if (frameId3 == 2) {
                            if (frameId2 != 80) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111111114);
                                    } else {
                                        String id111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111111115);
                                    }
                                } else if (frameId2 != 67) {
                                    String id111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111116);
                                } else {
                                    String id111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111117);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111118);
                                } else {
                                    String id111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111119);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111110);
                            } else {
                                String id1111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111);
                            }
                        } else {
                            if (frameId2 != 65) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id1111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111112);
                                    } else {
                                        String id1111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111113);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111114);
                                } else {
                                    String id1111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111115);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111116);
                                } else {
                                    String id1111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111117);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111118);
                            } else {
                                String id1111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111119);
                            }
                        }
                    } else if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111110);
                                } else {
                                    String id11111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111);
                                }
                            } else if (frameId2 != 67) {
                                String id11111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111112);
                            } else {
                                String id11111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111113);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111114);
                            } else {
                                String id11111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111115);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111116);
                        } else {
                            String id11111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111117);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111118);
                                } else {
                                    String id11111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111119);
                                }
                            } else if (frameId2 != 67) {
                                String id111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111110);
                            } else {
                                String id111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111112);
                            } else {
                                String id111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111113);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111114);
                        } else {
                            String id111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111115);
                        }
                    }
                } else if (frameId2 != 71) {
                    if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111116);
                                } else {
                                    String id111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111117);
                                }
                            } else if (frameId2 != 67) {
                                String id111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111118);
                            } else {
                                String id111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111119);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id1111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111110);
                            } else {
                                String id1111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111);
                            }
                        } else if (frameId2 != 67) {
                            String id1111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111112);
                        } else {
                            String id1111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111113);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111114);
                                } else {
                                    String id1111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111115);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111116);
                            } else {
                                String id1111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111117);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id1111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111118);
                            } else {
                                String id1111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111119);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111110);
                        } else {
                            String id11111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111);
                        }
                    }
                } else if (frameId3 == 2) {
                    if (frameId2 != 80) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111112);
                            } else {
                                String id11111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111113);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111114);
                        } else {
                            String id11111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111115);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id11111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111116);
                        } else {
                            String id11111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111117);
                        }
                    } else if (frameId2 != 67) {
                        String id11111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111118);
                    } else {
                        String id11111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111119);
                    }
                } else {
                    if (frameId2 != 65) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111110);
                            } else {
                                String id111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111112);
                        } else {
                            String id111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111113);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111114);
                        } else {
                            String id111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111115);
                        }
                    } else if (frameId2 != 67) {
                        String id111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111116);
                    } else {
                        String id111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111117);
                    }
                }
            } else if (frameId2 == 84) {
                String id120 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                id3FrameA05 = A0E(c0655Hc, iA0G, id120);
            } else if (frameId2 != 87) {
                if (frameId2 == 87) {
                    String id22 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A0G(c0655Hc, iA0G, id22);
                } else if (frameId2 != 80) {
                    if (frameId2 != 71) {
                        if (frameId3 == 2) {
                            if (frameId2 != 80) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111118);
                                    } else {
                                        String id111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111119);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111110);
                                } else {
                                    String id1111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111112);
                                } else {
                                    String id1111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111113);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111114);
                            } else {
                                String id1111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111115);
                            }
                        } else {
                            if (frameId2 != 65) {
                            }
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    if (frameId2 != 67) {
                                        String id1111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111116);
                                    } else {
                                        String id1111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111117);
                                    }
                                } else if (frameId2 != 67) {
                                    String id1111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111118);
                                } else {
                                    String id1111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111119);
                                }
                            } else if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111110);
                                } else {
                                    String id11111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111);
                                }
                            } else if (frameId2 != 67) {
                                String id11111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111112);
                            } else {
                                String id11111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111113);
                            }
                        }
                    } else if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111114);
                                } else {
                                    String id11111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111115);
                                }
                            } else if (frameId2 != 67) {
                                String id11111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111116);
                            } else {
                                String id11111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111117);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111118);
                            } else {
                                String id11111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111119);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111110);
                        } else {
                            String id111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111112);
                                } else {
                                    String id111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111113);
                                }
                            } else if (frameId2 != 67) {
                                String id111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111114);
                            } else {
                                String id111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111116);
                            } else {
                                String id111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111117);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111118);
                        } else {
                            String id111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111119);
                        }
                    }
                } else if (frameId2 != 71) {
                    if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111110);
                                } else {
                                    String id1111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111112);
                            } else {
                                String id1111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111113);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id1111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111114);
                            } else {
                                String id1111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            String id1111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111116);
                        } else {
                            String id1111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111117);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111118);
                                } else {
                                    String id1111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111119);
                                }
                            } else if (frameId2 != 67) {
                                String id11111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111110);
                            } else {
                                String id11111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111112);
                            } else {
                                String id11111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111113);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111114);
                        } else {
                            String id11111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111115);
                        }
                    }
                } else if (frameId3 == 2) {
                    if (frameId2 != 80) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111116);
                            } else {
                                String id11111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111117);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111118);
                        } else {
                            String id11111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111119);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111110);
                        } else {
                            String id111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111);
                        }
                    } else if (frameId2 != 67) {
                        String id111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111112);
                    } else {
                        String id111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111113);
                    }
                } else {
                    if (frameId2 != 65) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111114);
                            } else {
                                String id111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111116);
                        } else {
                            String id111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111117);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111118);
                        } else {
                            String id111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111119);
                        }
                    } else if (frameId2 != 67) {
                        String id1111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111110);
                    } else {
                        String id1111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111);
                    }
                }
            } else if (frameId2 == 87) {
                String id23 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                id3FrameA05 = A0G(c0655Hc, iA0G, id23);
            } else if (frameId2 != 80) {
                if (frameId2 != 71) {
                    if (frameId3 == 2) {
                        if (frameId2 != 80) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id1111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111112);
                                } else {
                                    String id1111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111113);
                                }
                            } else if (frameId2 != 67) {
                                String id1111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111114);
                            } else {
                                String id1111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id1111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111116);
                            } else {
                                String id1111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111117);
                            }
                        } else if (frameId2 != 67) {
                            String id1111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111118);
                        } else {
                            String id1111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111119);
                        }
                    } else {
                        if (frameId2 != 65) {
                        }
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                if (frameId2 != 67) {
                                    String id11111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111110);
                                } else {
                                    String id11111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                    id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111);
                                }
                            } else if (frameId2 != 67) {
                                String id11111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111112);
                            } else {
                                String id11111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111113);
                            }
                        } else if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111114);
                            } else {
                                String id11111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111116);
                        } else {
                            String id11111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111117);
                        }
                    }
                } else if (frameId3 == 2) {
                    if (frameId2 != 80) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111118);
                            } else {
                                String id11111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111119);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111110);
                        } else {
                            String id111111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111112);
                        } else {
                            String id111111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111113);
                        }
                    } else if (frameId2 != 67) {
                        String id111111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111114);
                    } else {
                        String id111111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111115);
                    }
                } else {
                    if (frameId2 != 65) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id111111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111116);
                            } else {
                                String id111111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111117);
                            }
                        } else if (frameId2 != 67) {
                            String id111111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111118);
                        } else {
                            String id111111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111119);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id1111111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111110);
                        } else {
                            String id1111111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111);
                        }
                    } else if (frameId2 != 67) {
                        String id1111111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111112);
                    } else {
                        String id1111111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111113);
                    }
                }
            } else if (frameId2 != 71) {
                if (frameId3 == 2) {
                    if (frameId2 != 80) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id1111111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111114);
                            } else {
                                String id1111111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111115);
                            }
                        } else if (frameId2 != 67) {
                            String id1111111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111116);
                        } else {
                            String id1111111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111117);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id1111111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111118);
                        } else {
                            String id1111111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111119);
                        }
                    } else if (frameId2 != 67) {
                        String id11111111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111110);
                    } else {
                        String id11111111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111111);
                    }
                } else {
                    if (frameId2 != 65) {
                    }
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            if (frameId2 != 67) {
                                String id11111111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111112);
                            } else {
                                String id11111111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                                id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111113);
                            }
                        } else if (frameId2 != 67) {
                            String id11111111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111114);
                        } else {
                            String id11111111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111115);
                        }
                    } else if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id11111111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111116);
                        } else {
                            String id11111111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111117);
                        }
                    } else if (frameId2 != 67) {
                        String id11111111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111118);
                    } else {
                        String id11111111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id11111111111111111111111119);
                    }
                }
            } else if (frameId3 == 2) {
                if (frameId2 != 80) {
                }
                if (frameId2 != 67) {
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111110);
                        } else {
                            String id111111111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111111);
                        }
                    } else if (frameId2 != 67) {
                        String id111111111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111112);
                    } else {
                        String id111111111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111113);
                    }
                } else if (frameId2 != 67) {
                    if (frameId2 != 67) {
                        String id111111111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111114);
                    } else {
                        String id111111111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111115);
                    }
                } else if (frameId2 != 67) {
                    String id111111111111111111111111116 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111116);
                } else {
                    String id111111111111111111111111117 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111117);
                }
            } else {
                if (frameId2 != 65) {
                }
                if (frameId2 != 67) {
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id111111111111111111111111118 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111118);
                        } else {
                            String id111111111111111111111111119 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c0655Hc, iA0G, id111111111111111111111111119);
                        }
                    } else if (frameId2 != 67) {
                        String id1111111111111111111111111110 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111110);
                    } else {
                        String id1111111111111111111111111111 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111111);
                    }
                } else if (frameId2 != 67) {
                    if (frameId2 != 67) {
                        String id1111111111111111111111111112 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111112);
                    } else {
                        String id1111111111111111111111111113 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111113);
                    }
                } else if (frameId2 != 67) {
                    String id1111111111111111111111111114 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111114);
                } else {
                    String id1111111111111111111111111115 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c0655Hc, iA0G, id1111111111111111111111111115);
                }
            }
            if (id3FrameA05 == null) {
                Log.w(strA0I, A0I(57, 27, 82) + A0J(frameId3, frameId2, frameId1, frameId0, iA0E) + A0I(14, 12, ShapeTypes.WEDGE_ELLIPSE_CALLOUT) + iA0G);
            }
            c0655Hc.A0Y(flags);
            return id3FrameA05;
        }
        throw new RuntimeException();
    }

    public static PrivFrame A0C(C0655Hc c0655Hc, int i10) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i10];
        c0655Hc.A0c(bArr, 0, i10);
        int iA02 = A02(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iA02, A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32)), A0N(bArr, iA02 + 1, bArr.length));
    }

    public static TextInformationFrame A0D(C0655Hc c0655Hc, int i10) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int valueStartIndex = c0655Hc.A0E();
        String strA0H = A0H(valueStartIndex);
        int encoding = i10 - 1;
        byte[] data = new byte[encoding];
        int encoding2 = i10 - 1;
        c0655Hc.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, valueStartIndex);
        String description = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(valueStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, valueStartIndex);
        String strA0K = A0K(data, iA00, encoding4, strA0H);
        String charset = A0I(353, 4, 104);
        return new TextInformationFrame(charset, description, strA0K);
    }

    public static TextInformationFrame A0E(C0655Hc c0655Hc, int i10, String str) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int encoding = c0655Hc.A0E();
        String strA0H = A0H(encoding);
        byte[] data = new byte[i10 - 1];
        c0655Hc.A0c(data, 0, i10 - 1);
        return new TextInformationFrame(str, null, new String(data, 0, A03(data, 0, encoding), strA0H));
    }

    public static UrlLinkFrame A0F(C0655Hc c0655Hc, int i10) throws UnsupportedEncodingException {
        if (i10 < 1) {
            return null;
        }
        int descriptionEndIndex = c0655Hc.A0E();
        String strA0H = A0H(descriptionEndIndex);
        int encoding = i10 - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i10 - 1;
        c0655Hc.A0c(bArr, 0, encoding2);
        int encoding3 = A03(bArr, 0, descriptionEndIndex);
        String str = new String(bArr, 0, encoding3, strA0H);
        int iA00 = A00(descriptionEndIndex) + encoding3;
        String strA0K = A0K(bArr, iA00, A02(bArr, iA00), A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32));
        String charset = A0I(454, 4, 52);
        return new UrlLinkFrame(charset, str, strA0K);
    }

    public static UrlLinkFrame A0G(C0655Hc c0655Hc, int i10, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i10];
        c0655Hc.A0c(bArr, 0, i10);
        return new UrlLinkFrame(str, null, new String(bArr, 0, A02(bArr, 0), A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32)));
    }

    public static String A0H(int i10) {
        String strA0I = A0I(ShapeTypes.ACTION_BUTTON_RETURN, 10, 32);
        if (i10 == 0) {
            return strA0I;
        }
        String[] strArr = A02;
        if (strArr[0].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "UCWBICnCAN9SKv4K838ju49qC0q78ZKM";
        strArr2[6] = "3COoRrioJ7cuwfF8fyFL8X2a6WS2sOUX";
        if (i10 == 1) {
            return A0I(357, 6, 72);
        }
        if (i10 == 2) {
            return A0I(363, 8, 105);
        }
        if (i10 != 3) {
            return strA0I;
        }
        return A0I(371, 5, 97);
    }

    public static String A0J(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, A0I(0, 6, 105), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, A0I(6, 8, 11), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static String A0K(byte[] bArr, int i10, int i11, String str) throws UnsupportedEncodingException {
        if (i11 > i10 && i11 <= bArr.length) {
            return new String(bArr, i10, i11 - i10, str);
        }
        String[] strArr = A02;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "r4Qi0WBzOYfLLA4UC9s9DAK76ksjAQPp";
        strArr2[6] = "c5jPrSHyFK7RFs6Pjjym9ojkSMFCl1O5";
        return A0I(0, 0, ShapeTypes.CLOUD);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    public static boolean A0M(C0655Hc c0655Hc, int i10, int i11, boolean z10) throws Throwable {
        int iA08;
        long jA0M;
        int iA0I;
        int iA06 = c0655Hc.A06();
        while (true) {
            try {
                if (c0655Hc.A04() >= i11) {
                    if (i10 >= 3) {
                        try {
                            iA08 = c0655Hc.A08();
                            jA0M = c0655Hc.A0M();
                            iA0I = c0655Hc.A0I();
                        } catch (Throwable th2) {
                            th = th2;
                            c0655Hc.A0Y(iA06);
                            throw th;
                        }
                    } else {
                        iA08 = c0655Hc.A0G();
                        jA0M = c0655Hc.A0G();
                        iA0I = 0;
                    }
                    if (iA08 == 0 && jA0M == 0 && iA0I == 0) {
                        c0655Hc.A0Y(iA06);
                        return true;
                    }
                    if (i10 == 4 && !z10) {
                        if ((8421504 & jA0M) != 0) {
                            c0655Hc.A0Y(iA06);
                            return false;
                        }
                        long j10 = (jA0M & 255) | (((jA0M >> 8) & 255) << 7);
                        String[] strArr = A02;
                        if (strArr[4].length() != strArr[5].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A02;
                        strArr2[0] = "WW8harr0n1WVcE671SufvW5i3HFI8G3E";
                        strArr2[6] = "cs8JhXohJ41Zu2keAfctBKv0IiLyHEBA";
                        jA0M = (((jA0M >> 24) & 255) << 21) | j10 | (((jA0M >> 16) & 255) << 14);
                    }
                    boolean z11 = false;
                    int flags = 0;
                    if (i10 == 4) {
                        z11 = (iA0I & 64) != 0;
                        flags = (iA0I & 1) == 0 ? 0 : 1;
                    } else if (i10 == 3) {
                        int minimumFrameSize = iA0I & 32;
                        z11 = minimumFrameSize != 0;
                        int minimumFrameSize2 = iA0I & 128;
                        flags = minimumFrameSize2 == 0 ? 0 : 1;
                    }
                    int i12 = 0;
                    String[] strArr3 = A02;
                    if (strArr3[4].length() != strArr3[5].length()) {
                        if (z11) {
                            i12 = 0 + 1;
                        }
                    } else {
                        String[] strArr4 = A02;
                        strArr4[3] = "otGI0hsmNkIa4sbMlKQFq5zev1M8Vgvr";
                        strArr4[2] = "hsxwZKJ37TLGlj6U8xTCexdOCMrqimac";
                        if (z11) {
                            i12 = 0 + 1;
                        }
                    }
                    if (flags != 0) {
                        i12 += 4;
                    }
                    if (jA0M < i12) {
                        c0655Hc.A0Y(iA06);
                        return false;
                    }
                    int minimumFrameSize3 = c0655Hc.A04();
                    if (minimumFrameSize3 >= jA0M) {
                        int minimumFrameSize4 = (int) jA0M;
                        c0655Hc.A0Z(minimumFrameSize4);
                    } else {
                        c0655Hc.A0Y(iA06);
                        return false;
                    }
                } else {
                    c0655Hc.A0Y(iA06);
                    return true;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static byte[] A0N(byte[] bArr, int i10, int i11) {
        if (i11 <= i10) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i10, i11);
    }

    public final Metadata A0O(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        C0655Hc c0655Hc = new C0655Hc(bArr, i10);
        DM dmA0A = A0A(c0655Hc);
        if (dmA0A == null) {
            return null;
        }
        int startPosition = c0655Hc.A06();
        int frameHeaderSize = dmA0A.A01 == 2 ? 6 : 10;
        int iA01 = dmA0A.A00;
        if (dmA0A.A02) {
            iA01 = A01(c0655Hc, dmA0A.A00);
        }
        c0655Hc.A0X(startPosition + iA01);
        boolean z10 = false;
        if (!A0M(c0655Hc, dmA0A.A01, frameHeaderSize, false)) {
            if (dmA0A.A01 == 4 && A0M(c0655Hc, 4, frameHeaderSize, true)) {
                z10 = true;
            } else {
                Log.w(A0I(ShapeTypes.MATH_DIVIDE, 10, 19), A0I(84, 45, 51) + dmA0A.A01);
                return null;
            }
        }
        while (c0655Hc.A04() >= frameHeaderSize) {
            Id3Frame id3FrameA0B = A0B(dmA0A.A01, c0655Hc, z10, frameHeaderSize, this.A00);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // com.facebook.ads.redexgen.X.D9
    public final Metadata A4k(C0553Cx c0553Cx) {
        ByteBuffer buffer = c0553Cx.A01;
        return A0O(buffer.array(), buffer.limit());
    }
}
