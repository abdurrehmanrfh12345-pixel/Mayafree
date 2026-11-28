package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* loaded from: classes.dex */
public final class PS implements I61 {
    public final /* synthetic */ C7032rH0 a;
    public final /* synthetic */ InterfaceC0543Ff0 b;
    public final /* synthetic */ C0669Gk2 c;
    public final /* synthetic */ InterfaceC8641xi1 d;
    public final /* synthetic */ PW e;
    public final /* synthetic */ int f;

    public PS(C7032rH0 c7032rH0, InterfaceC0543Ff0 interfaceC0543Ff0, C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1, PW pw, int i) {
        this.a = c7032rH0;
        this.b = interfaceC0543Ff0;
        this.c = c0669Gk2;
        this.d = interfaceC8641xi1;
        this.e = pw;
        this.f = i;
    }

    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        C7032rH0 c7032rH0 = this.a;
        c7032rH0.a.a(interfaceC5459kz0.getLayoutDirection());
        C6484p5 c6484p5 = c7032rH0.a.j;
        if (c6484p5 != null) {
            return AbstractC5297kK2.a(c6484p5.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0275  */
    @Override // defpackage.I61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J61 f(K61 k61, List list, long j) {
        C7032rH0 c7032rH0;
        boolean z;
        C2436Xk2 c2436Xk2;
        C2332Wk2 c2332Wk2;
        int k;
        int i;
        C6484p5 c6484p5;
        C2332Wk2 c2332Wk22;
        PS ps;
        C7032rH0 c7032rH02;
        C7032rH0 c7032rH03 = this.a;
        V42 c = AbstractC4965j03.c();
        InterfaceC0543Ff0 f = c != null ? c.f() : null;
        V42 d = AbstractC4965j03.d(c);
        try {
            C2436Xk2 d2 = c7032rH03.d();
            C2332Wk2 c2332Wk23 = d2 != null ? d2.a : null;
            C2432Xj2 c2432Xj2 = c7032rH03.a;
            HD0 layoutDirection = k61.getLayoutDirection();
            int i2 = c2432Xj2.f;
            boolean z2 = c2432Xj2.e;
            int i3 = c2432Xj2.c;
            if (c2332Wk23 != null) {
                C2091Uc1 c2091Uc1 = c2332Wk23.b;
                if (!c2091Uc1.a.b()) {
                    C2228Vk2 c2228Vk2 = c2332Wk23.a;
                    if (TX2.b(c2228Vk2.a, c2432Xj2.a) && c2228Vk2.b.c(c2432Xj2.b) && TX2.b(c2228Vk2.c, c2432Xj2.i) && c2228Vk2.d == i3 && c2228Vk2.e == z2 && EO2.a(c2228Vk2.f, i2) && TX2.b(c2228Vk2.g, c2432Xj2.g) && c2228Vk2.h == layoutDirection && TX2.b(c2228Vk2.i, c2432Xj2.h)) {
                        int k2 = JQ.k(j);
                        z = z2;
                        long j2 = c2228Vk2.j;
                        if (k2 == JQ.k(j2) && (!(z || EO2.a(i2, 2)) || (JQ.i(j) == JQ.i(j2) && JQ.h(j) == JQ.h(j2)))) {
                            c7032rH0 = c7032rH03;
                            c2332Wk2 = c2332Wk23;
                            c2436Xk2 = d2;
                            c2332Wk22 = new C2332Wk2(new C2228Vk2(c2228Vk2.a, c2432Xj2.b, c2228Vk2.c, c2228Vk2.d, c2228Vk2.e, c2228Vk2.f, c2228Vk2.g, c2228Vk2.h, c2228Vk2.i, j), c2091Uc1, I03.f(j, OX2.a(AbstractC5297kK2.a(c2091Uc1.d), AbstractC5297kK2.a(c2091Uc1.e))));
                            long j3 = c2332Wk22.c;
                            Integer valueOf = Integer.valueOf((int) (j3 >> 32));
                            Integer valueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                            int intValue = valueOf.intValue();
                            int intValue2 = valueOf2.intValue();
                            if (TX2.b(c2332Wk2, c2332Wk22)) {
                                C2436Xk2 c2436Xk22 = c2436Xk2;
                                C2436Xk2 c2436Xk23 = new C2436Xk2(c2332Wk22, c2436Xk22 != null ? c2436Xk22.c : null);
                                c7032rH02 = c7032rH0;
                                c7032rH02.i.setValue(c2436Xk23);
                                c7032rH02.p = false;
                                ps = this;
                                ps.b.l(c2332Wk22);
                                AbstractC1417Nq.j(c7032rH02, ps.c, ps.d);
                            } else {
                                ps = this;
                                c7032rH02 = c7032rH0;
                            }
                            c7032rH02.g.setValue(new LZ(ps.e.y0(ps.f != 1 ? AbstractC5297kK2.a(c2332Wk22.b.b(0)) : 0)));
                            return k61.o(intValue, intValue2, CP0.f(new C1727Qp1(S8.a, Integer.valueOf(Math.round(c2332Wk22.d))), new C1727Qp1(S8.b, Integer.valueOf(Math.round(c2332Wk22.e)))), BR.U);
                        }
                        c7032rH0 = c7032rH03;
                        c2436Xk2 = d2;
                        c2332Wk2 = c2332Wk23;
                        c2432Xj2.a(layoutDirection);
                        k = JQ.k(j);
                        int i4 = Reader.READ_DONE;
                        i = ((!z || EO2.a(i2, 2)) && JQ.e(j)) ? JQ.i(j) : Integer.MAX_VALUE;
                        int i5 = (z && EO2.a(i2, 2)) ? 1 : i3;
                        if (k != i) {
                            C6484p5 c6484p52 = c2432Xj2.j;
                            if (c6484p52 == null) {
                                throw new IllegalStateException("layoutIntrinsics must be called first");
                            }
                            i = BU2.l(AbstractC5297kK2.a(c6484p52.c()), k, i);
                        }
                        c6484p5 = c2432Xj2.j;
                        if (c6484p5 != null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        int h = JQ.h(j);
                        int min = Math.min(0, 262142);
                        int min2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
                        int d3 = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
                        if (h != Integer.MAX_VALUE) {
                            i4 = Math.min(d3, h);
                        }
                        C2091Uc1 c2091Uc12 = new C2091Uc1(c6484p5, I03.a(min, min2, Math.min(d3, 0), i4), i5, EO2.a(i2, 2));
                        c2332Wk22 = new C2332Wk2(new C2228Vk2(c2432Xj2.a, c2432Xj2.b, c2432Xj2.i, c2432Xj2.c, c2432Xj2.e, c2432Xj2.f, c2432Xj2.g, layoutDirection, c2432Xj2.h, j), c2091Uc12, I03.f(j, OX2.a(AbstractC5297kK2.a(c2091Uc12.d), AbstractC5297kK2.a(c2091Uc12.e))));
                        long j32 = c2332Wk22.c;
                        Integer valueOf3 = Integer.valueOf((int) (j32 >> 32));
                        Integer valueOf22 = Integer.valueOf((int) (j32 & 4294967295L));
                        int intValue3 = valueOf3.intValue();
                        int intValue22 = valueOf22.intValue();
                        if (TX2.b(c2332Wk2, c2332Wk22)) {
                        }
                        c7032rH02.g.setValue(new LZ(ps.e.y0(ps.f != 1 ? AbstractC5297kK2.a(c2332Wk22.b.b(0)) : 0)));
                        return k61.o(intValue3, intValue22, CP0.f(new C1727Qp1(S8.a, Integer.valueOf(Math.round(c2332Wk22.d))), new C1727Qp1(S8.b, Integer.valueOf(Math.round(c2332Wk22.e)))), BR.U);
                    }
                }
            }
            c7032rH0 = c7032rH03;
            z = z2;
            c2436Xk2 = d2;
            c2332Wk2 = c2332Wk23;
            c2432Xj2.a(layoutDirection);
            k = JQ.k(j);
            int i42 = Reader.READ_DONE;
            if (z) {
            }
            if (z) {
            }
            if (k != i) {
            }
            c6484p5 = c2432Xj2.j;
            if (c6484p5 != null) {
            }
        } finally {
            AbstractC4965j03.f(c, d, f);
        }
    }
}
