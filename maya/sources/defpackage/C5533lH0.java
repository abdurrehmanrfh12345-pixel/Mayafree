package defpackage;

/* renamed from: lH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5533lH0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5783mH0 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5533lH0(C5783mH0 c5783mH0, C6862qb c6862qb, CS cs) {
        super(2, cs);
        this.S = c5783mH0;
        this.T = c6862qb;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C5533lH0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5533lH0(this.S, (C6862qb) this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            throw new RuntimeException();
        }
        LX2.c(obj);
        this.R = 1;
        AbstractC1028Jw1.a(this.S, (C6862qb) this.T, this);
        return enumC7579tT;
    }
}
