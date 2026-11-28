package defpackage;

/* renamed from: Sf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1895Sf1 extends AbstractC0112Bb1 implements InterfaceC2915ap2, InterfaceC1271Mf1 {
    public InterfaceC1271Mf1 a0;
    public C1583Pf1 b0;
    public final String c0;

    public C1895Sf1(InterfaceC1271Mf1 interfaceC1271Mf1, C1583Pf1 c1583Pf1) {
        this.a0 = interfaceC1271Mf1;
        this.b0 = c1583Pf1 == null ? new C1583Pf1() : c1583Pf1;
        this.c0 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        C1583Pf1 c1583Pf1 = this.b0;
        c1583Pf1.a = this;
        c1583Pf1.b = new C7450sx0(this, 18);
        c1583Pf1.c = E0();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        C1583Pf1 c1583Pf1 = this.b0;
        if (c1583Pf1.a == this) {
            c1583Pf1.a = null;
        }
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final long Q(int i, long j, long j2) {
        long Q = this.a0.Q(i, j, j2);
        boolean z = this.Z;
        C1895Sf1 c1895Sf1 = null;
        if (z && z) {
            c1895Sf1 = (C1895Sf1) RP2.c(this);
        }
        C1895Sf1 c1895Sf12 = c1895Sf1;
        return C7891ui1.i(Q, c1895Sf12 != null ? c1895Sf12.Q(i, C7891ui1.i(j, Q), C7891ui1.h(j2, Q)) : 0L);
    }

    public final InterfaceC7329sT Q0() {
        C1895Sf1 c1895Sf1 = this.Z ? (C1895Sf1) RP2.c(this) : null;
        if (c1895Sf1 != null) {
            return c1895Sf1.Q0();
        }
        InterfaceC7329sT interfaceC7329sT = this.b0.c;
        if (interfaceC7329sT != null) {
            return interfaceC7329sT;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.InterfaceC1271Mf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j0(long j, CS cs) {
        C1791Rf1 c1791Rf1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        long j2;
        C1895Sf1 c1895Sf1;
        long j3;
        if (cs instanceof C1791Rf1) {
            c1791Rf1 = (C1791Rf1) cs;
            int i2 = c1791Rf1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1791Rf1.U = i2 - Integer.MIN_VALUE;
                obj = c1791Rf1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c1791Rf1.U;
                if (i != 0) {
                    LX2.c(obj);
                    boolean z = this.Z;
                    C1895Sf1 c1895Sf12 = (z && z) ? (C1895Sf1) RP2.c(this) : null;
                    if (c1895Sf12 == null) {
                        j2 = 0;
                        c1895Sf1 = this;
                        long j4 = j;
                        j3 = j2;
                        InterfaceC1271Mf1 interfaceC1271Mf1 = c1895Sf1.a0;
                        long d = C1224Lt2.d(j4, j3);
                        c1791Rf1.Q = null;
                        c1791Rf1.R = j3;
                        c1791Rf1.U = 2;
                        obj = interfaceC1271Mf1.j0(d, c1791Rf1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return new C1224Lt2(C1224Lt2.e(j3, ((C1224Lt2) obj).a));
                    }
                    c1791Rf1.Q = this;
                    c1791Rf1.R = j;
                    c1791Rf1.U = 1;
                    obj = c1895Sf12.j0(j, c1791Rf1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1895Sf1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = c1791Rf1.R;
                        LX2.c(obj);
                        return new C1224Lt2(C1224Lt2.e(j3, ((C1224Lt2) obj).a));
                    }
                    j = c1791Rf1.R;
                    c1895Sf1 = c1791Rf1.Q;
                    LX2.c(obj);
                }
                j2 = ((C1224Lt2) obj).a;
                long j42 = j;
                j3 = j2;
                InterfaceC1271Mf1 interfaceC1271Mf12 = c1895Sf1.a0;
                long d2 = C1224Lt2.d(j42, j3);
                c1791Rf1.Q = null;
                c1791Rf1.R = j3;
                c1791Rf1.U = 2;
                obj = interfaceC1271Mf12.j0(d2, c1791Rf1);
                if (obj == enumC7579tT) {
                }
                return new C1224Lt2(C1224Lt2.e(j3, ((C1224Lt2) obj).a));
            }
        }
        c1791Rf1 = new C1791Rf1(this, cs);
        obj = c1791Rf1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c1791Rf1.U;
        if (i != 0) {
        }
        j2 = ((C1224Lt2) obj).a;
        long j422 = j;
        j3 = j2;
        InterfaceC1271Mf1 interfaceC1271Mf122 = c1895Sf1.a0;
        long d22 = C1224Lt2.d(j422, j3);
        c1791Rf1.Q = null;
        c1791Rf1.R = j3;
        c1791Rf1.U = 2;
        obj = interfaceC1271Mf122.j0(d22, c1791Rf1);
        if (obj == enumC7579tT) {
        }
        return new C1224Lt2(C1224Lt2.e(j3, ((C1224Lt2) obj).a));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.InterfaceC1271Mf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l0(long j, long j2, CS cs) {
        C1687Qf1 c1687Qf1;
        int i;
        long j3;
        long j4;
        C1895Sf1 c1895Sf1;
        C1895Sf1 c1895Sf12;
        long j5;
        long j6;
        long j7;
        if (cs instanceof C1687Qf1) {
            c1687Qf1 = (C1687Qf1) cs;
            int i2 = c1687Qf1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1687Qf1.V = i2 - Integer.MIN_VALUE;
                Object obj = c1687Qf1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1687Qf1.V;
                if (i != 0) {
                    LX2.c(obj);
                    InterfaceC1271Mf1 interfaceC1271Mf1 = this.a0;
                    c1687Qf1.Q = this;
                    j3 = j;
                    c1687Qf1.R = j3;
                    j4 = j2;
                    c1687Qf1.S = j4;
                    c1687Qf1.V = 1;
                    obj = interfaceC1271Mf1.l0(j, j2, c1687Qf1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1895Sf1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j7 = c1687Qf1.R;
                        LX2.c(obj);
                        j6 = ((C1224Lt2) obj).a;
                        j5 = j7;
                        return new C1224Lt2(C1224Lt2.e(j5, j6));
                    }
                    long j8 = c1687Qf1.S;
                    long j9 = c1687Qf1.R;
                    c1895Sf1 = c1687Qf1.Q;
                    LX2.c(obj);
                    j4 = j8;
                    j3 = j9;
                }
                long j10 = ((C1224Lt2) obj).a;
                boolean z = c1895Sf1.Z;
                c1895Sf12 = (z || !z) ? null : (C1895Sf1) RP2.c(c1895Sf1);
                if (c1895Sf12 != null) {
                    j5 = j10;
                    j6 = 0;
                    return new C1224Lt2(C1224Lt2.e(j5, j6));
                }
                long e = C1224Lt2.e(j3, j10);
                long d = C1224Lt2.d(j4, j10);
                c1687Qf1.Q = null;
                c1687Qf1.R = j10;
                c1687Qf1.V = 2;
                obj = c1895Sf12.l0(e, d, c1687Qf1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                j7 = j10;
                j6 = ((C1224Lt2) obj).a;
                j5 = j7;
                return new C1224Lt2(C1224Lt2.e(j5, j6));
            }
        }
        c1687Qf1 = new C1687Qf1(this, cs);
        Object obj2 = c1687Qf1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1687Qf1.V;
        if (i != 0) {
        }
        long j102 = ((C1224Lt2) obj2).a;
        boolean z2 = c1895Sf1.Z;
        if (z2) {
        }
        if (c1895Sf12 != null) {
        }
    }

    @Override // defpackage.InterfaceC2915ap2
    public final Object q() {
        return this.c0;
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final long s0(int i, long j) {
        boolean z = this.Z;
        C1895Sf1 c1895Sf1 = null;
        if (z && z) {
            c1895Sf1 = (C1895Sf1) RP2.c(this);
        }
        long s0 = c1895Sf1 != null ? c1895Sf1.s0(i, j) : 0L;
        return C7891ui1.i(s0, this.a0.s0(i, C7891ui1.h(j, s0)));
    }
}
