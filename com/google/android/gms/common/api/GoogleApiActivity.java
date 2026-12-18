package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7219b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7220a = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f7220a = 0;
            setResult(i11, intent);
            if (booleanExtra) {
                mb.d dVarG = mb.d.g(this);
                if (i11 == -1) {
                    zaq zaqVar = dVarG.f14496n;
                    zaqVar.sendMessage(zaqVar.obtainMessage(3));
                } else if (i11 == 0) {
                    dVarG.h(new lb.b(13, null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i10 == 2) {
            this.f7220a = 0;
            setResult(i11, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f7220a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f7220a = bundle.getInt("resolution");
        }
        if (this.f7220a != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
                Integer num = (Integer) extras.get("error_code");
                if (pendingIntent == null && num == null) {
                    str = "Activity started without resolution";
                } else {
                    if (pendingIntent == null) {
                        l.h(num);
                        lb.e.d.e(this, num.intValue(), this);
                        this.f7220a = 1;
                        return;
                    }
                    try {
                        startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        this.f7220a = 1;
                        return;
                    } catch (ActivityNotFoundException e4) {
                        if (extras.getBoolean("notify_manager", true)) {
                            mb.d.g(this).h(new lb.b(22, null), getIntent().getIntExtra("failing_client_id", -1));
                        } else {
                            String string = pendingIntent.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 36);
                            sb2.append("Activity not found while launching ");
                            sb2.append(string);
                            sb2.append(".");
                            String string2 = sb2.toString();
                            if (Build.FINGERPRINT.contains("generic")) {
                                string2 = string2.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                            }
                            Log.e("GoogleApiActivity", string2, e4);
                        }
                        this.f7220a = 1;
                    } catch (IntentSender.SendIntentException e10) {
                        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e10);
                    }
                }
                finish();
            }
            str = "Activity started without extras";
            Log.e("GoogleApiActivity", str);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f7220a);
        super.onSaveInstanceState(bundle);
    }
}
