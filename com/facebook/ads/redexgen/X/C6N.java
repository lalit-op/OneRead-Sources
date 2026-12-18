package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6N {
    public static byte[] A02;
    public static String[] A03 = {"xEW9LSpkxtcMkiVkCjWXuTu5CJHPJiyq", "tTP", "A", "dhAFlm3SiPB0s9864OvgcmZEVzRtwwmX", "mnE9bSEHBlleLkXo6La2W5bpkmZqSUyN", "0jwmHWkFqK", "xBcWrb6s57BN1yke0uYkFqIHC7aAgPEb", "dL0KwaEpZdlIbw3ka3MpOkzONR5qkJY2"};
    public static final String A04;
    public static volatile C6N A05;
    public final C1058Xb A00;
    public final Map<String, C6K> A01 = Collections.synchronizedMap(new HashMap());

    public static String A08(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A02 = new byte[]{97, 102, 34, 124, 98, 107, Field.INCLUDETEXT, 103, 98, Field.ASK, 105, 115, 114, 118, 115, 114, Field.ASK, 98, 99, 117, 114, 111, 104, 103, 114, 111, 105, 104, Field.ASK, Field.DDEAUTO, 96, 111, 106, 99, 59, 26, Field.EQ, 44, Field.AUTONUMLGL, Field.SYMBOL, Field.DATA, 120, 43, Field.EQ, 34, 61, 120, 61, 32, 59, 61, 61, 60, 43, 120, Field.AUTONUMLGL, Field.SYMBOL, 32, 120, 43, Field.EQ, 34, 61, 120, Field.USERADDRESS, Field.IMPORT, 42, 120, 43, 44, Field.IMPORT, 42, Field.SYMBOL, Field.BARCODE, 61, 98, 120, 103, Field.FILESIZE, Field.FORMCHECKBOX, 76, Field.SECTION, 4, Field.SECTION, 86, 86, Field.MERGESEQ, 86, 10, 4, 102, 77, 80, Field.TOA, Field.FILESIZE, Field.ADVANCE, 4, 77, Field.CONTROL, 4, 74, Field.ADDIN, Field.NOTEREF, Field.NOTEREF, 10, Field.SYMBOL, 30, 22, 19, 26, Field.NUMWORDS, Field.SHAPE, 11, 16, Field.SHAPE, Field.NUMCHARS, 16, 15, 6, Field.SHAPE, 19, 16, Field.NUMCHARS, 30, 19, Field.SHAPE, 22, 18, 30, 24, 26, Field.SHAPE, 22, 17, 11, 16, Field.SHAPE, Field.NUMCHARS, 30, Field.NUMCHARS, 23, 26, Field.SHAPE, Field.CONTROL, 10, 13, 19, Field.SECTIONPAGES, Field.AUTONUMLGL, 14, 1, 2, 12, 5, 64, 20, 15, 64, 23, 18, 9, 20, 5, 64, 2, 9, 20, 13, 1, 16, 64, 20, 15, 64, 6, 9, 12, 5, 64, Field.NOTEREF, 21, 18, 12, Field.ADDRESSBLOCK, 80, 107, 100, 103, 105, 96, Field.PAGEREF, 113, 106, Field.PAGEREF, 114, 119, 108, 113, 96, Field.PAGEREF, 103, 108, 113, 104, 100, 117, Field.PAGEREF, 113, 106, Field.PAGEREF, 106, 112, 113, 117, 112, 113, Field.PAGEREF, 118, 113, 119, 96, 100, 104, 126, 108, 108, 122, 107, Field.PAGEREF, 48, 48, 48, Field.BARCODE, 48, Field.AUTONUMLGL, 60, 99, 118, 118, Field.INCLUDETEXT, Field.MERGESEQ, 78, Field.FORMCHECKBOX, 24, 13, 13, 13, Field.INCLUDEPICTURE, 76, Field.FORMTEXT, 80, 77, Field.MERGESEQ, Field.FORMTEXT, 125, Field.INCLUDEPICTURE, Field.ADDIN, Field.ADDIN, Field.FORMCHECKBOX, 86, 13, Field.NUMWORDS, 31, 19, 21, 23, 0, 3, 13, 8, 77, 86, Field.FORMDROPDOWN, 86, Field.CONTROL, Field.AUTOTEXT, 86};
    }

    static {
        A09();
        A04 = C6N.class.getSimpleName();
    }

    public C6N(C1058Xb c1058Xb) {
        this.A00 = c1058Xb;
    }

    private int A00(String str, @Nullable Bitmap bitmap) {
        String strA08 = A08(0, 2, 17);
        if (bitmap == null) {
            A0B(null);
            return 0;
        }
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        try {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    int size = byteArrayOutputStream.size();
                    if (size >= IK.A0E(this.A00)) {
                        A0B(new Throwable(A08(35, 42, 1) + size));
                        A0A(byteArrayOutputStream);
                        A0A(null);
                        return 0;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byteArrayOutputStream.writeTo(fileOutputStream);
                    fileOutputStream.flush();
                    A0A(byteArrayOutputStream);
                    A0A(fileOutputStream);
                    return size;
                } catch (IOException ioe) {
                    A0B(ioe);
                    Log.e(A04, A08(148, 36, 57) + str + strA08, ioe);
                    A0A(null);
                    A0A(null);
                    return 0;
                } catch (OutOfMemoryError e4) {
                    A0B(e4);
                    Log.e(A04, A08(ShapeTypes.PLAQUE_TABS, 39, 92), e4);
                    A0A(null);
                    A0A(null);
                    if (A03[2].length() == 5) {
                        throw new RuntimeException();
                    }
                    A03[5] = "QxsbBUkJdqjFKv7NMRisOUwCFhjpKYpW";
                    return 0;
                }
            } catch (FileNotFoundException fnfe) {
                Log.e(A04, A08(6, 29, 95) + file.getPath() + strA08, fnfe);
                A0B(fnfe);
                A0A(null);
                A0A(null);
                return 0;
            }
        } catch (Throwable th2) {
            A0A(null);
            A0A(null);
            throw th2;
        }
    }

    @Nullable
    private final Bitmap A01(C7N c7n, C6K c6k, int i10, int i11, String str) {
        if (C6P.A06(c7n) && A08(266, 4, 53).equals(str)) {
            Map<String, C6K> map = this.A01;
            if (A03[4].charAt(4) != 'b') {
                throw new RuntimeException();
            }
            A03[1] = "FHlvPh";
            map.put(c6k.A07, c6k);
        }
        String str2 = c6k.A07;
        C6O c6o = new C6O(c6k.A05, c6k.A06, A08(261, 5, 43), str, str2);
        File fileA07 = A07(this.A00);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2.hashCode());
        String url = A08(2, 4, 85);
        sb2.append(url);
        String url2 = sb2.toString();
        File file = new File(fileA07, url2);
        if (!file.exists()) {
            C6P.A04(c7n, c6o, false);
            String url3 = A08(232, 7, 0);
            if (str2.startsWith(url3)) {
                String url4 = A08(UnknownRecord.PHONETICPR_00EF, 22, ShapeTypes.RIBBON_2);
                if (!str2.startsWith(url4)) {
                    return A04(str2, i11, i10);
                }
            }
            return A02(c7n, c6k, str);
        }
        C6P.A04(c7n, c6o, true);
        try {
            if (A0C(i11, i10)) {
                return C6R.A02(file.getCanonicalPath(), i11, i10, this.A00);
            }
            String url5 = file.getCanonicalPath();
            return BitmapFactory.decodeFile(url5);
        } catch (IOException e4) {
            A0B(e4);
            return null;
        }
    }

    @Nullable
    private Bitmap A02(C7N c7n, C6K c6k, String url) throws Throwable {
        String path;
        Bitmap bitmapA01;
        String str = c6k.A07;
        int i10 = c6k.A03;
        int i11 = c6k.A04;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IOException e4 = null;
        String strA08 = A08(223, 9, 70);
        boolean zStartsWith = str.startsWith(strA08);
        String strA09 = A08(UnknownRecord.PHONETICPR_00EF, 22, ShapeTypes.RIBBON_2);
        if (zStartsWith || str.startsWith(strA09)) {
            if (str.startsWith(strA08)) {
                path = str.substring(strA08.length());
            } else {
                path = str.substring(strA09.length());
            }
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = this.A00.getAssets().open(path);
                    if (A0C(i10, i11)) {
                        try {
                            bitmapA01 = C6R.A01(inputStreamOpen, i10, i11);
                        } catch (IOException e10) {
                            e = e10;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (OutOfMemoryError e11) {
                            e = e11;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (Throwable th2) {
                            e = th2;
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            throw e;
                        }
                    } else {
                        bitmapA01 = BitmapFactory.decodeStream(inputStreamOpen);
                    }
                    if (inputStreamOpen != null) {
                        A0A(inputStreamOpen);
                    }
                } catch (IOException e12) {
                    e = e12;
                } catch (OutOfMemoryError e13) {
                    e = e13;
                } catch (Throwable th3) {
                    e = th3;
                }
            } catch (Throwable th4) {
                e = th4;
            }
        } else {
            boolean zA0C = A0C(i10, i11);
            if (A03[2].length() == 5) {
                Throwable storedThrowable = new RuntimeException();
                throw storedThrowable;
            }
            A03[3] = "EtuvklQgZLPMp8CYh3QQVMKsyyqrprqR";
            if (zA0C) {
                try {
                    bitmapA01 = A05(str, i10, i11);
                } catch (IOException e14) {
                    e4 = e14;
                    A0B(e4);
                    bitmapA01 = A03(str);
                }
            } else {
                bitmapA01 = A03(str);
            }
        }
        String string = e4 != null ? e4.toString() : null;
        if (bitmapA01 == null) {
            C6P.A03(c7n, c6k, url, C6P.A03, string, null, null);
            return null;
        }
        long jA00 = A00(str, bitmapA01);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jA00 <= 0) {
            C6P.A03(c7n, c6k, url, C6P.A01, string, null, null);
            if (IK.A0t(c7n)) {
                return null;
            }
            return bitmapA01;
        }
        C6P.A03(c7n, c6k, url, C6P.A02, string, Long.valueOf(jA00), Long.valueOf(jCurrentTimeMillis2));
        return bitmapA01;
    }

    @Nullable
    private Bitmap A03(String str) {
        byte[] bytes;
        QF qfADS = QY.A00(this.A00).ADS(str, new QU());
        if (qfADS != null && (bytes = qfADS.A5r()) != null) {
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        }
        return null;
    }

    @Nullable
    private Bitmap A04(String str, int i10, int i11) {
        Bitmap bitmapA02;
        try {
            boolean zA0C = A0C(i10, i11);
            String strA08 = A08(232, 7, 0);
            if (!zA0C) {
                bitmapA02 = BitmapFactory.decodeStream(new FileInputStream(str.substring(strA08.length())), null, null);
            } else {
                bitmapA02 = C6R.A02(str.substring(strA08.length()), i10, i11, this.A00);
            }
            int iA00 = A00(str, bitmapA02);
            if (IK.A0t(this.A00) && iA00 <= 0) {
                return null;
            }
            return bitmapA02;
        } catch (IOException e4) {
            Log.e(A04, A08(105, 43, 38) + str + A08(0, 2, 17), e4);
        }
    }

    @Nullable
    private Bitmap A05(String str, int i10, int i11) throws IOException {
        URL urlObj = new URL(str);
        HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
        connection.setDoInput(true);
        connection.connect();
        InputStream inputStream = connection.getInputStream();
        Bitmap bitmapA01 = C6R.A01(inputStream, i10, i11);
        A0A(inputStream);
        return bitmapA01;
    }

    public static C6N A06(C1058Xb c1058Xb) {
        if (A05 == null) {
            synchronized (C6N.class) {
                if (A05 == null) {
                    A05 = new C6N(c1058Xb);
                }
            }
        }
        return A05;
    }

    public static File A07(C7N c7n) {
        return c7n.getCacheDir();
    }

    public static void A0A(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private void A0B(@Nullable Throwable th2) {
        String strA08 = A08(261, 5, 43);
        if (th2 != null) {
            this.A00.A07().A9C(strA08, C04347s.A1e, new C04357t(th2));
        } else {
            this.A00.A07().A9C(strA08, C04347s.A1e, new C04357t(A08(77, 28, ShapeTypes.ELLIPSE_RIBBON_2)));
        }
    }

    private boolean A0C(int i10, int i11) {
        return i10 > 0 && i11 > 0 && IK.A15(this.A00);
    }

    @Nullable
    public final Bitmap A0D(C6K c6k) {
        return A01(this.A00, c6k, c6k.A04, c6k.A03, c6k.A01);
    }

    @Nullable
    public final Bitmap A0E(C7N c7n, String str, int i10, int i11, String str2) {
        C6K c6k = this.A01.get(str);
        return (!C6P.A06(c7n) || c6k == null) ? A01(c7n, new C6K(str, i10, i11, A08(270, 7, 97), A08(270, 7, 97)), i11, i10, str2) : A01(c7n, c6k, i11, i10, str2);
    }

    @Nullable
    public final File A0F(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final String A0G(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        return file.exists() ? file.getPath() : str;
    }
}
