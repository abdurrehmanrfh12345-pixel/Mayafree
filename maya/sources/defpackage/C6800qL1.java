package defpackage;

/* renamed from: qL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6800qL1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7299sL1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6800qL1(C7299sL1 c7299sL1, CS cs) {
        super(2, cs);
        this.S = c7299sL1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6800qL1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6800qL1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1569Pc c1569Pc = this.S.f;
            Float f = new Float(0.0f);
            C0793Hp2 q = AbstractC4833iT2.q(150, 0, AbstractC5473l20.d, 2);
            this.R = 1;
            if (C1569Pc.c(c1569Pc, f, q, null, this, 12) == enumC7579tT) {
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
