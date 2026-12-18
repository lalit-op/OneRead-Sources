package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(Status status) {
        super(status);
    }

    public PendingIntent getResolution() {
        return getStatus().d;
    }

    public void startResolutionForResult(Activity activity, int i10) throws IntentSender.SendIntentException {
        PendingIntent pendingIntent = getStatus().d;
        if (pendingIntent != null) {
            l.h(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0);
        }
    }
}
