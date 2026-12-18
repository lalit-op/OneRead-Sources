package ya;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzdsb;
import com.google.android.gms.internal.ads.zzdsf;
import com.google.android.gms.internal.ads.zzfkr;
import com.google.android.gms.internal.ads.zzfuu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import wa.k3;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzdsf f19193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19194c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f19195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19196f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PointF f19199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PointF f19200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final zzfkr f19201k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19197g = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f19202l = new e(this, 1);

    public o(Context context) {
        this.f19192a = context;
        this.f19198h = ViewConfiguration.get(context).getScaledTouchSlop();
        va.q qVar = va.q.B;
        qVar.f17174r.a();
        this.f19201k = qVar.f17174r.f19171b;
        this.f19193b = qVar.f17169m.f19219g;
    }

    public static final int e(ArrayList arrayList, String str, boolean z10) {
        if (!z10) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f19197g = 0;
            this.f19199i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i10 = this.f19197g;
        if (i10 == -1) {
            return;
        }
        zzfkr zzfkrVar = this.f19201k;
        e eVar = this.f19202l;
        if (i10 == 0) {
            if (actionMasked == 5) {
                this.f19197g = 5;
                this.f19200j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                zzfkrVar.postDelayed(eVar, ((Long) wa.u.d.f17802c.zzb(zzbar.zzek)).longValue());
                return;
            }
            return;
        }
        if (i10 == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z10 = false;
                for (int i11 = 0; i11 < historySize; i11++) {
                    z10 |= !d(motionEvent.getHistoricalX(0, i11), motionEvent.getHistoricalY(0, i11), motionEvent.getHistoricalX(1, i11), motionEvent.getHistoricalY(1, i11));
                }
                if (d(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z10) {
                    return;
                }
            }
            this.f19197g = -1;
            zzfkrVar.removeCallbacks(eVar);
        }
    }

    public final void b() {
        String str;
        Context context = this.f19192a;
        try {
            if (!(context instanceof Activity)) {
                zzbza.zzi("Can not create dialog without Activity Context");
                return;
            }
            va.q qVar = va.q.B;
            s sVar = qVar.f17169m;
            synchronized (sVar.f19214a) {
                str = sVar.f19216c;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = true != qVar.f17169m.h() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int iE = e(arrayList, "Ad information", true);
            final int iE2 = e(arrayList, str2, true);
            final int iE3 = e(arrayList, str3, true);
            boolean zBooleanValue = ((Boolean) wa.u.d.f17802c.zzb(zzbar.zziu)).booleanValue();
            final int iE4 = e(arrayList, "Open ad inspector", zBooleanValue);
            final int iE5 = e(arrayList, "Ad inspector settings", zBooleanValue);
            AlertDialog.Builder builderF = h1.f(context);
            builderF.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: ya.m
                /* JADX WARN: Code duplicated, block: B:16:0x007a  */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    final zzfuu zzfuuVar;
                    Runnable fVar;
                    final String strTrim;
                    final o oVar = this.f19181a;
                    oVar.getClass();
                    if (i10 != iE) {
                        final int i11 = 1;
                        if (i10 == iE2) {
                            zzbza.zze("Debug mode [Creative Preview] selected.");
                            zzfuuVar = zzbzn.zza;
                            fVar = new k3(oVar, i11);
                        } else {
                            final int i12 = 0;
                            if (i10 == iE3) {
                                zzbza.zze("Debug mode [Troubleshooting] selected.");
                                zzfuuVar = zzbzn.zza;
                                fVar = new f(oVar, i12);
                            } else {
                                int i13 = iE4;
                                zzdsf zzdsfVar = oVar.f19193b;
                                if (i10 == i13) {
                                    zzfuuVar = zzbzn.zze;
                                    zzfuu zzfuuVar2 = zzbzn.zza;
                                    if (!zzdsfVar.zzo()) {
                                        zzfuuVar2.execute(new Runnable() { // from class: ya.h
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i14 = i11;
                                                zzfuu zzfuuVar3 = zzfuuVar;
                                                int i15 = 0;
                                                o oVar2 = oVar;
                                                switch (i14) {
                                                    case 0:
                                                        oVar2.getClass();
                                                        va.q qVar2 = va.q.B;
                                                        s sVar2 = qVar2.f17169m;
                                                        String str4 = oVar2.d;
                                                        String str5 = oVar2.f19195e;
                                                        Context context2 = oVar2.f19192a;
                                                        if (!sVar2.f(context2, str4, str5)) {
                                                            qVar2.f17169m.b(context2, oVar2.d, oVar2.f19195e);
                                                        } else {
                                                            zzfuuVar3.execute(new e(oVar2, 0));
                                                        }
                                                        break;
                                                    default:
                                                        oVar2.getClass();
                                                        va.q qVar3 = va.q.B;
                                                        s sVar3 = qVar3.f17169m;
                                                        String str6 = oVar2.d;
                                                        String str7 = oVar2.f19195e;
                                                        Context context3 = oVar2.f19192a;
                                                        if (!sVar3.f(context3, str6, str7)) {
                                                            qVar3.f17169m.b(context3, oVar2.d, oVar2.f19195e);
                                                        } else {
                                                            zzfuuVar3.execute(new n(oVar2, i15));
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    fVar = new Runnable() { // from class: ya.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i14 = i11;
                                            o oVar2 = oVar;
                                            switch (i14) {
                                                case 0:
                                                    oVar2.c(oVar2.f19192a);
                                                    break;
                                                default:
                                                    oVar2.getClass();
                                                    va.q.B.f17169m.a(oVar2.f19192a);
                                                    break;
                                            }
                                        }
                                    };
                                } else {
                                    if (i10 != iE5) {
                                        return;
                                    }
                                    zzfuuVar = zzbzn.zze;
                                    zzfuu zzfuuVar3 = zzbzn.zza;
                                    if (!zzdsfVar.zzo()) {
                                        zzfuuVar3.execute(new Runnable() { // from class: ya.h
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i14 = i12;
                                                zzfuu zzfuuVar4 = zzfuuVar;
                                                int i15 = 0;
                                                o oVar2 = oVar;
                                                switch (i14) {
                                                    case 0:
                                                        oVar2.getClass();
                                                        va.q qVar2 = va.q.B;
                                                        s sVar2 = qVar2.f17169m;
                                                        String str4 = oVar2.d;
                                                        String str5 = oVar2.f19195e;
                                                        Context context2 = oVar2.f19192a;
                                                        if (!sVar2.f(context2, str4, str5)) {
                                                            qVar2.f17169m.b(context2, oVar2.d, oVar2.f19195e);
                                                        } else {
                                                            zzfuuVar4.execute(new e(oVar2, 0));
                                                        }
                                                        break;
                                                    default:
                                                        oVar2.getClass();
                                                        va.q qVar3 = va.q.B;
                                                        s sVar3 = qVar3.f17169m;
                                                        String str6 = oVar2.d;
                                                        String str7 = oVar2.f19195e;
                                                        Context context3 = oVar2.f19192a;
                                                        if (!sVar3.f(context3, str6, str7)) {
                                                            qVar3.f17169m.b(context3, oVar2.d, oVar2.f19195e);
                                                        } else {
                                                            zzfuuVar4.execute(new n(oVar2, i15));
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    fVar = new Runnable() { // from class: ya.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i14 = i12;
                                            o oVar2 = oVar;
                                            switch (i14) {
                                                case 0:
                                                    oVar2.c(oVar2.f19192a);
                                                    break;
                                                default:
                                                    oVar2.getClass();
                                                    va.q.B.f17169m.a(oVar2.f19192a);
                                                    break;
                                            }
                                        }
                                    };
                                }
                            }
                        }
                        zzfuuVar.execute(fVar);
                        return;
                    }
                    Context context2 = oVar.f19192a;
                    if (!(context2 instanceof Activity)) {
                        zzbza.zzi("Can not create dialog without Activity Context");
                        return;
                    }
                    String str4 = oVar.f19194c;
                    if (TextUtils.isEmpty(str4)) {
                        strTrim = "No debug information";
                    } else {
                        Uri uriBuild = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                        StringBuilder sb2 = new StringBuilder();
                        h1 h1Var = va.q.B.f17160c;
                        HashMap mapI = h1.i(uriBuild);
                        for (String str5 : mapI.keySet()) {
                            sb2.append(str5);
                            sb2.append(" = ");
                            sb2.append((String) mapI.get(str5));
                            sb2.append("\n\n");
                        }
                        strTrim = sb2.toString().trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            strTrim = "No debug information";
                        }
                    }
                    h1 h1Var2 = va.q.B.f17160c;
                    AlertDialog.Builder builderF2 = h1.f(context2);
                    builderF2.setMessage(strTrim);
                    builderF2.setTitle("Ad Information");
                    builderF2.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: ya.c
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i14) {
                            o oVar2 = oVar;
                            oVar2.getClass();
                            h1 h1Var3 = va.q.B.f17160c;
                            h1.n(oVar2.f19192a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", strTrim), "Share via"));
                        }
                    });
                    builderF2.setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: ya.d
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i14) {
                        }
                    });
                    builderF2.create().show();
                }
            });
            builderF.create().show();
        } catch (WindowManager.BadTokenException e4) {
            x0.b("", e4);
        }
    }

    public final void c(Context context) {
        final int i10;
        ArrayList arrayList = new ArrayList();
        int iE = e(arrayList, "None", true);
        final int iE2 = e(arrayList, "Shake", true);
        final int iE3 = e(arrayList, "Flick", true);
        zzdsb zzdsbVar = zzdsb.NONE;
        int iOrdinal = this.f19193b.zza().ordinal();
        if (iOrdinal != 1) {
            i10 = iOrdinal != 2 ? iE : iE3;
        } else {
            i10 = iE2;
        }
        h1 h1Var = va.q.B.f17160c;
        AlertDialog.Builder builderF = h1.f(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i10);
        builderF.setTitle("Setup gesture");
        builderF.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i10, new DialogInterface.OnClickListener() { // from class: ya.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                atomicInteger.set(i11);
            }
        });
        builderF.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: ya.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f19169a.b();
            }
        });
        builderF.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: ya.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                zzdsb zzdsbVar2;
                o oVar = this.f19173a;
                oVar.getClass();
                AtomicInteger atomicInteger2 = atomicInteger;
                if (atomicInteger2.get() != i10) {
                    if (atomicInteger2.get() == iE2) {
                        zzdsbVar2 = zzdsb.SHAKE;
                    } else {
                        zzdsbVar2 = atomicInteger2.get() == iE3 ? zzdsb.FLICK : zzdsb.NONE;
                    }
                    oVar.f19193b.zzk(zzdsbVar2);
                }
                oVar.b();
            }
        });
        builderF.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ya.l
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f19177a.b();
            }
        });
        builderF.create().show();
    }

    public final boolean d(float f10, float f11, float f12, float f13) {
        float fAbs = Math.abs(this.f19199i.x - f10);
        int i10 = this.f19198h;
        return fAbs < ((float) i10) && Math.abs(this.f19199i.y - f11) < ((float) i10) && Math.abs(this.f19200j.x - f12) < ((float) i10) && Math.abs(this.f19200j.y - f13) < ((float) i10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("{Dialog: ");
        sb2.append(this.f19194c);
        sb2.append(",DebugSignal: ");
        sb2.append(this.f19196f);
        sb2.append(",AFMA Version: ");
        sb2.append(this.f19195e);
        sb2.append(",Ad Unit ID: ");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.d, "}");
    }
}
