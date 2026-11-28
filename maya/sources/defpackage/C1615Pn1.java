package defpackage;

/* renamed from: Pn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1615Pn1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC0576Fn1 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ EnumC5732m41 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ EnumC1719Qn1 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ C1823Rn1 X;
    public final /* synthetic */ C0795Hq0 Y;
    public final /* synthetic */ InterfaceC0216Cb1 Z;
    public final /* synthetic */ InterfaceC0439Ef0 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1615Pn1(EnumC0576Fn1 enumC0576Fn1, String str, EnumC5732m41 enumC5732m41, float f, long j, long j2, boolean z, EnumC1719Qn1 enumC1719Qn1, boolean z2, C1823Rn1 c1823Rn1, C0795Hq0 c0795Hq0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2, int i3) {
        super(2);
        this.O = enumC0576Fn1;
        this.P = str;
        this.Q = enumC5732m41;
        this.R = f;
        this.S = j;
        this.T = j2;
        this.U = z;
        this.V = enumC1719Qn1;
        this.W = z2;
        this.X = c1823Rn1;
        this.Y = c0795Hq0;
        this.Z = interfaceC0216Cb1;
        this.a0 = interfaceC0439Ef0;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.b0 | 1);
        int h2 = LU2.h(this.c0);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.Z;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.a0;
        AbstractC6571pQ2.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC0216Cb1, interfaceC0439Ef0, (TO) obj, h, h2, this.d0);
        return C0589Fq2.a;
    }
}
