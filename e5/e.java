package e5;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d implements d5.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f10581b;

    public e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f10581b = sQLiteStatement;
    }

    @Override // d5.e
    public final long T() {
        return this.f10581b.executeInsert();
    }

    @Override // d5.e
    public final int k() {
        return this.f10581b.executeUpdateDelete();
    }
}
