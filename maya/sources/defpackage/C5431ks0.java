package defpackage;

/* renamed from: ks0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5431ks0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C7680ts0 S;
    public long T;
    public int U;
    public final /* synthetic */ C7680ts0 V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5431ks0(C7680ts0 c7680ts0, long j, CS cs) {
        super(2, cs);
        this.V = c7680ts0;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5431ks0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5431ks0(this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        C7680ts0 c7680ts0;
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            C7680ts0 c7680ts02 = this.V;
            c4625he1 = c7680ts02.j;
            this.R = c4625he1;
            this.S = c7680ts02;
            long j2 = this.W;
            this.T = j2;
            this.U = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c7680ts0 = c7680ts02;
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.T;
            c7680ts0 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            C7680ts0.b(c7680ts0);
            boolean c = C7680ts0.c(c7680ts0, j);
            c7680ts0.f();
            return Boolean.valueOf(c);
        } finally {
            c4625he1.f(null);
        }
    }
}
