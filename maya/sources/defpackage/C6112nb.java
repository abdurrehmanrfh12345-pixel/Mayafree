package defpackage;

/* renamed from: nb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6112nb extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7111rb S;
    public final /* synthetic */ C7700tx0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6112nb(C7111rb c7111rb, C7700tx0 c7700tx0, CS cs) {
        super(2, cs);
        this.S = c7111rb;
        this.T = c7700tx0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6112nb) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6112nb(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            G1 g1 = G1.p0;
            this.R = 1;
            if (AbstractC7542tJ2.h(g1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                throw new RuntimeException();
            }
            LX2.c(obj);
        }
        InterfaceC1160Ld1 i2 = this.S.i();
        if (i2 == null) {
            return C0589Fq2.a;
        }
        C5862mb c5862mb = new C5862mb(this.T, 0);
        this.R = 2;
        C8601xY1.j((C8601xY1) i2, c5862mb, this);
        return enumC7579tT;
    }
}
