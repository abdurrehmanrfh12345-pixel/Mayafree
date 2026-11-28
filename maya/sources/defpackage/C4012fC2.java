package defpackage;

/* renamed from: fC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4012fC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C9014zC2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4012fC2(C9014zC2 c9014zC2, String str, CS cs) {
        super(2, cs);
        this.S = c9014zC2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4012fC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4012fC2 c4012fC2 = new C4012fC2(this.S, this.T, cs);
        c4012fC2.R = obj;
        return c4012fC2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C9014zC2 c9014zC2 = this.S;
        try {
            rk1 = L03.p(c9014zC2.a, this.T);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
