package defpackage;

/* renamed from: Ff1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0544Ff1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ EnumC5732m41 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ EnumC0576Fn1 T;
    public final /* synthetic */ EnumC1719Qn1 U;
    public final /* synthetic */ C0795Hq0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC0216Cb1 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0544Ff1(String str, EnumC5732m41 enumC5732m41, float f, long j, long j2, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = str;
        this.P = enumC5732m41;
        this.Q = f;
        this.R = j;
        this.S = j2;
        this.T = enumC0576Fn1;
        this.U = enumC1719Qn1;
        this.V = c0795Hq0;
        this.W = z;
        this.X = interfaceC0216Cb1;
        this.Y = interfaceC0439Ef0;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Z | 1);
        int h2 = LU2.h(this.a0);
        C0795Hq0 c0795Hq0 = this.V;
        boolean z = this.W;
        AbstractC5797mK2.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, c0795Hq0, z, this.X, this.Y, (TO) obj, h, h2);
        return C0589Fq2.a;
    }
}
