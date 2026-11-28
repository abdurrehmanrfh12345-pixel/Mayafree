package defpackage;

/* renamed from: h9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4499h9 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public /* synthetic */ InterfaceC7329sT R;
    public /* synthetic */ float S;
    public final /* synthetic */ C6027nF2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4499h9(C6027nF2 c6027nF2, CS cs) {
        super(3, cs);
        this.T = c6027nF2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        C4499h9 c4499h9 = new C4499h9(this.T, (CS) obj3);
        c4499h9.R = (InterfaceC7329sT) obj;
        c4499h9.S = floatValue;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4499h9.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        KX2.d(this.R, null, 0, new C4248g9(this.T, this.S, null), 3);
        return C0589Fq2.a;
    }
}
