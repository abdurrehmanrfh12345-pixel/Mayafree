package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: Db, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0318Db extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0318Db(Object obj, int i) {
        super(4);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0359, code lost:
    
        if (r5 <= r4) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0136, code lost:
    
        if (r0 != r12) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0229  */
    @Override // defpackage.InterfaceC1167Lf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C1552Ox2 c1552Ox2;
        long j;
        C8909yn c8909yn;
        boolean z;
        String sb;
        String str;
        C0123Be0 c0123Be0;
        Object rk1;
        EnumC5914mo enumC5914mo;
        Object rk12;
        String sb2;
        ReentrantLock reentrantLock;
        boolean z2 = false;
        switch (this.O) {
            case 0:
                int i = ((C2510Yd0) obj3).a;
                int i2 = ((C2614Zd0) obj4).a;
                C0422Eb c0422Eb = (C0422Eb) this.P;
                InterfaceC2919aq2 b = ((C0327Dd0) c0422Eb.e).b((AbstractC0223Cd0) obj, (C3370ce0) obj2, i, i2);
                if (b instanceof C2664Zp2) {
                    return (Typeface) ((C2664Zp2) b).N;
                }
                C0556Fi1 c0556Fi1 = new C0556Fi1(b, c0422Eb.j);
                c0422Eb.j = c0556Fi1;
                return (Typeface) c0556Fi1.Q;
            case 1:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                ((InterfaceC8118vc2) this.P).d(new C0643Ge0(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            case 2:
                ((Number) obj4).intValue();
                AbstractC2819aR2.a((C4536hI0) this.P, (TO) obj3, 8);
                return C0589Fq2.a;
            case 3:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C4506hA2 c4506hA2 = (C4506hA2) ((MayaForegroundService) this.P).X4.getValue();
                c4506hA2.getClass();
                KX2.d(c4506hA2.b, AbstractC7349sY.b, 0, new C3753eA2(c4506hA2, (String) obj, (String) obj2, (String) obj3, (String) obj4, null), 2);
                return C0589Fq2.a;
            case 4:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                GD0 gd0 = (GD0) obj2;
                long j2 = ((C7891ui1) obj3).a;
                XR1 xr1 = (XR1) obj4;
                long V = gd0.V();
                float f = (int) (V >> 32);
                float f2 = (int) (V & 4294967295L);
                float e = C7891ui1.e(j2);
                if (0.0f <= e && e <= f) {
                    float f3 = C7891ui1.f(j2);
                    if (0.0f <= f3) {
                        break;
                    }
                }
                if (C7891ui1.e(j2) < 0.0f) {
                    f = 0.0f;
                } else if (C7891ui1.e(j2) <= f) {
                    f = C7891ui1.e(j2);
                }
                if (C7891ui1.f(j2) < 0.0f) {
                    f2 = 0.0f;
                } else if (C7891ui1.f(j2) <= f2) {
                    f2 = C7891ui1.f(j2);
                }
                j2 = HO2.a(f, f2);
                C8827yS1 c8827yS1 = (C8827yS1) this.P;
                long a = C8827yS1.a(c8827yS1, gd0, j2);
                if (HO2.f(a)) {
                    c8827yS1.l(booleanValue);
                    c8827yS1.r = null;
                    c8827yS1.o(a, 9205357640488583168L, false, xr1);
                    c8827yS1.h.b();
                    c8827yS1.s = false;
                    c8827yS1.p();
                }
                return C0589Fq2.a;
            default:
                int intValue = ((Number) obj).intValue();
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                String str2 = (String) obj3;
                C6414oo c6414oo = (C6414oo) obj4;
                C1552Ox2 c1552Ox22 = (C1552Ox2) this.P;
                if (c1552Ox22.U(250L)) {
                    try {
                        FL fl = c1552Ox22.s1;
                        if (fl == null) {
                            reentrantLock = c1552Ox22.x2;
                        } else if (c1552Ox22.T2 != 3 || c1552Ox22.C2) {
                            c1552Ox22.x2.unlock();
                            z2 = false;
                        } else {
                            long r0 = c1552Ox22.r0();
                            c1552Ox2 = c1552Ox22;
                            try {
                                C8909yn a2 = fl.a(intValue, booleanValue2, str2, r0, c6414oo);
                                if (a2.P == 1) {
                                    reentrantLock = c1552Ox2.x2;
                                } else {
                                    InterfaceC0439Ef0 interfaceC0439Ef0 = c1552Ox2.t1;
                                    c1552Ox2.t1 = null;
                                    long nanoTime = (System.nanoTime() - c1552Ox2.B2) / 1000000;
                                    c1552Ox2.x2.unlock();
                                    C9159zn c9159zn = (C9159zn) a2.Q;
                                    if (a2.P == 2 && booleanValue2) {
                                        j = r0;
                                        if (c1552Ox2.P(j, str2)) {
                                            if (c9159zn == null) {
                                                sb2 = "";
                                            } else {
                                                StringBuilder q = AbstractC5894mj.q(" class=", c9159zn.b, AbstractC5894mj.b(c9159zn.a), " words=", " left_ms=");
                                                q.append(j);
                                                sb2 = q.toString();
                                            }
                                            String b2 = AbstractC1815Rl1.b(c1552Ox2.S2);
                                            StringBuilder m = AbstractC8195vw.m("BARGE words kept=true commit_ms=", nanoTime, sb2, " then=resume why=own_voice by=");
                                            m.append(b2);
                                            C1552Ox2.q0(m.toString());
                                            C0123Be0 c0123Be02 = AbstractC6914qo.a;
                                            if (intValue > 0) {
                                                AbstractC6914qo.d = intValue;
                                                C0123Be0 c0123Be03 = AbstractC6914qo.a;
                                                if (c0123Be03 != null) {
                                                    ((C8176vr0) c0123Be03.O).r = "own_voice";
                                                    ((C8176vr0) c0123Be03.O).q = intValue;
                                                }
                                            }
                                            int i3 = c9159zn != null ? c9159zn.b : 0;
                                            String b3 = AbstractC1815Rl1.b(c1552Ox2.S2);
                                            StringBuilder sb3 = new StringBuilder(" words=");
                                            sb3.append(i3);
                                            sb3.append(" left_ms=");
                                            sb3.append(j);
                                            C1552Ox2.h0(c1552Ox2, "own_voice", AbstractC6454oy.g(sb3, " by=", b3), false, 4);
                                            z2 = true;
                                        }
                                    } else {
                                        j = r0;
                                    }
                                    if (a2.P == 2 && booleanValue2) {
                                        Future future = c1552Ox2.V0;
                                        EnumC5914mo enumC5914mo2 = EnumC5914mo.SKIP;
                                        if (future == null || c1552Ox2.T0 != intValue) {
                                            c8909yn = a2;
                                        } else {
                                            try {
                                                c8909yn = a2;
                                                try {
                                                    rk12 = (EnumC5914mo) future.get(2500L, TimeUnit.MILLISECONDS);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    rk12 = new RK1(th);
                                                    if (rk12 instanceof RK1) {
                                                    }
                                                    enumC5914mo = (EnumC5914mo) rk12;
                                                    if (enumC5914mo != null) {
                                                    }
                                                    if (c1552Ox2.C1) {
                                                    }
                                                    enumC5914mo = enumC5914mo2;
                                                    if (enumC5914mo == EnumC5914mo.OTHER) {
                                                    }
                                                    z = false;
                                                    if (c9159zn == null) {
                                                    }
                                                    C8909yn c8909yn2 = c8909yn;
                                                    if (c8909yn2.P == 2) {
                                                    }
                                                    if (z) {
                                                    }
                                                    StringBuilder sb4 = new StringBuilder("BARGE words kept=");
                                                    sb4.append(booleanValue2);
                                                    sb4.append(" commit_ms=");
                                                    sb4.append(nanoTime);
                                                    AbstractC3637di0.o(sb4, sb, " then=", r6, " why=");
                                                    sb4.append(r8);
                                                    C1552Ox2.q0(sb4.toString());
                                                    if (z) {
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c8909yn = a2;
                                            }
                                            if (rk12 instanceof RK1) {
                                                rk12 = null;
                                            }
                                            enumC5914mo = (EnumC5914mo) rk12;
                                            if (enumC5914mo != null) {
                                            }
                                        }
                                        if (c1552Ox2.C1) {
                                            byte[] bArr = c6414oo.d;
                                            try {
                                                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                                                rk1 = Boolean.valueOf(C2172Uw2.z() && C2172Uw2.t());
                                            } catch (Throwable th3) {
                                                rk1 = new RK1(th3);
                                            }
                                            Object obj5 = Boolean.FALSE;
                                            if (rk1 instanceof RK1) {
                                                rk1 = obj5;
                                            }
                                            boolean booleanValue3 = ((Boolean) rk1).booleanValue();
                                            if (bArr == null || !booleanValue3) {
                                                C1552Ox2.q0("BARGE speaker verdict=skip why=".concat(bArr == null ? "no_audio" : "guardian_off"));
                                            } else {
                                                int l = BU2.l(c1552Ox2.S0 & (-2), 0, bArr.length);
                                                enumC5914mo2 = c1552Ox2.q(l / 32, "clip", AbstractC6140ni.m(bArr, l, bArr.length));
                                            }
                                        } else {
                                            C1552Ox2.q0("BARGE speaker verdict=skip why=listen");
                                        }
                                        enumC5914mo = enumC5914mo2;
                                        if (enumC5914mo == EnumC5914mo.OTHER) {
                                            z = true;
                                            if (c9159zn == null) {
                                                sb = "";
                                            } else {
                                                StringBuilder q2 = AbstractC5894mj.q(" class=", c9159zn.b, AbstractC5894mj.b(c9159zn.a), " words=", " left_ms=");
                                                q2.append(j);
                                                sb = q2.toString();
                                            }
                                            C8909yn c8909yn22 = c8909yn;
                                            String str3 = (c8909yn22.P == 2 || z) ? "resume" : "cut";
                                            String str4 = z ? "other_voice" : (String) c8909yn22.R;
                                            StringBuilder sb42 = new StringBuilder("BARGE words kept=");
                                            sb42.append(booleanValue2);
                                            sb42.append(" commit_ms=");
                                            sb42.append(nanoTime);
                                            AbstractC3637di0.o(sb42, sb, " then=", str3, " why=");
                                            sb42.append(str4);
                                            C1552Ox2.q0(sb42.toString());
                                            if (z) {
                                                C0123Be0 c0123Be04 = AbstractC6914qo.a;
                                                AbstractC6914qo.c = intValue;
                                                if (intValue > 0 && (c0123Be0 = AbstractC6914qo.a) != null) {
                                                    ((C8176vr0) c0123Be0.O).r = "resumed";
                                                    ((C8176vr0) c0123Be0.O).q = intValue;
                                                }
                                                C1552Ox2.h0(c1552Ox2, "other_voice", null, false, 6);
                                                z2 = true;
                                            } else {
                                                int C = AbstractC8195vw.C(c8909yn22.P);
                                                if (C == 1) {
                                                    if (c1552Ox2.C1) {
                                                        synchronized (c1552Ox2.A0) {
                                                            c1552Ox2.A0.k++;
                                                        }
                                                        if (c9159zn == null) {
                                                            str = "";
                                                        } else {
                                                            str = " class=" + AbstractC5894mj.b(c9159zn.a) + " words=" + c9159zn.b;
                                                        }
                                                        StringBuilder n = AbstractC8195vw.n("BARGE listen cut by=final", str, " left_ms=", j);
                                                        n.append(" listen_ms=");
                                                        n.append(nanoTime);
                                                        C1552Ox2.q0(n.toString());
                                                    }
                                                    c1552Ox2.m0(interfaceC0439Ef0);
                                                } else if (C == 2) {
                                                    if (c8909yn22.O && c9159zn != null) {
                                                        StringBuilder l2 = AbstractC8195vw.l(" words=", c9159zn.b, " class=", AbstractC5894mj.b(c9159zn.a), " left_ms=");
                                                        l2.append(j);
                                                        C1552Ox2.h0(c1552Ox2, "backchannel", l2.toString(), false, 4);
                                                    } else if (TX2.b((String) c8909yn22.R, "noise")) {
                                                        long j3 = c6414oo.a;
                                                        int i4 = c6414oo.c;
                                                        String format = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6414oo.b)}, 1));
                                                        StringBuilder sb5 = new StringBuilder(" speech_ms=");
                                                        sb5.append(j3);
                                                        sb5.append(" chars=");
                                                        sb5.append(i4);
                                                        C1552Ox2.h0(c1552Ox2, "noise", AbstractC6454oy.g(sb5, " conf=", format), false, 4);
                                                    } else {
                                                        C1552Ox2.h0(c1552Ox2, "no_words", null, false, 6);
                                                    }
                                                }
                                                z2 = c8909yn22.O;
                                            }
                                        }
                                    } else {
                                        c8909yn = a2;
                                    }
                                    z = false;
                                    if (c9159zn == null) {
                                    }
                                    C8909yn c8909yn222 = c8909yn;
                                    if (c8909yn222.P == 2) {
                                    }
                                    if (z) {
                                    }
                                    StringBuilder sb422 = new StringBuilder("BARGE words kept=");
                                    sb422.append(booleanValue2);
                                    sb422.append(" commit_ms=");
                                    sb422.append(nanoTime);
                                    AbstractC3637di0.o(sb422, sb, " then=", str3, " why=");
                                    sb422.append(str4);
                                    C1552Ox2.q0(sb422.toString());
                                    if (z) {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c1552Ox2.x2.unlock();
                                throw th;
                            }
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th5) {
                        th = th5;
                        c1552Ox2 = c1552Ox22;
                    }
                }
                return Boolean.valueOf(z2);
        }
    }
}
