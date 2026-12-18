package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter;
import alldocumentreader.office.viewer.filereader.main.home.HomePageItemType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.main.HomeFragment$updateLoadFile$1", f = "HomeFragment.kt", l = {218, 219}, m = "invokeSuspend")
final class HomeFragment$updateLoadFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ f8.a $context;
    final /* synthetic */ n0 $lastJob;
    final /* synthetic */ lh.a<eh.d> $onComplete;
    int label;
    final /* synthetic */ HomeFragment this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.main.HomeFragment$updateLoadFile$1$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.main.HomeFragment$updateLoadFile$1$1", f = "HomeFragment.kt", l = {237}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        final /* synthetic */ f8.a $context;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        int label;
        final /* synthetic */ HomeFragment this$0;

        /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.main.HomeFragment$updateLoadFile$1$1$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f428a;

            static {
                int[] iArr = new int[HomePageItemType.values().length];
                iArr[HomePageItemType.ALL_FILE.ordinal()] = 1;
                iArr[HomePageItemType.PDF.ordinal()] = 2;
                iArr[HomePageItemType.WORD.ordinal()] = 3;
                iArr[HomePageItemType.EXCEL.ordinal()] = 4;
                iArr[HomePageItemType.PPT.ordinal()] = 5;
                iArr[HomePageItemType.TXT.ordinal()] = 6;
                iArr[HomePageItemType.DIRECTORIES.ordinal()] = 7;
                iArr[HomePageItemType.FAVORITES.ordinal()] = 8;
                iArr[HomePageItemType.MORE.ordinal()] = 9;
                iArr[HomePageItemType.RECYCLE_BIN.ordinal()] = 10;
                f428a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f8.a aVar, HomeFragment homeFragment, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$context = aVar;
            this.this$0 = homeFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.$context, this.this$0, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayListF;
            int i10;
            int i11;
            int i12;
            int i13;
            Object objD;
            int i14;
            int i15;
            int i16;
            ArrayList arrayList;
            Iterator<alldocumentreader.office.viewer.filereader.main.home.a> it;
            String strZ0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i17 = this.label;
            LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
            boolean z10 = true;
            if (i17 == 0) {
                rb.a.n0(obj);
                arrayListF = LoadFileDataUtil.f(this.$context);
                Iterator it2 = arrayListF.iterator();
                i10 = 0;
                i11 = 0;
                int i18 = 0;
                i12 = 0;
                i13 = 0;
                while (it2.hasNext()) {
                    int i19 = ((e0.d) it2.next()).f10471a;
                    if (i19 != 1) {
                        if (i19 != 2) {
                            if (i19 == 3) {
                                i18++;
                            } else if (i19 == 4) {
                                i11++;
                            } else if (i19 == 5) {
                                i10++;
                            } else if (i19 != 7) {
                            }
                        }
                        i12++;
                    } else {
                        i13++;
                    }
                }
                f8.a aVar = this.$context;
                this.L$0 = arrayListF;
                this.I$0 = i13;
                this.I$1 = i12;
                this.I$2 = i18;
                this.I$3 = i11;
                this.I$4 = i10;
                this.label = 1;
                objD = loadFileDataUtil.d(aVar, this);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i14 = i18;
            } else {
                if (i17 != 1) {
                    throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggaWk8dilrCSdSdwd0DSA5byJvDXQ6bmU=", "NRFlsaIW"));
                }
                int i20 = this.I$4;
                int i21 = this.I$3;
                i14 = this.I$2;
                int i22 = this.I$1;
                int i23 = this.I$0;
                arrayListF = (ArrayList) this.L$0;
                rb.a.n0(obj);
                i12 = i22;
                i13 = i23;
                i10 = i20;
                i11 = i21;
                objD = obj;
            }
            Iterable<e0.d> iterable = (Iterable) objD;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                i15 = 0;
            } else {
                i15 = 0;
                for (e0.d dVar : iterable) {
                    kotlin.jvm.internal.f.f(dVar, "<this>");
                    int iC = 30 - dVar.c();
                    if (iC < 0) {
                        iC = 0;
                    }
                    if ((iC > 0) && (i15 = i15 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.$context).n(i15);
            Iterator<alldocumentreader.office.viewer.filereader.main.home.a> it3 = this.this$0.f423s0.iterator();
            while (it3.hasNext()) {
                alldocumentreader.office.viewer.filereader.main.home.a next = it3.next();
                switch (a.f428a[next.f467a.ordinal()]) {
                    case 1:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(arrayList.size());
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 2:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(i13);
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 3:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(i12);
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 4:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(i14);
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 5:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(i11);
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 6:
                        i16 = i15;
                        arrayList = arrayListF;
                        it = it3;
                        strZ0 = this.this$0.z0(i10);
                        continue;
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 7:
                        boolean zM = a0.b.m(this.$context);
                        LoadFileRepo.a aVar2 = LoadFileRepo.f404m;
                        long j10 = 0;
                        if (zM) {
                            f8.a context = this.$context;
                            kotlin.jvm.internal.f.f(context, "context");
                            try {
                                ArrayList<e0.d> arrayListC = aVar2.a(context).C();
                                int size = arrayListC.size();
                                int i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        i16 = i15;
                                        try {
                                            if (i24 < arrayListC.size()) {
                                                e0.d dVar2 = arrayListC.get(i24);
                                                kotlin.jvm.internal.f.e(dVar2, "fileModelList[i]");
                                                arrayList = arrayListF;
                                                it = it3;
                                                try {
                                                    j10 += dVar2.f10477h;
                                                    i24++;
                                                    i15 = i16;
                                                    arrayListF = arrayList;
                                                    it3 = it;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            arrayList = arrayListF;
                                            it = it3;
                                        }
                                        fd.b.P("lfmlgafl", th);
                                        strZ0 = a.m.L(context, j10);
                                        continue;
                                    } else {
                                        i16 = i15;
                                    }
                                }
                                arrayList = arrayListF;
                                it = it3;
                            } catch (Throwable th4) {
                                th = th4;
                                i16 = i15;
                            }
                            strZ0 = a.m.L(context, j10);
                            continue;
                        } else {
                            i16 = i15;
                            arrayList = arrayListF;
                            it = it3;
                            f8.a context2 = this.$context;
                            kotlin.jvm.internal.f.f(context2, "context");
                            try {
                                ArrayList<e0.d> arrayListC2 = aVar2.a(context2).C();
                                int size2 = arrayListC2.size();
                                for (int i25 = 0; i25 < size2 && i25 < arrayListC2.size(); i25++) {
                                    e0.d dVar3 = arrayListC2.get(i25);
                                    kotlin.jvm.internal.f.e(dVar3, "fileModelList[i]");
                                    j10 += dVar3.f10477h;
                                }
                            } catch (Throwable th5) {
                                fd.b.P("lfmlgafl", th5);
                            }
                            strZ0 = a.m.U(context2, j10);
                        }
                        next.a(strZ0);
                        i15 = i16;
                        arrayListF = arrayList;
                        it3 = it;
                        z10 = true;
                        break;
                    case 8:
                        strZ0 = this.this$0.z0(LoadFileDataUtil.a(this.$context, z10).size());
                        break;
                    case 9:
                        strZ0 = "";
                        break;
                    case 10:
                        strZ0 = this.this$0.z0(i15);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                i16 = i15;
                arrayList = arrayListF;
                it = it3;
                next.a(strZ0);
                i15 = i16;
                arrayListF = arrayList;
                it3 = it;
                z10 = true;
            }
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeFragment$updateLoadFile$1(n0 n0Var, HomeFragment homeFragment, lh.a<eh.d> aVar, f8.a aVar2, kotlin.coroutines.c<? super HomeFragment$updateLoadFile$1> cVar) {
        super(2, cVar);
        this.$lastJob = n0Var;
        this.this$0 = homeFragment;
        this.$onComplete = aVar;
        this.$context = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new HomeFragment$updateLoadFile$1(this.$lastJob, this.this$0, this.$onComplete, this.$context, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((HomeFragment$updateLoadFile$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomePageAdapter homePageAdapter;
        lh.a<eh.d> aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggX2kidiRrJidSdwd0DSA5byJvDXQ6bmU=", "xLKCV5PH"));
                }
                rb.a.n0(obj);
            }
            HomeFragment homeFragment = this.this$0;
            int i11 = HomeFragment.f412w0;
            homeFragment.F0();
            homePageAdapter = this.this$0.r0;
            if (homePageAdapter != null) {
                homePageAdapter.notifyDataSetChanged();
            }
            aVar = this.$onComplete;
            if (aVar != null) {
                aVar.invoke();
            }
            return eh.d.f10775a;
        }
        rb.a.n0(obj);
        n0 n0Var = this.$lastJob;
        if (n0Var != null) {
            this.label = 1;
            if (n0Var.m(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        kotlinx.coroutines.scheduling.a aVar2 = a0.f13540b;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.this$0, null);
        this.label = 2;
        if (fd.b.W(aVar2, anonymousClass1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        HomeFragment homeFragment2 = this.this$0;
        int i12 = HomeFragment.f412w0;
        homeFragment2.F0();
        homePageAdapter = this.this$0.r0;
        if (homePageAdapter != null) {
            homePageAdapter.notifyDataSetChanged();
        }
        aVar = this.$onComplete;
        if (aVar != null) {
            aVar.invoke();
        }
        return eh.d.f10775a;
    }
}
