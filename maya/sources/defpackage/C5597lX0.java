package defpackage;

/* renamed from: lX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5597lX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ U41 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5597lX0(U41 u41, CS cs) {
        super(2, cs);
        this.S = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5597lX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5597lX0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        while (!this.S.e0.R()) {
            this.R = 1;
            if (AbstractC4040fJ2.d(100L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
