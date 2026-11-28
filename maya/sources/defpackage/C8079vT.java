package defpackage;

import androidx.work.CoroutineWorker;

/* renamed from: vT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8079vT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2702Zz0 R;
    public int S;
    public final /* synthetic */ C2702Zz0 T;
    public final /* synthetic */ CoroutineWorker U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8079vT(C2702Zz0 c2702Zz0, CoroutineWorker coroutineWorker, CS cs) {
        super(2, cs);
        this.T = c2702Zz0;
        this.U = coroutineWorker;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8079vT c8079vT = (C8079vT) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8079vT.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8079vT(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = this.T;
            this.S = 1;
            this.U.getClass();
            throw new IllegalStateException("Not implemented");
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C2702Zz0 c2702Zz0 = this.R;
        LX2.c(obj);
        c2702Zz0.N.j(obj);
        return C0589Fq2.a;
    }
}
