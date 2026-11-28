package defpackage;

/* renamed from: fx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4200fx2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4200fx2(float f, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.O = f;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        float f = this.O;
        C2172Uw2.p();
        C2172Uw2.q = BU2.k(f, 0.1f, 0.9f);
        C2172Uw2.h();
        C2172Uw2.T();
        this.P.setValue(Float.valueOf(C2172Uw2.q));
        this.Q.setValue(Float.valueOf(C2172Uw2.u()));
        return C0589Fq2.a;
    }
}
