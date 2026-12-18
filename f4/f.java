package f4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f11028a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<b, SparseArray<a>> f11029b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f11030c = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f11031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f11032b;

        public a(ColorStateList colorStateList, Configuration configuration) {
            this.f11031a = colorStateList;
            this.f11032b = configuration;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f11033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources.Theme f11034b;

        public b(Resources resources, Resources.Theme theme) {
            this.f11033a = resources;
            this.f11034b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11033a.equals(bVar.f11033a) && Objects.equals(this.f11034b, bVar.f11034b);
        }

        public final int hashCode() {
            return Objects.hash(this.f11033a, this.f11034b);
        }
    }

    public static abstract class c {
        public final void a(int i10) {
            new Handler(Looper.getMainLooper()).post(new h(this, i10));
        }

        public final void b(Typeface typeface) {
            new Handler(Looper.getMainLooper()).post(new g(this, typeface));
        }

        public abstract void c(int i10);

        public abstract void d(Typeface typeface);
    }

    public static void a(b bVar, int i10, ColorStateList colorStateList) {
        synchronized (f11030c) {
            WeakHashMap<b, SparseArray<a>> weakHashMap = f11029b;
            SparseArray<a> sparseArray = weakHashMap.get(bVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(bVar, sparseArray);
            }
            sparseArray.append(i10, new a(colorStateList, bVar.f11033a.getConfiguration()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    public static Typeface b(Context context, int i10, TypedValue typedValue, int i11, c cVar, boolean z10) {
        String str;
        Typeface typefaceA;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (string.startsWith("res/")) {
            t3.f<String, Typeface> fVar = g4.d.f11453b;
            Typeface typefaceD = fVar.get(g4.d.b(resources, i10, i11));
            if (typefaceD == null) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d.a aVarA = d.a(resources.getXml(i10), resources);
                        if (aVarA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (cVar != null) {
                                cVar.a(-3);
                            }
                            typefaceA = null;
                        } else {
                            typefaceA = g4.d.a(context, aVarA, resources, i10, i11, cVar, z10);
                        }
                    } else {
                        typefaceD = g4.d.f11452a.d(context, resources, i10, string, i11);
                        if (typefaceD != null) {
                            fVar.put(g4.d.b(resources, i10, i11), typefaceD);
                        }
                        if (cVar != null) {
                            if (typefaceD != null) {
                                cVar.b(typefaceD);
                            } else {
                                cVar.a(-3);
                            }
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    str = "Failed to read xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (cVar != null) {
                        cVar.a(-3);
                    }
                } catch (XmlPullParserException e10) {
                    e = e10;
                    str = "Failed to parse xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (cVar != null) {
                        cVar.a(-3);
                    }
                }
            } else if (cVar != null) {
                cVar.b(typefaceD);
            }
            typefaceA = typefaceD;
        } else {
            if (cVar != null) {
                cVar.a(-3);
            }
            typefaceA = null;
        }
        if (typefaceA != null || cVar != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }
}
