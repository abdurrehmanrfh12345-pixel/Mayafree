package defpackage;

/* renamed from: Et1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0496Et1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC0392Dt1 O;
    public final /* synthetic */ EnumC5732m41 P;
    public final /* synthetic */ EnumC1463Ob1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ EnumC0576Fn1 T;
    public final /* synthetic */ EnumC1719Qn1 U;
    public final /* synthetic */ C0795Hq0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0496Et1(EnumC0392Dt1 enumC0392Dt1, EnumC5732m41 enumC5732m41, EnumC1463Ob1 enumC1463Ob1, float f, long j, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = enumC0392Dt1;
        this.P = enumC5732m41;
        this.Q = enumC1463Ob1;
        this.R = f;
        this.S = j;
        this.T = enumC0576Fn1;
        this.U = enumC1719Qn1;
        this.V = c0795Hq0;
        this.W = z;
        this.X = interfaceC0439Ef0;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Y | 1);
        EnumC1719Qn1 enumC1719Qn1 = this.U;
        C0795Hq0 c0795Hq0 = this.V;
        AbstractC8824yR2.c(this.O, this.P, this.Q, this.R, this.S, this.T, enumC1719Qn1, c0795Hq0, this.W, this.X, (TO) obj, h);
        return C0589Fq2.a;
    }
}
