package androidx.room;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static RoomDatabase.a a(Context context, String str, Class cls) {
        if (str.trim().length() != 0) {
            return new RoomDatabase.a(context, str, cls);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }
}
