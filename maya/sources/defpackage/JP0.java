package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class JP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ BT1 U;
    public final /* synthetic */ QP0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JP0(List list, ET1 et1, QP0 qp0, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = et1;
        this.V = qp0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        JP0 jp0 = new JP0(this.T, (ET1) this.U, this.V, cs);
        jp0.S = obj;
        return jp0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            List E = SK.E(this.T);
            ArrayList arrayList = new ArrayList(UK.t(E, 10));
            Iterator it = E.iterator();
            while (it.hasNext()) {
                arrayList.add(KX2.b(interfaceC7329sT, null, new IP0((ET1) this.U, this.V, (String) it.next(), null), 3));
            }
            this.R = 1;
            obj = LU2.b(arrayList, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        ArrayList I = SK.I((Iterable) obj);
        int e = CP0.e(UK.t(I, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it2 = I.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            linkedHashMap.put(((U42) next).a, next);
        }
        return linkedHashMap;
    }
}
