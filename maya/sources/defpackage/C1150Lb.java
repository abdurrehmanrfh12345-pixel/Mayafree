package defpackage;

/* renamed from: Lb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1150Lb extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1253Mb T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1150Lb(C1253Mb c1253Mb, CS cs) {
        super(2, cs);
        this.T = c1253Mb;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C1150Lb) r((CS) obj2, (C7950ux0) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1150Lb c1150Lb = new C1150Lb(this.T, cs);
        c1150Lb.S = obj;
        return c1150Lb;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7950ux0 c7950ux0 = (C7950ux0) this.S;
            this.S = c7950ux0;
            C1253Mb c1253Mb = this.T;
            this.R = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            C1292Mk2 c1292Mk2 = c1253Mb.O;
            InterfaceC1132Kw1 interfaceC1132Kw1 = c1292Mk2.a;
            interfaceC1132Kw1.b();
            c1292Mk2.b.set(new C1708Qk2(c1292Mk2, interfaceC1132Kw1));
            c1865Ry.y(new C1(7, c7950ux0, c1253Mb));
            if (c1865Ry.u() == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
