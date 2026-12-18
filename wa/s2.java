package wa;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.zzatt;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;
import java.util.concurrent.atomic.AtomicBoolean;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbnc f17778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d4 f17779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oa.s f17780c;
    public final q2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f17781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public oa.b f17782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public oa.f[] f17783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public pa.d f17784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n0 f17785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public oa.t f17786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f17787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotOnlyInitialized
    public final ViewGroup f17788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f17789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public oa.n f17791o;

    public s2(ViewGroup viewGroup, AttributeSet attributeSet, boolean z10) {
        this(viewGroup, attributeSet, z10, null);
    }

    public s2(ViewGroup viewGroup, AttributeSet attributeSet, boolean z10, Object obj) {
        oa.f[] fVarArrA;
        e4 e4Var;
        d4 d4Var = d4.f17655a;
        this.f17778a = new zzbnc();
        this.f17780c = new oa.s();
        this.d = new q2(this);
        this.f17788l = viewGroup;
        this.f17779b = d4Var;
        this.f17785i = null;
        new AtomicBoolean(false);
        this.f17789m = 0;
        if (attributeSet != null) {
            Context context = viewGroup.getContext();
            try {
                TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, a0.b.K);
                String string = typedArrayObtainAttributes.getString(0);
                String string2 = typedArrayObtainAttributes.getString(1);
                boolean z11 = !TextUtils.isEmpty(string);
                boolean z12 = !TextUtils.isEmpty(string2);
                if (z11 && !z12) {
                    fVarArrA = m4.a(string);
                } else {
                    if (z11 || !z12) {
                        typedArrayObtainAttributes.recycle();
                        if (!z11) {
                            throw new IllegalArgumentException("Required XML attribute \"adSize\" was missing.");
                        }
                        throw new IllegalArgumentException("Either XML attribute \"adSize\" or XML attribute \"supportedAdSizes\" should be specified, but not both.");
                    }
                    fVarArrA = m4.a(string2);
                }
                String string3 = typedArrayObtainAttributes.getString(2);
                typedArrayObtainAttributes.recycle();
                if (TextUtils.isEmpty(string3)) {
                    throw new IllegalArgumentException("Required XML attribute \"adUnitId\" was missing.");
                }
                if (!z10 && fVarArrA.length != 1) {
                    throw new IllegalArgumentException("The adSizes XML attribute is only allowed on PublisherAdViews.");
                }
                this.f17783g = fVarArrA;
                this.f17787k = string3;
                if (viewGroup.isInEditMode()) {
                    zzbyt zzbytVar = s.f17771f.f17772a;
                    oa.f fVar = this.f17783g[0];
                    if (fVar.equals(oa.f.f15044p)) {
                        e4Var = new e4("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
                    } else {
                        e4 e4Var2 = new e4(fVar, context);
                        e4Var2.f17667j = false;
                        e4Var = e4Var2;
                    }
                    zzbytVar.zzn(viewGroup, e4Var, "Ads by Google");
                }
            } catch (IllegalArgumentException e4) {
                s.f17771f.f17772a.zzm(viewGroup, new e4(oa.f.f15036h, context), e4.getMessage(), e4.getMessage());
            }
        }
    }

    public static e4 a(Context context, oa.f[] fVarArr, int i10) {
        for (oa.f fVar : fVarArr) {
            if (fVar.equals(oa.f.f15044p)) {
                return new e4("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
            }
        }
        e4 e4Var = new e4(context, fVarArr);
        e4Var.f17667j = i10 == 1;
        return e4Var;
    }

    public final oa.f b() {
        e4 e4VarZzg;
        try {
            n0 n0Var = this.f17785i;
            if (n0Var != null && (e4VarZzg = n0Var.zzg()) != null) {
                return new oa.f(e4VarZzg.f17662e, e4VarZzg.f17660b, e4VarZzg.f17659a);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        oa.f[] fVarArr = this.f17783g;
        if (fVarArr != null) {
            return fVarArr[0];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb A[Catch: RemoteException -> 0x00d5, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x00d5, blocks: (B:26:0x009a, B:28:0x00a0, B:30:0x00ae, B:32:0x00c0, B:33:0x00cb), top: B:48:0x009a, outer: #0 }] */
    public final void c(o2 o2Var) {
        try {
            n0 n0Var = this.f17785i;
            ViewGroup viewGroup = this.f17788l;
            if (n0Var == null) {
                if (this.f17783g == null || this.f17787k == null) {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
                Context context = viewGroup.getContext();
                e4 e4VarA = a(context, this.f17783g, this.f17789m);
                int i10 = 0;
                n0 n0Var2 = (n0) ("search_v2".equals(e4VarA.f17659a) ? new i(s.f17771f.f17773b, context, e4VarA, this.f17787k).d(context, false) : new g(s.f17771f.f17773b, context, e4VarA, this.f17787k, this.f17778a).d(context, false));
                this.f17785i = n0Var2;
                n0Var2.zzD(new v3(this.d));
                a aVar = this.f17781e;
                if (aVar != null) {
                    this.f17785i.zzC(new t(aVar));
                }
                pa.d dVar = this.f17784h;
                if (dVar != null) {
                    this.f17785i.zzG(new zzatt(dVar));
                }
                oa.t tVar = this.f17786j;
                if (tVar != null) {
                    this.f17785i.zzU(new t3(tVar));
                }
                this.f17785i.zzP(new n3(this.f17791o));
                this.f17785i.zzN(this.f17790n);
                n0 n0Var3 = this.f17785i;
                if (n0Var3 != null) {
                    try {
                        sb.a aVarZzn = n0Var3.zzn();
                        if (aVarZzn != null) {
                            if (((Boolean) zzbci.zzf.zze()).booleanValue()) {
                                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                                    zzbyt.zza.post(new p2(i10, this, aVarZzn));
                                } else {
                                    viewGroup.addView((View) sb.b.I(aVarZzn));
                                }
                            } else {
                                viewGroup.addView((View) sb.b.I(aVarZzn));
                            }
                        }
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                    }
                }
            }
            n0 n0Var4 = this.f17785i;
            n0Var4.getClass();
            d4 d4Var = this.f17779b;
            Context context2 = viewGroup.getContext();
            d4Var.getClass();
            n0Var4.zzaa(d4.a(context2, o2Var));
        } catch (RemoteException e10) {
            zzbza.zzl("#007 Could not call remote method.", e10);
        }
    }

    public final void d(oa.f... fVarArr) {
        ViewGroup viewGroup = this.f17788l;
        this.f17783g = fVarArr;
        try {
            n0 n0Var = this.f17785i;
            if (n0Var != null) {
                n0Var.zzF(a(viewGroup.getContext(), this.f17783g, this.f17789m));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        viewGroup.requestLayout();
    }
}
