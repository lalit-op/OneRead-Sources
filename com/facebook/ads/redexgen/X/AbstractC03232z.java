package com.facebook.ads.redexgen.X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC03232z {
    public static byte[] A02;
    public DataSetObserver A00;
    public final DataSetObservable A01 = new DataSetObservable();

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{110, Field.AUTOTEXTLIST, 77, Field.TOA, Field.DOCPROPERTY, 78, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.NUMCHARS, Field.ADDIN, Field.AUTOTEXTLIST, Field.NOTEREF, Field.ADVANCE, Field.FORMDROPDOWN, Field.HYPERLINK, Field.NUMCHARS, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.AUTOTEXT, Field.NOTEREF, 78, Field.FORMDROPDOWN, Field.FILESIZE, 117, Field.NOTEREF, Field.AUTOTEXTLIST, Field.ADDIN, Field.NUMCHARS, Field.MERGESEQ, Field.ADDRESSBLOCK, Field.AUTOTEXT, Field.NUMCHARS, 82, Field.FORMDROPDOWN, Field.NOTEREF, Field.NUMCHARS, Field.FORMDROPDOWN, 74, Field.AUTOTEXTLIST, 78, 78, Field.DOCPROPERTY, Field.HYPERLINK, Field.HYPERLINK, Field.AUTOTEXTLIST, 82, 125, 74, Field.GREETINGLINE, Field.LISTNUM, Field.FORMTEXT, Field.ADDRESSBLOCK, 74, Field.MERGESEQ, 15, Field.SECTIONPAGES, 74, Field.HTMLCONTROL, Field.FORMCHECKBOX, 64, Field.MERGESEQ, 15, Field.FORMTEXT, Field.SECTION, Field.BIDIOUTLINE, Field.HTMLCONTROL, 78, Field.SECTION, Field.HTMLCONTROL, Field.FORMTEXT, 78, Field.HTMLCONTROL, 74, 102, Field.HTMLCONTROL, 74, Field.SECTIONPAGES, 15, Field.HYPERLINK, 78, Field.BIDIOUTLINE, 15, Field.SECTION, 64, Field.HTMLCONTROL, 15, 64, Field.AUTOTEXTLIST, 74, Field.ADDRESSBLOCK, Field.ADDRESSBLOCK, Field.FORMTEXT, Field.MERGESEQ, Field.MERGESEQ, 74, Field.SECTION};
    }

    public abstract int A05();

    public abstract boolean A0C(View view, Object obj);

    @Deprecated
    private final Object A00(View view, int i10) {
        throw new UnsupportedOperationException(A01(46, 50, 59));
    }

    @Deprecated
    private final void A03(View view, int i10, Object obj) {
        throw new UnsupportedOperationException(A01(0, 46, 40));
    }

    public final float A04(int i10) {
        return 1.0f;
    }

    public int A06(Object obj) {
        return -1;
    }

    public final Parcelable A07() {
        return null;
    }

    public Object A08(ViewGroup viewGroup, int i10) {
        return A00(viewGroup, i10);
    }

    public final void A09() {
        synchronized (this) {
            if (this.A00 != null) {
                this.A00.onChanged();
            }
        }
        this.A01.notifyChanged();
    }

    public final void A0A(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.A00 = dataSetObserver;
        }
    }

    public void A0B(ViewGroup viewGroup, int i10, Object obj) {
        A03(viewGroup, i10, obj);
    }
}
