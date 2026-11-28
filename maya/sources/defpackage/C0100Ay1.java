package defpackage;

/* renamed from: Ay1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0100Ay1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0100Ay1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0100Ay1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0100Ay1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0555Fi0 c0555Fi0 = C0204By1.Y;
            C0204By1 c0204By1 = this.S;
            InterfaceC1047Kb0 h = AbstractC7070rQ2.h(new C6490p61(c0204By1.r().g, c0204By1, 1));
            C5862mb c5862mb = new C5862mb(c0204By1, 7);
            this.R = 1;
            if (h.a(c5862mb, this) == enumC7579tT) {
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
