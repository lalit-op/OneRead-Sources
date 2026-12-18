package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0596Er extends AbstractC1106Za {
    public static byte[] A00;
    public static String[] A01 = {"d7tLiGkqyLa7cKOkED7RtvmpIXZH8d0b", "LmA4T64r6T9e", "1EBtOKlPck0twYp3ElEJQmg3d", "uhXcdOUibAChEZNBNQuPqKRIQ2", "Z", "LV0o53GlcsqgEYK9Pr4EwymnJShooL9b", "NLZosIPt4DzrQXhRsvqwWEHVFOTX5bDJ", "MQasnwh7q"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{77, Field.NOTEREF, 12, Field.FILESIZE, Field.SHAPE, 12, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.HYPERLINK, 12, Field.GREETINGLINE, Field.TOA, 77, Field.NOTEREF, Field.DOCPROPERTY, 12, Field.INCLUDEPICTURE, Field.GREETINGLINE, 12, 77, 64, Field.GREETINGLINE, Field.TOA, 77, Field.NOTEREF, Field.DOCPROPERTY, 12, Field.NOTEREF, Field.FILESIZE, Field.SHAPE, Field.BIDIOUTLINE, 64, 77, Field.DOCPROPERTY, Field.TOA, Field.NOTEREF, 56, Field.SYMBOL, 48, 61, Field.PAGEREF};
    }

    static {
        A03();
    }

    public C0596Er(C1059Xc c1059Xc, C02881p c02881p) {
        super(c1059Xc, c02881p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01(long j10) {
        HashMap map = new HashMap();
        map.put(A00(36, 5, 104), String.valueOf(System.currentTimeMillis() - j10));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(List<String> trackingUrls, Map<String, String> extraData) {
        if (trackingUrls == null || trackingUrls.isEmpty()) {
            return;
        }
        Iterator<String> it = trackingUrls.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A01[0] = "jDIZMq7wlAdnEmkEGDRuOyHBIh8qxobs";
            if (zHasNext) {
                new AsyncTaskC0879Qa(this.A0B, extraData).execute(it.next());
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0L() {
        C1139a7 c1139a7 = (C1139a7) this.A01;
        if (c1139a7.A0T()) {
            if (this.A06 != null) {
                this.A06.A0B(c1139a7);
                return;
            }
            return;
        }
        throw new IllegalStateException(A00(0, 36, 24));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0N(InterfaceC02600n interfaceC02600n, C8A c8a, AnonymousClass88 anonymousClass88, C02891q c02891q) {
        C1139a7 c1139a7 = (C1139a7) interfaceC02600n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZX zx = new ZX(this, c02891q, c1139a7, jCurrentTimeMillis, anonymousClass88);
        A0E().postDelayed(zx, c8a.A05().A05());
        c1139a7.A0L(this.A0B, new ZW(this, zx, jCurrentTimeMillis, anonymousClass88), this.A08, c02891q, C0971Tp.A0K());
    }
}
