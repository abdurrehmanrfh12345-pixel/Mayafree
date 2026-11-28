package defpackage;

/* renamed from: dc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3612dc extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC5194jv2 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ InterfaceC9141zi1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3612dc(InterfaceC5194jv2 interfaceC5194jv2, long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC9141zi1 interfaceC9141zi1) {
        super(2);
        this.O = interfaceC5194jv2;
        this.P = j;
        this.Q = z;
        this.R = interfaceC0216Cb1;
        this.S = interfaceC9141zi1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC8466x03.a(AbstractC3560dP.q.a(this.O), AbstractC1416Np2.o(-1426434671, to, new C3361cc(this.P, this.Q, this.R, this.S)), to, 56);
        }
        return C0589Fq2.a;
    }
}
