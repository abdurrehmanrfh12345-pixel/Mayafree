package defpackage;

/* renamed from: oS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6326oS extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8575xS T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6326oS(C8575xS c8575xS, CS cs) {
        super(2, cs);
        this.T = c8575xS;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6326oS) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6326oS c6326oS = new C6326oS(this.T, cs);
        c6326oS.S = obj;
        return c6326oS;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            I i2 = new I(this.T, 18);
            this.R = 1;
            Object b = AbstractC4574hR2.b(c0329Dd2, new C6576pS(i2, null), this);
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
