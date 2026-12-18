package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.NavigableSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC0650Gx {
    void A3Q(String str, H9 h10) throws C0648Gv;

    void A47(File file) throws C0648Gv;

    long A5y();

    long A5z(String str, long j10, long j11);

    @NonNull
    NavigableSet<H1> A60(String str);

    long A6E(String str);

    H7 A6F(String str);

    void AE8(H1 h10);

    void AEF(H1 h10) throws C0648Gv;

    void AEs(String str, long j10) throws C0648Gv;

    File AFN(String str, long j10, long j11) throws C0648Gv;

    H1 AFP(String str, long j10) throws InterruptedException, C0648Gv;

    @Nullable
    H1 AFQ(String str, long j10) throws C0648Gv;
}
