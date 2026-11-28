package defpackage;

import java.util.List;

/* renamed from: dC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3511dC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C9014zC2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3511dC2(C9014zC2 c9014zC2, CS cs) {
        super(2, cs);
        this.S = c9014zC2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3511dC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3511dC2 c3511dC2 = new C3511dC2(this.S, cs);
        c3511dC2.R = obj;
        return c3511dC2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C9014zC2 c9014zC2 = this.S;
        try {
            List list = AbstractC0470En.a;
            rk1 = AbstractC0470En.c(c9014zC2.a);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? EnumC0366Dn.Q : rk1;
    }
}
