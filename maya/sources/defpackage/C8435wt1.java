package defpackage;

/* renamed from: wt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8435wt1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EnumC0392Dt1 P;
    public final /* synthetic */ EnumC5732m41 Q;
    public final /* synthetic */ EnumC1463Ob1 R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC0216Cb1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC0959Jf0 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8435wt1(EnumC0392Dt1 enumC0392Dt1, EnumC5732m41 enumC5732m41, EnumC1463Ob1 enumC1463Ob1, float f, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = enumC0392Dt1;
        this.Q = enumC5732m41;
        this.R = enumC1463Ob1;
        this.S = f;
        this.T = interfaceC0216Cb1;
        this.U = z;
        this.V = str;
        this.W = interfaceC0439Ef0;
        this.X = c5802mM;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Y | 1);
                String str = this.V;
                C5802mM c5802mM = (C5802mM) this.X;
                AbstractC8324wR2.d(this.P, this.Q, this.R, this.S, this.T, this.U, str, this.W, c5802mM, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Y | 1);
                String str2 = this.V;
                C5802mM c5802mM2 = (C5802mM) this.X;
                AbstractC8324wR2.d(this.P, this.Q, this.R, this.S, this.T, this.U, str2, this.W, c5802mM2, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Y | 1);
                String str3 = this.V;
                C5802mM c5802mM3 = (C5802mM) this.X;
                AbstractC8324wR2.d(this.P, this.Q, this.R, this.S, this.T, this.U, str3, this.W, c5802mM3, (TO) obj, h3);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.Y | 1);
                String str4 = this.V;
                C5802mM c5802mM4 = (C5802mM) this.X;
                AbstractC8324wR2.d(this.P, this.Q, this.R, this.S, this.T, this.U, str4, this.W, c5802mM4, (TO) obj, h4);
                return C0589Fq2.a;
        }
    }
}
