package defpackage;

import java.util.List;

/* renamed from: r32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6978r32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public DE1 R;
    public long S;
    public int T;
    public final /* synthetic */ long U;
    public final /* synthetic */ Integer V;
    public final /* synthetic */ C2918aq1 W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ C2559Yp1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6978r32(long j, Integer num, C2918aq1 c2918aq1, C2663Zp1 c2663Zp1, C2559Yp1 c2559Yp1, CS cs) {
        super(2, cs);
        this.U = j;
        this.V = num;
        this.W = c2918aq1;
        this.X = c2663Zp1;
        this.Y = c2559Yp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6978r32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6978r32(this.U, this.V, this.W, this.X, this.Y, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x008a -> B:12:0x008d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        DE1 b;
        long currentTimeMillis;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2918aq1 c2918aq1 = this.W;
        C2663Zp1 c2663Zp1 = this.X;
        Integer num = this.V;
        long j = this.U;
        C2559Yp1 c2559Yp1 = this.Y;
        if (i == 0) {
            LX2.c(obj);
            List list = AbstractC7478t32.a;
            if (j == c2918aq1.h() || num == null) {
                c2663Zp1.i(num != null ? num.intValue() : c2663Zp1.h());
                return c0589Fq2;
            }
            C7882ug0.b(C7882ug0.a, EnumC3097bY1.T, 0.0f, 6);
            b = AbstractC9086zU2.b(j);
            currentTimeMillis = System.currentTimeMillis();
            if (System.currentTimeMillis() - currentTimeMillis < 620) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                List list2 = AbstractC7478t32.a;
                c2559Yp1.i(0.0f);
                c2918aq1.i(j);
                return c0589Fq2;
            }
            currentTimeMillis = this.S;
            b = this.R;
            LX2.c(obj);
            if (System.currentTimeMillis() - currentTimeMillis < 620) {
                int g = b.g(1, 7);
                List list3 = AbstractC7478t32.a;
                c2663Zp1.i(g);
                c2559Yp1.i(((c2559Yp1.h() + 37.0f) + b.f(40)) % 360.0f);
                this.R = b;
                this.S = currentTimeMillis;
                this.T = 1;
                if (AbstractC4040fJ2.d(70L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (System.currentTimeMillis() - currentTimeMillis < 620) {
                    int intValue = num.intValue();
                    List list4 = AbstractC7478t32.a;
                    c2663Zp1.i(intValue);
                    float h = c2559Yp1.h();
                    float f = c2559Yp1.h() > 180.0f ? 360.0f : 0.0f;
                    C0793Hp2 q = AbstractC4833iT2.q(80, 0, null, 6);
                    RM1 rm1 = new RM1(c2559Yp1, 5);
                    this.R = null;
                    this.T = 2;
                    if (AbstractC1416Np2.c(h, f, q, rm1, this, 4) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    List list22 = AbstractC7478t32.a;
                    c2559Yp1.i(0.0f);
                    c2918aq1.i(j);
                    return c0589Fq2;
                }
            }
        }
    }
}
