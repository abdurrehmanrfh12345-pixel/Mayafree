package defpackage;

/* renamed from: mq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5925mq2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ AbstractActivityC3798eM S;
    public final /* synthetic */ EnumC5425kq2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5925mq2(AbstractActivityC3798eM abstractActivityC3798eM, CS cs, EnumC5425kq2 enumC5425kq2) {
        super(2, cs);
        this.S = abstractActivityC3798eM;
        this.T = enumC5425kq2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5925mq2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5925mq2(this.S, cs, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            EnumC6037nI0 enumC6037nI0 = EnumC6037nI0.Q;
            EnumC5425kq2 enumC5425kq2 = this.T;
            AbstractActivityC3798eM abstractActivityC3798eM = this.S;
            C5675lq2 c5675lq2 = new C5675lq2(abstractActivityC3798eM, null, enumC5425kq2);
            this.R = 1;
            Object b = CX2.b(abstractActivityC3798eM.N, enumC6037nI0, c5675lq2, this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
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
