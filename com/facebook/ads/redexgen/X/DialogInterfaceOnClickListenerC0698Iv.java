package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC0698Iv implements DialogInterface.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0973Tr A00;

    public DialogInterfaceOnClickListenerC0698Iv(ViewOnClickListenerC0973Tr viewOnClickListenerC0973Tr) {
        this.A00 = viewOnClickListenerC0973Tr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        if (this.A00.A01.A0a == null) {
            return;
        }
        this.A00.A01.A0a.A0P(this.A00.A01());
    }
}
