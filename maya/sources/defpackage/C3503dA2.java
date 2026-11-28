package defpackage;

import java.util.Iterator;

/* renamed from: dA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3503dA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public Iterator S;
    public int T;
    public final /* synthetic */ C4506hA2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3503dA2(C4506hA2 c4506hA2, String str, String str2, boolean z, CS cs) {
        super(2, cs);
        this.U = c4506hA2;
        this.V = str;
        this.W = str2;
        this.X = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3503dA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3503dA2(this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long currentTimeMillis;
        Iterator it;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C4506hA2 c4506hA2 = this.U;
        if (i == 0) {
            LX2.c(obj);
            currentTimeMillis = System.currentTimeMillis();
            it = c4506hA2.d.a(currentTimeMillis).iterator();
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            currentTimeMillis = this.R;
            it = this.S;
            LX2.c(obj);
        }
        while (it.hasNext()) {
            C2392Wz2 c2392Wz2 = (C2392Wz2) it.next();
            if (currentTimeMillis < c2392Wz2.h) {
                long j = c2392Wz2.j;
                if (j == 0 || currentTimeMillis - j >= 60000) {
                    EnumC2288Vz2 enumC2288Vz2 = EnumC2288Vz2.Q;
                    String str = this.W;
                    String str2 = this.V;
                    EnumC2288Vz2 enumC2288Vz22 = c2392Wz2.b;
                    if (enumC2288Vz22 == enumC2288Vz2 && AbstractC3579dT2.b(c2392Wz2.d, str2, str)) {
                        if (str == null) {
                            str = str2;
                        }
                        String j2 = AbstractC5894mj.j(str, " khul gaya");
                        this.S = it;
                        this.R = currentTimeMillis;
                        this.T = 1;
                        if (C4506hA2.a(c4506hA2, c2392Wz2, j2, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else if (enumC2288Vz22 == EnumC2288Vz2.S && str2 != null && !AbstractC2396Xa2.p(str2) && !this.X) {
                        if (str == null) {
                            str = str2;
                        }
                        String g = AbstractC1815Rl1.g("screen badal gayi — ab ", str, " saamne hai");
                        this.S = it;
                        this.R = currentTimeMillis;
                        this.T = 2;
                        if (C4506hA2.a(c4506hA2, c2392Wz2, g, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
            }
        }
        return C0589Fq2.a;
    }
}
