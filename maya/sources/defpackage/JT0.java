package defpackage;

/* loaded from: classes.dex */
public final class JT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C5888mh1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JT0(C5888mh1 c5888mh1, CS cs) {
        super(2, cs);
        this.T = c5888mh1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        JT0 jt0 = new JT0(this.T, cs);
        jt0.S = obj;
        return jt0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C5888mh1 c5888mh1 = this.T;
                this.R = 1;
                C5435kt0 c5435kt0 = C5888mh1.k;
                if (c5888mh1.b(false, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
