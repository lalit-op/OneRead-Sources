package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.common.api.a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H4 {
    public static byte[] A05;
    public static String[] A06 = {"j9EfDvchdu1KqySqOAnBSG3JWHZdS12U", "q23SQ5AypNqS8oaKOX4z", "zGl30nZzPzoLIdVG6oXXe73jwI6SvYzS", "XO0PMOb8qpQh9emdWW7Vnqfuo5cp8yJy", "hg0Ynef21ksm7drJYvbGXc6C6VdsLqYq", "sq8Z8cDX36Rb5yN4ZHuInHWL1DTNPmF7", "lpBmIRRiri9NKyd9o68rlNPCbyzvIw2I", "eicGPlwUgu"};
    public boolean A01;
    public final int A02;
    public final String A03;
    public UR A00 = UR.A04;
    public final TreeSet<UP> A04 = new TreeSet<>();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A06[6].charAt(21) != 'N') {
                throw new RuntimeException();
            }
            A06[6] = "ipIPz5SC6v0GmkIAozZhwN70MrudeMSU";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 100);
            i13++;
        }
    }

    public static void A02() {
        byte[] bArr = {-79, -9, -14, -6, -3, -10, -11, -65, -77, 7, 2, -77, 42, 61, Field.FORMTEXT, Field.SYMBOL, Field.FILESIZE, Field.SECTION, Field.FORMTEXT, Field.BARCODE, -8, Field.FORMCHECKBOX, Field.USERADDRESS, -8};
        String[] strArr = A06;
        if (strArr[4].charAt(2) != strArr[3].charAt(2)) {
            throw new RuntimeException();
        }
        A06[5] = "8leR2nWms8A7PmFgrtQ6nLfJYqb68GHr";
        A05 = bArr;
    }

    static {
        A02();
    }

    public H4(int i10, String str) {
        this.A02 = i10;
        this.A03 = str;
    }

    public static H4 A00(int i10, DataInputStream dataInputStream) throws IOException {
        H4 h10 = new H4(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i10 < 2) {
            long j10 = dataInputStream.readLong();
            H9 h11 = new H9();
            H8.A05(h11, j10);
            h10.A0F(h11);
        } else {
            h10.A00 = UR.A00(dataInputStream);
        }
        return h10;
    }

    public final int A03(int i10) {
        int result = this.A02;
        int i11 = result * 31;
        int result2 = this.A03.hashCode();
        int result3 = i11 + result2;
        if (i10 < 2) {
            long jA00 = H8.A00(this.A00);
            return (result3 * 31) + ((int) ((jA00 >>> 32) ^ jA00));
        }
        return (result3 * 31) + this.A00.hashCode();
    }

    public final long A04(long j10, long j11) {
        UP upA06 = A06(j10);
        if (upA06.A01()) {
            return -Math.min(upA06.A02() ? Long.MAX_VALUE : upA06.A01, j11);
        }
        long j12 = j10 + j11;
        long queryEndPosition = upA06.A02 + upA06.A01;
        if (queryEndPosition < j12) {
            TreeSet<UP> treeSet = this.A04;
            if (A06[1].length() != 20) {
                throw new RuntimeException();
            }
            A06[1] = "RgZ5bXDLk5KqdLdfFSHI";
            for (UP up : treeSet.tailSet(upA06, false)) {
                long currentEndPosition = up.A02;
                if (currentEndPosition > queryEndPosition) {
                    break;
                }
                long currentEndPosition2 = up.A02;
                queryEndPosition = Math.max(queryEndPosition, currentEndPosition2 + up.A01);
                if (queryEndPosition >= j12) {
                    break;
                }
            }
        }
        return Math.min(queryEndPosition - j10, j11);
    }

    public final H7 A05() {
        return this.A00;
    }

    public final UP A06(long j10) {
        UP upA01 = UP.A01(this.A03, j10);
        UP upFloor = this.A04.floor(upA01);
        if (upFloor != null && upFloor.A02 + upFloor.A01 > j10) {
            return upFloor;
        }
        TreeSet<UP> treeSet = this.A04;
        String[] strArr = A06;
        if (strArr[2].charAt(22) != strArr[0].charAt(22)) {
            throw new RuntimeException();
        }
        A06[6] = "nd2bgBSeUAsM9albd5et6NmdTACtd3AP";
        UP lookupSpan = treeSet.ceiling(upA01);
        if (lookupSpan == null) {
            return UP.A02(this.A03, j10);
        }
        return UP.A03(this.A03, j10, lookupSpan.A02 - j10);
    }

    public final UP A07(UP up) throws C0648Gv {
        HD.A04(this.A04.remove(up));
        UP upA08 = up.A08(this.A02);
        if (up.A03.renameTo(upA08.A03)) {
            this.A04.add(upA08);
            return upA08;
        }
        throw new C0648Gv(A01(12, 12, ShapeTypes.ACCENT_BORDER_CALLOUT_3) + up.A03 + A01(8, 4, 47) + upA08.A03 + A01(0, 8, 45));
    }

    public final TreeSet<UP> A08() {
        return this.A04;
    }

    public final void A09(UP up) {
        this.A04.add(up);
    }

    public final void A0A(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.A02);
        dataOutputStream.writeUTF(this.A03);
        this.A00.A09(dataOutputStream);
    }

    public final void A0B(boolean z10) {
        this.A01 = z10;
    }

    public final boolean A0C() {
        return this.A04.isEmpty();
    }

    public final boolean A0D() {
        return this.A01;
    }

    public final boolean A0E(H1 h10) {
        if (this.A04.remove(h10)) {
            h10.A03.delete();
            return true;
        }
        return false;
    }

    public final boolean A0F(H9 h10) {
        UR ur = this.A00;
        UR oldMetadata = this.A00;
        this.A00 = oldMetadata.A08(h10);
        UR oldMetadata2 = this.A00;
        return !oldMetadata2.equals(ur);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        H4 h10 = (H4) obj;
        if (this.A02 == h10.A02 && this.A03.equals(h10.A03) && this.A04.equals(h10.A04) && this.A00.equals(h10.A00)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = A03(a.d.API_PRIORITY_OTHER);
        int i10 = result * 31;
        int result2 = this.A04.hashCode();
        return i10 + result2;
    }
}
