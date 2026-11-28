package defpackage;

/* renamed from: Gr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0697Gr2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0801Hr2 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0697Gr2(C0801Hr2 c0801Hr2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, int i, int i2) {
        super(2);
        this.O = c0801Hr2;
        this.P = j;
        this.Q = interfaceC0216Cb1;
        this.R = z;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.Q;
        boolean z = this.R;
        H2.a(this.O, this.P, interfaceC0216Cb1, z, (TO) obj, h, this.T);
        return C0589Fq2.a;
    }
}
