package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: cG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3274cG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3274cG0(C6029nG0 c6029nG0, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3274cG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3274cG0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List list;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        synchronized (c6029nG0.b) {
            c6029nG0.e();
            list = (List) c6029nG0.g.getValue();
        }
        List list2 = AbstractC8501x91.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            C8251w91 c8251w91 = (C8251w91) obj2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (TX2.b(((C8251w91) it.next()).b, c8251w91.b)) {
                        break;
                    }
                }
            }
            arrayList.add(obj2);
        }
        return SK.d0(list, arrayList);
    }
}
