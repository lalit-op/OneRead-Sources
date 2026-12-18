package com.bumptech.glide;

import android.R;
import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import f3.p;
import g7.s;
import g7.t;
import g7.u;
import g7.v;
import g7.w;
import j7.m;
import j7.o;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p7.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile b f5340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f5341j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.c f5342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e7.h f5343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f5344c;
    public final Registry d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d7.b f5345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f5346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p7.c f5347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5348h = new ArrayList();

    public interface a {
    }

    public b(Context context, com.bumptech.glide.load.engine.e eVar, e7.h hVar, d7.c cVar, d7.b bVar, l lVar, p7.c cVar2, int i10, c cVar3, t3.b bVar2, List list, h hVar2) {
        a7.f fVar;
        a7.f cVar4;
        this.f5342a = cVar;
        this.f5345e = bVar;
        this.f5343b = hVar;
        this.f5346f = lVar;
        this.f5347g = cVar2;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.d = registry;
        DefaultImageHeaderParser defaultImageHeaderParser = new DefaultImageHeaderParser();
        p pVar = registry.f5336g;
        synchronized (pVar) {
            ((List) pVar.f10931b).add(defaultImageHeaderParser);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            registry.h(new j7.k());
        }
        List<ImageHeaderParser> listF = registry.f();
        n7.a aVar = new n7.a(context, listF, cVar, bVar);
        VideoDecoder videoDecoder = new VideoDecoder(cVar, new VideoDecoder.g());
        com.bumptech.glide.load.resource.bitmap.a aVar2 = new com.bumptech.glide.load.resource.bitmap.a(registry.f(), resources.getDisplayMetrics(), cVar, bVar);
        if (!hVar2.f5358a.containsKey(d.class) || i11 < 28) {
            fVar = new j7.f(aVar2);
            cVar4 = new com.bumptech.glide.load.resource.bitmap.c(aVar2, bVar);
        } else {
            cVar4 = new m();
            fVar = new j7.g();
        }
        l7.d dVar = new l7.d(context);
        s.c cVar5 = new s.c(resources);
        s.d dVar2 = new s.d(resources);
        s.b bVar3 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        j7.b bVar4 = new j7.b(bVar);
        o7.a aVar4 = new o7.a();
        a.m mVar = new a.m();
        ContentResolver contentResolver = context.getContentResolver();
        registry.b(ByteBuffer.class, new rb.a());
        registry.b(InputStream.class, new j3.c(bVar));
        registry.a(fVar, ByteBuffer.class, Bitmap.class, "Bitmap");
        registry.a(cVar4, InputStream.class, Bitmap.class, "Bitmap");
        registry.a(new o(aVar2), ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        registry.a(videoDecoder, ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        registry.a(new VideoDecoder(cVar, new VideoDecoder.c()), AssetFileDescriptor.class, Bitmap.class, "Bitmap");
        u.a<?> aVar5 = u.a.f11545a;
        registry.d(Bitmap.class, Bitmap.class, aVar5);
        registry.a(new j7.s(), Bitmap.class, Bitmap.class, "Bitmap");
        registry.c(Bitmap.class, bVar4);
        registry.a(new j7.a(resources, fVar), ByteBuffer.class, BitmapDrawable.class, "BitmapDrawable");
        registry.a(new j7.a(resources, cVar4), InputStream.class, BitmapDrawable.class, "BitmapDrawable");
        registry.a(new j7.a(resources, videoDecoder), ParcelFileDescriptor.class, BitmapDrawable.class, "BitmapDrawable");
        registry.c(BitmapDrawable.class, new h2.c(cVar, bVar4));
        registry.a(new n7.i(listF, aVar, bVar), InputStream.class, n7.c.class, "Gif");
        registry.a(aVar, ByteBuffer.class, n7.c.class, "Gif");
        registry.c(n7.c.class, new fd.b());
        registry.d(z6.a.class, z6.a.class, aVar5);
        registry.a(new n7.g(cVar), z6.a.class, Bitmap.class, "Bitmap");
        registry.a(dVar, Uri.class, Drawable.class, "legacy_append");
        registry.a(new j7.p(dVar, cVar), Uri.class, Bitmap.class, "legacy_append");
        registry.i(new k7.a.C0147a());
        registry.d(File.class, ByteBuffer.class, new g7.c.b());
        registry.d(File.class, InputStream.class, new g7.e.C0122e());
        registry.a(new m7.a(), File.class, File.class, "legacy_append");
        registry.d(File.class, ParcelFileDescriptor.class, new g7.e.b());
        registry.d(File.class, File.class, aVar5);
        registry.i(new com.bumptech.glide.load.data.k.a(bVar));
        registry.i(new ParcelFileDescriptorRewinder.a());
        Class cls = Integer.TYPE;
        registry.d(cls, InputStream.class, cVar5);
        registry.d(cls, ParcelFileDescriptor.class, bVar3);
        registry.d(Integer.class, InputStream.class, cVar5);
        registry.d(Integer.class, ParcelFileDescriptor.class, bVar3);
        registry.d(Integer.class, Uri.class, dVar2);
        registry.d(cls, AssetFileDescriptor.class, aVar3);
        registry.d(Integer.class, AssetFileDescriptor.class, aVar3);
        registry.d(cls, Uri.class, dVar2);
        registry.d(String.class, InputStream.class, new g7.d.c());
        registry.d(Uri.class, InputStream.class, new g7.d.c());
        registry.d(String.class, InputStream.class, new t.c());
        registry.d(String.class, ParcelFileDescriptor.class, new t.b());
        registry.d(String.class, AssetFileDescriptor.class, new t.a());
        registry.d(Uri.class, InputStream.class, new g7.a.c(context.getAssets()));
        registry.d(Uri.class, ParcelFileDescriptor.class, new g7.a.b(context.getAssets()));
        registry.d(Uri.class, InputStream.class, new h7.b.a(context));
        registry.d(Uri.class, InputStream.class, new h7.c.a(context));
        if (i11 >= 29) {
            registry.d(Uri.class, InputStream.class, new h7.d.c(context));
            registry.d(Uri.class, ParcelFileDescriptor.class, new h7.d.b(context));
        }
        registry.d(Uri.class, InputStream.class, new v.d(contentResolver));
        registry.d(Uri.class, ParcelFileDescriptor.class, new v.b(contentResolver));
        registry.d(Uri.class, AssetFileDescriptor.class, new v.a(contentResolver));
        registry.d(Uri.class, InputStream.class, new w.a());
        registry.d(URL.class, InputStream.class, new h7.e.a());
        registry.d(Uri.class, File.class, new g7.j.a(context));
        registry.d(g7.f.class, InputStream.class, new h7.a.C0127a());
        registry.d(byte[].class, ByteBuffer.class, new g7.b.a());
        registry.d(byte[].class, InputStream.class, new g7.b.d());
        registry.d(Uri.class, Uri.class, aVar5);
        registry.d(Drawable.class, Drawable.class, aVar5);
        registry.a(new l7.e(), Drawable.class, Drawable.class, "legacy_append");
        registry.j(Bitmap.class, BitmapDrawable.class, new k2.c(resources));
        registry.j(Bitmap.class, byte[].class, aVar4);
        registry.j(Drawable.class, byte[].class, new f6.g(cVar, aVar4, mVar));
        registry.j(n7.c.class, byte[].class, mVar);
        if (i11 >= 23) {
            VideoDecoder videoDecoder2 = new VideoDecoder(cVar, new VideoDecoder.d());
            registry.a(videoDecoder2, ByteBuffer.class, Bitmap.class, "legacy_append");
            registry.a(new j7.a(resources, videoDecoder2), ByteBuffer.class, BitmapDrawable.class, "legacy_append");
        }
        this.f5344c = new g(context, bVar, registry, cVar3, bVar2, list, eVar, hVar2, i10);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f5341j) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f5341j = true;
        t3.b bVar = new t3.b();
        h.a aVar = new h.a();
        c cVar = new c();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList<q7.c> arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(q7.e.a(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.c().isEmpty()) {
                Set<Class<?>> setC = generatedAppGlideModule.c();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    q7.c cVar2 = (q7.c) it.next();
                    if (setC.contains(cVar2.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar2);
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Log.d("Glide", "Discovered GlideModule from manifest: " + ((q7.c) it2.next()).getClass());
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((q7.c) it3.next()).b();
            }
            if (f7.a.f11100c == 0) {
                f7.a.f11100c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i10 = f7.a.f11100c;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            f7.a aVar2 = new f7.a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new f7.a.ThreadFactoryC0112a("source", false)));
            int i11 = f7.a.f11100c;
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            f7.a aVar3 = new f7.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new f7.a.ThreadFactoryC0112a("disk-cache", true)));
            if (f7.a.f11100c == 0) {
                f7.a.f11100c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i12 = f7.a.f11100c >= 4 ? 2 : 1;
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            f7.a aVar4 = new f7.a(new ThreadPoolExecutor(i12, i12, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new f7.a.ThreadFactoryC0112a("animation", true)));
            e7.i iVar = new e7.i(new e7.i.a(applicationContext));
            p7.e eVar = new p7.e();
            int i13 = iVar.f10714a;
            d7.c iVar2 = i13 > 0 ? new d7.i(i13) : new d7.d();
            d7.h hVar = new d7.h(iVar.f10716c);
            e7.g gVar = new e7.g(iVar.f10715b);
            com.bumptech.glide.load.engine.e eVar2 = new com.bumptech.glide.load.engine.e(gVar, new e7.f(applicationContext), aVar3, aVar2, new f7.a(new ThreadPoolExecutor(0, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, f7.a.f11099b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new f7.a.ThreadFactoryC0112a("source-unlimited", false))), aVar4);
            List listEmptyList = Collections.emptyList();
            h hVar2 = new h(aVar);
            b bVar2 = new b(applicationContext, eVar2, gVar, iVar2, hVar, new l(null, hVar2), eVar, 4, cVar, bVar, listEmptyList, hVar2);
            for (q7.c cVar3 : arrayList) {
                try {
                    cVar3.a();
                } catch (AbstractMethodError e4) {
                    throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(cVar3.getClass().getName()), e4);
                }
            }
            applicationContext.registerComponentCallbacks(bVar2);
            f5340i = bVar2;
            f5341j = false;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e10);
        }
    }

    public static b b(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f5340i == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            } catch (InstantiationException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            }
            synchronized (b.class) {
                if (f5340i == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return f5340i;
    }

    public static j e(View view) {
        View view2;
        Context context = view.getContext();
        if (context == null) {
            throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        }
        l lVar = b(context).f5346f;
        lVar.getClass();
        if (!w7.j.g()) {
            if (view.getContext() == null) {
                throw new NullPointerException("Unable to obtain a request manager for a view without a Context");
            }
            Activity activityA = l.a(view.getContext());
            if (activityA != null) {
                boolean z10 = activityA instanceof androidx.fragment.app.e;
                p7.g gVar = lVar.f15243i;
                if (!z10) {
                    t3.b<View, Fragment> bVar = lVar.f15241g;
                    bVar.clear();
                    lVar.b(activityA.getFragmentManager(), bVar);
                    View viewFindViewById = activityA.findViewById(R.id.content);
                    Fragment orDefault = null;
                    while (!view.equals(viewFindViewById) && (orDefault = bVar.getOrDefault(view, null)) == null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    bVar.clear();
                    if (orDefault == null) {
                        return lVar.e(activityA);
                    }
                    if (orDefault.getActivity() == null) {
                        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
                    }
                    if (w7.j.g()) {
                        return lVar.f(orDefault.getActivity().getApplicationContext());
                    }
                    if (orDefault.getActivity() != null) {
                        orDefault.getActivity();
                        gVar.c();
                    }
                    return lVar.d(orDefault.getActivity(), orDefault.getChildFragmentManager(), orDefault, orDefault.isVisible());
                }
                androidx.fragment.app.e eVar = (androidx.fragment.app.e) activityA;
                t3.b<View, androidx.fragment.app.Fragment> bVar2 = lVar.f15240f;
                bVar2.clear();
                l.c(eVar.getSupportFragmentManager().c(), bVar2);
                View viewFindViewById2 = eVar.findViewById(R.id.content);
                androidx.fragment.app.Fragment orDefault2 = null;
                while (!view.equals(viewFindViewById2) && (orDefault2 = bVar2.getOrDefault(view, null)) == null && (view.getParent() instanceof View)) {
                    view = (View) view.getParent();
                }
                bVar2.clear();
                if (orDefault2 == null) {
                    return lVar.g(eVar);
                }
                if (orDefault2.K() == null) {
                    throw new NullPointerException("You cannot start a load on a fragment before it is attached or after it is destroyed");
                }
                if (w7.j.g()) {
                    return lVar.f(orDefault2.K().getApplicationContext());
                }
                if (orDefault2.A() != null) {
                    orDefault2.A();
                    gVar.c();
                }
                return lVar.j(orDefault2.K(), orDefault2.J(), orDefault2, (!(orDefault2.f3648r != null && orDefault2.f3640j) || orDefault2.x || (view2 = orDefault2.D) == null || view2.getWindowToken() == null || orDefault2.D.getVisibility() != 0) ? false : true);
            }
        }
        return lVar.f(view.getContext().getApplicationContext());
    }

    public final void c(j jVar) {
        synchronized (this.f5348h) {
            if (this.f5348h.contains(jVar)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f5348h.add(jVar);
        }
    }

    public final void d(j jVar) {
        synchronized (this.f5348h) {
            if (!this.f5348h.contains(jVar)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f5348h.remove(jVar);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        char[] cArr = w7.j.f17576a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        ((w7.g) this.f5343b).e(0L);
        this.f5342a.b();
        this.f5345e.b();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        char[] cArr = w7.j.f17576a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        synchronized (this.f5348h) {
            Iterator it = this.f5348h.iterator();
            while (it.hasNext()) {
                ((j) it.next()).getClass();
            }
        }
        ((e7.g) this.f5343b).f(i10);
        this.f5342a.a(i10);
        this.f5345e.a(i10);
    }
}
