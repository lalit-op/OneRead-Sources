package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0E {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Field.AUTONUMLGL, 124, 102, Field.AUTONUMLGL, 123, 122, 97, Field.AUTONUMLGL, 113, 124, 103, 112, 118, 97, 122, 103, 108, Field.AUTONUMOUT, 7, 42, Field.EQ, Field.ASK, 32, Field.IMPORT, 44, Field.EQ, 58, 99, 102, 48, 99, 32, 34, Field.DDE, 100, Field.IMPORT, 99, 33, Field.ASK, 99, 32, Field.EQ, Field.ASK, 34, Field.IMPORT, Field.ASK, Field.FILLIN, 110, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, Field.INCLUDETEXT, Field.AUTOTEXTLIST, 11, Field.AUTOTEXTLIST, 78, Field.NOTEREF, Field.AUTOTEXTLIST, 78, 74, Field.SHAPE, 78, 11, Field.ADDIN, 78, Field.AUTOTEXTLIST, Field.INCLUDETEXT, 6, Field.HYPERLINK, Field.SECTIONPAGES, Field.ADDIN, 78, 11, 77, Field.SECTIONPAGES, Field.FORMCHECKBOX, 78, 11, 36, 19, 19, 14, 19, Field.SECTION, 18, 4, 21, Field.SECTION, 13, 0, 18, 21, Field.SECTION, 12, 14, 5, 8, 7, 8, 4, 5, Field.SECTION, 5, 0, 21, 4, Field.SECTION, 21, 14, Field.SECTION, Field.FILESIZE, 106, 111, 102, Field.QUOTE, 99, 102, 117};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static synchronized void A06(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException(A00(109, 5, 68) + file + A00(0, 18, 82));
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format(Locale.US, A00(18, 29, 4), file.getAbsolutePath()));
        }
    }

    public static List<File> A01(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            List<File> listAsList = Arrays.asList(fileArrListFiles);
            Collections.sort(listAsList, new C0D());
            return listAsList;
        }
        return linkedList;
    }

    public static void A03(File file) throws IOException {
        if (file.exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(jCurrentTimeMillis)) {
                A04(file);
                if (file.lastModified() >= jCurrentTimeMillis) {
                    return;
                }
                throw new IOException(A00(77, 32, 38) + file);
            }
        }
    }

    public static void A04(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            A05(file);
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, A00(ShapeTypes.ACCENT_BORDER_CALLOUT_1, 3, 86));
        long size = length - 1;
        randomAccessFile.seek(size);
        byte b10 = randomAccessFile.readByte();
        randomAccessFile.seek(length - 1);
        randomAccessFile.write(b10);
        randomAccessFile.close();
    }

    public static void A05(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        throw new IOException(A00(47, 30, 108) + file);
    }
}
