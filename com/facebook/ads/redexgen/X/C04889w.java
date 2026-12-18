package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04889w {
    public static String[] A06 = {"rmgpPCWB7BYHQ3azE8yCiRChgWLX4K1O", "ESYL8WQp59BjyyK9DI9xkUBJ1yOk4QLd", "YweXfGig2PVNilG2mJZlv3ovQAOkP8UY", "CAftEyLXQvcAYYqOnK17yfwScyM6Y9GQ", "5ZUx", "CHSAxwc6W9B6bhcUywJKjVUar2kzl0Sb", "G9dVYOs473", "8VVZpCzafohaQpJb3SOOvVZNRfYg5osa"};
    public C04899x A01;
    public C04899x A02;
    public boolean A03;
    public final ArrayList<C04899x> A05 = new ArrayList<>();
    public final C04849s A04 = new C04849s();
    public AbstractC04869u A00 = AbstractC04869u.A01;

    private C04899x A00(C04899x c04899x, AbstractC04869u abstractC04869u) {
        if (abstractC04869u.A0E() || this.A00.A0E()) {
            return c04899x;
        }
        AbstractC04869u abstractC04869u2 = this.A00;
        int i10 = c04899x.A01.A02;
        if (A06[5].charAt(2) == 'm') {
            throw new RuntimeException();
        }
        A06[3] = "6Z7kXvoTE0GMRlV8X7ahHWF28Ir1JA8U";
        Object uid = abstractC04869u2.A0A(i10, this.A04, true).A03;
        int newPeriodIndex = abstractC04869u.A04(uid);
        if (newPeriodIndex == -1) {
            return c04899x;
        }
        int newWindowIndex = abstractC04869u.A09(newPeriodIndex, this.A04).A00;
        return new C04899x(newWindowIndex, c04899x.A01.A00(newPeriodIndex));
    }

    private void A02() {
        if (!this.A05.isEmpty()) {
            this.A01 = this.A05.get(0);
        }
    }

    @Nullable
    public final C04899x A03() {
        return this.A01;
    }

    @Nullable
    public final C04899x A04() {
        if (this.A05.isEmpty()) {
            return null;
        }
        ArrayList<C04899x> arrayList = this.A05;
        int size = arrayList.size() - 1;
        if (A06[3].charAt(28) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "IuVtQJyFuB";
        strArr[7] = "VEjGs0KHAo6Qkjlg0Fq6YAYYmbb9RMII";
        return arrayList.get(size);
    }

    @Nullable
    public final C04899x A05() {
        if (this.A05.isEmpty() || this.A00.A0E() || this.A03) {
            return null;
        }
        return this.A05.get(0);
    }

    @Nullable
    public final C04899x A06() {
        return this.A02;
    }

    @Nullable
    public final ER A07(int i10) {
        ER er = null;
        AbstractC04869u abstractC04869u = this.A00;
        if (abstractC04869u != null) {
            int iA00 = abstractC04869u.A00();
            for (int periodIndex = 0; periodIndex < this.A05.size(); periodIndex++) {
                C04899x mediaPeriod = this.A05.get(periodIndex);
                ER match = mediaPeriod.A01;
                int i11 = match.A02;
                if (i11 < iA00 && this.A00.A09(i11, this.A04).A00 == i10) {
                    if (er != null) {
                        return null;
                    }
                    er = mediaPeriod.A01;
                }
            }
        }
        return er;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int i10) {
        A02();
    }

    public final void A0B(int i10, ER er) {
        this.A05.add(new C04899x(i10, er));
        if (this.A05.size() == 1 && !this.A00.A0E()) {
            A02();
        }
    }

    public final void A0C(int i10, ER er) {
        C04899x mediaPeriod;
        C04899x c04899x = new C04899x(i10, er);
        this.A05.remove(c04899x);
        C04899x mediaPeriod2 = this.A02;
        if (c04899x.equals(mediaPeriod2)) {
            if (this.A05.isEmpty()) {
                mediaPeriod = null;
            } else {
                C04899x mediaPeriod3 = this.A05.get(0);
                mediaPeriod = mediaPeriod3;
            }
            this.A02 = mediaPeriod;
        }
    }

    public final void A0D(int i10, ER er) {
        this.A02 = new C04899x(i10, er);
    }

    public final void A0E(AbstractC04869u abstractC04869u) {
        for (int i10 = 0; i10 < i; i10++) {
            ArrayList<C04899x> arrayList = this.A05;
            arrayList.set(i10, A00(arrayList.get(i10), abstractC04869u));
        }
        C04899x c04899x = this.A02;
        if (c04899x != null) {
            this.A02 = A00(c04899x, abstractC04869u);
        }
        this.A00 = abstractC04869u;
        A02();
    }

    public final boolean A0F() {
        return this.A03;
    }
}
