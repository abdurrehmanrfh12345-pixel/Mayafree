package defpackage;

/* renamed from: Uz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2181Uz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6758qB R;
    public final /* synthetic */ EnumC2999bA S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181Uz(C6758qB c6758qB, EnumC2999bA enumC2999bA, CS cs) {
        super(2, cs);
        this.R = c6758qB;
        this.S = enumC2999bA;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2181Uz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2181Uz(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int i = 1 - C2748aA.k.b;
        MF2 mf2 = C2748aA.g;
        return C0767Hj0.t(this.R, i, this.S, mf2, false, 112);
    }
}
