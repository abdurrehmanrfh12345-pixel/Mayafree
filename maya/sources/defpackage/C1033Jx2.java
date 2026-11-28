package defpackage;

/* renamed from: Jx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1033Jx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1552Ox2 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC1974Sz0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1033Jx2(C1552Ox2 c1552Ox2, int i, F82 f82, CS cs) {
        super(2, cs);
        this.T = c1552Ox2;
        this.U = i;
        this.V = f82;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1033Jx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1033Jx2 c1033Jx2 = new C1033Jx2(this.T, this.U, (F82) this.V, cs);
        c1033Jx2.S = obj;
        return c1033Jx2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (C1552Ox2.c(this.T, interfaceC7329sT, this.U, (F82) this.V, this) == enumC7579tT) {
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
