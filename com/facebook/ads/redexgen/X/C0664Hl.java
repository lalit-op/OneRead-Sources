package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0664Hl implements Comparator<C0665Hm> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0665Hm c0665Hm, C0665Hm c0665Hm2) {
        if (c0665Hm.A00 < c0665Hm2.A00) {
            return -1;
        }
        return c0665Hm2.A00 < c0665Hm.A00 ? 1 : 0;
    }
}
