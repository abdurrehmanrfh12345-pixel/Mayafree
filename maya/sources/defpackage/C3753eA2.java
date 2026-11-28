package defpackage;

import java.util.Iterator;

/* renamed from: eA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3753eA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public Iterator S;
    public int T;
    public final /* synthetic */ C4506hA2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3753eA2(C4506hA2 c4506hA2, String str, String str2, String str3, String str4, CS cs) {
        super(2, cs);
        this.U = c4506hA2;
        this.V = str;
        this.W = str2;
        this.X = str3;
        this.Y = str4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3753eA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3753eA2(this.U, this.V, this.W, this.X, this.Y, cs);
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
            if (i != 1) {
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
                    EnumC2288Vz2 enumC2288Vz2 = EnumC2288Vz2.R;
                    EnumC2288Vz2 enumC2288Vz22 = c2392Wz2.b;
                    String str = this.Y;
                    String str2 = this.X;
                    String str3 = this.W;
                    String str4 = this.V;
                    boolean z = false;
                    if (enumC2288Vz22 == enumC2288Vz2) {
                        String str5 = c2392Wz2.e;
                        if (!(!AbstractC2396Xa2.p(str5)) || AbstractC3579dT2.b(str5, str4, str3)) {
                            String str6 = c2392Wz2.d;
                            z = AbstractC2396Xa2.p(str6) ? true : AbstractC3579dT2.e(str6, SK.R(AbstractC6140ni.v(new String[]{str2, str}), " ", null, null, null, 62));
                        }
                    }
                    if (z) {
                        if (str3 == null) {
                            str3 = str4;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str == null) {
                            str = "";
                        }
                        String l = AbstractC3830eU.l(str3, " ka notification: ", str2, " — ", AbstractC1564Pa2.p0(120, str));
                        this.S = it;
                        this.R = currentTimeMillis;
                        this.T = 1;
                        if (C4506hA2.a(c4506hA2, c2392Wz2, l, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return C0589Fq2.a;
    }
}
