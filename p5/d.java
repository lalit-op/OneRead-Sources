package p5;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f15206c;

    public d(int i10, int i11, Notification notification) {
        this.f15204a = i10;
        this.f15206c = notification;
        this.f15205b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f15204a == dVar.f15204a && this.f15205b == dVar.f15205b) {
            return this.f15206c.equals(dVar.f15206c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15206c.hashCode() + (((this.f15204a * 31) + this.f15205b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f15204a + ", mForegroundServiceType=" + this.f15205b + ", mNotification=" + this.f15206c + '}';
    }
}
