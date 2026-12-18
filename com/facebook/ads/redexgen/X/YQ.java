package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class YQ extends C4V {
    public static String[] A01 = {"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    public boolean A00 = true;

    public abstract boolean A0R(AbstractC03654r abstractC03654r);

    public abstract boolean A0S(AbstractC03654r abstractC03654r);

    public abstract boolean A0T(AbstractC03654r abstractC03654r, int i10, int i11, int i12, int i13);

    public abstract boolean A0U(AbstractC03654r abstractC03654r, AbstractC03654r abstractC03654r2, int i10, int i11, int i12, int i13);

    @Override // com.facebook.ads.redexgen.X.C4V
    public final boolean A0D(@NonNull AbstractC03654r abstractC03654r) {
        return !this.A00 || abstractC03654r.A0b();
    }

    @Override // com.facebook.ads.redexgen.X.C4V
    public final boolean A0E(@NonNull AbstractC03654r abstractC03654r, @Nullable C4U c4u, @NonNull C4U c4u2) {
        if (c4u != null && (c4u.A01 != c4u2.A01 || c4u.A03 != c4u2.A03)) {
            return A0T(abstractC03654r, c4u.A01, c4u.A03, c4u2.A01, c4u2.A03);
        }
        return A0R(abstractC03654r);
    }

    @Override // com.facebook.ads.redexgen.X.C4V
    public final boolean A0F(@NonNull AbstractC03654r abstractC03654r, @NonNull C4U c4u, @Nullable C4U c4u2) {
        int i10 = c4u.A01;
        int i11 = c4u.A03;
        View view = abstractC03654r.A0H;
        int oldLeft = c4u2 == null ? view.getLeft() : c4u2.A01;
        int oldTop = c4u2 == null ? view.getTop() : c4u2.A03;
        if (!abstractC03654r.A0c() && (i10 != oldLeft || i11 != oldTop)) {
            view.layout(oldLeft, oldTop, view.getWidth() + oldLeft, view.getHeight() + oldTop);
            return A0T(abstractC03654r, i10, i11, oldLeft, oldTop);
        }
        return A0S(abstractC03654r);
    }

    @Override // com.facebook.ads.redexgen.X.C4V
    public final boolean A0G(@NonNull AbstractC03654r abstractC03654r, @NonNull C4U c4u, @NonNull C4U c4u2) {
        if (c4u.A01 != c4u2.A01 || c4u.A03 != c4u2.A03) {
            return A0T(abstractC03654r, c4u.A01, c4u.A03, c4u2.A01, c4u2.A03);
        }
        A0O(abstractC03654r);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C4V
    public final boolean A0H(@NonNull AbstractC03654r abstractC03654r, @NonNull AbstractC03654r abstractC03654r2, @NonNull C4U c4u, @NonNull C4U c4u2) {
        int fromTop;
        int toLeft;
        int i10 = c4u.A01;
        int fromLeft = c4u.A03;
        if (abstractC03654r2.A0h()) {
            fromTop = c4u.A01;
            toLeft = c4u.A03;
        } else {
            fromTop = c4u2.A01;
            toLeft = c4u2.A03;
        }
        int toTop = A01[1].length();
        if (toTop != 14) {
            throw new RuntimeException();
        }
        A01[1] = "7F8ns227Orjao7";
        return A0U(abstractC03654r, abstractC03654r2, i10, fromLeft, fromTop, toLeft);
    }

    public final void A0N(AbstractC03654r abstractC03654r) {
        A0C(abstractC03654r);
    }

    public final void A0O(AbstractC03654r abstractC03654r) {
        A0C(abstractC03654r);
    }

    public final void A0P(AbstractC03654r abstractC03654r) {
        A0C(abstractC03654r);
    }

    public final void A0Q(AbstractC03654r abstractC03654r, boolean z10) {
        A0C(abstractC03654r);
    }
}
