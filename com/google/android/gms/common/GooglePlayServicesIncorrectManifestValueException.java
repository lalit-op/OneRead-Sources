package com.google.android.gms.common;

import a.i;
import com.google.android.gms.common.annotation.KeepName;
import lb.f;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i10) {
        super(i10, i.h("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", f.f13923a, " but found ", i10, ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"));
    }
}
