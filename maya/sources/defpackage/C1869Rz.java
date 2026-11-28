package defpackage;

/* renamed from: Rz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1869Rz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6758qB R;
    public final /* synthetic */ C0830Hz S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1869Rz(C6758qB c6758qB, C0830Hz c0830Hz, CS cs) {
        super(2, cs);
        this.R = c6758qB;
        this.S = c0830Hz;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1869Rz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1869Rz(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return C0767Hj0.t(this.R, this.S.c, C2748aA.b, C2748aA.g, false, 112);
    }
}
