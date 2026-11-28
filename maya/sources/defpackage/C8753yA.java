package defpackage;

/* renamed from: yA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8753yA extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ ZA R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8753yA(ZA za, int i, CS cs) {
        super(2, cs);
        this.R = za;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8753yA) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8753yA(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return C0767Hj0.t(this.R.f, this.S, CA.b, CA.g, false, 112);
    }
}
