package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: so2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7416so2 implements InterfaceC3945ew2 {
    public InterfaceC8166vo2 A;
    public final List B;
    public volatile int C;
    public volatile boolean D;
    public volatile long E;
    public volatile long F;
    public volatile int G;
    public volatile boolean H;
    public final StringBuilder I;
    public volatile long J;
    public volatile long K;
    public volatile long L;
    public final C3244c82 M;
    public final C8980z40 N;
    public long O;
    public volatile long P;
    public volatile long Q;
    public long R;
    public boolean S;
    public volatile long T;
    public volatile long U;
    public volatile boolean V;
    public String W;
    public long X;
    public volatile int Y;
    public String Z;
    public final InterfaceC3945ew2 a;
    public volatile long a0;
    public final InterfaceC3694dw2 b;
    public String b0;
    public final InterfaceC0439Ef0 c;
    public long c0;
    public final InterfaceC0543Ff0 d;
    public final N82 d0;
    public final InterfaceC0959Jf0 e;
    public volatile int e0;
    public final InterfaceC0543Ff0 f;
    public volatile int f0;
    public final InterfaceC0543Ff0 g;
    public volatile long g0;
    public final InterfaceC0439Ef0 h;
    public volatile long h0;
    public final List i;
    public final Object i0;
    public final String j;
    public long j0;
    public final String k;
    public volatile String k0;
    public final InterfaceC0439Ef0 l;
    public volatile long l0;
    public final InterfaceC0439Ef0 m;
    public volatile long m0;
    public final InterfaceC0439Ef0 n;
    public long n0;
    public final InterfaceC0439Ef0 o;
    public volatile long o0;
    public final InterfaceC1063Kf0 p;
    public volatile C6667po2 p0;
    public final InterfaceC0439Ef0 q;
    public volatile int q0;
    public final InterfaceC0439Ef0 r;
    public final C2258Vs0 s;
    public final InterfaceC0439Ef0 t;
    public final InterfaceC8920yp2 u;
    public final InterfaceC0439Ef0 v;
    public final InterfaceC0543Ff0 w;
    public final InterfaceC0959Jf0 x;
    public final InterfaceC0543Ff0 y;
    public final InterfaceC0439Ef0 z;

    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, c82] */
    public C7416so2(InterfaceC3945ew2 interfaceC3945ew2, InterfaceC3694dw2 interfaceC3694dw2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0959Jf0 interfaceC0959Jf0, C4230g41 c4230g41, InterfaceC0543Ff0 interfaceC0543Ff02, List list, String str, String str2, C8225w3 c8225w3, C5982n41 c5982n41, InterfaceC0439Ef0 interfaceC0439Ef02, C2258Vs0 c2258Vs0, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC8920yp2 interfaceC8920yp2, C5488l6 c5488l6, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0439Ef0 interfaceC0439Ef04, int i) {
        InterfaceC0543Ff0 interfaceC0543Ff04 = (i & 32) != 0 ? C5917mo2.P : c4230g41;
        C6167no2 c6167no2 = C6167no2.V;
        String str3 = (i & 512) != 0 ? "ab jawab slow aayenge" : str;
        String str4 = (i & 1024) != 0 ? "Settings → Voice engine → Maya Soul me Deepgram API key daalo." : str2;
        C5253k92 c5253k92 = C5253k92.h0;
        C5253k92 c5253k922 = C5253k92.i0;
        C5253k92 c5253k923 = C5253k92.j0;
        C5253k92 c5253k924 = C5253k92.k0;
        C8225w3 c8225w32 = (32768 & i) != 0 ? null : c8225w3;
        InterfaceC0439Ef0 interfaceC0439Ef05 = (65536 & i) != 0 ? C5253k92.f0 : c5982n41;
        C2258Vs0 c2258Vs02 = (262144 & i) != 0 ? null : c2258Vs0;
        C5253k92 c5253k925 = C5253k92.g0;
        InterfaceC0543Ff0 interfaceC0543Ff05 = (4194304 & i) != 0 ? C3893ej2.s0 : c5488l6;
        InterfaceC0543Ff0 interfaceC0543Ff06 = (i & 16777216) == 0 ? interfaceC0543Ff03 : null;
        this.a = interfaceC3945ew2;
        this.b = interfaceC3694dw2;
        this.c = interfaceC0439Ef0;
        this.d = interfaceC0543Ff0;
        this.e = interfaceC0959Jf0;
        this.f = interfaceC0543Ff04;
        this.g = interfaceC0543Ff02;
        this.h = c6167no2;
        this.i = list;
        this.j = str3;
        this.k = str4;
        this.l = c5253k92;
        this.m = c5253k922;
        this.n = c5253k923;
        this.o = c5253k924;
        this.p = c8225w32;
        this.q = interfaceC0439Ef05;
        this.r = interfaceC0439Ef02;
        this.s = c2258Vs02;
        this.t = interfaceC0439Ef03;
        this.u = interfaceC8920yp2;
        this.v = c5253k925;
        this.w = interfaceC0543Ff05;
        this.x = interfaceC0959Jf02;
        this.y = interfaceC0543Ff06;
        this.z = interfaceC0439Ef04;
        this.B = Collections.synchronizedList(new ArrayList());
        this.I = new StringBuilder();
        ?? obj = new Object();
        obj.d = 0.005f;
        obj.f = Float.MAX_VALUE;
        this.M = obj;
        this.N = new C8980z40();
        this.W = "";
        this.Z = "";
        this.b0 = "";
        this.d0 = new N82(this, 1);
        this.i0 = new Object();
        this.k0 = "";
    }

    public static final void l(C7416so2 c7416so2, long j, long j2, boolean z) {
        int i;
        c7416so2.U = 0L;
        c7416so2.g.l("EARS final after_flush_ms=" + (j - j2) + (z ? " empty" : ""));
        C8980z40 c8980z40 = c7416so2.N;
        synchronized (c8980z40) {
            i = c8980z40.b;
        }
        if (i != 1) {
            c7416so2.g.l("EARS held - talking again");
        } else {
            c7416so2.s("final", false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(C7416so2 c7416so2, String str) {
        int i;
        double b;
        long j;
        boolean a = c7416so2.u.a();
        Set set = AbstractC8420wp2.a;
        String obj = AbstractC1564Pa2.s0(str).toString();
        int i2 = 3;
        if (obj.length() != 0) {
            if (AbstractC8420wp2.b(obj)) {
                i = 2;
            } else if (AbstractC2396Xa2.m(obj, "?", false) || AbstractC8420wp2.d(obj).size() >= 4) {
                i = 1;
            }
            synchronized (c7416so2.i0) {
                try {
                    if (a) {
                        C8980z40 c8980z40 = c7416so2.N;
                        if (i != 1) {
                            i2 = i;
                        }
                        synchronized (c8980z40) {
                            c8980z40.e = i2;
                            long j2 = c8980z40.f;
                            if (j2 > 0) {
                                c8980z40.f = Math.max(j2, (long) c8980z40.b());
                            }
                        }
                        j = c7416so2.j0 + 1;
                        c7416so2.j0 = j;
                    } else {
                        C8980z40 c8980z402 = c7416so2.N;
                        synchronized (c8980z402) {
                            c8980z402.e = i;
                            c8980z402.f = 0L;
                        }
                        long j3 = i == 1 ? 0L : c7416so2.o0;
                        c7416so2.l0 = j3;
                        if (j3 > 0) {
                            C8980z40 c8980z403 = c7416so2.N;
                            synchronized (c8980z403) {
                                try {
                                    long j4 = c8980z403.f;
                                    b = j4 > 0 ? j4 : c8980z403.b();
                                } finally {
                                }
                            }
                            c8980z403.c(Math.max(j3, (long) b));
                        }
                        j = c7416so2.j0 + 1;
                        c7416so2.j0 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (a) {
                c7416so2.u.l((List) c7416so2.t.a(), str, new C0626Ga(c7416so2, j, 2));
                return;
            }
            return;
        }
        i = 3;
        synchronized (c7416so2.i0) {
        }
    }

    public static final boolean n(C7416so2 c7416so2, long j) {
        long j2 = j - c7416so2.c0;
        return j2 <= 2500 || (j2 <= 20000 && c7416so2.P == 0);
    }

    public static final void o(C7416so2 c7416so2, String str, boolean z) {
        String str2;
        String str3;
        String g;
        C6417oo2 c6417oo2 = (C6417oo2) SK.N(c7416so2.C, c7416so2.i);
        if (c6417oo2 == null || (str2 = c6417oo2.a) == null) {
            str2 = "none";
        }
        c7416so2.B.add(new C1727Qp1(str2, str));
        InterfaceC8166vo2 interfaceC8166vo2 = c7416so2.A;
        if (interfaceC8166vo2 != null) {
            interfaceC8166vo2.close();
        }
        c7416so2.A = null;
        c7416so2.C++;
        C6417oo2 c6417oo22 = (C6417oo2) SK.N(c7416so2.C, c7416so2.i);
        InterfaceC0543Ff0 interfaceC0543Ff0 = c7416so2.g;
        if (c6417oo22 == null || (str3 = c6417oo22.a) == null) {
            str3 = "off";
        }
        StringBuilder o = AbstractC8195vw.o("STT provider ", str2, " -> ", str3, " (spent=");
        o.append(z);
        o.append(", ");
        o.append(str);
        o.append(")");
        interfaceC0543Ff0.l(o.toString());
        if (c6417oo22 != null) {
            c7416so2.r.a();
        }
        if (z) {
            C6417oo2 c6417oo23 = (C6417oo2) SK.N(c7416so2.C - 1, c7416so2.i);
            boolean z2 = false;
            if (c6417oo23 != null && c6417oo23.b) {
                z2 = true;
            }
            String str4 = (c6417oo22 == null || !c6417oo22.b) ? "" : " (ye paid hai)";
            InterfaceC0543Ff0 interfaceC0543Ff02 = c7416so2.d;
            if (c6417oo22 != null && z2) {
                StringBuilder h = AbstractC8232w42.h(u(str2), " ka credit khatam — ab ", u(c6417oo22.a), " ke speech-to-text pe switch kar diya", str4);
                h.append(".");
                g = h.toString();
            } else if (c6417oo22 != null) {
                StringBuilder h2 = AbstractC8232w42.h(u(str2), " speech-to-text ki free limit khatam — ab ", u(c6417oo22.a), " pe switch kar diya", str4);
                h2.append(".");
                g = h2.toString();
            } else {
                g = str2.equals("deepgram") ? AbstractC1815Rl1.g("Deepgram ka credit khatam — ", c7416so2.j, ". Deepgram account me credit daalo, ya Settings me nayi key.") : z2 ? AbstractC2628Zg2.l(u(str2), " ka credit khatam — ", c7416so2.j, ". Us account me credit daalo.") : AbstractC3830eU.l(u(str2), " speech-to-text ki free limit khatam — ", c7416so2.j, ". Fix: ", c7416so2.k);
            }
            interfaceC0543Ff02.l(g);
        }
        if (c6417oo22 != null) {
            c7416so2.w();
            return;
        }
        c7416so2.r("providers exhausted: " + str);
    }

    public static String u(String str) {
        switch (str.hashCode()) {
            case -1335157162:
                return !str.equals("device") ? str : "phone ke recogniser";
            case -1249537483:
                return !str.equals("gemini") ? str : "Gemini";
            case -1206091904:
                return !str.equals("hunter") ? str : "Hunter STT";
            case 629092675:
                return !str.equals("deepgram") ? str : "Deepgram";
            case 1231576595:
                return !str.equals("openrouter") ? str : "OpenRouter";
            default:
                return str;
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void a(byte[] bArr) {
        this.a.a(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x020a, code lost:
    
        if ((r11 - java.lang.Math.max(r7, r4)) >= ((long) (defpackage.BU2.d(r13, 1.0d) * (defpackage.AbstractC8420wp2.b(r3) ? 1500 : 900)))) goto L105;
     */
    @Override // defpackage.InterfaceC3945ew2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        C6667po2 c6667po2 = this.p0;
        if (c6667po2 != null && ((Number) this.h.a()).longValue() - c6667po2.c >= 1600) {
            p(c6667po2, c6667po2.a, "late");
        }
        long j = this.U;
        if (j != 0) {
            long longValue = ((Number) this.h.a()).longValue();
            boolean z4 = this.L > 0 && longValue - this.L >= ((Number) this.n.a()).longValue();
            long j2 = longValue - j;
            if (j2 >= 700 || z4) {
                this.U = 0L;
                C8980z40 c8980z40 = this.N;
                synchronized (c8980z40) {
                    i = c8980z40.b;
                }
                if (i != 1) {
                    this.g.l("EARS no final in " + j2 + "ms - talking again, held");
                } else {
                    synchronized (this.I) {
                        z = this.I.length() > 0;
                        z2 = this.W.length() > 0;
                        if (z2) {
                            if (this.X >= this.P) {
                                z3 = true;
                            }
                        }
                        z3 = false;
                    }
                    if (z3) {
                        this.g.l("EARS no final in " + j2 + "ms - sent interim");
                        s("interim", true);
                    } else if (z2) {
                        this.g.l("EARS no final in " + j2 + "ms - interim older than speech, waiting");
                    } else if (z) {
                        this.g.l("EARS no final in " + j2 + "ms - sent committed");
                        s("committed", false);
                    } else {
                        this.g.l("EARS no final in " + j2 + "ms - nothing heard");
                        synchronized (this.i0) {
                            this.m0 = 0L;
                            this.o0 = 0L;
                        }
                    }
                }
            }
        } else if (this.J != 0) {
            C6417oo2 c6417oo2 = (C6417oo2) SK.N(this.C, this.i);
            if (c6417oo2 == null || !c6417oo2.c) {
                synchronized (this.I) {
                    String sb = this.I.toString();
                }
                long longValue2 = ((Number) this.h.a()).longValue();
                double longValue3 = ((Number) this.o.a()).longValue() / 700;
                Set set = AbstractC8420wp2.a;
                long j3 = this.L;
                long j4 = this.J;
                long j5 = this.K;
                long longValue4 = ((Number) this.n.a()).longValue();
                if (j4 != 0) {
                    if (j3 <= 0 || longValue2 - j3 < longValue4) {
                    }
                    boolean z5 = this.L > 0 && longValue2 - this.L >= ((Number) this.n.a()).longValue();
                    long j6 = this.o0 > 0 ? this.P : 0L;
                    if (z5 || longValue2 - Math.max(this.J, Math.max(this.K, j6)) >= this.l0) {
                        s(z5 ? "cap" : "quiet", false);
                    }
                }
            } else {
                long longValue5 = ((Number) this.h.a()).longValue();
                boolean z6 = longValue5 - Math.max(this.J, this.K) < Math.max(250L, this.l0);
                boolean z7 = this.L > 0 && longValue5 - this.L >= ((Number) this.n.a()).longValue();
                if (!z6 || z7) {
                    s(z7 ? "cap" : "endpointed", false);
                }
            }
        }
        if (((Boolean) this.c.a()).booleanValue()) {
            this.E = ((Number) this.h.a()).longValue();
        }
        if (this.D) {
            this.a.b(bArr);
            return;
        }
        InterfaceC8166vo2 interfaceC8166vo2 = this.A;
        if (interfaceC8166vo2 != null && interfaceC8166vo2.a()) {
            interfaceC8166vo2.b(bArr);
            t(interfaceC8166vo2, bArr);
            return;
        }
        if (this.F == 0) {
            this.F = ((Number) this.h.a()).longValue();
        }
        if (((Number) this.h.a()).longValue() - this.F >= 4000) {
            r("not ready within 4000ms");
            this.a.b(bArr);
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void c() {
        this.a.c();
        if (this.D) {
            return;
        }
        if (AbstractC4044fK2.b == null) {
            try {
                Context context = MayaApplication.N;
                if (MayaApplication.N != null) {
                    AbstractC4044fK2.b = AbstractC4044fK2.c;
                }
            } catch (Throwable unused) {
            }
        }
        w();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void close() {
        s("close", false);
        InterfaceC8166vo2 interfaceC8166vo2 = this.A;
        if (interfaceC8166vo2 != null) {
            interfaceC8166vo2.close();
        }
        this.A = null;
        this.a.close();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        this.a.d(str, str2, str3, jSONObject);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void e(byte[] bArr, boolean z) {
        this.a.e(bArr, z);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void f(String str) {
        this.a.f(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final boolean g(String str, byte[] bArr) {
        return this.a.g(str, bArr);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void h(String str) {
        this.a.h(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void j(String str) {
        this.a.j(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void k(String str, byte[] bArr) {
        this.a.k(str, bArr);
    }

    public final boolean p(C6667po2 c6667po2, String str, String str2) {
        String str3;
        Object rk1;
        String str4;
        if (!c6667po2.g.compareAndSet(false, true)) {
            return false;
        }
        if (this.p0 == c6667po2) {
            this.p0 = null;
        }
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            obj = c6667po2.a;
        }
        long longValue = ((Number) this.h.a()).longValue();
        long j = c6667po2.d;
        long j2 = (j <= 0 || longValue < j) ? -1L : longValue - j;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.g;
        String str5 = c6667po2.b;
        int length = obj.length();
        if (str2 != null) {
            str3 = " held_ms=" + (longValue - c6667po2.c) + " words=" + str2;
        } else {
            str3 = "";
        }
        StringBuilder m = AbstractC8195vw.m("EARS turn wait_ms=", j2, " via=", str5);
        m.append(" chars=");
        m.append(length);
        m.append(str3);
        interfaceC0543Ff0.l(m.toString());
        if (j2 >= 0) {
            try {
                this.w.l(Long.valueOf(j));
            } catch (Throwable unused) {
            }
        }
        this.b.m(obj);
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.p;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.y;
        if (interfaceC0543Ff02 != null) {
            try {
                rk1 = (String) interfaceC0543Ff02.l(obj);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            str4 = (String) (rk1 instanceof RK1 ? null : rk1);
        } else {
            str4 = null;
        }
        if (interfaceC1063Kf0 != null) {
            interfaceC1063Kf0.i(obj, Long.valueOf(c6667po2.e), Long.valueOf(c6667po2.f));
        } else {
            InterfaceC3945ew2 interfaceC3945ew2 = this.a;
            if (str4 != null) {
                obj = AbstractC3830eU.j(obj, "\n\n", str4);
            }
            interfaceC3945ew2.h(obj);
        }
        return true;
    }

    public final boolean q() {
        if (!this.V && !this.D) {
            C6417oo2 c6417oo2 = (C6417oo2) SK.N(this.C, this.i);
            if (c6417oo2 == null || !c6417oo2.c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(String str) {
        EnumC7166ro2 enumC7166ro2;
        List list;
        Iterator it;
        boolean z;
        ArrayList arrayList;
        String i;
        String g;
        List q0;
        Object obj;
        EnumC4972j20 enumC4972j20;
        Object obj2;
        if (this.D) {
            return;
        }
        this.D = true;
        YK1.e("STT fallback — audio back to the live model (", str, ")", this.g);
        InterfaceC8166vo2 interfaceC8166vo2 = this.A;
        if (interfaceC8166vo2 != null) {
            interfaceC8166vo2.close();
        }
        EnumC4972j20 enumC4972j202 = null;
        this.A = null;
        int i2 = this.q0;
        int i3 = i2 == 0 ? -1 : AbstractC6917qo2.a[AbstractC8195vw.C(i2)];
        if (i3 != -1) {
            if (i3 == 1) {
                enumC7166ro2 = EnumC7166ro2.N;
            } else if (i3 == 2) {
                enumC7166ro2 = EnumC7166ro2.O;
            } else if (i3 == 3) {
                enumC7166ro2 = EnumC7166ro2.P;
            } else if (i3 != 4) {
                throw new RuntimeException();
            }
            list = this.i;
            if ((list instanceof Collection) || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (TX2.b(((C6417oo2) it.next()).a, "deepgram")) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (enumC7166ro2 != EnumC7166ro2.N) {
                synchronized (this.B) {
                    q0 = SK.q0(this.B);
                }
                ListIterator listIterator = q0.listIterator(q0.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj = listIterator.previous();
                        if (TX2.b(((C1727Qp1) obj).N, "deepgram")) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                String str2 = c1727Qp1 != null ? (String) c1727Qp1.O : null;
                if (str2 == null) {
                    str2 = "";
                }
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                if (AbstractC1564Pa2.x(lowerCase, "401", false) || AbstractC1564Pa2.x(lowerCase, "unauthorized", false) || AbstractC1564Pa2.x(lowerCase, "invalid credentials", false)) {
                    enumC4972j20 = EnumC4972j20.DEEPGRAM_KEY;
                } else {
                    ListIterator listIterator2 = q0.listIterator(q0.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (TX2.b(((C1727Qp1) obj2).N, "device")) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    C1727Qp1 c1727Qp12 = (C1727Qp1) obj2;
                    String str3 = c1727Qp12 != null ? (String) c1727Qp12.O : null;
                    String lowerCase2 = (str3 != null ? str3 : "").toLowerCase(Locale.ROOT);
                    if (AbstractC1564Pa2.x(lowerCase2, "does not have this language", false) || AbstractC1564Pa2.x(lowerCase2, "language not supported", false)) {
                        enumC4972j20 = EnumC4972j20.PHONE_LANGUAGE;
                    } else {
                        if (!AbstractC1564Pa2.x(lowerCase2, "returned nothing for speech", false) && !AbstractC1564Pa2.x(lowerCase2, "never finished a session", false)) {
                            if (!q0.isEmpty()) {
                                if (!q0.isEmpty()) {
                                    Iterator it2 = q0.iterator();
                                    while (it2.hasNext()) {
                                        String lowerCase3 = ((String) ((C1727Qp1) it2.next()).O).toLowerCase(Locale.ROOT);
                                        if (AbstractC1564Pa2.x(lowerCase3, "unable to resolve host", false) || AbstractC1564Pa2.x(lowerCase3, "no address associated", false) || AbstractC1564Pa2.x(lowerCase3, "network is unreachable", false) || AbstractC1564Pa2.x(lowerCase3, "needs a network", false) || AbstractC1564Pa2.x(lowerCase3, "failed to connect", false)) {
                                        }
                                    }
                                }
                                enumC4972j20 = EnumC4972j20.OFFLINE;
                            }
                            enumC4972j20 = null;
                            break;
                        }
                        enumC4972j20 = EnumC4972j20.PHONE_DEAF;
                    }
                }
                if (enumC4972j20 != null && enumC4972j20 != EnumC4972j20.OFFLINE) {
                    enumC4972j202 = enumC4972j20;
                }
            }
            if (enumC4972j202 != null) {
                this.g.l("STT advice=" + enumC4972j202.N);
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.d;
                String str4 = this.j;
                int ordinal = enumC4972j202.ordinal();
                if (ordinal == 0) {
                    g = AbstractC1815Rl1.g("Deepgram ki key galat hai ya expire ho gayi (401) — ", str4, ". Settings → Voice engine me nayi Deepgram key daalo.");
                } else if (ordinal == 1) {
                    g = AbstractC1815Rl1.g("Phone ke recogniser me is bhasha ki speech nahi hai — ", str4, ". Google app / Speech Services update karo, ya Settings → Voice engine me Deepgram key daalo.");
                } else if (ordinal == 2) {
                    g = AbstractC1815Rl1.g("Phone ka recogniser kuch sun nahi pa raha — ", str4, ". Settings → Voice engine me Deepgram ki key daalo (free milti hai), wo zyada achha sunta hai.");
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    g = AbstractC1815Rl1.g("Internet nahi mil raha, isliye speech-to-text nahi chal raha — ", str4, ".");
                }
                interfaceC0543Ff0.l(g);
                try {
                    this.f.l(enumC4972j202);
                } catch (Throwable unused) {
                }
            }
            if (enumC4972j202 == null && (enumC7166ro2 == EnumC7166ro2.O || enumC7166ro2 == EnumC7166ro2.P)) {
                List list2 = this.i;
                arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    C6417oo2 c6417oo2 = (C6417oo2) obj3;
                    if (!TX2.b(c6417oo2.a, "gemini") && !TX2.b(c6417oo2.a, "deepgram")) {
                        arrayList.add(obj3);
                    }
                }
                InterfaceC0543Ff0 interfaceC0543Ff02 = this.d;
                if (!(true ^ arrayList.isEmpty())) {
                    List list3 = this.i;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (TX2.b(((C6417oo2) it3.next()).a, "gemini")) {
                                i = z ? AbstractC1815Rl1.g("Google aur Deepgram, dono speech-to-text abhi chal nahi rahe — ", this.j, ".") : AbstractC3830eU.k("Google ka speech-to-text abhi chal nahi raha — ", this.j, ". Fix: ", this.k);
                                interfaceC0543Ff02.l(i);
                            }
                        }
                    }
                }
                i = AT0.i("Koi bhi speech-to-text abhi chal nahi raha (", SK.R(this.i, ", ", null, null, new C0121Bd2(this, 5), 30), " try kiye) — ", this.j, ".");
                interfaceC0543Ff02.l(i);
            }
            this.e.j(enumC7166ro2, Boolean.valueOf(z));
        }
        enumC7166ro2 = EnumC7166ro2.Q;
        list = this.i;
        if (list instanceof Collection) {
        }
        it = list.iterator();
        while (it.hasNext()) {
        }
        z = false;
        if (enumC7166ro2 != EnumC7166ro2.N) {
        }
        if (enumC4972j202 != null) {
        }
        if (enumC4972j202 == null) {
            List list22 = this.i;
            arrayList = new ArrayList();
            while (r13.hasNext()) {
            }
            InterfaceC0543Ff0 interfaceC0543Ff022 = this.d;
            if (!(true ^ arrayList.isEmpty())) {
            }
            i = AT0.i("Koi bhi speech-to-text abhi chal nahi raha (", SK.R(this.i, ", ", null, null, new C0121Bd2(this, 5), 30), " try kiye) — ", this.j, ".");
            interfaceC0543Ff022.l(i);
        }
        this.e.j(enumC7166ro2, Boolean.valueOf(z));
    }

    public final void s(String str, boolean z) {
        String obj;
        boolean z2;
        Object rk1;
        C2258Vs0 c2258Vs0;
        Object rk12;
        C2258Vs0 c2258Vs02;
        C6667po2 c6667po2 = this.p0;
        if (c6667po2 != null) {
            p(c6667po2, c6667po2.a, "overtaken");
        }
        long longValue = ((Number) this.h.a()).longValue();
        synchronized (this.I) {
            String str2 = "";
            if (z) {
                try {
                    if (this.W.length() > 0) {
                        str2 = this.W;
                        if (this.I.length() > 0) {
                            this.I.append(' ');
                        }
                        this.I.append(this.W);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            obj = AbstractC1564Pa2.s0(this.I.toString()).toString();
            this.I.setLength(0);
            this.W = "";
            if (str2.length() > 0 && obj.length() > 0) {
                this.b0 = str2;
                this.c0 = longValue;
            }
            z2 = this.Z.length() > 0;
            this.Z = "";
            this.Y++;
        }
        this.a0 = 0L;
        long j = this.g0 > 0 ? this.g0 - this.h0 : 0L;
        this.g0 = 0L;
        this.e0 = 0;
        this.f0 = 0;
        long j2 = this.P;
        long j3 = this.Q;
        this.P = 0L;
        this.Q = 0L;
        this.J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.U = 0L;
        this.H = false;
        synchronized (this.i0) {
            this.j0++;
            C8980z40 c8980z40 = this.N;
            synchronized (c8980z40) {
                c8980z40.e = 3;
                c8980z40.f = 0L;
            }
            this.l0 = 0L;
            this.m0 = 0L;
            this.o0 = 0L;
        }
        this.k0 = "";
        if (obj.length() == 0) {
            if (!z2 || (c2258Vs02 = this.s) == null) {
                return;
            }
            c2258Vs02.B("nothing");
            return;
        }
        if (j2 > 0) {
            j = j2;
        }
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.x;
        if (interfaceC0959Jf0 != null) {
            try {
                rk1 = (Boolean) interfaceC0959Jf0.j(obj, Long.valueOf(j));
                rk1.getClass();
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue()) {
                this.g.l("EARS own voice dropped chars=" + obj.length() + " via=" + str);
                if (z2 && (c2258Vs0 = this.s) != null) {
                    c2258Vs0.B("own_voice");
                }
                try {
                    InterfaceC8166vo2 interfaceC8166vo2 = this.A;
                    if (interfaceC8166vo2 != null) {
                        interfaceC8166vo2.e(obj, null);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
        }
        C6667po2 c6667po22 = new C6667po2(obj, str, longValue, j, j3, j2);
        this.p0 = c6667po22;
        if (!str.equals("close")) {
            try {
                InterfaceC8166vo2 interfaceC8166vo22 = this.A;
                rk12 = interfaceC8166vo22 != null ? Boolean.valueOf(interfaceC8166vo22.e(obj, new C3721e22(this, c6667po22, obj, 7))) : null;
            } catch (Throwable th3) {
                rk12 = new RK1(th3);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            if (TX2.b(rk12, Boolean.TRUE)) {
                return;
            }
        }
        p(c6667po22, obj, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0244 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(InterfaceC8166vo2 interfaceC8166vo2, byte[] bArr) {
        long j;
        boolean z;
        int C;
        MO2 mo2;
        String str;
        long max;
        boolean z2;
        if (!q()) {
            return;
        }
        long f = BU2.f(bArr.length / 32, 1L);
        this.O += f;
        boolean z3 = ((Boolean) this.c.a()).booleanValue() && !this.H;
        C3244c82 c3244c82 = this.M;
        boolean z4 = !z3;
        c3244c82.getClass();
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= bArr.length) {
                break;
            }
            int i4 = (bArr[i] & 255) | (bArr[i3] << 8);
            d += i4 * i4;
            i2++;
            i += 2;
        }
        float k = i2 != 0 ? BU2.k((float) (Math.sqrt(d / i2) / 32768.0d), 0.0f, 1.0f) : 0.0f;
        long f2 = BU2.f(bArr.length / 32, 1L);
        float max2 = Math.max(0.012f, c3244c82.d * 3.0f);
        float max3 = Math.max(0.008f, c3244c82.d * 1.8f);
        if (c3244c82.a) {
            j = 0;
            if (k >= max3) {
                c3244c82.c = 0L;
                if (c3244c82.b(k, f2, false) && z4) {
                    c3244c82.d = BU2.k((c3244c82.f + c3244c82.g) / 2.0f, 0.002f, 0.08f);
                    c3244c82.a = false;
                    j = 0;
                    c3244c82.b = 0L;
                    c3244c82.e = 0L;
                    f2 = 0;
                } else {
                    j = 0;
                }
                z = false;
            } else {
                long j2 = c3244c82.c + f2;
                c3244c82.c = j2;
                c3244c82.e = 0L;
                if (j2 >= 300) {
                    z = false;
                    c3244c82.a = false;
                    c3244c82.b = 0L;
                    if (z4) {
                        c3244c82.a(k);
                    }
                } else {
                    z = false;
                }
                f2 = 0;
            }
        } else {
            if (k >= max2) {
                long j3 = c3244c82.b + f2;
                c3244c82.b = j3;
                if (j3 >= 150) {
                    c3244c82.a = true;
                    c3244c82.c = 0L;
                    c3244c82.b = 0L;
                    c3244c82.b(k, f2, true);
                    z = false;
                    f2 = j3;
                    j = 0;
                } else {
                    f2 = 0;
                }
            } else {
                f2 = 0;
                c3244c82.b = 0L;
                if (z4) {
                    c3244c82.a(k);
                }
            }
            j = f2;
            z = false;
        }
        long longValue = ((Number) this.h.a()).longValue();
        if (f2 > j) {
            this.P = longValue;
            if (this.Q == j) {
                this.Q = longValue - f;
            }
            if (!z3) {
                this.S = true;
            }
        }
        this.N.g = ((Number) this.l.a()).longValue();
        C8980z40 c8980z40 = this.N;
        boolean z5 = f2 > j ? true : z;
        long j4 = this.O;
        synchronized (c8980z40) {
            try {
                C = AbstractC8195vw.C(c8980z40.b);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (C != 0) {
                    if (C != 1) {
                        if (C == 2) {
                            if (z5) {
                                c8980z40.b = 2;
                                c8980z40.d = j4;
                            } else {
                                long j5 = j4 - c8980z40.d;
                                long j6 = c8980z40.f;
                                double b = j6 > 0 ? j6 : c8980z40.b();
                                if (j5 >= b) {
                                    mo2 = c8980z40.a(b, j5);
                                    if (this.s != null) {
                                        if (f2 > j) {
                                            synchronized (this.I) {
                                                z2 = this.Z.length() > 0;
                                            }
                                            if (z2) {
                                                this.a0 += f2;
                                                if (this.a0 >= 200) {
                                                    x();
                                                }
                                            }
                                        } else {
                                            v(longValue);
                                        }
                                    }
                                    if (mo2 instanceof C8480x40) {
                                        this.R = longValue;
                                        this.S = z4;
                                        if (!z3) {
                                            long j7 = this.m0;
                                            if (j7 != 0) {
                                                this.m0 = 0L;
                                                long j8 = (longValue - j7) + this.n0;
                                                long i5 = BU2.i((long) (j8 * 1.5d), Math.max(this.u.c().d, ((Number) this.m.a()).longValue()));
                                                synchronized (this.i0) {
                                                    this.o0 = Math.max(this.o0, i5);
                                                    max = Math.max(this.l0, this.o0);
                                                    this.l0 = max;
                                                    this.N.c(max);
                                                }
                                                InterfaceC0543Ff0 interfaceC0543Ff0 = this.g;
                                                StringBuilder f3 = AbstractC8232w42.f(j8, "EARS resumed broke_ms=", " hold_ms=");
                                                f3.append(max);
                                                interfaceC0543Ff0.l(f3.toString());
                                            }
                                        }
                                    }
                                    if (mo2 instanceof C8730y40) {
                                        return;
                                    }
                                    if (!this.S && this.T < this.R) {
                                        InterfaceC0543Ff0 interfaceC0543Ff02 = this.g;
                                        C8730y40 c8730y40 = (C8730y40) mo2;
                                        long j9 = c8730y40.i;
                                        long j10 = c8730y40.j;
                                        long j11 = c8730y40.h;
                                        StringBuilder f4 = AbstractC8232w42.f(j9, "EARS endpoint silence_ms=", " base=");
                                        f4.append(j10);
                                        f4.append(" speech_ms=");
                                        f4.append(j11);
                                        f4.append(" - heard only while she spoke, no words: not flushed");
                                        interfaceC0543Ff02.l(f4.toString());
                                        return;
                                    }
                                    InterfaceC0543Ff0 interfaceC0543Ff03 = this.g;
                                    C8730y40 c8730y402 = (C8730y40) mo2;
                                    long j12 = c8730y402.i;
                                    long j13 = c8730y402.j;
                                    int C2 = AbstractC8195vw.C(c8730y402.l);
                                    if (C2 == 0) {
                                        str = "complete";
                                    } else if (C2 == 1) {
                                        str = "incomplete";
                                    } else {
                                        if (C2 != 2) {
                                            throw new RuntimeException();
                                        }
                                        str = "neutral";
                                    }
                                    long j14 = c8730y402.k;
                                    long j15 = c8730y402.m;
                                    String str2 = this.k0;
                                    long j16 = c8730y402.h;
                                    StringBuilder f5 = AbstractC8232w42.f(j12, "EARS endpoint silence_ms=", " base=");
                                    f5.append(j13);
                                    f5.append(" hint=");
                                    f5.append(str);
                                    YK1.f(f5, " limit_ms=", j14, " model_ms=");
                                    f5.append(j15);
                                    f5.append(" ");
                                    f5.append(str2);
                                    f5.append(" speech_ms=");
                                    f5.append(j16);
                                    interfaceC0543Ff03.l(f5.toString());
                                    this.m0 = longValue;
                                    this.n0 = c8730y402.i;
                                    this.U = longValue;
                                    boolean flush = interfaceC8166vo2.flush();
                                    this.g.l("EARS flush sent=" + flush);
                                    if (flush) {
                                        this.q.a();
                                    }
                                    if (flush) {
                                        return;
                                    }
                                    this.U = 0L;
                                    this.V = true;
                                    return;
                                }
                            }
                        }
                    } else if (z5) {
                        c8980z40.d = j4;
                    } else {
                        c8980z40.b = 3;
                    }
                    mo2 = C8230w40.h;
                    if (this.s != null) {
                    }
                    if (mo2 instanceof C8480x40) {
                    }
                    if (mo2 instanceof C8730y40) {
                    }
                } else {
                    if (z5) {
                        c8980z40.b = 2;
                        c8980z40.c = j4 - BU2.f(f2, 0L);
                        c8980z40.d = j4;
                        mo2 = C8480x40.h;
                        if (this.s != null) {
                        }
                        if (mo2 instanceof C8480x40) {
                        }
                        if (mo2 instanceof C8730y40) {
                        }
                    }
                    mo2 = C8230w40.h;
                    if (this.s != null) {
                    }
                    if (mo2 instanceof C8480x40) {
                    }
                    if (mo2 instanceof C8730y40) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x005f, code lost:
    
        if (r9 >= r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
    
        if (r14.equals(r19.Z) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        r19.Z = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r19.a0 = 0;
        r0.w(r19.Y, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(long j) {
        int i;
        C2258Vs0 c2258Vs0 = this.s;
        if (c2258Vs0 == null || !q() || ((Boolean) this.c.a()).booleanValue()) {
            return;
        }
        C8980z40 c8980z40 = this.N;
        synchronized (c8980z40) {
            i = c8980z40.b;
        }
        if (i == 2) {
            return;
        }
        synchronized (this.I) {
            long j2 = this.P;
            String sb = this.I.toString();
            String str = this.W;
            long j3 = this.X;
            long j4 = this.J;
            String str2 = null;
            if (j2 > 0 && j - j2 >= 250) {
                if (!AbstractC2396Xa2.p(str)) {
                    if (j3 >= j2) {
                        if (AbstractC2396Xa2.p(sb)) {
                            sb = str;
                        } else if (!AbstractC2396Xa2.p(str)) {
                            sb = sb + " " + str;
                        }
                        String obj = AbstractC1564Pa2.s0(sb).toString();
                        if (obj.length() != 0) {
                            str2 = obj;
                        }
                    }
                } else if (!AbstractC2396Xa2.p(sb)) {
                }
            }
        }
    }

    public final void w() {
        C6417oo2 c6417oo2 = (C6417oo2) SK.N(this.C, this.i);
        if (c6417oo2 == null) {
            r("no transcriber left");
            return;
        }
        this.F = ((Number) this.h.a()).longValue();
        this.G = 0;
        this.V = false;
        InterfaceC8166vo2 interfaceC8166vo2 = (InterfaceC8166vo2) c6417oo2.d.l(this.d0);
        interfaceC8166vo2.c();
        this.A = interfaceC8166vo2;
    }

    public final void x() {
        boolean z;
        C2258Vs0 c2258Vs0;
        synchronized (this.I) {
            z = this.Z.length() > 0;
            this.Z = "";
        }
        this.a0 = 0L;
        if (!z || (c2258Vs0 = this.s) == null) {
            return;
        }
        c2258Vs0.B("resumed");
    }
}
