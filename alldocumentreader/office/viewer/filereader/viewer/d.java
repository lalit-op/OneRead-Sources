package alldocumentreader.office.viewer.filereader.viewer;

import android.app.Activity;
import android.provider.Settings;
import android.view.OrientationEventListener;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class d extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Activity> f1218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1220c;

    public d(Activity activity) {
        super(activity);
        this.f1219b = true;
        this.f1220c = -1;
        this.f1218a = new WeakReference<>(activity);
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i10) {
        Activity activity;
        int i11;
        WeakReference<Activity> weakReference = this.f1218a;
        if (weakReference.get() == null || weakReference.get().isFinishing()) {
            return;
        }
        int i12 = this.f1220c;
        if (i10 == -1) {
            this.f1220c = -1;
            return;
        }
        if (i10 > 350 || i10 < 10) {
            this.f1220c = 0;
        } else if (i10 > 80 && i10 < 100) {
            this.f1220c = 90;
        } else if (i10 > 170 && i10 < 190) {
            this.f1220c = ShapeTypes.MATH_EQUAL;
        } else if (i10 > 260 && i10 < 280) {
            this.f1220c = 270;
        }
        if (i12 == this.f1220c) {
            return;
        }
        try {
            if (Settings.System.getInt(weakReference.get().getContentResolver(), fd.b.t("E2MNZQllKG89ZQxlIV8ab0dhRmksbg==", "BmG2Kl54")) == 0) {
                return;
            }
        } catch (Settings.SettingNotFoundException e4) {
            e4.printStackTrace();
        }
        int i13 = this.f1220c;
        if (i12 != i13) {
            if (this.f1219b) {
                this.f1219b = false;
                return;
            }
            if (i13 == 270) {
                weakReference.get().setRequestedOrientation(0);
                return;
            }
            if (i13 == 90) {
                activity = weakReference.get();
                i11 = 8;
            } else {
                activity = weakReference.get();
                i11 = 1;
            }
            activity.setRequestedOrientation(i11);
        }
    }
}
