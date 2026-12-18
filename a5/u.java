package a5;

import androidx.room.RoomDatabase;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f160a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoomDatabase f161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d5.e f162c;

    public u(RoomDatabase roomDatabase) {
        this.f161b = roomDatabase;
    }

    public final d5.e a() {
        this.f161b.a();
        if (!this.f160a.compareAndSet(false, true)) {
            String strB = b();
            RoomDatabase roomDatabase = this.f161b;
            roomDatabase.a();
            roomDatabase.b();
            return roomDatabase.f4171c.y().l(strB);
        }
        if (this.f162c == null) {
            String strB2 = b();
            RoomDatabase roomDatabase2 = this.f161b;
            roomDatabase2.a();
            roomDatabase2.b();
            this.f162c = roomDatabase2.f4171c.y().l(strB2);
        }
        return this.f162c;
    }

    public abstract String b();

    public final void c(d5.e eVar) {
        if (eVar == this.f162c) {
            this.f160a.set(false);
        }
    }
}
