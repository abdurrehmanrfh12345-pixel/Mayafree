package defpackage;

/* renamed from: lC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5512lC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1151Lb0 T;
    public final /* synthetic */ AbstractC6012nC U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5512lC(InterfaceC1151Lb0 interfaceC1151Lb0, AbstractC6012nC abstractC6012nC, CS cs) {
        super(2, cs);
        this.T = interfaceC1151Lb0;
        this.U = abstractC6012nC;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5512lC) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5512lC c5512lC = new C5512lC(this.T, this.U, cs);
        c5512lC.S = obj;
        return c5512lC;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            AbstractC6012nC abstractC6012nC = this.U;
            int i2 = abstractC6012nC.O;
            if (i2 == -3) {
                i2 = -2;
            }
            InterfaceC0959Jf0 c5762mC = new C5762mC(abstractC6012nC, null);
            SC1 sc1 = new SC1(AbstractC6209nz0.d(interfaceC7329sT, abstractC6012nC.N), AbstractC5607lZ2.a(i2, abstractC6012nC.P, 4));
            sc1.v0(3, sc1, c5762mC);
            this.R = 1;
            Object d = AbstractC7820uQ2.d(this.T, sc1, true, this);
            if (d != enumC7579tT) {
                d = c0589Fq2;
            }
            if (d == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
