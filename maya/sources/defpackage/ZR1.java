package defpackage;

/* loaded from: classes.dex */
public final class ZR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZR1(InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZR1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ZR1 zr1 = new ZR1(this.T, cs);
        zr1.S = obj;
        return zr1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            this.R = 1;
            if (AbstractC2710a03.d(c0329Dd2, this.T, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
