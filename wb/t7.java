package wb;

import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzov;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class t7 extends s7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzet f18336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f18337h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(b bVar, String str, int i10, zzet zzetVar) {
        super(str, i10);
        this.f18337h = bVar;
        this.f18336g = zzetVar;
    }

    @Override // wb.s7
    public final int a() {
        return this.f18336g.zza();
    }

    @Override // wb.s7
    public final boolean b() {
        return false;
    }

    @Override // wb.s7
    public final boolean c() {
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean g(Long l10, Long l11, zzgm zzgmVar, boolean z10) {
        i3 i3Var;
        String strF;
        String str;
        zzov.zzc();
        b bVar = this.f18337h;
        boolean zK = bVar.f18367a.f18129g.k(this.f18315a, w2.W);
        zzet zzetVar = this.f18336g;
        boolean zZzg = zzetVar.zzg();
        boolean zZzh = zzetVar.zzh();
        boolean zZzi = zzetVar.zzi();
        boolean z11 = zZzg || zZzh || zZzi;
        Boolean boolE = null;
        boolF = null;
        boolE = null;
        Boolean boolF = null;
        l4 l4Var = bVar.f18367a;
        if (z10 && !z11) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18043n.c(Integer.valueOf(this.f18316b), "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null);
            return true;
        }
        zzem zzemVarZzb = zzetVar.zzb();
        boolean zZzg2 = zzemVarZzb.zzg();
        try {
            if (zzgmVar.zzr()) {
                if (zzemVarZzb.zzi()) {
                    boolE = s7.d(new BigDecimal(zzgmVar.zzb()), zzemVarZzb.zzc(), 0.0d);
                    boolF = s7.f(boolE, zZzg2);
                } else {
                    i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    strF = l4Var.f18135m.f(zzgmVar.zzf());
                    str = "No number filter for long property. property";
                    i3Var.f18038i.b(strF, str);
                }
            } else if (!zzgmVar.zzq()) {
                if (zzgmVar.zzt()) {
                    if (zzemVarZzb.zzk()) {
                        String strZzg = zzgmVar.zzg();
                        zzey zzeyVarZzd = zzemVarZzb.zzd();
                        i3 i3Var3 = l4Var.f18131i;
                        l4.g(i3Var3);
                        boolE = s7.e(strZzg, zzeyVarZzd, i3Var3);
                    } else if (!zzemVarZzb.zzi()) {
                        i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        strF = l4Var.f18135m.f(zzgmVar.zzf());
                        str = "No string or number filter defined. property";
                    } else if (f7.D(zzgmVar.zzg())) {
                        String strZzg2 = zzgmVar.zzg();
                        zzer zzerVarZzc = zzemVarZzb.zzc();
                        if (f7.D(strZzg2)) {
                            boolE = s7.d(new BigDecimal(strZzg2), zzerVarZzc, 0.0d);
                        }
                    } else {
                        i3 i3Var4 = l4Var.f18131i;
                        l4.g(i3Var4);
                        i3Var4.f18038i.c(l4Var.f18135m.f(zzgmVar.zzf()), "Invalid user property value for Numeric number filter. property, value", zzgmVar.zzg());
                    }
                    boolF = s7.f(boolE, zZzg2);
                } else {
                    i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    strF = l4Var.f18135m.f(zzgmVar.zzf());
                    str = "User property has no value, property";
                }
                i3Var.f18038i.b(strF, str);
            } else if (zzemVarZzb.zzi()) {
                double dZza = zzgmVar.zza();
                boolE = s7.d(new BigDecimal(dZza), zzemVarZzb.zzc(), Math.ulp(dZza));
                boolF = s7.f(boolE, zZzg2);
            } else {
                i3Var = l4Var.f18131i;
                l4.g(i3Var);
                strF = l4Var.f18135m.f(zzgmVar.zzf());
                str = "No number filter for double property. property";
                i3Var.f18038i.b(strF, str);
            }
        } catch (NumberFormatException unused) {
        }
        i3 i3Var5 = l4Var.f18131i;
        l4.g(i3Var5);
        i3Var5.f18043n.b(boolF == null ? "null" : boolF, "Property filter result");
        if (boolF == null) {
            return false;
        }
        this.f18317c = Boolean.TRUE;
        if (zZzi && !boolF.booleanValue()) {
            return true;
        }
        if (!z10 || zzetVar.zzg()) {
            this.d = boolF;
        }
        if (boolF.booleanValue() && z11 && zzgmVar.zzs()) {
            long jZzc = zzgmVar.zzc();
            if (l10 != null) {
                jZzc = l10.longValue();
            }
            if (zK && zzetVar.zzg() && !zzetVar.zzh() && l11 != null) {
                jZzc = l11.longValue();
            }
            if (zzetVar.zzh()) {
                this.f18319f = Long.valueOf(jZzc);
            } else {
                this.f18318e = Long.valueOf(jZzc);
            }
        }
        return true;
    }
}
