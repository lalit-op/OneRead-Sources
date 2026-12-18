package v3;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16824a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16825b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16826c = null;
    public HashMap<String, ConstraintAttribute> d;

    public abstract void a(HashMap<String, q> map);

    public abstract void b(HashSet<String> hashSet);

    public abstract void c(Context context, AttributeSet attributeSet);

    public void d(HashMap<String, Integer> map) {
    }
}
