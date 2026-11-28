package defpackage;

/* renamed from: oc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6368oc1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C8617xc1 S;
    public C4868ic1 T;
    public int U;
    public final /* synthetic */ C8617xc1 V;
    public final /* synthetic */ C4868ic1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6368oc1(C8617xc1 c8617xc1, C4868ic1 c4868ic1, CS cs) {
        super(2, cs);
        this.V = c8617xc1;
        this.W = c4868ic1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6368oc1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6368oc1(this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8617xc1 c8617xc1;
        C4625he1 c4625he1;
        C4868ic1 c4868ic1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            c8617xc1 = this.V;
            C4625he1 c4625he12 = c8617xc1.W;
            C4868ic1 c4868ic12 = this.W;
            this.R = c4625he12;
            this.S = c8617xc1;
            this.T = c4868ic12;
            this.U = 1;
            if (c4625he12.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c4625he1 = c4625he12;
            c4868ic1 = c4868ic12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4868ic1 = this.T;
            c8617xc1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            if (c8617xc1.X == c4868ic1) {
                c8617xc1.e(c4868ic1);
                if (!c8617xc1.Y) {
                    c8617xc1.k();
                }
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
