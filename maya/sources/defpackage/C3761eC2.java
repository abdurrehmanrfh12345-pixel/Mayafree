package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: eC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3761eC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C9014zC2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3761eC2(C9014zC2 c9014zC2, CS cs) {
        super(2, cs);
        this.S = c9014zC2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3761eC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3761eC2 c3761eC2 = new C3761eC2(this.S, cs);
        c3761eC2.R = obj;
        return c3761eC2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ?? rk1;
        LX2.c(obj);
        try {
            ArrayList o = L03.o(this.S.a);
            rk1 = new ArrayList(UK.t(o, 10));
            Iterator it = o.iterator();
            while (it.hasNext()) {
                C3067bR c3067bR = (C3067bR) it.next();
                rk1.add(new C7157rm1(c3067bR.a, c3067bR.b));
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? H30.N : rk1;
    }
}
