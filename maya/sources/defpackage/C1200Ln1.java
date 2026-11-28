package defpackage;

/* renamed from: Ln1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1200Ln1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC0576Fn1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ EnumC1719Qn1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C0795Hq0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1200Ln1(EnumC0576Fn1 enumC0576Fn1, boolean z, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = enumC0576Fn1;
        this.P = z;
        this.Q = enumC1719Qn1;
        this.R = j;
        this.S = j2;
        this.T = c0795Hq0;
        this.U = interfaceC0439Ef0;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        C0795Hq0 c0795Hq0 = this.T;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.U;
        AbstractC1303Mn1.h(this.O, this.P, this.Q, this.R, this.S, c0795Hq0, interfaceC0439Ef0, (TO) obj, h);
        return C0589Fq2.a;
    }
}
