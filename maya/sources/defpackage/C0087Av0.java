package defpackage;

/* renamed from: Av0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087Av0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ AI1 R;
    public final /* synthetic */ C6216o02 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0087Av0(C8037vI1 c8037vI1, C6216o02 c6216o02, CS cs) {
        super(2, cs);
        this.R = c8037vI1;
        this.S = c6216o02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0087Av0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0087Av0((C8037vI1) this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return RU2.d(((C8037vI1) this.R).a, this.S);
    }
}
