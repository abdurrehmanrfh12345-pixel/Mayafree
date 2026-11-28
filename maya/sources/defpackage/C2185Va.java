package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* renamed from: Va, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2185Va implements InterfaceC1307Mo1 {
    public C7891ui1 N;
    public final C7972v20 O;
    public final C3419cq1 P;
    public final boolean Q;
    public boolean R;
    public long S;
    public NA1 T;
    public final InterfaceC0216Cb1 U;

    public C2185Va(Context context, C1100Ko1 c1100Ko1) {
        C7972v20 c7972v20 = new C7972v20(context, AbstractC5216k03.j(c1100Ko1.a));
        this.O = c7972v20;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        this.P = AbstractC6217o03.g(c0589Fq2, UG.Y);
        this.Q = true;
        this.S = 0L;
        this.U = AbstractC8372wd2.a(C9113zb1.b, c0589Fq2, new C2081Ua(this, null)).k(Build.VERSION.SDK_INT >= 31 ? new X00(this, c7972v20) : new X00(this, c7972v20, c1100Ko1));
    }

    @Override // defpackage.InterfaceC1307Mo1
    public final boolean a() {
        C7972v20 c7972v20 = this.O;
        EdgeEffect edgeEffect = c7972v20.d;
        C2405Xd c2405Xd = C2405Xd.a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c7972v20.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c7972v20.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c7972v20.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void b() {
        boolean z;
        C7972v20 c7972v20 = this.O;
        EdgeEffect edgeEffect = c7972v20.d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = c7972v20.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = c7972v20.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = c7972v20.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z = edgeEffect4.isFinished() || z;
        }
        if (z) {
            f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0245  */
    @Override // defpackage.InterfaceC1307Mo1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(long j, int i, C6428or1 c6428or1) {
        float h;
        float j2;
        long a;
        boolean z;
        boolean z2;
        EdgeEffect b;
        EdgeEffect e;
        EdgeEffect d;
        boolean z3;
        boolean z4;
        if (C5716m02.e(this.S)) {
            c6428or1.getClass();
            FQ1 fq1 = (FQ1) c6428or1.P;
            return new C7891ui1(FQ1.a(fq1, fq1.h, j, fq1.g)).a;
        }
        boolean z5 = this.R;
        boolean z6 = true;
        C7972v20 c7972v20 = this.O;
        if (!z5) {
            if (C7972v20.g(c7972v20.f)) {
                i(0L);
            }
            if (C7972v20.g(c7972v20.g)) {
                j(0L);
            }
            if (C7972v20.g(c7972v20.d)) {
                k(0L);
            }
            if (C7972v20.g(c7972v20.e)) {
                h(0L);
            }
            this.R = true;
        }
        if (C7891ui1.f(j) != 0.0f) {
            if (C7972v20.g(c7972v20.d)) {
                h = k(j);
                if (!C7972v20.g(c7972v20.d)) {
                    c7972v20.e().onRelease();
                }
            } else if (C7972v20.g(c7972v20.e)) {
                h = h(j);
                if (!C7972v20.g(c7972v20.e)) {
                    c7972v20.b().onRelease();
                }
            }
            if (C7891ui1.e(j) != 0.0f) {
                if (C7972v20.g(c7972v20.f)) {
                    j2 = i(j);
                    if (!C7972v20.g(c7972v20.f)) {
                        c7972v20.c().onRelease();
                    }
                } else if (C7972v20.g(c7972v20.g)) {
                    j2 = j(j);
                    if (!C7972v20.g(c7972v20.g)) {
                        c7972v20.d().onRelease();
                    }
                }
                a = HO2.a(j2, h);
                if (!C7891ui1.c(a, 0L)) {
                    f();
                }
                long h2 = C7891ui1.h(j, a);
                c6428or1.getClass();
                FQ1 fq12 = (FQ1) c6428or1.P;
                long j3 = new C7891ui1(FQ1.a(fq12, fq12.h, h2, fq12.g)).a;
                long h3 = C7891ui1.h(h2, j3);
                if (i == 1) {
                    if (C7891ui1.e(h3) > 0.5f) {
                        i(h3);
                    } else {
                        if (C7891ui1.e(h3) >= -0.5f) {
                            z3 = false;
                            if (C7891ui1.f(h3) <= 0.5f) {
                                k(h3);
                            } else if (C7891ui1.f(h3) < -0.5f) {
                                h(h3);
                            } else {
                                z4 = false;
                                if (!z3 || z4) {
                                    z = true;
                                    if (C7972v20.f(c7972v20.f) || C7891ui1.e(j) >= 0.0f) {
                                        z2 = false;
                                    } else {
                                        EdgeEffect c = c7972v20.c();
                                        float e2 = C7891ui1.e(j);
                                        if (c instanceof C8894yj0) {
                                            C8894yj0 c8894yj0 = (C8894yj0) c;
                                            float f = c8894yj0.b + e2;
                                            c8894yj0.b = f;
                                            if (Math.abs(f) > c8894yj0.a) {
                                                c8894yj0.onRelease();
                                            }
                                        } else {
                                            c.onRelease();
                                        }
                                        z2 = !C7972v20.f(c7972v20.f);
                                    }
                                    if (C7972v20.f(c7972v20.g) && C7891ui1.e(j) > 0.0f) {
                                        d = c7972v20.d();
                                        float e3 = C7891ui1.e(j);
                                        if (d instanceof C8894yj0) {
                                            d.onRelease();
                                        } else {
                                            C8894yj0 c8894yj02 = (C8894yj0) d;
                                            float f2 = c8894yj02.b + e3;
                                            c8894yj02.b = f2;
                                            if (Math.abs(f2) > c8894yj02.a) {
                                                c8894yj02.onRelease();
                                            }
                                        }
                                        z2 = (z2 && C7972v20.f(c7972v20.g)) ? false : true;
                                    }
                                    if (C7972v20.f(c7972v20.d) && C7891ui1.f(j) < 0.0f) {
                                        e = c7972v20.e();
                                        float f3 = C7891ui1.f(j);
                                        if (e instanceof C8894yj0) {
                                            e.onRelease();
                                        } else {
                                            C8894yj0 c8894yj03 = (C8894yj0) e;
                                            float f4 = c8894yj03.b + f3;
                                            c8894yj03.b = f4;
                                            if (Math.abs(f4) > c8894yj03.a) {
                                                c8894yj03.onRelease();
                                            }
                                        }
                                        z2 = (z2 && C7972v20.f(c7972v20.d)) ? false : true;
                                    }
                                    if (C7972v20.f(c7972v20.e) && C7891ui1.f(j) > 0.0f) {
                                        b = c7972v20.b();
                                        float f5 = C7891ui1.f(j);
                                        if (b instanceof C8894yj0) {
                                            b.onRelease();
                                        } else {
                                            C8894yj0 c8894yj04 = (C8894yj0) b;
                                            float f6 = c8894yj04.b + f5;
                                            c8894yj04.b = f6;
                                            if (Math.abs(f6) > c8894yj04.a) {
                                                c8894yj04.onRelease();
                                            }
                                        }
                                        z2 = (z2 && C7972v20.f(c7972v20.e)) ? false : true;
                                    }
                                    if (!z2 && !z) {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        f();
                                    }
                                    return C7891ui1.i(a, j3);
                                }
                            }
                            z4 = true;
                            if (!z3) {
                            }
                            z = true;
                            if (C7972v20.f(c7972v20.f)) {
                            }
                            z2 = false;
                            if (C7972v20.f(c7972v20.g)) {
                                d = c7972v20.d();
                                float e32 = C7891ui1.e(j);
                                if (d instanceof C8894yj0) {
                                }
                                if (z2) {
                                }
                            }
                            if (C7972v20.f(c7972v20.d)) {
                                e = c7972v20.e();
                                float f32 = C7891ui1.f(j);
                                if (e instanceof C8894yj0) {
                                }
                                if (z2) {
                                }
                            }
                            if (C7972v20.f(c7972v20.e)) {
                                b = c7972v20.b();
                                float f52 = C7891ui1.f(j);
                                if (b instanceof C8894yj0) {
                                }
                                if (z2) {
                                }
                            }
                            if (!z2) {
                                z6 = false;
                            }
                            if (z6) {
                            }
                            return C7891ui1.i(a, j3);
                        }
                        j(h3);
                    }
                    z3 = true;
                    if (C7891ui1.f(h3) <= 0.5f) {
                    }
                    z4 = true;
                    if (!z3) {
                    }
                    z = true;
                    if (C7972v20.f(c7972v20.f)) {
                    }
                    z2 = false;
                    if (C7972v20.f(c7972v20.g)) {
                    }
                    if (C7972v20.f(c7972v20.d)) {
                    }
                    if (C7972v20.f(c7972v20.e)) {
                    }
                    if (!z2) {
                    }
                    if (z6) {
                    }
                    return C7891ui1.i(a, j3);
                }
                z = false;
                if (C7972v20.f(c7972v20.f)) {
                }
                z2 = false;
                if (C7972v20.f(c7972v20.g)) {
                }
                if (C7972v20.f(c7972v20.d)) {
                }
                if (C7972v20.f(c7972v20.e)) {
                }
                if (!z2) {
                }
                if (z6) {
                }
                return C7891ui1.i(a, j3);
            }
            j2 = 0.0f;
            a = HO2.a(j2, h);
            if (!C7891ui1.c(a, 0L)) {
            }
            long h22 = C7891ui1.h(j, a);
            c6428or1.getClass();
            FQ1 fq122 = (FQ1) c6428or1.P;
            long j32 = new C7891ui1(FQ1.a(fq122, fq122.h, h22, fq122.g)).a;
            long h32 = C7891ui1.h(h22, j32);
            if (i == 1) {
            }
            z = false;
            if (C7972v20.f(c7972v20.f)) {
            }
            z2 = false;
            if (C7972v20.f(c7972v20.g)) {
            }
            if (C7972v20.f(c7972v20.d)) {
            }
            if (C7972v20.f(c7972v20.e)) {
            }
            if (!z2) {
            }
            if (z6) {
            }
            return C7891ui1.i(a, j32);
        }
        h = 0.0f;
        if (C7891ui1.e(j) != 0.0f) {
        }
        j2 = 0.0f;
        a = HO2.a(j2, h);
        if (!C7891ui1.c(a, 0L)) {
        }
        long h222 = C7891ui1.h(j, a);
        c6428or1.getClass();
        FQ1 fq1222 = (FQ1) c6428or1.P;
        long j322 = new C7891ui1(FQ1.a(fq1222, fq1222.h, h222, fq1222.g)).a;
        long h322 = C7891ui1.h(h222, j322);
        if (i == 1) {
        }
        z = false;
        if (C7972v20.f(c7972v20.f)) {
        }
        z2 = false;
        if (C7972v20.f(c7972v20.g)) {
        }
        if (C7972v20.f(c7972v20.d)) {
        }
        if (C7972v20.f(c7972v20.e)) {
        }
        if (!z2) {
        }
        if (z6) {
        }
        return C7891ui1.i(a, j322);
    }

    @Override // defpackage.InterfaceC1307Mo1
    public final InterfaceC0216Cb1 d() {
        return this.U;
    }

    public final long e() {
        C7891ui1 c7891ui1 = this.N;
        long f = c7891ui1 != null ? c7891ui1.a : KZ2.f(this.S);
        return HO2.a(C7891ui1.e(f) / C5716m02.d(this.S), C7891ui1.f(f) / C5716m02.b(this.S));
    }

    public final void f() {
        if (this.Q) {
            this.P.setValue(C0589Fq2.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // defpackage.InterfaceC1307Mo1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(long j, DQ1 dq1, CS cs) {
        C1873Sa c1873Sa;
        int i;
        float f;
        float f2;
        long d;
        C2185Va c2185Va;
        long d2;
        float b;
        if (cs instanceof C1873Sa) {
            c1873Sa = (C1873Sa) cs;
            int i2 = c1873Sa.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1873Sa.U = i2 - Integer.MIN_VALUE;
                Object obj = c1873Sa.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1873Sa.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d = c1873Sa.R;
                    c2185Va = c1873Sa.Q;
                    LX2.c(obj);
                    d2 = C1224Lt2.d(d, ((C1224Lt2) obj).a);
                    c2185Va.R = false;
                    b = C1224Lt2.b(d2);
                    C7972v20 c7972v20 = c2185Va.O;
                    if (b <= 0.0f) {
                        EdgeEffect c = c7972v20.c();
                        int e = AbstractC4078fT0.e(C1224Lt2.b(d2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            c.onAbsorb(e);
                        } else if (c.isFinished()) {
                            c.onAbsorb(e);
                        }
                    } else if (C1224Lt2.b(d2) < 0.0f) {
                        EdgeEffect d3 = c7972v20.d();
                        int i3 = -AbstractC4078fT0.e(C1224Lt2.b(d2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            d3.onAbsorb(i3);
                        } else if (d3.isFinished()) {
                            d3.onAbsorb(i3);
                        }
                    }
                    if (C1224Lt2.c(d2) <= 0.0f) {
                        EdgeEffect e2 = c7972v20.e();
                        int e3 = AbstractC4078fT0.e(C1224Lt2.c(d2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            e2.onAbsorb(e3);
                        } else if (e2.isFinished()) {
                            e2.onAbsorb(e3);
                        }
                    } else if (C1224Lt2.c(d2) < 0.0f) {
                        EdgeEffect b2 = c7972v20.b();
                        int i4 = -AbstractC4078fT0.e(C1224Lt2.c(d2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            b2.onAbsorb(i4);
                        } else if (b2.isFinished()) {
                            b2.onAbsorb(i4);
                        }
                    }
                    if (d2 != 0) {
                        c2185Va.f();
                    }
                    c2185Va.b();
                    return c0589Fq2;
                }
                LX2.c(obj);
                if (C5716m02.e(this.S)) {
                    c1873Sa.U = 1;
                    dq1.getClass();
                    DQ1 dq12 = new DQ1(dq1.U, c1873Sa);
                    dq12.T = j;
                    return dq12.u(c0589Fq2) == enumC7579tT ? enumC7579tT : c0589Fq2;
                }
                float b3 = C1224Lt2.b(j);
                C7972v20 c7972v202 = this.O;
                if (b3 > 0.0f && C7972v20.g(c7972v202.f)) {
                    EdgeEffect c2 = c7972v202.c();
                    int e4 = AbstractC4078fT0.e(C1224Lt2.b(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        c2.onAbsorb(e4);
                    } else if (c2.isFinished()) {
                        c2.onAbsorb(e4);
                    }
                    f = C1224Lt2.b(j);
                } else if (C1224Lt2.b(j) >= 0.0f || !C7972v20.g(c7972v202.g)) {
                    f = 0.0f;
                } else {
                    EdgeEffect d4 = c7972v202.d();
                    int i5 = -AbstractC4078fT0.e(C1224Lt2.b(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        d4.onAbsorb(i5);
                    } else if (d4.isFinished()) {
                        d4.onAbsorb(i5);
                    }
                    f = C1224Lt2.b(j);
                }
                if (C1224Lt2.c(j) > 0.0f && C7972v20.g(c7972v202.d)) {
                    EdgeEffect e5 = c7972v202.e();
                    int e6 = AbstractC4078fT0.e(C1224Lt2.c(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        e5.onAbsorb(e6);
                    } else if (e5.isFinished()) {
                        e5.onAbsorb(e6);
                    }
                    f2 = C1224Lt2.c(j);
                } else if (C1224Lt2.c(j) >= 0.0f || !C7972v20.g(c7972v202.e)) {
                    f2 = 0.0f;
                } else {
                    EdgeEffect b4 = c7972v202.b();
                    int i6 = -AbstractC4078fT0.e(C1224Lt2.c(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        b4.onAbsorb(i6);
                    } else if (b4.isFinished()) {
                        b4.onAbsorb(i6);
                    }
                    f2 = C1224Lt2.c(j);
                }
                long d5 = AbstractC8824yR2.d(f, f2);
                if (d5 != 0) {
                    f();
                }
                d = C1224Lt2.d(j, d5);
                c1873Sa.Q = this;
                c1873Sa.R = d;
                c1873Sa.U = 2;
                dq1.getClass();
                DQ1 dq13 = new DQ1(dq1.U, c1873Sa);
                dq13.T = d;
                obj = dq13.u(c0589Fq2);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c2185Va = this;
                d2 = C1224Lt2.d(d, ((C1224Lt2) obj).a);
                c2185Va.R = false;
                b = C1224Lt2.b(d2);
                C7972v20 c7972v203 = c2185Va.O;
                if (b <= 0.0f) {
                }
                if (C1224Lt2.c(d2) <= 0.0f) {
                }
                if (d2 != 0) {
                }
                c2185Va.b();
                return c0589Fq2;
            }
        }
        c1873Sa = new C1873Sa(this, cs);
        Object obj2 = c1873Sa.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1873Sa.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i == 0) {
        }
    }

    public final float h(long j) {
        float e = C7891ui1.e(e());
        float f = C7891ui1.f(j) / C5716m02.b(this.S);
        EdgeEffect b = this.O.b();
        float f2 = -f;
        float f3 = 1 - e;
        int i = Build.VERSION.SDK_INT;
        C2405Xd c2405Xd = C2405Xd.a;
        if (i >= 31) {
            f2 = c2405Xd.c(b, f2, f3);
        } else {
            b.onPull(f2, f3);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(b) : 0.0f) == 0.0f ? C5716m02.b(this.S) * (-f2) : C7891ui1.f(j);
    }

    public final float i(long j) {
        float f = C7891ui1.f(e());
        float e = C7891ui1.e(j) / C5716m02.d(this.S);
        EdgeEffect c = this.O.c();
        float f2 = 1 - f;
        int i = Build.VERSION.SDK_INT;
        C2405Xd c2405Xd = C2405Xd.a;
        if (i >= 31) {
            e = c2405Xd.c(c, e, f2);
        } else {
            c.onPull(e, f2);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(c) : 0.0f) == 0.0f ? C5716m02.d(this.S) * e : C7891ui1.e(j);
    }

    public final float j(long j) {
        float f = C7891ui1.f(e());
        float e = C7891ui1.e(j) / C5716m02.d(this.S);
        EdgeEffect d = this.O.d();
        float f2 = -e;
        int i = Build.VERSION.SDK_INT;
        C2405Xd c2405Xd = C2405Xd.a;
        if (i >= 31) {
            f2 = c2405Xd.c(d, f2, f);
        } else {
            d.onPull(f2, f);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(d) : 0.0f) == 0.0f ? C5716m02.d(this.S) * (-f2) : C7891ui1.e(j);
    }

    public final float k(long j) {
        float e = C7891ui1.e(e());
        float f = C7891ui1.f(j) / C5716m02.b(this.S);
        EdgeEffect e2 = this.O.e();
        int i = Build.VERSION.SDK_INT;
        C2405Xd c2405Xd = C2405Xd.a;
        if (i >= 31) {
            f = c2405Xd.c(e2, f, e);
        } else {
            e2.onPull(f, e);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c2405Xd.b(e2) : 0.0f) == 0.0f ? C5716m02.b(this.S) * f : C7891ui1.f(j);
    }

    public final void l(long j) {
        boolean a = C5716m02.a(this.S, 0L);
        boolean z = !C5716m02.a(j, this.S);
        this.S = j;
        if (z) {
            long a2 = OX2.a(AbstractC4078fT0.e(C5716m02.d(j)), AbstractC4078fT0.e(C5716m02.b(j)));
            C7972v20 c7972v20 = this.O;
            c7972v20.c = a2;
            EdgeEffect edgeEffect = c7972v20.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (a2 >> 32), (int) (a2 & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c7972v20.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (a2 >> 32), (int) (a2 & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c7972v20.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (a2 & 4294967295L), (int) (a2 >> 32));
            }
            EdgeEffect edgeEffect4 = c7972v20.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (a2 & 4294967295L), (int) (a2 >> 32));
            }
            EdgeEffect edgeEffect5 = c7972v20.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (a2 >> 32), (int) (a2 & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c7972v20.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (a2 >> 32), (int) (a2 & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c7972v20.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (a2 & 4294967295L), (int) (a2 >> 32));
            }
            EdgeEffect edgeEffect8 = c7972v20.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (a2 & 4294967295L), (int) (a2 >> 32));
            }
        }
        if (a || !z) {
            return;
        }
        f();
        b();
    }
}
