package defpackage;

/* renamed from: g9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4248g9 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6027nF2 S;
    public final /* synthetic */ float T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4248g9(C6027nF2 c6027nF2, float f, CS cs) {
        super(2, cs);
        this.S = c6027nF2;
        this.T = f;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4248g9) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4248g9(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (this.S.A(this.T, this) == enumC7579tT) {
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
