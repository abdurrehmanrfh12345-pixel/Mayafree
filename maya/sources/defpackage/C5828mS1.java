package defpackage;

/* renamed from: mS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5828mS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0543Ff0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5828mS1(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.T = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5828mS1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5828mS1 c5828mS1 = new C5828mS1(this.T, cs);
        c5828mS1.S = obj;
        return c5828mS1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C5578lS1 c5578lS1 = new C5578lS1(this.T, null);
            this.R = 1;
            if (c0329Dd2.Q0(c5578lS1, this) == enumC7579tT) {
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
