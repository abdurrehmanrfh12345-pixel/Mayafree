package defpackage;

/* renamed from: wQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8319wQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8569xQ1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8319wQ1(C8569xQ1 c8569xQ1, int i, CS cs) {
        super(2, cs);
        this.S = c8569xQ1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8319wQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8319wQ1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C3816eQ1 c3816eQ1 = this.S.a;
            C0793Hp2 c0793Hp2 = AbstractC6381of2.b;
            this.R = 1;
            Object a = AbstractC7852uY2.a(c3816eQ1, this.T - c3816eQ1.a.h(), c0793Hp2, this);
            if (a != enumC7579tT) {
                a = c0589Fq2;
            }
            if (a == enumC7579tT) {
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
