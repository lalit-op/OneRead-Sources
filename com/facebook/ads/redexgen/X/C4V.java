package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4V {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public C4T A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{Field.DOCPROPERTY, Field.ADVANCE, 123, Field.ADVANCE, Field.FORMDROPDOWN, Field.CONTROL, Field.HTMLCONTROL, 78, Field.FORMDROPDOWN, Field.DOCPROPERTY, Field.ADVANCE, Field.TOA, 124, Field.FORMDROPDOWN, Field.ADVANCE, Field.FORMDROPDOWN, Field.TOA, 82, Field.SHAPE, Field.GREETINGLINE};
    }

    public abstract boolean A0E(@NonNull AbstractC03654r abstractC03654r, @Nullable C4U c4u, @NonNull C4U c4u2);

    public abstract boolean A0F(@NonNull AbstractC03654r abstractC03654r, @NonNull C4U c4u, @Nullable C4U c4u2);

    public abstract boolean A0G(@NonNull AbstractC03654r abstractC03654r, @NonNull C4U c4u, @NonNull C4U c4u2);

    public abstract boolean A0H(@NonNull AbstractC03654r abstractC03654r, @NonNull AbstractC03654r abstractC03654r2, @NonNull C4U c4u, @NonNull C4U c4u2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC03654r abstractC03654r);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC03654r abstractC03654r) {
        int i10 = abstractC03654r.A0C & 14;
        if (abstractC03654r.A0b()) {
            return 4;
        }
        int flags = i10 & 4;
        if (flags == 0) {
            int iA0J = abstractC03654r.A0J();
            int iA0G = abstractC03654r.A0G();
            String[] strArr = A07;
            String str = strArr[3];
            String str2 = strArr[1];
            int oldPos = str.length();
            int flags2 = str2.length();
            if (oldPos == flags2) {
                throw new RuntimeException();
            }
            A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
            if (iA0J != -1 && iA0G != -1 && iA0J != iA0G) {
                return i10 | 2048;
            }
            return i10;
        }
        return i10;
    }

    private final C4U A01() {
        return new C4U();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    @NonNull
    public final C4U A08(@NonNull C03624o c03624o, @NonNull AbstractC03654r abstractC03654r) {
        return A01().A01(abstractC03654r);
    }

    @NonNull
    public final C4U A09(@NonNull C03624o c03624o, @NonNull AbstractC03654r abstractC03654r, int i10, @NonNull List<Object> payloads) {
        return A01().A01(abstractC03654r);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0B(C4T c4t) {
        this.A04 = c4t;
    }

    public final void A0C(AbstractC03654r abstractC03654r) {
        C4T c4t = this.A04;
        if (c4t != null) {
            c4t.AAB(abstractC03654r);
        }
    }

    public boolean A0D(@NonNull AbstractC03654r abstractC03654r) {
        return true;
    }

    public boolean A0M(@NonNull AbstractC03654r abstractC03654r, @NonNull List<Object> payloads) {
        return A0D(abstractC03654r);
    }
}
