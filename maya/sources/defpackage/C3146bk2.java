package defpackage;

/* renamed from: bk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3146bk2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6834qU S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3146bk2(C6834qU c6834qU, CS cs) {
        super(2, cs);
        this.S = c6834qU;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3146bk2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3146bk2(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C6834qU c6834qU = this.S;
            c6834qU.getClass();
            Object c = AbstractC5815mP0.c(new C6584pU(c6834qU, null), this);
            if (c != enumC7579tT) {
                c = c0589Fq2;
            }
            if (c == enumC7579tT) {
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
