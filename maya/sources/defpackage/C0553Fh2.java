package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Fh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0553Fh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0553Fh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List q0;
        LX2.c(obj);
        C6139nh2 c6139nh2 = C6139nh2.a;
        ArrayList u = C6139nh2.u();
        ArrayList arrayList = C6139nh2.x;
        synchronized (arrayList) {
            q0 = SK.q0(arrayList);
        }
        return new C1727Qp1(u, q0);
    }
}
