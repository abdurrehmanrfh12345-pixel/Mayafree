package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class JE2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9126ze2 S;
    public final /* synthetic */ C5777mF2 T;
    public final /* synthetic */ InterfaceC6396oj1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JE2(C9126ze2 c9126ze2, C5777mF2 c5777mF2, InterfaceC6396oj1 interfaceC6396oj1, CS cs) {
        super(2, cs);
        this.S = c9126ze2;
        this.T = c5777mF2;
        this.U = interfaceC6396oj1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JE2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JE2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C5777mF2 c5777mF2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C9126ze2 c9126ze2 = this.S;
            c9126ze2.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) c9126ze2.O).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                c5777mF2 = this.T;
                if (!hasNext) {
                    break;
                }
                Object next = it.next();
                if (((BQ) next).b(c5777mF2)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BQ bq = (BQ) it2.next();
                bq.getClass();
                arrayList2.add(new C2061Tv(new AQ(bq, null), F30.N, -2, 1));
            }
            InterfaceC1047Kb0 h = AbstractC7070rQ2.h(new C1774Rb0((InterfaceC1047Kb0[]) SK.q0(arrayList2).toArray(new InterfaceC1047Kb0[0]), 2));
            C3112bc0 c3112bc0 = new C3112bc0(12, this.U, c5777mF2);
            this.R = 1;
            if (h.a(c3112bc0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
