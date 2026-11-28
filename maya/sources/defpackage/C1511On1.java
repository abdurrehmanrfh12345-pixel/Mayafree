package defpackage;

import android.graphics.Canvas;

/* renamed from: On1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1511On1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C0056An1 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ EnumC5732m41 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ EnumC1719Qn1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C8911yn1 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ C1823Rn1 Y;
    public final /* synthetic */ C0795Hq0 Z;
    public final /* synthetic */ C0264Cn1 a0;
    public final /* synthetic */ C2559Yp1 b0;
    public final /* synthetic */ AbstractC0472En1 c0;
    public final /* synthetic */ C0160Bn1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1511On1(C0056An1 c0056An1, float f, boolean z, EnumC5732m41 enumC5732m41, long j, long j2, EnumC1719Qn1 enumC1719Qn1, String str, C8911yn1 c8911yn1, boolean z2, C1823Rn1 c1823Rn1, C0795Hq0 c0795Hq0, C0264Cn1 c0264Cn1, C2559Yp1 c2559Yp1, AbstractC0472En1 abstractC0472En1, C0160Bn1 c0160Bn1) {
        super(1);
        this.O = c0056An1;
        this.P = f;
        this.Q = z;
        this.R = enumC5732m41;
        this.S = j;
        this.T = j2;
        this.U = enumC1719Qn1;
        this.V = str;
        this.W = c8911yn1;
        this.X = z2;
        this.Y = c1823Rn1;
        this.Z = c0795Hq0;
        this.a0 = c0264Cn1;
        this.b0 = c2559Yp1;
        this.c0 = abstractC0472En1;
        this.d0 = c0160Bn1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float min = Math.min(C5716m02.d(interfaceC2712a10.d()), C5716m02.b(interfaceC2712a10.d()));
        if (min > 0.0f) {
            this.O.a = C5716m02.d(interfaceC2712a10.d()) / 2.0f;
            this.O.b = C5716m02.b(interfaceC2712a10.d()) / 2.0f;
            C0056An1 c0056An1 = this.O;
            c0056An1.c = min / 2.0f;
            c0056An1.d = this.b0.h();
            this.O.e = BU2.k(this.P, 0.0f, 1.0f);
            C0056An1 c0056An12 = this.O;
            float f = c0056An12.f;
            float f2 = c0056An12.e;
            c0056An12.f = (BU2.k(f2 > f ? 0.45f : 0.12f, 0.0f, 1.0f) * (f2 - f)) + f;
            C0056An1 c0056An13 = this.O;
            c0056An13.g = this.Q;
            c0056An13.h = this.R;
            c0056An13.k = AbstractC5216k03.j(this.S);
            this.O.l = AbstractC5216k03.j(this.T);
            C0056An1 c0056An14 = this.O;
            c0056An14.m = this.U;
            c0056An14.n = this.V;
            c0056An14.o = this.W;
            c0056An14.p = this.X;
            c0056An14.q = this.Y.a;
            this.O.r = this.Y.b;
            C0056An1 c0056An15 = this.O;
            c0056An15.s = this.Z;
            c0056An15.i = this.a0.a(this.R, c0056An15.e);
            c0056An15.j = Math.round(r1.b * 8.0f) / 8.0f;
            AbstractC0472En1 abstractC0472En1 = this.c0;
            C0056An1 c0056An16 = this.O;
            C0160Bn1 c0160Bn1 = this.d0;
            InterfaceC2489Xy t = interfaceC2712a10.F().t();
            Canvas canvas = I9.a;
            abstractC0472En1.b(((H9) t).a, c0056An16, c0160Bn1);
        }
        return C0589Fq2.a;
    }
}
