package defpackage;

/* renamed from: Cd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0225Cd2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0329Dd2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0225Cd2(C0329Dd2 c0329Dd2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0225Cd2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0225Cd2(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = this.S;
            InterfaceC0959Jf0 interfaceC0959Jf0 = c0329Dd2.d0;
            this.R = 1;
            if (interfaceC0959Jf0.j(c0329Dd2, this) == enumC7579tT) {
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
