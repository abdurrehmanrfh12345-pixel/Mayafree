package defpackage;

/* renamed from: Ox1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1551Ox1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1551Ox1(C0204By1 c0204By1, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1551Ox1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1551Ox1 c1551Ox1 = new C1551Ox1(this.T, this.U, cs);
        c1551Ox1.S = obj;
        return c1551Ox1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C0204By1 c0204By1 = this.T;
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.U;
                this.R = 1;
                obj = C0204By1.i(c0204By1, 0L, interfaceC0543Ff0, this, 3);
                if (obj == enumC7579tT) {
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
