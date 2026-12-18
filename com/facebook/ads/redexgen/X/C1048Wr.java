package com.facebook.ads.redexgen.X;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1048Wr implements InterfaceC04709d, DC, AM, IG, InterfaceC0586Eh, GR, B3 {
    public static String[] A05 = {"3ui7943oJKQ0earBMheCpqpPzXrDt0u1", "Y87VavrouiKi9z", "P6cMiRGLac5hfjC0tRGIGRLUUUjxE7XX", "Gp12Iojej9PCs1Iei8EmhswJ2d7MPPra", "iPLJe15l61uvnh9YTjVALhylcUuC36cq", "JkCpp1uc3ZLfv8H0X3nexU5u26UQU15j", "bG94g9DZx4SnKjROolD8g6Osz0P9GRGH", "l5hRkIxgm3MuCDpPoC4K2VrrhVSesDup"};
    public InterfaceC04759i A00;
    public final HG A03;
    public final CopyOnWriteArraySet<InterfaceC04919z> A04 = new CopyOnWriteArraySet<>();
    public final C04889w A02 = new C04889w();
    public final C04859t A01 = new C04859t();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.ads.redexgen.X.9y] */
    private final C04909y A04(final int i10, @Nullable final ER er) {
        final long jA00;
        HD.A01(this.A00);
        final long jA5B = this.A03.A5B();
        final AbstractC04869u abstractC04869uA6N = this.A00.A6N();
        if (i10 != this.A00.A6O()) {
            jA00 = (i10 >= abstractC04869uA6N.A01() || (er != null && er.A01())) ? 0L : abstractC04869uA6N.A0B(i10, this.A01).A00();
        } else if (er == null || !er.A01()) {
            jA00 = this.A00.A6G();
        } else {
            jA00 = (this.A00.A6I() == er.A00 && this.A00.A6J() == er.A01) ? this.A00.A6L() : 0L;
        }
        final long jA5v = this.A00.A5v() - this.A00.A6G();
        final long jA6L = this.A00.A6L();
        return new Object(jA5B, abstractC04869uA6N, i10, er, jA00, jA6L, jA5v) { // from class: com.facebook.ads.redexgen.X.9y
            public final int A00;
            public final long A01;
            public final long A02;
            public final long A03;
            public final long A04;
            public final AbstractC04869u A05;

            @Nullable
            public final ER A06;

            {
                this.A03 = jA5B;
                this.A05 = abstractC04869uA6N;
                this.A00 = i10;
                this.A06 = er;
                this.A02 = jA00;
                this.A01 = jA6L;
                this.A04 = jA5v;
            }
        };
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.GR
    public final void AAN(int i10, long j10, long j11) {
        A01();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public C1048Wr(@Nullable InterfaceC04759i interfaceC04759i, HG hg2) {
        this.A00 = interfaceC04759i;
        this.A03 = (HG) HD.A01(hg2);
    }

    private C04909y A00() {
        return A05(this.A02.A03());
    }

    private C04909y A01() {
        return A05(this.A02.A04());
    }

    private C04909y A02() {
        return A05(this.A02.A05());
    }

    private C04909y A03() {
        return A05(this.A02.A06());
    }

    private C04909y A05(@Nullable C04899x c04899x) {
        if (c04899x == null) {
            Object objA01 = HD.A01(this.A00);
            String[] strArr = A05;
            if (strArr[5].charAt(24) != strArr[3].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "It2FvVQ6GuD0QkNXfVFrE8OCooaDSMpJ";
            strArr2[2] = "a2HOGJm5UwCLA4g7R7QNf278R1ClTDAB";
            int iA6O = ((InterfaceC04759i) objA01).A6O();
            return A04(iA6O, this.A02.A07(iA6O));
        }
        return A04(c04899x.A00, c04899x.A01);
    }

    public final void A06() {
        if (!this.A02.A0F()) {
            C04909y c04909yA02 = A02();
            C04889w c04889w = this.A02;
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "qsPEDs7YPcMFbl4XVvGjNAFSUVJ30e5d";
            strArr[2] = "wNEtz3pAWSMGqURdz3XYnwNQJEjBbTAW";
            c04889w.A09();
            Iterator<InterfaceC04919z> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(c04909yA02);
            }
        }
    }

    public final void A07() {
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList<>(this.A02.A05);
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> it = activeMediaPeriods.iterator();
        while (it.hasNext()) {
            C04899x c04899x = (C04899x) it.next();
            ABi(c04899x.A00, c04899x.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAG(String str, long j10, long j11) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(c04909yA03, 1, str, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAH(C0507Ap c0507Ap) {
        C04909y c04909yA00 = A00();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c04909yA00, 1, c0507Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAI(C0507Ap c0507Ap) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c04909yA02, 1, c0507Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAJ(Format format) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c04909yA03, 1, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAK(int i10) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(c04909yA03, i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAL(int i10, long j10, long j11) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(c04909yA03, i10, j10, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void AAm(int i10, @Nullable ER er, C0585Eg c0585Eg) {
        C04909y c04909yA04 = A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            A05[7] = "A4QXCUmAUOBVX64TvaZ46B5z8oAUnNZh";
            if (zHasNext) {
                it.next().onDownstreamFormatChanged(c04909yA04, c0585Eg);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAn() {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(c04909yA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAo() {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "H8nHlV26gM4XBGJAm7WOVvtwu96ZUK2X";
            strArr[2] = "PAYN32B5Yp2dRtm6BiBsWpdjvopWw5ut";
            if (zHasNext) {
                it.next().onDrmKeysRemoved(c04909yA03);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAp() {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(c04909yA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAq(Exception exc) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(c04909yA03, exc);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AAr(int i10, long j10) {
        C04909y c04909yA00 = A00();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(c04909yA00, i10, j10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABR(int i10, @Nullable ER er, C0584Ef c0584Ef, C0585Eg c0585Eg) {
        A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABT(int i10, @Nullable ER er, C0584Ef c0584Ef, C0585Eg c0585Eg) {
        A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "U0y5Da5mII5YR5LLA1Yw3vUoz2XQzjRa";
            strArr[6] = "AsACfu1w80VTJMOzwO3g8Y2nz7gc0iIE";
            if (!zHasNext) {
                return;
            } else {
                it.next();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABW(int i10, @Nullable ER er, C0584Ef c0584Ef, C0585Eg c0585Eg, IOException iOException, boolean z10) {
        C04909y c04909yA04 = A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(c04909yA04, c0584Ef, c0585Eg, iOException, z10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABY(int i10, @Nullable ER er, C0584Ef c0584Ef, C0585Eg c0585Eg) {
        A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void ABa(boolean z10) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(c04909yA02, z10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABh(int i10, ER er) {
        this.A02.A0B(i10, er);
        C04909y c04909yA04 = A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(c04909yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ABi(int i10, ER er) {
        this.A02.A0C(i10, er);
        C04909y c04909yA04 = A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodReleased(c04909yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.DC
    public final void ABl(Metadata metadata) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(c04909yA02, metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void AC1(C04679a c04679a) {
        C04909y c04909yA02 = A02();
        for (InterfaceC04919z interfaceC04919z : this.A04) {
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[5] = "tyr0dpEvlbVKV2bQNXg9NMaK2xy6BoSW";
            strArr[3] = "0QT1knH3BDrt7WSXrhNoOdrd2qYVbD8e";
            interfaceC04919z.onPlaybackParametersChanged(c04909yA02, c04679a);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void AC3(C9F c9f) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(c04909yA02, c9f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void AC5(boolean z10, int i10) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[0].charAt(24) != strArr[6].charAt(24)) {
                throw new RuntimeException();
            }
            A05[1] = "LXJ0q";
            if (!zHasNext) {
                return;
            }
            InterfaceC04919z next = it.next();
            String[] strArr2 = A05;
            if (strArr2[4].charAt(29) != strArr2[2].charAt(29)) {
                String[] strArr3 = A05;
                strArr3[5] = "X7wD26nry5cKRUDoaHEW6GIg2BkBQsxF";
                strArr3[3] = "mBKm4QAdZAalWFRu5fZgU4pH2nbenvRU";
                next.onPlayerStateChanged(c04909yA02, z10, i10);
            } else {
                String[] strArr4 = A05;
                strArr4[5] = "Z6EwV7KsnuzYN7ajnraaFM2k28xO4kcl";
                strArr4[3] = "L2gfOX15V0Xhx6fkmzEhPGDX2RpQhPed";
                next.onPlayerStateChanged(c04909yA02, z10, i10);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void AC7(int i10) {
        this.A02.A0A(i10);
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(c04909yA02, i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Eh
    public final void ACH(int i10, ER er) {
        this.A02.A0D(i10, er);
        C04909y c04909yA04 = A04(i10, er);
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(c04909yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACL(Surface surface) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(c04909yA03, surface);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void ACW() {
        if (this.A02.A0F()) {
            this.A02.A08();
            C04909y c04909yA02 = A02();
            Iterator<InterfaceC04919z> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(c04909yA02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void ACl(AbstractC04869u abstractC04869u, @Nullable Object obj, int i10) {
        this.A02.A0E(abstractC04869u);
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(c04909yA02, i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04709d
    public final void ACn(TrackGroupArray trackGroupArray, GK gk) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(c04909yA02, trackGroupArray, gk);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACw(String str, long j10, long j11) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(c04909yA03, 2, str, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACx(C0507Ap c0507Ap) {
        C04909y c04909yA00 = A00();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c04909yA00, 2, c0507Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACy(C0507Ap c0507Ap) {
        C04909y c04909yA02 = A02();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c04909yA02, 2, c0507Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD3(Format format) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c04909yA03, 2, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD9(int i10, int i11, int i12, float f10) {
        C04909y c04909yA03 = A03();
        Iterator<InterfaceC04919z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(c04909yA03, i10, i11, i12, f10);
        }
    }
}
