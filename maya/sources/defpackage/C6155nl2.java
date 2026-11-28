package defpackage;

import java.util.List;

/* renamed from: nl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6155nl2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6405ol2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6155nl2(C6405ol2 c6405ol2, int i) {
        super(1);
        this.O = i;
        this.P = c6405ol2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        PW pw;
        C2332Wk2 c2332Wk2;
        C2332Wk2 c2332Wk22;
        switch (this.O) {
            case 0:
                List list = (List) obj;
                C6405ol2 c6405ol2 = this.P;
                C2247Vp1 Q0 = c6405ol2.Q0();
                C6655pl2 c6655pl2 = c6405ol2.b0;
                InterfaceC4296gL interfaceC4296gL = c6405ol2.h0;
                C6655pl2 e = C6655pl2.e(c6655pl2, interfaceC4296gL != null ? interfaceC4296gL.a() : ZK.h, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                HD0 hd0 = Q0.o;
                if (hd0 != null && (pw = Q0.i) != null) {
                    C9119zd c9119zd = new C9119zd(6, Q0.a, null);
                    if (Q0.j != null && Q0.n != null) {
                        long b = JQ.b(Q0.p, 0, 0, 0, 0, 10);
                        H30 h30 = H30.N;
                        int i = Q0.f;
                        boolean z = Q0.e;
                        int i2 = Q0.d;
                        InterfaceC0119Bd0 interfaceC0119Bd0 = Q0.c;
                        c2332Wk2 = new C2332Wk2(new C2228Vk2(c9119zd, e, h30, i, z, i2, pw, hd0, interfaceC0119Bd0, b), new C2091Uc1(new C6484p5(c9119zd, e, h30, pw, interfaceC0119Bd0), b, Q0.f, EO2.a(Q0.d, 2)), Q0.l);
                        if (c2332Wk2 == null) {
                            list.add(c2332Wk2);
                            c2332Wk22 = c2332Wk2;
                        } else {
                            c2332Wk22 = null;
                        }
                        return Boolean.valueOf(c2332Wk22 == null);
                    }
                }
                c2332Wk2 = null;
                if (c2332Wk2 == null) {
                }
                return Boolean.valueOf(c2332Wk22 == null);
            case 1:
                String str = ((C9119zd) obj).N;
                C6405ol2 c6405ol22 = this.P;
                C5905ml2 c5905ml2 = c6405ol22.l0;
                if (c5905ml2 == null) {
                    C5905ml2 c5905ml22 = new C5905ml2(c6405ol22.a0, str);
                    C2247Vp1 c2247Vp1 = new C2247Vp1(str, c6405ol22.b0, c6405ol22.c0, c6405ol22.d0, c6405ol22.e0, c6405ol22.f0, c6405ol22.g0);
                    c2247Vp1.c(c6405ol22.Q0().i);
                    c5905ml22.d = c2247Vp1;
                    c6405ol22.l0 = c5905ml22;
                } else if (!TX2.b(str, c5905ml2.b)) {
                    c5905ml2.b = str;
                    C2247Vp1 c2247Vp12 = c5905ml2.d;
                    if (c2247Vp12 != null) {
                        C6655pl2 c6655pl22 = c6405ol22.b0;
                        InterfaceC0119Bd0 interfaceC0119Bd02 = c6405ol22.c0;
                        int i3 = c6405ol22.d0;
                        boolean z2 = c6405ol22.e0;
                        int i4 = c6405ol22.f0;
                        int i5 = c6405ol22.g0;
                        c2247Vp12.a = str;
                        c2247Vp12.b = c6655pl22;
                        c2247Vp12.c = interfaceC0119Bd02;
                        c2247Vp12.d = i3;
                        c2247Vp12.e = z2;
                        c2247Vp12.f = i4;
                        c2247Vp12.g = i5;
                        c2247Vp12.j = null;
                        c2247Vp12.n = null;
                        c2247Vp12.o = null;
                        c2247Vp12.q = -1;
                        c2247Vp12.r = -1;
                        c2247Vp12.p = I03.j(0, 0, 0, 0);
                        c2247Vp12.l = OX2.a(0, 0);
                        c2247Vp12.k = false;
                        C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    }
                }
                AbstractC3102bZ2.c(c6405ol22);
                KY2.g(c6405ol22);
                AbstractC4044fK2.d(c6405ol22);
                return Boolean.TRUE;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C6405ol2 c6405ol23 = this.P;
                C5905ml2 c5905ml23 = c6405ol23.l0;
                if (c5905ml23 == null) {
                    return Boolean.FALSE;
                }
                c5905ml23.c = booleanValue;
                AbstractC3102bZ2.c(c6405ol23);
                KY2.g(c6405ol23);
                AbstractC4044fK2.d(c6405ol23);
                return Boolean.TRUE;
        }
    }
}
