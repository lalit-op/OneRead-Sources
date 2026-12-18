package d5;

import android.database.Cursor;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    boolean F();

    boolean L();

    Cursor U(d dVar);

    void c();

    List<Pair<String, String>> g();

    void i(String str);

    boolean isOpen();

    e l(String str);

    void t();

    void v(String str, Object[] objArr);

    void w();

    void z();
}
