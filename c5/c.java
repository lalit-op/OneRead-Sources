package c5;

import android.database.Cursor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static void a(e5.a aVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor cursorA = aVar.a("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorA.moveToNext()) {
            try {
                arrayList.add(cursorA.getString(0));
            } catch (Throwable th2) {
                cursorA.close();
                throw th2;
            }
        }
        cursorA.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                aVar.i("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }
}
