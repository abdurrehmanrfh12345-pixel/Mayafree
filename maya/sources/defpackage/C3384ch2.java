package defpackage;

/* renamed from: ch2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3384ch2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2420Xg2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3384ch2(C2420Xg2 c2420Xg2, CS cs) {
        super(2, cs);
        this.S = c2420Xg2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3384ch2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3384ch2(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6139nh2 c6139nh2 = C6139nh2.a;
            this.R = 1;
            if (C6139nh2.b(this.S, this) == enumC7579tT) {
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
