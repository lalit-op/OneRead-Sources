package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1155aN implements InterfaceC02560i {
    public final /* synthetic */ C1059Xc A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C1155aN(JSONObject jSONObject, C1059Xc c1059Xc, String str) {
        this.A02 = jSONObject;
        this.A00 = c1059Xc;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    public final String A6B() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final Collection<String> A6U() {
        return C02570j.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final EnumC02550h A6w() {
        return C02570j.A00(this.A02);
    }
}
