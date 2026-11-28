package defpackage;

/* renamed from: vE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8022vE2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ K92 S;
    public final /* synthetic */ C2087Ub1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8022vE2(K92 k92, C2087Ub1 c2087Ub1, CS cs) {
        super(2, cs);
        this.S = k92;
        this.T = c2087Ub1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C8022vE2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8022vE2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5862mb c5862mb = new C5862mb(this.T, 8);
            this.R = 1;
            if (this.S.a(c5862mb, this) == enumC7579tT) {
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
