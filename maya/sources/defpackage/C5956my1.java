package defpackage;

/* renamed from: my1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5956my1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ ML U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5956my1(C0204By1 c0204By1, int i, NL nl, int i2, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = i;
        this.U = nl;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5956my1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5956my1(this.S, this.T, (NL) this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5706ly1 c5706ly1 = new C5706ly1((NL) this.U, null);
            this.R = 1;
            obj = AbstractC6067nP2.e(10000L, c5706ly1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
        if (abstractC4701hx1 == null) {
            abstractC4701hx1 = C3948ex1.b;
        }
        C0204By1 c0204By1 = this.S;
        c0204By1.T.remove(new Integer(this.T));
        KX2.d(c0204By1.v, null, 0, new C5456ky1(this.V, c0204By1, abstractC4701hx1, null), 3);
        return C0589Fq2.a;
    }
}
