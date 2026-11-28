package defpackage;

/* renamed from: b12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2965b12 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public /* synthetic */ long R;
    public final /* synthetic */ C3967f12 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2965b12(C3967f12 c3967f12, CS cs) {
        super(3, cs);
        this.S = c3967f12;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j = ((C7891ui1) obj2).a;
        C2965b12 c2965b12 = new C2965b12(this.S, (CS) obj3);
        c2965b12.R = j;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2965b12.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        long j = this.R;
        C3967f12 c3967f12 = this.S;
        c3967f12.a0.i((c3967f12.U ? c3967f12.T.h() - C7891ui1.e(j) : C7891ui1.e(j)) - c3967f12.Z.h());
        return C0589Fq2.a;
    }
}
