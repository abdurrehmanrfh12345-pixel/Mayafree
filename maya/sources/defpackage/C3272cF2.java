package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: cF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3272cF2 extends AbstractC1790Rf0 implements InterfaceC1270Mf0 {
    public static final C3272cF2 V = new AbstractC1790Rf0(6, AbstractC3523dF2.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.InterfaceC1270Mf0
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        C7063rP c7063rP = (C7063rP) obj2;
        C3773eF2 c3773eF2 = (C3773eF2) obj3;
        PC1 pc1 = (PC1) obj6;
        int i = JO1.a;
        C1684Qe2 c1684Qe2 = new C1684Qe2(context, (WorkDatabase) obj4, c7063rP);
        AbstractC7919up1.a(context, SystemJobService.class, true);
        C7363sb1.m().getClass();
        return TK.m(c1684Qe2, new C2222Vj0(context, c7063rP, (C2032Tn2) obj5, pc1, new C4275gF2(19, pc1, c3773eF2), c3773eF2));
    }
}
