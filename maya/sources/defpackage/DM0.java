package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C5807mN0 U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ C2918aq1 W;
    public final /* synthetic */ C2663Zp1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DM0(long j, C5807mN0 c5807mN0, C1569Pc c1569Pc, C2918aq1 c2918aq1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.T = j;
        this.U = c5807mN0;
        this.V = c1569Pc;
        this.W = c2918aq1;
        this.X = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DM0(this.T, this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9 A[RETURN] */
    /* JADX WARN: Type inference failed for: r9v5, types: [H30] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int a;
        boolean z;
        CM0 cm0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C1569Pc c1569Pc = this.V;
        C5807mN0 c5807mN0 = this.U;
        if (i == 0) {
            LX2.c(obj);
            C0021Ae2 c0021Ae2 = NM0.a;
            C2918aq1 c2918aq1 = this.W;
            long h = c2918aq1.h();
            long j = this.T;
            if (j == h || c5807mN0 == null) {
                c2918aq1.i(j);
                Float f = new Float(Float.MAX_VALUE);
                this.S = 1;
                return c1569Pc.e(this, f) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
            c2918aq1.i(j);
            C5056jN0 c5056jN0 = C5056jN0.a;
            a = (int) C5056jN0.a(c5807mN0);
            this.X.i(a);
            Float f2 = new Float(0.0f);
            this.R = a;
            this.S = 2;
            if (c1569Pc.e(this, f2) == enumC7579tT) {
                return enumC7579tT;
            }
            z = c5807mN0.b.c;
            ?? r9 = H30.N;
            if (!z) {
            }
            cm0 = new CM0(c1569Pc, a, r9, null);
            this.S = 3;
            if (AbstractC5815mP0.c(cm0, this) != enumC7579tT) {
            }
        } else {
            if (i == 1) {
                LX2.c(obj);
            }
            if (i == 2) {
                a = this.R;
                LX2.c(obj);
                z = c5807mN0.b.c;
                ?? r92 = H30.N;
                if (!z) {
                    int i2 = c5807mN0.d;
                    int i3 = c5807mN0.c;
                    int i4 = i3 == -1 ? 1 : i2 - i3;
                    if (i4 > 0) {
                        r92 = new ArrayList(i4);
                        int i5 = 1;
                        while (i5 < i4) {
                            r92.add(new YT(i5 * 150, EnumC3097bY1.V));
                            i5++;
                            i4 = i4;
                        }
                        r92.add(new YT(i4 * 150, true ^ c5807mN0.e.isEmpty() ? EnumC3097bY1.W : i2 == 56 ? EnumC3097bY1.X : EnumC3097bY1.V));
                    }
                }
                cm0 = new CM0(c1569Pc, a, r92, null);
                this.S = 3;
                if (AbstractC5815mP0.c(cm0, this) != enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        }
        return c0589Fq2;
    }
}
