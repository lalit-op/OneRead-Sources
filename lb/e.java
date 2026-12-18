package lb;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import mb.x0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13919c = new Object();
    public static final e d = new e();

    public static AlertDialog f(Context context, int i10, com.google.android.gms.common.internal.v vVar, DialogInterface.OnCancelListener onCancelListener) {
        int i11;
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.s.b(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = context.getResources();
        if (i10 == 1) {
            i11 = alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_install_button;
        } else if (i10 != 2) {
            i11 = i10 != 3 ? R.string.ok : alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_enable_button;
        } else {
            i11 = alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_update_button;
        }
        String string = resources.getString(i11);
        if (string != null) {
            builder.setPositiveButton(string, vVar);
        }
        String strC = com.google.android.gms.common.internal.s.c(context, i10);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    public static void g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.e) {
                androidx.fragment.app.i supportFragmentManager = ((androidx.fragment.app.e) activity).getSupportFragmentManager();
                j jVar = new j();
                if (alertDialog == null) {
                    throw new NullPointerException("Cannot display null dialog");
                }
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                jVar.f13932k0 = alertDialog;
                if (onCancelListener != null) {
                    jVar.f13933l0 = onCancelListener;
                }
                jVar.u0(supportFragmentManager, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        if (alertDialog == null) {
            throw new NullPointerException("Cannot display null dialog");
        }
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        cVar.f13912a = alertDialog;
        if (onCancelListener != null) {
            cVar.f13913b = onCancelListener;
        }
        cVar.show(fragmentManager, str);
    }

    @Override // lb.f
    public final Intent b(int i10, String str, Context context) {
        return super.b(i10, str, context);
    }

    @Override // lb.f
    public final int c(Context context, int i10) {
        return super.c(context, i10);
    }

    public final int d(Context context) {
        return c(context, f.f13923a);
    }

    public final void e(Activity activity, int i10, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogF = f(activity, i10, new com.google.android.gms.common.internal.t(activity, super.b(i10, "d", activity)), onCancelListener);
        if (alertDialogF == null) {
            return;
        }
        g(activity, alertDialogF, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    @TargetApi(20)
    public final void h(Context context, int i10, PendingIntent pendingIntent) {
        int i11;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            new k(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i10 == 6 ? com.google.android.gms.common.internal.s.e(context, "common_google_play_services_resolution_required_title") : com.google.android.gms.common.internal.s.c(context, i10);
        if (strE == null) {
            strE = context.getResources().getString(alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i10 == 6 || i10 == 19) ? com.google.android.gms.common.internal.s.d(context, "common_google_play_services_resolution_required_text", com.google.android.gms.common.internal.s.a(context)) : com.google.android.gms.common.internal.s.b(context, i10);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        com.google.android.gms.common.internal.l.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        d4.k kVar = new d4.k(context, null);
        kVar.f10206k = true;
        kVar.f10210o.flags |= 16;
        kVar.f10200e = d4.k.b(strE);
        d4.j jVar = new d4.j();
        jVar.f10196b = d4.k.b(strD);
        kVar.c(jVar);
        if (qb.f.b(context)) {
            kVar.f10210o.icon = context.getApplicationInfo().icon;
            kVar.f10203h = 2;
            if (qb.f.c(context)) {
                kVar.f10198b.add(new d4.i(resources.getString(alldocumentreader.office.viewer.filereader.R.string.common_open_on_phone), pendingIntent));
            } else {
                kVar.f10202g = pendingIntent;
            }
        } else {
            kVar.f10210o.icon = R.drawable.stat_sys_warning;
            kVar.f10210o.tickerText = d4.k.b(resources.getString(alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_notification_ticker));
            kVar.f10210o.when = System.currentTimeMillis();
            kVar.f10202g = pendingIntent;
            kVar.f10201f = d4.k.b(strD);
        }
        if (qb.h.a()) {
            com.google.android.gms.common.internal.l.k(qb.h.a());
            synchronized (f13919c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(alldocumentreader.office.viewer.filereader.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationChannel = new NotificationChannel("com.google.android.gms.availability", string, 4);
            } else {
                if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                }
                kVar.f10208m = "com.google.android.gms.availability";
            }
            notificationManager.createNotificationChannel(notificationChannel);
            kVar.f10208m = "com.google.android.gms.availability";
        }
        Notification notificationA = kVar.a();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            h.f13926a.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationA);
    }

    public final void i(Activity activity, mb.f fVar, int i10, x0 x0Var) {
        AlertDialog alertDialogF = f(activity, i10, new com.google.android.gms.common.internal.u(super.b(i10, "d", activity), fVar), x0Var);
        if (alertDialogF == null) {
            return;
        }
        g(activity, alertDialogF, "GooglePlayServicesErrorDialog", x0Var);
    }
}
