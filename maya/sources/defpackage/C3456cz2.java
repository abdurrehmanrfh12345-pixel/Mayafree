package defpackage;

import java.util.Set;

/* renamed from: cz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3456cz2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ long P;
    public final /* synthetic */ C4959iz2 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ UG1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ UG1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3456cz2(long j, long j2, C4959iz2 c4959iz2, long j3, UG1 ug1, boolean z, UG1 ug12) {
        super(2);
        this.O = j;
        this.P = j2;
        this.Q = c4959iz2;
        this.R = j3;
        this.S = ug1;
        this.T = z;
        this.U = ug12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4459gz2 c4459gz2;
        String str;
        C5461kz2 c5461kz2 = (C5461kz2) obj;
        ((Number) obj2).longValue();
        Set set = C5711lz2.a;
        C4959iz2 c4959iz2 = this.Q;
        boolean z = c4959iz2.a;
        long j = this.P;
        if (!z) {
            c4459gz2 = new C4459gz2(null, false, "hotword_off");
        } else if (c4959iz2.b) {
            c4459gz2 = new C4459gz2(null, false, "models_held");
        } else {
            long j2 = c5461kz2.B;
            long j3 = this.O;
            long j4 = this.R;
            boolean e = C5711lz2.e(j2, j3, j4);
            boolean z2 = c4959iz2.f;
            if (!e || z2) {
                long j5 = c5461kz2.a;
                if (j5 == 0 || j3 - j5 < j4) {
                    c4459gz2 = new C4459gz2(null, false, "watching");
                } else if (C5711lz2.e(c5461kz2.j, j3, j4)) {
                    c4459gz2 = new C4459gz2(null, false, "woke");
                } else if (!C5711lz2.e(c5461kz2.k, j3, j4)) {
                    c4459gz2 = new C4459gz2(null, false, "not_used");
                } else if (z2) {
                    c4459gz2 = new C4459gz2(null, false, "assistant_card");
                } else {
                    EnumC4208fz2 enumC4208fz2 = (!c4959iz2.c || C5711lz2.e(c5461kz2.l, j3, j4)) ? EnumC4208fz2.MIC_PERMISSION : C5711lz2.e(c5461kz2.n, j3, j4) ? EnumC4208fz2.MIC_SILENCED : C5711lz2.e(c5461kz2.m, j3, j4) ? EnumC4208fz2.MIC_BUSY : C5711lz2.e(c5461kz2.p, j3, j4) ? EnumC4208fz2.LEASE : (!C5711lz2.e(c5461kz2.o, j3, j4) || c4959iz2.d) ? (C5711lz2.e(c5461kz2.o, j3, j4) && c4959iz2.e) ? EnumC4208fz2.AUTOSTART : null : EnumC4208fz2.BATTERY;
                    if (enumC4208fz2 == null) {
                        c4459gz2 = new C4459gz2(null, false, "no_cause");
                    } else {
                        String b = C5711lz2.b(c5461kz2, j);
                        c4459gz2 = new C4459gz2(enumC4208fz2, b.equals("shown"), b);
                    }
                }
            } else {
                String b2 = C5711lz2.b(c5461kz2, j);
                c4459gz2 = new C4459gz2(EnumC4208fz2.SWIPE_KILL, b2.equals("shown"), b2);
            }
        }
        this.S.N = c4459gz2;
        boolean z3 = this.T;
        String str2 = c4459gz2.c;
        if (!z3) {
            if (C5711lz2.c.contains(str2)) {
                return c5461kz2;
            }
            if (c5461kz2.y == j) {
                if (TX2.b(c5461kz2.z, C5711lz2.g(c4459gz2))) {
                    return c5461kz2;
                }
            }
        }
        long j6 = c5461kz2.j;
        long j7 = this.O;
        String a = C5711lz2.a(j6, j7);
        String a2 = C5711lz2.a(c5461kz2.k, j7);
        EnumC4208fz2 enumC4208fz22 = c4459gz2.a;
        if (enumC4208fz22 == null || (str = enumC4208fz22.N) == null) {
            str = "none";
        }
        this.U.N = AbstractC5894mj.j(AbstractC5894mj.k(str, " hint=", str2, AbstractC8195vw.o("WAKE health check: last wake ", a, ", last button ", a2, ", cause=")), z3 ? AbstractC1815Rl1.f(this.R / 60000, " (test window ", " min)") : "");
        return C5461kz2.a(c5461kz2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, this.P, C5711lz2.g(c4459gz2), 0L, 0L, 218103807);
    }
}
