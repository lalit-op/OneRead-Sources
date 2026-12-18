package oa;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import wa.n2;
import wa.o2;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o2 f15034a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n2 f15035a;

        public a() {
            n2 n2Var = new n2();
            this.f15035a = n2Var;
            n2Var.d.add("B3EEABB8EE11C2BE770B684D95219ECB");
        }

        public final void a(Bundle bundle) {
            n2 n2Var = this.f15035a;
            n2Var.getClass();
            n2Var.f17718b.putBundle(AdMobAdapter.class.getName(), bundle);
            if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
                n2Var.d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
            }
        }
    }

    public e(a aVar) {
        this.f15034a = new o2(aVar.f15035a);
    }
}
