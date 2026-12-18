package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.tracker.MyTracker;

/* JADX INFO: loaded from: classes2.dex */
public final class l5 extends i1 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f9400a;

        static {
            String id2;
            try {
                id2 = MyTracker.getTrackerConfig().getId();
                if (TextUtils.isEmpty(id2)) {
                    c9.a("MyTrackerHelper: myTracker id is empty");
                    id2 = null;
                }
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("MyTrackerHelper: Error occurred while working with myTracker, "));
            }
            f9400a = id2;
        }
    }

    @Override // com.my.target.i1
    public void collectData(Context context) {
        String str = a.f9400a;
        if (str != null) {
            addParam("mtr_id", str);
        }
    }
}
