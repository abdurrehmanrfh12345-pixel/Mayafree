package defpackage;

/* renamed from: sA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7253sA extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0204By1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7253sA(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7253sA) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7253sA c7253sA = new C7253sA(this.T, cs);
        c7253sA.S = obj;
        return c7253sA;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i = 2;
        int i2 = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i3 == 0) {
            LX2.c(obj);
            C0204By1 c0204By1 = this.T;
            ME1 me1 = c0204By1.i;
            InterfaceC1047Kb0 h = AbstractC7070rQ2.h(new C4987j6(c0204By1.e, 1));
            C6754qA c6754qA = new C6754qA(3, 0, null);
            NU nu = new NU(i);
            this.R = 1;
            Object h2 = AbstractC5967n03.h(this, nu, C3309cP.o0, new C3362cc0(c6754qA, null, i2), new InterfaceC1047Kb0[]{me1, h});
            if (h2 != enumC7579tT) {
                h2 = c0589Fq2;
            }
            if (h2 == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
