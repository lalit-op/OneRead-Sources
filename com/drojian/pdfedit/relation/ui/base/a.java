package com.drojian.pdfedit.relation.ui.base;

import android.app.job.JobParameters;
import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.drm.c;
import com.my.target.e9;
import ka.z;
import kotlin.jvm.internal.f;
import la.o;
import qd.q;
import rd.h;
import w8.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5674c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f5672a = i10;
        this.f5673b = obj;
        this.f5674c = obj2;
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
    private final void a() {
        me.a.InterfaceC0164a<T> interfaceC0164a;
        q qVar = (q) this.f5673b;
        me.b<T> bVar = (me.b) this.f5674c;
        if (qVar.f15635b != q.d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (qVar) {
            interfaceC0164a = qVar.f15634a;
            qVar.f15634a = null;
            qVar.f15635b = bVar;
        }
        interfaceC0164a.d(bVar);
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f5672a) {
            case 0:
                PdfSdPermissionActivity this$0 = (PdfSdPermissionActivity) this.f5673b;
                String path = (String) this.f5674c;
                f.f(this$0, "this$0");
                f.f(path, "$path");
                this$0.N(path);
                return;
            case 1:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f5673b;
                JobParameters jobParameters = (JobParameters) this.f5674c;
                int i10 = JobInfoSchedulerService.f5781a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 2:
                com.google.android.exoplayer2.audio.a.C0055a c0055a = (com.google.android.exoplayer2.audio.a.C0055a) this.f5673b;
                e eVar = (e) this.f5674c;
                c0055a.getClass();
                synchronized (eVar) {
                }
                com.google.android.exoplayer2.audio.a aVar = c0055a.f5809b;
                int i11 = z.f13456a;
                aVar.d(eVar);
                return;
            case 3:
                c.a aVar2 = (c.a) this.f5673b;
                ((c) this.f5674c).z(aVar2.f6062a, aVar2.f6063b);
                return;
            case 4:
                o.a aVar3 = (o.a) this.f5673b;
                e eVar2 = (e) this.f5674c;
                aVar3.getClass();
                int i12 = z.f13456a;
                aVar3.f13899b.j(eVar2);
                return;
            case 5:
                a();
                return;
            case 6:
                Runnable runnable = (Runnable) this.f5673b;
                h.b bVar = (h.b) this.f5674c;
                try {
                    runnable.run();
                    return;
                } catch (Exception e4) {
                    ((h.a) bVar).a(e4);
                    throw e4;
                }
            default:
                ((e9) this.f5673b).a((Context) this.f5674c);
                return;
        }
    }
}
