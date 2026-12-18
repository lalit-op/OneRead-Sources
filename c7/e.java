package c7;

import android.util.Log;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<DataType> f5019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends a7.f<DataType, ResourceType>> f5020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.b<ResourceType, Transcode> f5021c;
    public final m4.d<List<Throwable>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5022e;

    public e(Class cls, Class cls2, Class cls3, List list, o7.b bVar, x7.a.c cVar) {
        this.f5019a = cls;
        this.f5020b = list;
        this.f5021c = bVar;
        this.d = cVar;
        this.f5022e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final l a(int i10, int i11, a7.e eVar, com.bumptech.glide.load.data.e eVar2, DecodeJob.c cVar) {
        l lVarA;
        a7.h hVar;
        EncodeStrategy encodeStrategyB;
        boolean z10;
        a7.b cVar2;
        m4.d<List<Throwable>> dVar = this.d;
        List<Throwable> listB = dVar.b();
        a.m.q(listB);
        List<Throwable> list = listB;
        try {
            l<ResourceType> lVarB = b(eVar2, i10, i11, eVar, list);
            dVar.a(list);
            DecodeJob decodeJob = DecodeJob.this;
            decodeJob.getClass();
            Class<?> cls = lVarB.get().getClass();
            DataSource dataSource = DataSource.RESOURCE_DISK_CACHE;
            DataSource dataSource2 = cVar.f5431a;
            com.bumptech.glide.load.engine.d<R> dVar2 = decodeJob.f5403a;
            a7.g gVar = null;
            if (dataSource2 != dataSource) {
                a7.h hVarE = dVar2.e((Class<Z>) cls);
                hVar = hVarE;
                lVarA = hVarE.a(decodeJob.f5409h, lVarB, decodeJob.f5413l, decodeJob.f5414m);
            } else {
                lVarA = lVarB;
                hVar = null;
            }
            if (!lVarB.equals(lVarA)) {
                lVarB.b();
            }
            if (dVar2.f5459c.f5351b.d.a(lVarA.c()) != null) {
                Registry registry = dVar2.f5459c.f5351b;
                registry.getClass();
                a7.g gVarA = registry.d.a(lVarA.c());
                if (gVarA == null) {
                    throw new Registry.NoResultEncoderAvailableException(lVarA.c());
                }
                encodeStrategyB = gVarA.b(decodeJob.f5416o);
                gVar = gVarA;
            } else {
                encodeStrategyB = EncodeStrategy.NONE;
            }
            a7.b bVar = decodeJob.x;
            ArrayList arrayListB = dVar2.b();
            int size = arrayListB.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z10 = false;
                    break;
                }
                if (((g7.n.a) arrayListB.get(i12)).f11514a.equals(bVar)) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            Object obj = lVarA;
            if (decodeJob.f5415n.d(!z10, dataSource2, encodeStrategyB)) {
                if (gVar == null) {
                    throw new Registry.NoResultEncoderAvailableException(lVarA.get().getClass());
                }
                int i13 = DecodeJob.a.f5430c[encodeStrategyB.ordinal()];
                if (i13 == 1) {
                    cVar2 = new c(decodeJob.x, decodeJob.f5410i);
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
                    }
                    cVar2 = new m(dVar2.f5459c.f5350a, decodeJob.x, decodeJob.f5410i, decodeJob.f5413l, decodeJob.f5414m, hVar, cls, decodeJob.f5416o);
                }
                k<Z> kVar = (k) k.f5037e.b();
                a.m.q(kVar);
                kVar.d = false;
                kVar.f5040c = true;
                kVar.f5039b = lVarA;
                DecodeJob.d<?> dVar3 = decodeJob.f5407f;
                dVar3.f5433a = cVar2;
                dVar3.f5434b = gVar;
                dVar3.f5435c = kVar;
                obj = kVar;
            }
            return this.f5021c.i(obj, eVar);
        } catch (Throwable th2) {
            dVar.a(list);
            throw th2;
        }
    }

    public final l<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, a7.e eVar2, List<Throwable> list) throws GlideException {
        List<? extends a7.f<DataType, ResourceType>> list2 = this.f5020b;
        int size = list2.size();
        l<ResourceType> lVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            a7.f<DataType, ResourceType> fVar = list2.get(i12);
            try {
                if (fVar.a(eVar.a(), eVar2)) {
                    lVarB = fVar.b(eVar.a(), i10, i11, eVar2);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e4) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + fVar, e4);
                }
                list.add(e4);
            }
            if (lVarB != null) {
                break;
            }
        }
        if (lVarB != null) {
            return lVarB;
        }
        throw new GlideException(this.f5022e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f5019a + ", decoders=" + this.f5020b + ", transcoder=" + this.f5021c + '}';
    }
}
