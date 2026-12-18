package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4A implements Runnable {
    public static Comparator<AnonymousClass49> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<C4A> A07;
    public long A00;
    public long A01;
    public ArrayList<E9> A02 = new ArrayList<>();
    public ArrayList<AnonymousClass49> A03 = new ArrayList<>();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, Field.GLOSSARY, Field.ADDRESSBLOCK, 116, -126, -125, 116, 115, Field.GLOSSARY, Field.SHAPE, -127, 116, 117, 116, -125, 114, 119, Field.BIDIOUTLINE, 96, 42, Field.LISTNUM, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<AnonymousClass49>() { // from class: com.facebook.ads.redexgen.X.48
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(AnonymousClass49 anonymousClass49, AnonymousClass49 anonymousClass410) {
                if ((anonymousClass49.A03 == null) != (anonymousClass410.A03 == null)) {
                    return anonymousClass49.A03 == null ? 1 : -1;
                }
                if (anonymousClass49.A04 != anonymousClass410.A04) {
                    return anonymousClass49.A04 ? -1 : 1;
                }
                int i10 = anonymousClass410.A02 - anonymousClass49.A02;
                if (i10 != 0) {
                    return i10;
                }
                int i11 = anonymousClass49.A00;
                int deltaViewVelocity = anonymousClass410.A00;
                int i12 = i11 - deltaViewVelocity;
                if (i12 != 0) {
                    return i12;
                }
                return 0;
            }
        };
    }

    private AbstractC03654r A00(E9 e10, int i10, long j10) {
        if (A08(e10, i10)) {
            return null;
        }
        C03554h c03554h = e10.A0r;
        try {
            e10.A1L();
            AbstractC03654r abstractC03654rA0I = c03554h.A0I(i10, false, j10);
            if (abstractC03654rA0I != null) {
                if (abstractC03654rA0I.A0a() && !abstractC03654rA0I.A0b()) {
                    c03554h.A0X(abstractC03654rA0I.A0H);
                } else {
                    c03554h.A0d(abstractC03654rA0I, false);
                }
            }
            return abstractC03654rA0I;
        } finally {
            e10.A1r(false);
        }
    }

    private void A02() {
        AnonymousClass49 anonymousClass49;
        int size = this.A02.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            E9 e10 = this.A02.get(i11);
            int viewCount = e10.getWindowVisibility();
            if (viewCount == 0) {
                e10.A02.A04(e10, false);
                int viewCount2 = e10.A02.A00;
                i10 += viewCount2;
            }
        }
        this.A03.ensureCapacity(i10);
        int j10 = 0;
        String[] strArr = A06;
        String str = strArr[3];
        String str2 = strArr[7];
        int totalTaskCount = str.length();
        int viewCount3 = str2.length();
        if (totalTaskCount != viewCount3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[3] = "OH";
        strArr2[7] = "7S";
        for (int i12 = 0; i12 < size; i12++) {
            E9 e11 = this.A02.get(i12);
            int viewCount4 = e11.getWindowVisibility();
            if (viewCount4 == 0) {
                C1088Yf c1088Yf = e11.A02;
                int viewCount5 = c1088Yf.A01;
                int i13 = Math.abs(viewCount5);
                int viewCount6 = c1088Yf.A02;
                int i14 = i13 + Math.abs(viewCount6);
                for (int i15 = 0; i15 < viewCount * 2; i15 += 2) {
                    int viewCount7 = this.A03.size();
                    if (j10 >= viewCount7) {
                        anonymousClass49 = new AnonymousClass49();
                        this.A03.add(anonymousClass49);
                    } else {
                        anonymousClass49 = this.A03.get(j10);
                    }
                    int totalTaskCount2 = i15 + 1;
                    int totalTaskIndex = c1088Yf.A03[totalTaskCount2];
                    anonymousClass49.A04 = totalTaskIndex <= i14;
                    anonymousClass49.A02 = i14;
                    anonymousClass49.A00 = totalTaskIndex;
                    anonymousClass49.A03 = e11;
                    int totalTaskCount3 = c1088Yf.A03[i15];
                    anonymousClass49.A01 = totalTaskCount3;
                    j10++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j10) {
        for (int i10 = 0; i10 < i; i10++) {
            AnonymousClass49 task = this.A03.get(i10);
            if (task.A03 == null) {
                return;
            }
            A06(task, j10);
            task.A00();
        }
    }

    private final void A05(long j10) {
        A02();
        A04(j10);
    }

    private void A06(AnonymousClass49 anonymousClass49, long j10) {
        AbstractC03654r abstractC03654rA00 = A00(anonymousClass49.A03, anonymousClass49.A01, anonymousClass49.A04 ? Long.MAX_VALUE : j10);
        if (abstractC03654rA00 != null && abstractC03654rA00.A09 != null && abstractC03654rA00.A0a() && !abstractC03654rA00.A0b()) {
            A07(abstractC03654rA00.A09.get(), j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:13:0x0030, B:14:0x0043, B:19:0x0064), top: B:27:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[EDGE_INSN: B:29:0x0077->B:25:0x0077 BREAK  A[LOOP:0: B:14:0x0043->B:31:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void A07(@Nullable E9 e10, long j10) {
        C1088Yf c1088Yf;
        int i10;
        int i11;
        int i12;
        if (e10 == null) {
            return;
        }
        if (e10.A0C) {
            C03463x c03463x = e10.A01;
            if (A06[5].length() != 17) {
                A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
                if (c03463x.A06() != 0) {
                    e10.A1O();
                }
                c1088Yf = e10.A02;
                c1088Yf.A04(e10, true);
                if (c1088Yf.A00 != 0) {
                    try {
                        C03002b.A01(A01(0, 18, 7));
                        e10.A0s.A05(e10.A04);
                        i10 = 0;
                        while (true) {
                            i11 = c1088Yf.A00 * 2;
                            i12 = A06[6].charAt(8);
                            if (i12 != 73) {
                                break;
                            }
                            String[] strArr = A06;
                            strArr[3] = "nG";
                            strArr[7] = "TD";
                            if (i10 < i11) {
                                A00(e10, c1088Yf.A03[i10], j10);
                                i10 += 2;
                            } else {
                                C03002b.A00();
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        C03002b.A00();
                        throw th2;
                    }
                } else {
                    return;
                }
            }
        } else {
            c1088Yf = e10.A02;
            c1088Yf.A04(e10, true);
            if (c1088Yf.A00 != 0) {
                C03002b.A01(A01(0, 18, 7));
                e10.A0s.A05(e10.A04);
                i10 = 0;
                while (true) {
                    i11 = c1088Yf.A00 * 2;
                    i12 = A06[6].charAt(8);
                    if (i12 != 73) {
                        break;
                        break;
                    }
                    String[] strArr2 = A06;
                    strArr2[3] = "nG";
                    strArr2[7] = "TD";
                    if (i10 < i11) {
                        A00(e10, c1088Yf.A03[i10], j10);
                        i10 += 2;
                    } else {
                        C03002b.A00();
                        return;
                    }
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A08(E9 e10, int i10) {
        int iA06 = e10.A01.A06();
        for (int i11 = 0; i11 < iA06; i11++) {
            AbstractC03654r abstractC03654rA0F = E9.A0F(e10.A01.A0A(i11));
            int childCount = abstractC03654rA0F.A03;
            if (childCount == i10 && !abstractC03654rA0F.A0b()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(E9 e10) {
        this.A02.add(e10);
    }

    public final void A0A(E9 e10) {
        this.A02.remove(e10);
    }

    public final void A0B(E9 e10, int i10, int i11) {
        if (e10.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = e10.getNanoTime();
            e10.post(this);
        }
        e10.A02.A03(i10, i11);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C03002b.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                C03002b.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                E9 e10 = this.A02.get(i10);
                if (e10.getWindowVisibility() == 0) {
                    jMax = Math.max(e10.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                C03002b.A00();
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
            this.A01 = 0L;
            C03002b.A00();
        } catch (Throwable th2) {
            this.A01 = 0L;
            C03002b.A00();
            throw th2;
        }
    }
}
