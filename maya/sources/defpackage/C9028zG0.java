package defpackage;

/* renamed from: zG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9028zG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BG0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9028zG0(BG0 bg0, CS cs) {
        super(2, cs);
        this.T = bg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9028zG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9028zG0 c9028zG0 = new C9028zG0(this.T, cs);
        c9028zG0.S = obj;
        return c9028zG0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 d = IW1.g.d(this.T.b);
                this.R = 1;
                obj = AbstractC7070rQ2.i(d.f, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = ((V41) obj).c0;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? "91" : rk1;
    }
}
