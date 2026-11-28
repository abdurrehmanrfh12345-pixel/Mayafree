package defpackage;

import java.util.LinkedHashMap;

/* renamed from: Ll0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1191Ll0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 3;
    public final /* synthetic */ float P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191Ll0(float f, long j, IY1 iy1) {
        super(1);
        this.P = f;
        this.Q = j;
        this.R = iy1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0359Dl0 c0359Dl0;
        switch (this.O) {
            case 0:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float c = C5716m02.c(interfaceC2712a10.d()) / 2.0f;
                float k = BU2.k(((Number) ((J92) this.R).getValue()).floatValue(), 0.0f, 1.0f);
                if (k >= 0.7f) {
                    c0359Dl0 = new C0359Dl0(1.0f, 0.0f);
                } else {
                    float d = AbstractC7582tT2.d(0.0f, 0.0f, 0.58f, 1.0f, k / 0.7f);
                    c0359Dl0 = new C0359Dl0(d, (1.0f - d) * 0.7f);
                }
                float f = c0359Dl0.b;
                if (f > 0.0f) {
                    interfaceC2712a10.D(ZK.b(f, this.Q), (interfaceC2712a10.B(this.P) * c0359Dl0.a) + c, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                }
                interfaceC2712a10.D(this.Q, c, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                return C0589Fq2.a;
            case 1:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                AbstractC3661do1 abstractC3661do1 = (AbstractC3661do1) this.R;
                long j = this.Q;
                CP cp = (CP) interfaceC2712a102.F().O;
                float f2 = this.P;
                cp.F(0.0f, f2);
                try {
                    AbstractC7820uQ2.c(interfaceC2712a102, abstractC3661do1, j);
                    ((CP) interfaceC2712a102.F().O).F(-0.0f, -f2);
                    return C0589Fq2.a;
                } catch (Throwable th) {
                    ((CP) interfaceC2712a102.F().O).F(-0.0f, -f2);
                    throw th;
                }
            case 2:
                C3934eu c3934eu = (C3934eu) obj;
                return c3934eu.b(new C3683du(0, new C1191Ll0(c3934eu.a() * this.P, ((InterfaceC5352kY1) this.R).j(c3934eu.N.d(), c3934eu.N.getLayoutDirection(), c3934eu), this.Q)));
            default:
                K00 k00 = (K00) obj;
                JY1 jy1 = JY1.N;
                float f3 = this.P;
                k00.a.put(jy1, Float.valueOf(f3));
                int i = (int) (this.Q & 4294967295L);
                float f4 = i;
                float f5 = f3 / 2;
                LinkedHashMap linkedHashMap = k00.a;
                if (f4 > f5 && !((IY1) this.R).a) {
                    linkedHashMap.put(JY1.P, Float.valueOf(f3 / 2.0f));
                }
                if (i != 0) {
                    linkedHashMap.put(JY1.O, Float.valueOf(Math.max(0.0f, f3 - f4)));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191Ll0(float f, AbstractC3661do1 abstractC3661do1, long j) {
        super(1);
        this.P = f;
        this.R = abstractC3661do1;
        this.Q = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191Ll0(C2945ax0 c2945ax0, long j, float f) {
        super(1);
        this.R = c2945ax0;
        this.Q = j;
        this.P = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191Ll0(InterfaceC5352kY1 interfaceC5352kY1, float f, long j) {
        super(1);
        this.R = interfaceC5352kY1;
        this.P = f;
        this.Q = j;
    }
}
