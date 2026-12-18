package com.bumptech.glide;

import androidx.appcompat.widget.r;
import com.bumptech.glide.load.ImageHeaderParser;
import g7.n;
import g7.o;
import g7.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r7.a f5332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r7.c f5333c;
    public final r7.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.f f5334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.c f5335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f3.p f5336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f5337h = new r(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r7.b f5338i = new r7.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x7.a.c f5339j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(M m10, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        x7.a.c cVar = new x7.a.c(new m4.f(20), new x7.b(), new x7.c());
        this.f5339j = cVar;
        this.f5331a = new p(cVar);
        this.f5332b = new r7.a();
        this.f5333c = new r7.c();
        this.d = new r7.d();
        this.f5334e = new com.bumptech.glide.load.data.f();
        this.f5335f = new o7.c();
        this.f5336g = new f3.p(2);
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        r7.c cVar2 = this.f5333c;
        synchronized (cVar2) {
            ArrayList<String> arrayList2 = new ArrayList(cVar2.f15763a);
            cVar2.f15763a.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                cVar2.f15763a.add((String) it2.next());
            }
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    cVar2.f15763a.add(str);
                }
            }
        }
    }

    public final void a(a7.f fVar, Class cls, Class cls2, String str) {
        r7.c cVar = this.f5333c;
        synchronized (cVar) {
            cVar.a(str).add(new r7.c.a<>(cls, cls2, fVar));
        }
    }

    public final void b(Class cls, a7.a aVar) {
        r7.a aVar2 = this.f5332b;
        synchronized (aVar2) {
            aVar2.f15757a.add(new r7.a.C0187a(cls, aVar));
        }
    }

    public final void c(Class cls, a7.g gVar) {
        r7.d dVar = this.d;
        synchronized (dVar) {
            dVar.f15768a.add(new r7.d.a(cls, gVar));
        }
    }

    public final void d(Class cls, Class cls2, o oVar) {
        p pVar = this.f5331a;
        synchronized (pVar) {
            pVar.f11517a.a(cls, cls2, oVar);
            pVar.f11518b.f11519a.clear();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList e(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Class cls4 : this.f5333c.b(cls, cls2)) {
            for (Class cls5 : this.f5335f.b(cls4, cls3)) {
                r7.c cVar = this.f5333c;
                synchronized (cVar) {
                    arrayList = new ArrayList();
                    Iterator it = cVar.f15763a.iterator();
                    while (it.hasNext()) {
                        List<r7.c.a> list = (List) cVar.f15764b.get((String) it.next());
                        if (list != null) {
                            for (r7.c.a aVar : list) {
                                if (aVar.f15765a.isAssignableFrom(cls) && cls4.isAssignableFrom(aVar.f15766b)) {
                                    arrayList.add(aVar.f15767c);
                                }
                            }
                        }
                    }
                }
                arrayList2.add(new c7.e(cls, cls4, cls5, arrayList, this.f5335f.a(cls4, cls5), this.f5339j));
            }
        }
        return arrayList2;
    }

    public final List<ImageHeaderParser> f() {
        List<ImageHeaderParser> list;
        f3.p pVar = this.f5336g;
        synchronized (pVar) {
            list = (List) pVar.f10931b;
        }
        if (list.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return list;
    }

    public final <Model> List<n<Model, ?>> g(Model model) {
        List<n<Model, ?>> listUnmodifiableList;
        p pVar = this.f5331a;
        pVar.getClass();
        Class<?> cls = model.getClass();
        synchronized (pVar) {
            p.a.C0123a c0123a = (p.a.C0123a) pVar.f11518b.f11519a.get(cls);
            listUnmodifiableList = c0123a == null ? null : c0123a.f11520a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(pVar.f11517a.d(cls));
                if (((p.a.C0123a) pVar.f11518b.f11519a.put(cls, new p.a.C0123a(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new NoModelLoaderAvailableException(model);
        }
        int size = listUnmodifiableList.size();
        List<n<Model, ?>> listEmptyList = Collections.emptyList();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n<Model, ?> nVar = listUnmodifiableList.get(i10);
            if (nVar.a(model)) {
                if (z10) {
                    listEmptyList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                listEmptyList.add(nVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new NoModelLoaderAvailableException(model, listUnmodifiableList);
        }
        return listEmptyList;
    }

    public final void h(ImageHeaderParser imageHeaderParser) {
        f3.p pVar = this.f5336g;
        synchronized (pVar) {
            ((List) pVar.f10931b).add(imageHeaderParser);
        }
    }

    public final void i(com.bumptech.glide.load.data.e.a aVar) {
        com.bumptech.glide.load.data.f fVar = this.f5334e;
        synchronized (fVar) {
            fVar.f5389a.put(aVar.a(), aVar);
        }
    }

    public final void j(Class cls, Class cls2, o7.b bVar) {
        o7.c cVar = this.f5335f;
        synchronized (cVar) {
            cVar.f14992a.add(new o7.c.a(cls, cls2, bVar));
        }
    }
}
