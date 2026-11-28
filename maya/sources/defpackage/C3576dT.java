package defpackage;

/* renamed from: dT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3576dT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0329Dd2 S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3576dT(C0329Dd2 c0329Dd2, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3576dT) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3576dT(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC2710a03.d(this.S, this.T, this) == enumC7579tT) {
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
