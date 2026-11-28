package defpackage;

/* renamed from: Th1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2007Th1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4265gD0 S;
    public final /* synthetic */ SC0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2007Th1(C4265gD0 c4265gD0, SC0 sc0, CS cs) {
        super(2, cs);
        this.S = c4265gD0;
        this.T = sc0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2007Th1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2007Th1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            long j = this.T.a;
            this.R = 1;
            C4265gD0 c4265gD0 = this.S;
            c4265gD0.getClass();
            Object h = KX2.h(AbstractC7349sY.b, new C2761aD0(c4265gD0, j, null), this);
            if (h != enumC7579tT) {
                h = c0589Fq2;
            }
            if (h == enumC7579tT) {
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
