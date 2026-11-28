package defpackage;

/* renamed from: Tz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2079Tz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3251cA1 S;
    public final /* synthetic */ AbstractC2825aT0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2079Tz1(C3251cA1 c3251cA1, AbstractC2825aT0 abstractC2825aT0, CS cs) {
        super(2, cs);
        this.S = c3251cA1;
        this.T = abstractC2825aT0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2079Tz1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2079Tz1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0204By1 i2 = this.S.i();
            C1975Sz1 c1975Sz1 = new C1975Sz1(this.T, null);
            this.R = 1;
            obj = AbstractC7070rQ2.j(i2.o, c1975Sz1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
