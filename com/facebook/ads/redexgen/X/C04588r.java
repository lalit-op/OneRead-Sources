package com.facebook.ads.redexgen.X;

import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04588r implements Closeable {
    public static byte[] A03;
    public static String[] A04 = {"Gii7pzXwK3MpiHC8B9NJqbzL", "8Pqq6WSNf8vKrPOx7XSY9C7", "LI4waC8pDZc7B2Ob9Mw4umyD0YVp7Iep", "HQVOS1q9k5iJuCSZxlwiHtDpSPIo2CAf", "0wBrPWYDPAFL7IDgbo0bQ8s", "e5cW7wYXRGqKaYX8", "aNUR51q123XM3tsFczjtkJvp", "F8bzMC9kGkJ5CLi2olbpsia5Bq7Sq0"};
    public final C04488h A01;
    public final Deque<C04578q> A02 = new LinkedList();
    public boolean A00 = false;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A04[5].length() != 16) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[0] = "u097qyCEcqL0dCUFF3RqUSqj";
            strArr[6] = "TBb0mUAcLDsBFXHpNBOq9rzF";
            bArrCopyOfRange[i13] = (byte) (i14 ^ ShapeTypes.BORDER_CALLOUT_3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {5, 41, Field.MACROBUTTON, 42, 34, 102, Field.DATA, 41, Field.GOTOBUTTON, 102, Field.FILLIN, 34, 34, 102, Field.AUTONUMOUT, Field.QUOTE, Field.PAGEREF, 41, Field.AUTONUMOUT, 34, 102, Field.GOTOBUTTON, 41, 102, Field.DATA, Field.QUOTE, Field.EQ, 42, Field.BARCODE, 102, Field.FILLIN, 34, 34, Field.QUOTE, 34, 102, 32, Field.GLOSSARY, 42, Field.QUOTE, 42, 13, 5, 0, 9, 8, 76, 24, 3, 76, 8, 9, 0, 9, 24, 9, 76, 10, 5, 0, 9, 76, Field.MERGESEQ, Field.TOA, 31, Field.MERGESEQ, 106, 77, Field.FILESIZE, 64, Field.TOA, Field.NOTEREF, 12, Field.HYPERLINK, Field.INCLUDEPICTURE, 12, 64, Field.FILESIZE, Field.SHAPE, Field.HYPERLINK, 12, 74, Field.FILESIZE, 64, Field.TOA, Field.NOTEREF, 12, Field.FILESIZE, Field.SECTIONPAGES, 12, Field.NOTEREF, Field.FILESIZE, Field.GREETINGLINE, Field.TOA, Field.AUTOTEXT, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.DOCPROPERTY, 12, 11, 9, Field.SHAPE, 11, Field.NUMCHARS, 59, Field.MACROBUTTON, Field.AUTONUM, Field.BARCODE, Field.USERADDRESS, 122, Field.DDEAUTO, Field.AUTONUMLGL, 122, Field.AUTONUM, Field.AUTONUMLGL, 59, Field.USERADDRESS, 122, 60, Field.MACROBUTTON, Field.AUTONUM, Field.BARCODE, 122, 125, 127, 41, 125, 118, 122, 41, Field.EQ, Field.MACROBUTTON, 42, 42, Field.MACROBUTTON, Field.AUTONUMOUT, 61, 122, 59, Field.AUTONUM, Field.AUTONUM, 122, 42, Field.DATA, Field.BARCODE, 44, Field.MACROBUTTON, Field.AUTONUMLGL, Field.GLOSSARY, 41, 122, 60, Field.MACROBUTTON, Field.AUTONUM, Field.BARCODE, 41, 122, Field.GLOSSARY, Field.AUTONUMOUT, Field.DDEAUTO, Field.MACROBUTTON, Field.AUTONUM, 122, 127, Field.USERADDRESS, 61, Field.NUMCHARS, 29, Field.GREETINGLINE, 16, Field.NUMCHARS, 29, 7, 26, 20, 6, Field.NUMCHARS, 6, 0, Field.FORMDROPDOWN, 29, 18, 30, 22, 23, Field.FORMDROPDOWN, 21, 26, 31, 22, Field.FORMDROPDOWN, 26, 29, Field.FORMDROPDOWN, 31, Field.NUMCHARS, 20, 20, 26, 29, 20, Field.FORMDROPDOWN, 23, 26, 1, 22, 16, 7, Field.NUMCHARS, 1, 10, Field.TOA, Field.FORMDROPDOWN, 86, 23, Field.SHAPE, Field.FORMDROPDOWN, 30, 26, 29, Field.FORMDROPDOWN, 26, 0, Field.FORMDROPDOWN, 86, 23, 29, 42, 44, 32, 61, 43, 9, Field.ASK, Field.QUOTE, 42, Field.NUMCHARS, 42, Field.USERADDRESS, 58, 42, 33, 44, 42, 111, Field.DDEAUTO, Field.QUOTE, 61, 42, Field.DDEAUTO, 43, Field.AUTONUM, 111, 44, Field.QUOTE, 32, 60, 42, 43, 107, 80, Field.DOCPROPERTY, 80, Field.ADDIN, Field.TOA, 80, 30, Field.HYPERLINK, Field.CONTROL, 82, Field.HTMLCONTROL, 30, Field.CONTROL, 80, 30, 82, Field.ADDIN, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, Field.CONTROL, 80, Field.AUTOTEXTLIST, 30, Field.LISTNUM, Field.CONTROL, 76, Field.HTMLCONTROL, Field.ADDRESSBLOCK, 74, Field.ADDIN, 76, Field.FORMCHECKBOX, 4, 30, 25, Field.NUMWORDS, 77, 25};
        String[] strArr = A04;
        if (strArr[3].charAt(18) != strArr[2].charAt(18)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[3] = "rXUNYUFSY3Wwjf0Rt9wI3pKgcM0mrVi5";
        strArr2[2] = "NbfmFkvRWQfztm8Xt0wszzyUhHEjBSFU";
        A03 = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09() throws IOException {
        int iA01;
        if (this.A00) {
            throw new IOException(A02(227, 33, 62));
        }
        iA01 = 0;
        Iterator<C04578q> it = this.A02.iterator();
        while (it.hasNext()) {
            iA01 += it.next().A01();
        }
        return iA01;
    }

    static {
        A03();
    }

    public C04588r(C04488h c04488h, InterfaceC04568p interfaceC04568p) throws IOException {
        this.A01 = c04488h;
        A05(c04488h, interfaceC04568p);
        if (this.A02.isEmpty()) {
            A00();
        }
    }

    private C04578q A00() throws IOException {
        int iA00 = -1;
        if (!this.A02.isEmpty()) {
            iA00 = this.A02.getLast().A00();
        }
        int i10 = iA00 + 1;
        this.A02.add(new C04578q(i10, new C04548n(new File(this.A01.A05(), A01(i10)))));
        return this.A02.getLast();
    }

    @VisibleForTesting
    public static String A01(int i10) {
        return Integer.toString(i10);
    }

    private void A04(int i10, File file) throws IOException {
        C04548n c04548n = new C04548n(file);
        c04548n.A05();
        this.A02.addFirst(new C04578q(i10, c04548n));
    }

    private void A05(C04488h c04488h, InterfaceC04568p interfaceC04568p) throws IOException {
        File[] fileArrListFiles = c04488h.A05().listFiles();
        if (fileArrListFiles != null) {
            HashMap map = new HashMap();
            HashSet<File> hashSet = new HashSet();
            int i10 = -1;
            for (File file : fileArrListFiles) {
                try {
                    int i11 = Integer.parseInt(file.getName());
                    map.put(Integer.valueOf(i11), file);
                    if (i11 > i10) {
                        i10 = i11;
                    }
                } catch (NumberFormatException unused) {
                    hashSet.add(file);
                    interfaceC04568p.AEL(String.format(Locale.US, A02(260, 39, 79), file.getCanonicalPath()));
                }
            }
            if (!map.isEmpty()) {
                int i12 = i10;
                while (map.containsKey(Integer.valueOf(i12 - 1))) {
                    i12--;
                }
                Iterator it = new HashSet(map.keySet()).iterator();
                while (it.hasNext()) {
                    int minFileNumber = ((Integer) it.next()).intValue();
                    if (minFileNumber < i12) {
                        interfaceC04568p.AEL(String.format(Locale.US, A02(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 61, 2), Integer.valueOf(minFileNumber), Integer.valueOf(i12)));
                        hashSet.add((File) map.remove(Integer.valueOf(minFileNumber)));
                    }
                }
                while (i10 >= i12) {
                    Integer numValueOf = Integer.valueOf(i10);
                    if (A04[7].length() == 23) {
                        throw new RuntimeException();
                    }
                    A04[5] = "fmCLvQkSN3nY4ZJN";
                    File file2 = (File) map.get(numValueOf);
                    try {
                        A04(i10, file2);
                        map.remove(Integer.valueOf(i10));
                        i10--;
                    } catch (IOException e4) {
                        interfaceC04568p.AEM(String.format(Locale.US, A02(104, 62, 43), file2.getCanonicalPath(), Integer.valueOf(i10)), e4);
                        hashSet.addAll(map.values());
                    }
                }
            }
            for (File file3 : hashSet) {
                if (!file3.delete()) {
                    interfaceC04568p.AEL(String.format(Locale.US, A02(40, 26, 29), file3.getCanonicalPath()));
                }
            }
            return;
        }
        throw new IOException(String.format(Locale.US, A02(66, 38, 93), c04488h.A05().getCanonicalPath()));
    }

    public final synchronized int A06() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return -1;
            }
            return this.A02.getFirst().A00();
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized int A07() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return 0;
            }
            return this.A02.getFirst().A01();
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized int A08() throws IOException {
        if (!this.A00) {
        } else {
            throw new IOException(A02(227, 33, 62));
        }
        return this.A02.size();
    }

    public final synchronized C04468f A0A(int i10, int i11, byte[] bArr, int i12, int[] iArr, int i13) throws IOException {
        if (!this.A00) {
            for (C04578q file : this.A02) {
                if (file.A00() == i10) {
                    return new C04468f(i10, file.A02(i11, bArr, i12, iArr, i13));
                }
            }
            return new C04468f(-1, new C8e(EnumC04458d.A04, -1, -1, 0));
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized void A0B() throws IOException {
        if (!this.A00) {
            Iterator<C04578q> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A04();
            }
            this.A02.clear();
            A00();
        } else {
            throw new IOException(A02(227, 33, 62));
        }
    }

    public final synchronized void A0C(byte[] bArr) throws IOException {
        if (!this.A00) {
            if ((this.A02.isEmpty() || !this.A02.getLast().A05(bArr)) && !A00().A05(bArr)) {
                throw new IOException(A02(0, 40, 55));
            }
        } else {
            throw new IOException(A02(227, 33, 62));
        }
    }

    public final synchronized boolean A0D() throws IOException {
        if (!this.A00) {
            if (this.A02.size() > 1) {
                C04578q first = this.A02.getFirst();
                this.A02.removeFirst();
                first.A04();
                return true;
            }
            return false;
        }
        throw new IOException(A02(227, 33, 62));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Iterator<C04578q> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A03();
        }
    }
}
