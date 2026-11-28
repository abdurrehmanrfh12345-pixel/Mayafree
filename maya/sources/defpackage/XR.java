package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class XR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3572dS R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR(C3572dS c3572dS, long j, CS cs) {
        super(2, cs);
        this.R = c3572dS;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XR(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Integer num;
        LX2.c(obj);
        C3572dS c3572dS = this.R;
        Object obj2 = c3572dS.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                c3572dS.c();
                Iterable iterable = (Iterable) c3572dS.f.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C7571tR) obj3).b != j) {
                        arrayList.add(obj3);
                    }
                }
                int size = ((List) c3572dS.f.getValue()).size() - arrayList.size();
                if (size > 0) {
                    c3572dS.d(arrayList);
                }
                num = new Integer(size);
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }
}
