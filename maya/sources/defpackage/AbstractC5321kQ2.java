package defpackage;

import android.os.Build;

/* renamed from: kQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5321kQ2 {
    public static C1854Rv0 a;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        if (defpackage.C8866yc0.a(r19, 3) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (defpackage.C8866yc0.a(r19, 4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (defpackage.C8866yc0.a(r19, 3) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        r1 = r0 - r17.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
    
        r1 = java.lang.Math.max(0.0f, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        if (defpackage.C8866yc0.a(r19, 3) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        r0 = r0 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
    
        if (r1 >= java.lang.Math.max(1.0f, r0)) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (defpackage.C8866yc0.a(r19, 4) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        r0 = r2 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        if (defpackage.C8866yc0.a(r19, 5) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        r0 = r5 - r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (defpackage.C8866yc0.a(r19, 6) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        r0 = r13 - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (defpackage.C8866yc0.a(r19, 4) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r1 = r17.a - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (defpackage.C8866yc0.a(r19, 5) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        r1 = r5 - r17.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (defpackage.C8866yc0.a(r19, 6) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        r1 = r17.b - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d5, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003f, code lost:
    
        if (r7 <= r14) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r5 >= r13) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0055, code lost:
    
        if (r15 <= r12) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r0 >= r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00be, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a(WF1 wf1, WF1 wf12, WF1 wf13, int i) {
        if (!b(i, wf13, wf1) && b(i, wf12, wf1)) {
            boolean a2 = C8866yc0.a(i, 3);
            float f = wf13.b;
            float f2 = wf13.d;
            float f3 = wf13.a;
            float f4 = wf13.c;
            float f5 = wf1.d;
            float f6 = wf1.b;
            float f7 = wf1.c;
            float f8 = wf1.a;
            if (!a2) {
                if (!C8866yc0.a(i, 4)) {
                    if (!C8866yc0.a(i, 5)) {
                        if (!C8866yc0.a(i, 6)) {
                            throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(int i, WF1 wf1, WF1 wf12) {
        if (C8866yc0.a(i, 3) ? true : C8866yc0.a(i, 4)) {
            if (wf1.d > wf12.b && wf1.b < wf12.d) {
                return true;
            }
        } else {
            if (!(C8866yc0.a(i, 5) ? true : C8866yc0.a(i, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (wf1.c > wf12.a && wf1.a < wf12.c) {
                return true;
            }
        }
        return false;
    }

    public static final void c(InterfaceC8341wW interfaceC8341wW, C2199Vd1 c2199Vd1) {
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC8341wW).N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb1);
        } else {
            c2199Vd12.c(abstractC0112Bb12);
        }
        while (c2199Vd12.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd12.o(c2199Vd12.P - 1);
            if ((abstractC0112Bb13.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb13);
            } else {
                while (true) {
                    if (abstractC0112Bb13 == null) {
                        break;
                    }
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        C2199Vd1 c2199Vd13 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc0 = (C1882Sc0) abstractC0112Bb13;
                                if (c1882Sc0.Z && !AbstractC4793iJ2.g(c1882Sc0).t0) {
                                    if (c1882Sc0.Q0().a) {
                                        c2199Vd1.c(c1882Sc0);
                                    } else {
                                        c(c1882Sc0, c2199Vd1);
                                    }
                                }
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd13 == null) {
                                                c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd13.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd13.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd13);
                        }
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.S;
                    }
                }
            }
        }
    }

    public static final C1882Sc0 d(C2199Vd1 c2199Vd1, WF1 wf1, int i) {
        WF1 k;
        if (C8866yc0.a(i, 3)) {
            k = wf1.k(wf1.g() + 1, 0.0f);
        } else if (C8866yc0.a(i, 4)) {
            k = wf1.k(-(wf1.g() + 1), 0.0f);
        } else if (C8866yc0.a(i, 5)) {
            k = wf1.k(0.0f, wf1.d() + 1);
        } else {
            if (!C8866yc0.a(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            k = wf1.k(0.0f, -(wf1.d() + 1));
        }
        int i2 = c2199Vd1.P;
        C1882Sc0 c1882Sc0 = null;
        if (i2 > 0) {
            Object[] objArr = c2199Vd1.N;
            int i3 = 0;
            do {
                C1882Sc0 c1882Sc02 = (C1882Sc0) objArr[i3];
                if (PQ2.d(c1882Sc02)) {
                    WF1 b = PQ2.b(c1882Sc02);
                    if (g(i, b, wf1) && (!g(i, k, wf1) || a(wf1, b, k, i) || (!a(wf1, k, b, i) && h(i, wf1, b) < h(i, wf1, k)))) {
                        c1882Sc0 = c1882Sc02;
                        k = b;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return c1882Sc0;
    }

    public static final boolean e(C1882Sc0 c1882Sc0, int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        WF1 wf1;
        C2199Vd1 c2199Vd1 = new C2199Vd1(new C1882Sc0[16]);
        c(c1882Sc0, c2199Vd1);
        if (c2199Vd1.P <= 1) {
            C1882Sc0 c1882Sc02 = (C1882Sc0) (c2199Vd1.l() ? null : c2199Vd1.N[0]);
            if (c1882Sc02 != null) {
                return ((Boolean) interfaceC0543Ff0.l(c1882Sc02)).booleanValue();
            }
            return false;
        }
        if (C8866yc0.a(i, 7)) {
            i = 4;
        }
        if (C8866yc0.a(i, 4) ? true : C8866yc0.a(i, 6)) {
            WF1 b = PQ2.b(c1882Sc0);
            float f = b.b;
            float f2 = b.a;
            wf1 = new WF1(f2, f, f2, f);
        } else {
            if (!(C8866yc0.a(i, 3) ? true : C8866yc0.a(i, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            WF1 b2 = PQ2.b(c1882Sc0);
            float f3 = b2.d;
            float f4 = b2.c;
            wf1 = new WF1(f4, f3, f4, f3);
        }
        C1882Sc0 d = d(c2199Vd1, wf1, i);
        if (d != null) {
            return ((Boolean) interfaceC0543Ff0.l(d)).booleanValue();
        }
        return false;
    }

    public static final boolean f(int i, A1 a1, C1882Sc0 c1882Sc0, WF1 wf1) {
        if (j(i, a1, c1882Sc0, wf1)) {
            return true;
        }
        Boolean bool = (Boolean) YV2.c(c1882Sc0, i, new ZW(c1882Sc0, wf1, i, a1, 5));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(int i, WF1 wf1, WF1 wf12) {
        boolean a2 = C8866yc0.a(i, 3);
        float f = wf1.a;
        float f2 = wf1.c;
        if (a2) {
            float f3 = wf12.c;
            float f4 = wf12.a;
            if ((f3 <= f2 && f4 < f2) || f4 <= f) {
                return false;
            }
        } else if (C8866yc0.a(i, 4)) {
            float f5 = wf12.a;
            float f6 = wf12.c;
            if ((f5 >= f && f6 > f) || f6 >= f2) {
                return false;
            }
        } else {
            boolean a3 = C8866yc0.a(i, 5);
            float f7 = wf1.b;
            float f8 = wf1.d;
            if (a3) {
                float f9 = wf12.d;
                float f10 = wf12.b;
                if ((f9 <= f8 && f10 < f8) || f10 <= f7) {
                    return false;
                }
            } else {
                if (!C8866yc0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f11 = wf12.b;
                float f12 = wf12.d;
                if ((f11 >= f7 && f12 > f7) || f12 >= f8) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long h(int i, WF1 wf1, WF1 wf12) {
        float f;
        float f2;
        float f3;
        float g;
        float g2;
        boolean a2 = C8866yc0.a(i, 3);
        float f4 = wf12.b;
        float f5 = wf12.a;
        if (!a2) {
            if (C8866yc0.a(i, 4)) {
                f = f5 - wf1.c;
            } else if (C8866yc0.a(i, 5)) {
                f2 = wf1.b;
                f3 = wf12.d;
            } else {
                if (!C8866yc0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                f = f4 - wf1.d;
            }
            long abs = Math.abs(Math.max(0.0f, f));
            if (!C8866yc0.a(i, 3) ? true : C8866yc0.a(i, 4)) {
                if (!(C8866yc0.a(i, 5) ? true : C8866yc0.a(i, 6))) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f6 = 2;
                g = (wf1.g() / f6) + wf1.a;
                g2 = (wf12.g() / f6) + f5;
            } else {
                float f7 = 2;
                g = (wf1.d() / f7) + wf1.b;
                g2 = (wf12.d() / f7) + f4;
            }
            long abs2 = Math.abs(g - g2);
            return (abs2 * abs2) + (13 * abs * abs);
        }
        f2 = wf1.a;
        f3 = wf12.c;
        f = f2 - f3;
        long abs3 = Math.abs(Math.max(0.0f, f));
        if (!C8866yc0.a(i, 3) ? true : C8866yc0.a(i, 4)) {
        }
        long abs22 = Math.abs(g - g2);
        return (abs22 * abs22) + (13 * abs3 * abs3);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Ih1, En1] */
    public static final AbstractC0472En1 i(EnumC0576Fn1 enumC0576Fn1, boolean z) {
        Object rk1;
        switch (enumC0576Fn1) {
            case HUD_RED:
                return new C1003Jq0(z);
            case MAYA_2047:
                return new C4580hT0();
            case NOVA_HUD:
                ?? abstractC0472En1 = new AbstractC0472En1(EnumC0576Fn1.NOVA_HUD);
                abstractC0472En1.e = -1.0f;
                abstractC0472En1.f = Float.NaN;
                abstractC0472En1.g = Float.NaN;
                abstractC0472En1.o = -1;
                return abstractC0472En1;
            case NEURAL_CORE:
                return new C5634lg1();
            case SHARD:
                return new C6602pY1();
            case LIQUID_CORE:
                return new C4791iJ0(0);
            case PULSE_REACTOR:
                return new C4791iJ0(1);
            case PARTICLE_SWARM:
                return new C4673hq1();
            case FRIDAY:
                return new C4377gf0();
            case NOVA_3D:
            case JARVIS_3D:
            case ULTRON_3D:
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        rk1 = new C8411wn1(enumC0576Fn1);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    C8411wn1 c8411wn1 = (C8411wn1) (rk1 instanceof RK1 ? null : rk1);
                    if (c8411wn1 != null) {
                        return c8411wn1;
                    }
                    enumC0576Fn1.a();
                    SK1.a(rk1);
                }
                return i(enumC0576Fn1.a(), false);
            default:
                throw new RuntimeException();
        }
    }

    public static final boolean j(int i, A1 a1, C1882Sc0 c1882Sc0, WF1 wf1) {
        C1882Sc0 d;
        C2199Vd1 c2199Vd1 = new C2199Vd1(new C1882Sc0[16]);
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb1);
        } else {
            c2199Vd12.c(abstractC0112Bb12);
        }
        while (c2199Vd12.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd12.o(c2199Vd12.P - 1);
            if ((abstractC0112Bb13.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb13);
            } else {
                while (true) {
                    if (abstractC0112Bb13 == null) {
                        break;
                    }
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        C2199Vd1 c2199Vd13 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb13;
                                if (c1882Sc02.Z) {
                                    c2199Vd1.c(c1882Sc02);
                                }
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i2 = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd13 == null) {
                                                c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd13.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd13.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd13);
                        }
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.S;
                    }
                }
            }
        }
        while (c2199Vd1.m() && (d = d(c2199Vd1, wf1, i)) != null) {
            if (d.Q0().a) {
                return ((Boolean) a1.l(d)).booleanValue();
            }
            if (f(i, a1, d, wf1)) {
                return true;
            }
            c2199Vd1.n(d);
        }
        return false;
    }

    public static final int k(JR1 jr1, int i) {
        int i2;
        int i3 = i + 1;
        int length = jr1.R.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 <= length) {
                i2 = (i4 + length) >>> 1;
                int i5 = jr1.S[i2];
                if (i5 >= i3) {
                    if (i5 <= i3) {
                        break;
                    }
                    length = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = (-i4) - 1;
                break;
            }
        }
        return i2 >= 0 ? i2 : ~i2;
    }

    public static final Boolean l(int i, A1 a1, C1882Sc0 c1882Sc0, WF1 wf1) {
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1882Sc0 c = PQ2.c(c1882Sc0);
                if (c == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int ordinal2 = c.R0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean l = l(i, a1, c, wf1);
                        if (!TX2.b(l, Boolean.FALSE)) {
                            return l;
                        }
                        if (wf1 == null) {
                            if (c.R0() != EnumC1778Rc0.O) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
                            }
                            C1882Sc0 a2 = PQ2.a(c);
                            if (a2 == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                            }
                            wf1 = PQ2.b(a2);
                        }
                        return Boolean.valueOf(f(i, a1, c1882Sc0, wf1));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new RuntimeException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                if (wf1 == null) {
                    wf1 = PQ2.b(c);
                }
                return Boolean.valueOf(f(i, a1, c1882Sc0, wf1));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c1882Sc0.Q0().a ? (Boolean) a1.l(c1882Sc0) : wf1 == null ? Boolean.valueOf(e(c1882Sc0, i, a1)) : Boolean.valueOf(j(i, a1, c1882Sc0, wf1));
                }
                throw new RuntimeException();
            }
        }
        return Boolean.valueOf(e(c1882Sc0, i, a1));
    }
}
