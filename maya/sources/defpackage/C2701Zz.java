package defpackage;

/* renamed from: Zz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2701Zz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6758qB R;
    public final /* synthetic */ C0830Hz S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2701Zz(C6758qB c6758qB, C0830Hz c0830Hz, CS cs) {
        super(2, cs);
        this.R = c6758qB;
        this.S = c0830Hz;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2701Zz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2701Zz(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return C0767Hj0.t(this.R, this.S.c, EnumC2999bA.V, C2748aA.g, true, 96);
    }
}
