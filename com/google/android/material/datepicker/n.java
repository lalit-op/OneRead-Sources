package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes2.dex */
public final class n<S> extends androidx.fragment.app.c {
    public static boolean u0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(sc.b.b(R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName(), context), new int[]{android.R.attr.windowFullscreen});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }
}
