package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.redexgen.X.C0671Hs;
import com.facebook.ads.redexgen.X.DO;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PrivFrame extends Id3Frame {
    public static byte[] A02;
    public static String[] A03 = {"s4wDOvnpFtTniUoQ4GhIqP8Ne4", "AJqwakPXQvqepdK1gNDDhD6mrVpAL34m", "V76vDeGZY92hJDaysHZ14ikGt7CVCjX9", "glGdDCuNCQUsQVDW6nyFPunlA03FXbmg", "wpXZS4D20GrCSOW5cyUhQPlOoPwJyqHP", "tGVPfAPgqp4j8DCD9KRMUL5D4hkSeyl5", "I5JIy50ZUYvTOxZYdqGUEDVGNI5Zaius", "ySAm23csf2WE3i3c6wljhI8SxF81jPn9"};
    public static final Parcelable.Creator<PrivFrame> CREATOR;
    public final String A00;
    public final byte[] A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Field.DOCPROPERTY, Field.AUTOTEXT, 0, 24, 1, 10, 29, 82, 125, 127, 100, 123};
    }

    static {
        A01();
        CREATOR = new DO();
    }

    public PrivFrame(Parcel parcel) {
        super(A00(8, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        this.A00 = parcel.readString();
        this.A01 = parcel.createByteArray();
    }

    public PrivFrame(String str, byte[] bArr) {
        super(A00(8, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        this.A00 = str;
        this.A01 = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (A03[4].charAt(14) == 'i') {
            throw new RuntimeException();
        }
        A03[4] = "1okhidAP9wAc33vvVzVjP9G0LtIW3Syr";
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (A03[0].length() == 32) {
            throw new RuntimeException();
        }
        A03[0] = "0j0m39eTEMk7iJyX9qSbKIFaQIBATa";
        PrivFrame privFrame = (PrivFrame) obj;
        return C0671Hs.A0g(this.A00, privFrame.A00) && Arrays.equals(this.A01, privFrame.A01);
    }

    public final int hashCode() {
        int i10 = 17 * 31;
        String str = this.A00;
        int result = str != null ? str.hashCode() : 0;
        return ((i10 + result) * 31) + Arrays.hashCode(this.A01);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return super.A00 + A00(0, 8, 54) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.A00);
        parcel.writeByteArray(this.A01);
    }
}
