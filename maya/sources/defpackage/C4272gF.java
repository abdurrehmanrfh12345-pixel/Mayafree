package defpackage;

/* renamed from: gF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4272gF extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4272gF(Integer num, boolean z, int i, boolean z2, CS cs) {
        super(2, cs);
        this.S = num;
        this.T = z;
        this.U = i;
        this.V = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4272gF) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4272gF(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5520lE c5520lE = C5520lE.a;
            boolean z = this.T;
            Boolean valueOf = Boolean.valueOf(z);
            Integer num = z ? null : new Integer(this.U);
            Boolean valueOf2 = Boolean.valueOf(this.V);
            this.R = 1;
            if (c5520lE.q(this.S, valueOf, num, valueOf2, true, this) == enumC7579tT) {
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
