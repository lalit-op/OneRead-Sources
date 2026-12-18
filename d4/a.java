package d4;

import android.app.Activity;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f10165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f10166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10167c;

    public a(int i10, Activity activity, String[] strArr) {
        this.f10165a = strArr;
        this.f10166b = activity;
        this.f10167c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = this.f10165a;
        int[] iArr = new int[strArr.length];
        Activity activity = this.f10166b;
        PackageManager packageManager = activity.getPackageManager();
        String packageName = activity.getPackageName();
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = packageManager.checkPermission(strArr[i10], packageName);
        }
        ((c.a) activity).onRequestPermissionsResult(this.f10167c, strArr, iArr);
    }
}
