package wa;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbfw;
import com.google.android.gms.internal.ads.zzbfx;
import com.google.android.gms.internal.ads.zzbqz;
import com.google.android.gms.internal.ads.zzbvi;
import com.google.android.material.datepicker.MaterialCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17757c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f17759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f17761h;

    public /* synthetic */ q(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(sc.b.b(R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName(), context), a0.a.x);
        this.f17755a = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f17760g = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f17756b = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f17757c = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA = sc.c.a(context, typedArrayObtainStyledAttributes, 5);
        this.d = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f17758e = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(6, 0));
        this.f17759f = com.google.android.material.datepicker.b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        Paint paint = new Paint();
        this.f17761h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ q(y3 y3Var, x3 x3Var, c3 c3Var, zzbfw zzbfwVar, zzbvi zzbviVar, zzbqz zzbqzVar, zzbfx zzbfxVar) {
        this.f17755a = y3Var;
        this.f17756b = x3Var;
        this.f17757c = c3Var;
        this.d = zzbfwVar;
        this.f17758e = zzbviVar;
        this.f17759f = zzbqzVar;
        this.f17760g = zzbfxVar;
    }

    public static void a(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        s sVar = s.f17771f;
        sVar.f17772a.zzo(context, sVar.d.zza, "gmob-apps", bundle, true);
    }
}
