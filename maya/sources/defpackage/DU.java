package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class DU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public Object S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ List V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DU(List list, ArrayList arrayList, CS cs) {
        super(2, cs);
        this.V = list;
        this.W = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DU) r((CS) obj2, obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DU du = new DU(this.V, (ArrayList) this.W, cs);
        du.U = obj;
        return du;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Iterator it;
        List list;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            obj = this.U;
            it = this.V.iterator();
            list = this.W;
        } else if (i == 1) {
            Object obj2 = this.S;
            Iterator it2 = this.R;
            List list2 = (List) this.U;
            LX2.c(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C3019bF(1, 5, null));
                this.U = list2;
                this.R = it2;
                this.S = null;
                this.T = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.R;
            list = (List) this.U;
            LX2.c(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        AbstractC8232w42.l(it.next());
        this.U = list;
        this.R = it;
        this.S = obj;
        this.T = 1;
        throw null;
    }
}
