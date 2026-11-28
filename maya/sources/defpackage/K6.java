package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class K6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C8741y7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K6(C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        K6 k6 = (K6) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        k6.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        K6 k6 = new K6(this.S, cs);
        k6.R = obj;
        return k6;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            List list = C8408wm2.b((C8408wm2) ((U41) this.S.e.P).b.j.getValue(), "warm up").a;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C7158rm2) it.next()).a);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
