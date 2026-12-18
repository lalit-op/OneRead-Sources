package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class SF extends AbstractC0810Ni {
    public static byte[] A00;
    public static String[] A01 = {"tJRtfPKHoy7gQ0Hrrag4OkVDHQvHpM6e", "ntrk62ddU7J9c8B2GtO4dhepCrAVPpDV", "iQ54QNqjdD5kyZO2OLG", "4R7BJQoUCBFINf313UyvxR7fWPUp11Dk", "Ad2P", "mQFjJcGEaXO3GAoxmnr0yBCCZwtlhd6p", "65xONPI2i6gPpcf6kW2ve41HMoO1k057", "z69fhWo2iasYfVs3h6jnYZwontL4UpVs"};

    public static String A0C(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 94);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A00 = new byte[]{43, Field.DDEAUTO, Field.DDEAUTO, Field.GLOSSARY, Field.USERADDRESS, 43, Field.MACROBUTTON, Field.AUTONUM, 61};
    }

    public abstract void A0g();

    public abstract void A0h();

    public abstract void A0i();

    public abstract boolean A0j();

    public abstract boolean A0k();

    static {
        A0D();
    }

    public SF(C0814Nm c0814Nm, boolean z10) {
        super(c0814Nm, z10);
        if (IK.A0y(c0814Nm.A05())) {
            if (c0814Nm.A08() != null) {
                c0814Nm.A08().setCTAClickListener(getCtaButton());
            }
            getTitleDescContainer().setCTAClickListener(getCtaButton());
        }
    }

    public final void A0f() {
        if (IK.A0y(this.A06.A05()) && this.A06.A08() != null) {
            this.A06.A08().setCTAClickListener(getCtaButton());
        }
    }

    public void setAdDetailsClickListener(@Nullable ND nd2) {
        if (IK.A0y(this.A06.A05()) && nd2 != null) {
            ViewOnClickListenerC0931Sa ctaButton = getCtaButton();
            if (A01[1].charAt(21) != 'h') {
                throw new RuntimeException();
            }
            A01[3] = "am5A0dIgunRuJRLaM18rzwVTPisxqXDR";
            nd2.setOnClickListener(C0808Ng.A03(ctaButton, A0C(0, 9, 108)));
        }
    }

    public void setupNativeCtaExtension(C0840On c0840On) {
    }
}
