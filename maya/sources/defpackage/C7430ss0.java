package defpackage;

/* renamed from: ss0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7430ss0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C7680ts0 S;
    public int T;
    public final /* synthetic */ C7680ts0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7430ss0(C7680ts0 c7680ts0, CS cs) {
        super(2, cs);
        this.U = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7430ss0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7430ss0(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        C7680ts0 c7680ts0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C7680ts0 c7680ts02 = this.U;
        if (i == 0) {
            LX2.c(obj);
            c4625he1 = c7680ts02.j;
            this.R = c4625he1;
            this.S = c7680ts02;
            this.T = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c7680ts0 = c7680ts02;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7680ts0 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            C7680ts0.b(c7680ts0);
            c7680ts0.h(true);
            c4625he1.f(null);
            c7680ts02.l();
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            c7680ts02.B.o(c0589Fq2);
            return c0589Fq2;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
