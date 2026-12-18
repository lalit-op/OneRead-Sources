package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l4 f18499a;

    public z3(d7 d7Var) {
        this.f18499a = d7Var.f17936l;
    }

    public final boolean a() {
        l4 l4Var = this.f18499a;
        try {
            rb.b bVarA = rb.c.a(l4Var.f18124a);
            if (bVarA != null) {
                return bVarA.b(128, "com.android.vending").versionCode >= 80837300;
            }
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18043n.b(e4, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
