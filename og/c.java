package og;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15093c;

    public c(String str, String str2, a aVar) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Please set ADRequestList.ORDER_NULL as param.");
        }
        this.f15091a = str;
        this.f15092b = aVar;
        this.f15093c = str2;
    }
}
