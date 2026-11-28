package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: y7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8741y7 implements InterfaceC3945ew2 {
    public final List A;
    public volatile boolean A0;
    public final AS B;
    public volatile String B0;
    public final Object C;
    public volatile boolean C0;
    public final C8991z7 D;
    public volatile InterfaceC0439Ef0 D0;
    public final C6484p5 E;
    public volatile long E0;
    public final String F;
    public C6738q6 F0;
    public final ArrayDeque G;
    public volatile C6238o6 G0;
    public final ArrayDeque H;
    public final C1219Ls1 I;
    public C1727Qp1 J;
    public volatile long K;
    public volatile long L;
    public final C6527pF2 M;
    public volatile long N;
    public int O;
    public boolean P;
    public long Q;
    public final C2548Ym2 R;
    public final LinkedHashSet S;
    public final AtomicBoolean T;
    public volatile String U;
    public final LinkedHashSet V;
    public final Set W;
    public volatile C8237w6 X;
    public C5738m6 Y;
    public int Z;
    public final C0070Ar a;
    public int a0;
    public final W7 b;
    public final ArrayDeque b0;
    public final InterfaceC0439Ef0 c;
    public final StringBuilder c0;
    public final InterfaceC0439Ef0 d;
    public final C4181ft d0;
    public final WW e;
    public final ConcurrentHashMap e0;
    public final List f;
    public final ConcurrentHashMap f0;
    public final List g;
    public final Set g0;
    public final InterfaceC0543Ff0 h;
    public boolean h0;
    public final String i;
    public volatile boolean i0;
    public final InterfaceC0543Ff0 j;
    public volatile boolean j0;
    public final InterfaceC3694dw2 k;
    public volatile String k0;
    public final InterfaceC1063Kf0 l;
    public volatile C6527pF2 l0;
    public final boolean m;
    public volatile boolean m0;
    public final C6767qD0 n;
    public int n0;
    public final boolean o;
    public final ArrayList o0;
    public final InterfaceC0543Ff0 p;
    public C6488p6 p0;
    public final InterfaceC0959Jf0 q;
    public volatile String q0;
    public final InterfaceC0543Ff0 r;
    public volatile byte[] r0;
    public final long s;
    public volatile long s0;
    public final InterfaceC0439Ef0 t;
    public volatile boolean t0;
    public final InterfaceC0439Ef0 u;
    public volatile String u0;
    public final InterfaceC0959Jf0 v;
    public int v0;
    public final boolean w;
    public int w0;
    public final InterfaceC0439Ef0 x;
    public boolean x0;
    public final boolean y;
    public final ArrayList y0;
    public final XO z;
    public final C6957qy2 z0;

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, qy2] */
    public C8741y7(C0070Ar c0070Ar, W7 w7, C3478d41 c3478d41, C6468p1 c6468p1, JSONArray jSONArray, WW ww, ArrayList arrayList, ArrayList arrayList2, C4230g41 c4230g41, String str, C4230g41 c4230g412, C8731y41 c8731y41, C8231w41 c8231w41, C3728e41 c3728e41, boolean z, C6527pF2 c6527pF2, boolean z2, C6767qD0 c6767qD0, boolean z3, C4230g41 c4230g413, C4481h41 c4481h41, C6484p5 c6484p5, C3979f41 c3979f41, C7231s41 c7231s41, boolean z4, boolean z5, XO xo, List list) {
        List m0;
        P31 p31 = P31.U;
        C7294sK0 c7294sK0 = C7294sK0.l0;
        C7711u c7711u = C7711u.V;
        this.a = c0070Ar;
        this.b = w7;
        this.c = c3478d41;
        this.d = c6468p1;
        this.e = ww;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = c4230g41;
        this.i = str;
        this.j = c4230g412;
        this.k = c8731y41;
        this.l = c3728e41;
        this.m = z2;
        this.n = c6767qD0;
        this.o = z3;
        this.p = c4230g413;
        this.q = c4481h41;
        this.r = p31;
        this.s = 5000L;
        this.t = c7294sK0;
        this.u = c3979f41;
        this.v = c7231s41;
        this.w = z4;
        this.x = c7711u;
        this.y = z5;
        this.z = xo;
        this.A = list;
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.B = a;
        this.C = new Object();
        boolean z6 = false;
        C8991z7 c8991z7 = new C8991z7(new C4526hF2(w7), 0, 0, 14);
        this.D = c8991z7;
        C6484p5 c6484p52 = (c6484p5 == null || !w7.f) ? null : c6484p5;
        this.E = c6484p52;
        this.F = c6484p52 != null ? w7.b("attendSilent") : "";
        this.G = new ArrayDeque();
        if ((c6484p52 != null ? (Z2) c6484p52.d : null) != null) {
            c8991z7.g = new C5488l6(this, 0);
        }
        this.H = new ArrayDeque();
        this.I = new C1219Ls1(1);
        this.M = new C6527pF2(17);
        C2548Ym2 c2548Ym2 = new C2548Ym2(jSONArray, new C5488l6(this, 4));
        c2548Ym2.a(arrayList, true);
        synchronized (c2548Ym2) {
            int c = 120 - c2548Ym2.c();
            m0 = c <= 0 ? H30.N : SK.m0(c, c2548Ym2.b(arrayList2));
        }
        c2548Ym2.a(SK.m0(15, m0), false);
        synchronized (c2548Ym2) {
            if (!c2548Ym2.k) {
                c2548Ym2.k = true;
            }
        }
        this.R = c2548Ym2;
        this.S = new LinkedHashSet();
        this.T = new AtomicBoolean(false);
        this.V = new LinkedHashSet();
        this.W = Collections.newSetFromMap(new ConcurrentHashMap());
        this.Z = -1;
        this.b0 = new ArrayDeque();
        this.c0 = new StringBuilder();
        this.d0 = AbstractC5607lZ2.a(-1, 0, 6);
        this.e0 = new ConcurrentHashMap();
        this.f0 = new ConcurrentHashMap();
        this.g0 = Collections.newSetFromMap(new ConcurrentHashMap());
        Boolean bool = c0070Ar.k;
        this.i0 = bool != null ? bool.booleanValue() : z;
        this.k0 = "";
        this.l0 = c6527pF2;
        if (c6527pF2 != null && w7.d) {
            z6 = true;
        }
        this.m0 = z6;
        this.o0 = new ArrayList();
        this.q0 = "";
        this.y0 = new ArrayList();
        Object j = c8231w41.j(a, new C5488l6(this, 1));
        ?? obj = new Object();
        obj.a = j;
        obj.c = Boolean.valueOf(((C6707py2) j).f).booleanValue();
        this.z0 = obj;
        this.A0 = ((C6707py2) obj.a).h;
        this.B0 = i0().a;
        AbstractC1775Rb1.a.c = q0();
    }

    public static final void B(C8741y7 c8741y7, String str, String str2, int i) {
        c8741y7.getClass();
        String a = AbstractC2272Vv2.a(str);
        if (a == null) {
            return;
        }
        c8741y7.r.l(AbstractC5894mj.m(AbstractC8195vw.o("AGENTIC image swallowed silently (marker=", a, " model=", str2, " round="), i, "): the request was accepted and the reply quotes the provider's placeholder; vision off"));
        c8741y7.f0();
    }

    public static final void C(C8741y7 c8741y7, XO xo, String str) {
        Boolean bool;
        if (c8741y7.t0) {
            return;
        }
        try {
            synchronized (xo) {
                bool = xo.l(str);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            c8741y7.r.l("AGENTIC plan sight failed: ".concat(e2.getClass().getSimpleName()));
            bool = null;
        }
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (AbstractC2396Xa2.p(str)) {
                str = xo.h();
            }
            if (c8741y7.t0 || booleanValue == c8741y7.i0) {
                return;
            }
            if (booleanValue && c8741y7.j0) {
                YK1.e("AGENTIC plan sight model=", str, " sees=true - kept off: a picture was refused in this session", c8741y7.r);
                return;
            }
            c8741y7.r.l("AGENTIC plan sight model=" + str + " sees=" + booleanValue + " - taken on");
            c8741y7.H0(c8741y7.l0, booleanValue);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
    
        r0.Q = r11;
        r0.R = r2;
        r0.U = 1;
        r12 = r11.o0(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        if (r12 != r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0083 -> B:13:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object D(C8741y7 c8741y7, CS cs) {
        U6 u6;
        int i;
        CancellationException e;
        C6488p6 c6488p6;
        c8741y7.getClass();
        if (cs instanceof U6) {
            u6 = (U6) cs;
            int i2 = u6.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u6.U = i2 - Integer.MIN_VALUE;
                Object obj = u6.S;
                Object obj2 = EnumC7579tT.N;
                i = u6.U;
                if (i != 0) {
                    LX2.c(obj);
                    while (true) {
                        synchronized (c8741y7.C) {
                        }
                        YK1.e("AGENTIC eyes: a ", IB0.c(c6488p6.c), " picture waited too long to be looked at - dropped unseen", c8741y7.r);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C6488p6 c6488p62 = u6.R;
                    C8741y7 c8741y72 = u6.Q;
                    try {
                        LX2.c(obj);
                        c6488p6 = c6488p62;
                        c8741y7 = c8741y72;
                    } catch (CancellationException e2) {
                        e = e2;
                        synchronized (c8741y72.C) {
                            if (c8741y72.m0) {
                                c8741y72.o0.add(0, c6488p62);
                            }
                        }
                        throw e;
                    }
                    try {
                        String str = (String) obj;
                        synchronized (c8741y7.C) {
                            c8741y7.D.m(str, null);
                        }
                        while (true) {
                            synchronized (c8741y7.C) {
                                c6488p6 = c8741y7.o0.isEmpty() ? null : (C6488p6) c8741y7.o0.remove(0);
                            }
                            if (c6488p6 == null) {
                                return C0589Fq2.a;
                            }
                            if (System.currentTimeMillis() - c6488p6.d <= 60000) {
                                break;
                            }
                            YK1.e("AGENTIC eyes: a ", IB0.c(c6488p6.c), " picture waited too long to be looked at - dropped unseen", c8741y7.r);
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        C6488p6 c6488p63 = c6488p6;
                        c8741y72 = c8741y7;
                        c6488p62 = c6488p63;
                        synchronized (c8741y72.C) {
                        }
                    }
                }
            }
        }
        u6 = new U6(c8741y7, cs);
        Object obj3 = u6.S;
        Object obj22 = EnumC7579tT.N;
        i = u6.U;
        if (i != 0) {
        }
    }

    public static void D0(C8237w6 c8237w6, String str) {
        C4526hF2 c4526hF2 = c8237w6.E;
        synchronized (c4526hF2) {
            if (str.length() == 0) {
                str = "";
            } else if (((StringBuilder) c4526hF2.O).length() != 0 || AbstractC1564Pa2.K(str, '[', 0, false, 6) >= 0) {
                ((StringBuilder) c4526hF2.O).append(str);
                str = c4526hF2.q(false);
            } else {
                c4526hF2.Q = Character.valueOf(AbstractC1564Pa2.N(str));
            }
        }
        if (str.length() == 0) {
            return;
        }
        String a = c8237w6.D.a(str);
        if (a.length() == 0) {
            return;
        }
        C6144nj c6144nj = c8237w6.B;
        if (c6144nj != null) {
            a = c6144nj.a(a);
        }
        if (a.length() > 0) {
            c8237w6.d.c(a);
        }
    }

    public static final C0311Cz0 E(C8741y7 c8741y7, C8237w6 c8237w6, int i) {
        boolean z;
        int i2 = 0;
        if (c8741y7.n == null) {
            Set set = C0885Im2.a;
            String str = c8237w6.q;
            if (!C0885Im2.b(str, C0885Im2.d(str))) {
                z = true;
                return new C0311Cz0(new C6738q6(z), new V6(c8741y7, i, i2));
            }
        }
        z = false;
        return new C0311Cz0(new C6738q6(z), new V6(c8741y7, i, i2));
    }

    public static void E0(C8237w6 c8237w6) {
        String q;
        C4526hF2 c4526hF2 = c8237w6.E;
        synchronized (c4526hF2) {
            try {
                q = ((StringBuilder) c4526hF2.O).length() == 0 ? "" : c4526hF2.q(true);
            } finally {
            }
        }
        String a = q.length() == 0 ? "" : c8237w6.D.a(q);
        C6144nj c6144nj = c8237w6.D;
        c6144nj.getClass();
        C6534pH1 c6534pH1 = TG0.a;
        StringBuilder sb = c6144nj.b;
        String a2 = TG0.a(sb.toString());
        sb.setLength(0);
        c6144nj.c = false;
        String concat = a.concat(a2);
        if (concat.length() == 0) {
            concat = "";
        } else {
            C6144nj c6144nj2 = c8237w6.B;
            if (c6144nj2 != null) {
                concat = c6144nj2.a(concat);
            }
        }
        C6144nj c6144nj3 = c8237w6.B;
        String b = c6144nj3 != null ? c6144nj3.b() : null;
        if (b == null) {
            b = "";
        }
        String concat2 = concat.concat(b);
        if (concat2.length() > 0) {
            c8237w6.d.c(concat2);
        }
    }

    public static final void F(C8741y7 c8741y7, C8237w6 c8237w6, String str, String str2) {
        boolean j;
        c8741y7.getClass();
        c8237w6.t.setLength(0);
        synchronized (c8741y7.C) {
            try {
                Object obj = c8237w6.f;
                j = obj != null ? c8741y7.D.j((JSONObject) obj) : false;
                c8741y7.U(str, c8237w6.q);
                if (str.equals("attendAside")) {
                    c8741y7.P = true;
                    c8741y7.Q = System.currentTimeMillis();
                } else if (c8237w6.j > 0) {
                    c8741y7.O--;
                    c8741y7.P = c8237w6.k;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
        StringBuilder q = AbstractC5894mj.q("ATTEND ", c8237w6.q.length(), str.equals("attendAside") ? "silent by=llm" : "overheard", " chars=", " via=");
        q.append(str2);
        q.append(" taken_back=");
        q.append(j);
        interfaceC0543Ff0.l(q.toString());
    }

    public static final void G(C8741y7 c8741y7, XO xo, String str) {
        c8741y7.getClass();
        if (AbstractC2396Xa2.p(str) || str.equalsIgnoreCase(c8741y7.k0)) {
            return;
        }
        c8741y7.k0 = str;
        if (!AbstractC2396Xa2.p(str) && !str.equals(xo.h())) {
            try {
                ((InterfaceC0543Ff0) xo.e).l(str);
            } catch (Throwable unused) {
            }
        }
        KX2.d(c8741y7.B, null, 0, new W6(c8741y7, xo, str, null), 3);
    }

    public static final void H(C8741y7 c8741y7, byte[] bArr) {
        C8237w6 c8237w6;
        boolean z;
        if (c8741y7.t0) {
            return;
        }
        C6238o6 c6238o6 = c8741y7.G0;
        if (c6238o6 != null) {
            C5260kB1 c5260kB1 = c6238o6.a;
            synchronized (c5260kB1) {
                if (c5260kB1.c == 4) {
                    c5260kB1.d++;
                    C5260kB1 c5260kB12 = c6238o6.a;
                    synchronized (c5260kB12) {
                        z = c5260kB12.d == 1;
                    }
                    if (z) {
                        c6238o6.b.a();
                        return;
                    }
                    return;
                }
                c5260kB1.c = 3;
            }
        }
        C1219Ls1 c1219Ls1 = c8741y7.I;
        int length = bArr.length;
        long longValue = ((Number) c8741y7.x.a()).longValue();
        synchronized (c1219Ls1) {
            if (length > 0) {
                try {
                    long j = (length * 1000000) / 48000;
                    long max = Math.max(c1219Ls1.O, (longValue + 150) * 1000);
                    c1219Ls1.O = max + j;
                    C6792qJ1 c6792qJ1 = (C6792qJ1) SK.T((ArrayList) c1219Ls1.R);
                    if (c6792qJ1 != null) {
                        if (!(!c6792qJ1.d)) {
                            c6792qJ1 = null;
                        }
                        if (c6792qJ1 != null) {
                            long[] jArr = (long[]) SK.T(c6792qJ1.b);
                            if (jArr == null || jArr[1] != max) {
                                c6792qJ1.b.add(new long[]{max, c1219Ls1.O});
                            } else {
                                jArr[1] = c1219Ls1.O;
                            }
                            c6792qJ1.c += j;
                        }
                    }
                } finally {
                }
            }
        }
        synchronized (c8741y7.C) {
            c8237w6 = c8741y7.X;
        }
        if (c8237w6 != null && !c8237w6.u) {
            c8237w6.u = true;
            long currentTimeMillis = System.currentTimeMillis();
            c8741y7.r.l("AGENTIC first-audio ms=" + (currentTimeMillis - c8237w6.b));
            if (c8237w6.x > 0) {
                long j2 = c8237w6.v > 0 ? c8237w6.v : 0L;
                InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                long j3 = currentTimeMillis - c8237w6.x;
                long j4 = c8237w6.b - c8237w6.x;
                long j5 = j2 > 0 ? j2 - c8237w6.b : -1L;
                long j6 = j2 > 0 ? currentTimeMillis - j2 : -1L;
                boolean z2 = c8237w6.y;
                StringBuilder f = AbstractC8232w42.f(j3, "AGENTIC lag from_last_word_ms=", " ears_ms=");
                f.append(j4);
                YK1.f(f, " brain_ms=", j5, " voice_ms=");
                f.append(j6);
                f.append(" spec=");
                f.append(z2);
                interfaceC0543Ff0.l(f.toString());
            }
            if (c8237w6.w > 0) {
                long j7 = currentTimeMillis - c8237w6.w;
                long j8 = c8237w6.v > 0 ? currentTimeMillis - c8237w6.v : -1L;
                InterfaceC0543Ff0 interfaceC0543Ff02 = c8741y7.r;
                StringBuilder n = AbstractC8195vw.n("AGENTIC voice-lag voice=", c8741y7.B0, " tts_ms=", j7);
                n.append(" from_text_ms=");
                n.append(j8);
                interfaceC0543Ff02.l(n.toString());
                try {
                    c8741y7.l.i(c8741y7.B0, Long.valueOf(j7), Long.valueOf(j8));
                } catch (Throwable unused) {
                }
            }
        }
        c8741y7.k.c(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dc, code lost:
    
        if (r1 < 3) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum I(C8741y7 c8741y7, C8237w6 c8237w6, int i, CS cs) {
        X6 x6;
        int i2;
        C6484p5 c6484p5;
        Object rk1;
        EnumC1385Ni enumC1385Ni;
        Object x;
        boolean z;
        EnumC1281Mi enumC1281Mi;
        EnumC1281Mi enumC1281Mi2;
        c8741y7.getClass();
        if (cs instanceof X6) {
            x6 = (X6) cs;
            int i3 = x6.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x6.W = i3 - Integer.MIN_VALUE;
                Object obj = x6.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = x6.W;
                EnumC1385Ni enumC1385Ni2 = EnumC1385Ni.R;
                if (i2 != 0) {
                    LX2.c(obj);
                    c6484p5 = c8741y7.E;
                    if (c6484p5 != null && c8237w6.g) {
                        C8487x6 c8487x6 = c8237w6.h;
                        NL nl = c8487x6 != null ? c8487x6.d : null;
                        try {
                            C2172Uw2 c2172Uw2 = C2172Uw2.a;
                            rk1 = Boolean.valueOf(C2172Uw2.z() && C2172Uw2.t());
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object obj2 = Boolean.TRUE;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        if (!((Boolean) rk1).booleanValue()) {
                            enumC1385Ni = enumC1385Ni2;
                        } else if (nl == null || !nl.d0()) {
                            enumC1385Ni = EnumC1385Ni.Q;
                        } else {
                            x6.Q = c8741y7;
                            x6.R = c8237w6;
                            x6.S = c6484p5;
                            x6.T = i;
                            x6.W = 1;
                            x = nl.x(x6);
                            if (x == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        Set set = AbstractC1489Oi.a;
                        boolean a = AbstractC1489Oi.a(c8237w6.q, (List) c6484p5.b);
                        int i4 = c8237w6.j;
                        boolean z2 = c8237w6.k;
                        z = c8237w6.n != null;
                        boolean z3 = c8237w6.l;
                        boolean z4 = c8237w6.m;
                        if (!z) {
                            if (a) {
                                enumC1281Mi = EnumC1281Mi.NAMED;
                            } else if (enumC1385Ni != EnumC1385Ni.O && enumC1385Ni != EnumC1385Ni.P) {
                                enumC1281Mi = EnumC1281Mi.SESSION_START;
                                if (enumC1385Ni == enumC1385Ni2) {
                                    if (!z4) {
                                        if (1 <= i4) {
                                        }
                                    }
                                } else if (z3) {
                                    enumC1281Mi = EnumC1281Mi.MODEL;
                                } else if (!z4) {
                                    if (1 > i4 || i4 >= 3) {
                                        if (z2) {
                                            enumC1281Mi = EnumC1281Mi.REPEAT;
                                        }
                                    }
                                }
                                if (enumC1281Mi2 != null) {
                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                                    String str = enumC1281Mi2.N;
                                    int length = c8237w6.q.length();
                                    int i5 = c8237w6.j;
                                    String lowerCase = enumC1385Ni.name().toLowerCase(Locale.ROOT);
                                    boolean z5 = c8237w6.k;
                                    StringBuilder q = AbstractC5894mj.q("ATTEND silent overruled why=", length, str, " chars=", " line=");
                                    AbstractC8195vw.t(i5, " who=", lowerCase, " silent_before=", q);
                                    q.append(z5);
                                    q.append(" round=");
                                    q.append(i);
                                    q.append(" - asked again");
                                    interfaceC0543Ff0.l(q.toString());
                                    return enumC1281Mi2;
                                }
                            }
                            enumC1281Mi2 = enumC1281Mi;
                            if (enumC1281Mi2 != null) {
                            }
                        }
                        enumC1281Mi2 = null;
                        if (enumC1281Mi2 != null) {
                        }
                    }
                    return null;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = x6.T;
                C6484p5 c6484p52 = x6.S;
                c8237w6 = x6.R;
                C8741y7 c8741y72 = x6.Q;
                LX2.c(obj);
                c6484p5 = c6484p52;
                c8741y7 = c8741y72;
                x = obj;
                enumC1385Ni = (EnumC1385Ni) x;
                Set set2 = AbstractC1489Oi.a;
                boolean a2 = AbstractC1489Oi.a(c8237w6.q, (List) c6484p5.b);
                int i42 = c8237w6.j;
                boolean z22 = c8237w6.k;
                if (c8237w6.n != null) {
                }
                boolean z32 = c8237w6.l;
                boolean z42 = c8237w6.m;
                if (!z) {
                }
                enumC1281Mi2 = null;
                if (enumC1281Mi2 != null) {
                }
                return null;
            }
        }
        x6 = new X6(c8741y7, cs);
        Object obj3 = x6.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = x6.W;
        EnumC1385Ni enumC1385Ni22 = EnumC1385Ni.R;
        if (i2 != 0) {
        }
        enumC1385Ni = (EnumC1385Ni) x;
        Set set22 = AbstractC1489Oi.a;
        boolean a22 = AbstractC1489Oi.a(c8237w6.q, (List) c6484p5.b);
        int i422 = c8237w6.j;
        boolean z222 = c8237w6.k;
        if (c8237w6.n != null) {
        }
        boolean z322 = c8237w6.l;
        boolean z422 = c8237w6.m;
        if (!z) {
        }
        enumC1281Mi2 = null;
        if (enumC1281Mi2 != null) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (r7.c() == true) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        r2.h = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0091 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:10:0x0024, B:15:0x0034, B:17:0x004c, B:18:0x0053, B:20:0x0060, B:21:0x0063, B:23:0x006a, B:27:0x0073, B:28:0x0079, B:30:0x0080, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:38:0x00aa, B:40:0x00ae, B:41:0x00b2, B:42:0x00bd, B:44:0x00c3, B:47:0x00d0, B:52:0x00d4, B:100:0x0087, B:101:0x008b, B:103:0x0091), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:10:0x0024, B:15:0x0034, B:17:0x004c, B:18:0x0053, B:20:0x0060, B:21:0x0063, B:23:0x006a, B:27:0x0073, B:28:0x0079, B:30:0x0080, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:38:0x00aa, B:40:0x00ae, B:41:0x00b2, B:42:0x00bd, B:44:0x00c3, B:47:0x00d0, B:52:0x00d4, B:100:0x0087, B:101:0x008b, B:103:0x0091), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:10:0x0024, B:15:0x0034, B:17:0x004c, B:18:0x0053, B:20:0x0060, B:21:0x0063, B:23:0x006a, B:27:0x0073, B:28:0x0079, B:30:0x0080, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:38:0x00aa, B:40:0x00ae, B:41:0x00b2, B:42:0x00bd, B:44:0x00c3, B:47:0x00d0, B:52:0x00d4, B:100:0x0087, B:101:0x008b, B:103:0x0091), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0009, B:5:0x0012, B:7:0x0018, B:10:0x0024, B:15:0x0034, B:17:0x004c, B:18:0x0053, B:20:0x0060, B:21:0x0063, B:23:0x006a, B:27:0x0073, B:28:0x0079, B:30:0x0080, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:38:0x00aa, B:40:0x00ae, B:41:0x00b2, B:42:0x00bd, B:44:0x00c3, B:47:0x00d0, B:52:0x00d4, B:100:0x0087, B:101:0x008b, B:103:0x0091), top: B:3:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String J(C8741y7 c8741y7, C8237w6 c8237w6, int i, String str) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        String R;
        C8741y7 c8741y72;
        boolean z;
        String str2;
        String str3;
        C5260kB1 c5260kB1;
        String v0 = c8741y7.v0(c8237w6);
        C7987v6 c7987v6 = c8237w6.a;
        synchronized (c7987v6) {
            try {
                Iterator it3 = c7987v6.b.iterator();
                i2 = 0;
                i3 = 0;
                while (it3.hasNext()) {
                    C7487t6 c7487t6 = (C7487t6) it3.next();
                    if (c7487t6.b == c7987v6.e) {
                        i2 += c7487t6.a.length();
                        i3++;
                        it3.remove();
                    }
                }
                String obj = AbstractC1564Pa2.s0(((StringBuilder) c7987v6.a.d).toString()).toString();
                if (obj.length() > 0) {
                    i2 += obj.length();
                    i3++;
                }
                ((StringBuilder) c7987v6.a.d).setLength(0);
                C1476Oe2 c1476Oe2 = c7987v6.k;
                if (c1476Oe2 != null) {
                    c1476Oe2.k();
                }
                c7987v6.k = null;
                C5260kB1 c5260kB12 = c7987v6.f;
                if (c5260kB12 != null) {
                    C5260kB1 c5260kB13 = c5260kB12.b == c7987v6.e ? c5260kB12 : null;
                    if (c5260kB13 != null) {
                        i4 = c5260kB13.a();
                        arrayList = c7987v6.g;
                        if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((C5260kB1) it.next()).c()) {
                                    break;
                                }
                            }
                        }
                        c5260kB1 = c7987v6.f;
                        if (c5260kB1 != null) {
                        }
                        if (!c7987v6.h) {
                            c7987v6.a.c = true;
                        }
                        ArrayList arrayList2 = c7987v6.g;
                        ArrayList arrayList3 = new ArrayList();
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (((C5260kB1) next).c()) {
                                arrayList3.add(next);
                            }
                        }
                        R = SK.R(arrayList3, " ", null, null, G1.Z, 30);
                    }
                }
                i4 = 0;
                arrayList = c7987v6.g;
                if (arrayList instanceof Collection) {
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                c5260kB1 = c7987v6.f;
                if (c5260kB1 != null) {
                }
                if (!c7987v6.h) {
                }
                ArrayList arrayList22 = c7987v6.g;
                ArrayList arrayList32 = new ArrayList();
                it2 = arrayList22.iterator();
                while (it2.hasNext()) {
                }
                R = SK.R(arrayList32, " ", null, null, G1.Z, 30);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i4 == 2) {
            c8237w6.c.a();
        }
        if (i4 == 2 || i4 == 1) {
            c8741y72 = c8741y7;
            z = true;
        } else {
            c8741y72 = c8741y7;
            z = false;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y72.r;
        int length = AbstractC1564Pa2.s0(v0).toString().length();
        int length2 = v0.length();
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (i5 < length2) {
            char charAt = v0.charAt(i5);
            boolean z3 = Character.isLetterOrDigit(charAt) || Character.getType(charAt) == 6 || Character.getType(charAt) == 8;
            if (z3 && !z2) {
                i6++;
            }
            i5++;
            z2 = z3;
        }
        if (i4 != 0) {
            if (i4 == 1) {
                str3 = "BEFORE_VOICE";
            } else if (i4 == 2) {
                str3 = "IN_VOICE";
            } else if (i4 == 3) {
                str3 = "SOUNDING";
            } else {
                if (i4 != 4) {
                    throw null;
                }
                str3 = "ALREADY";
            }
            str2 = str3.toLowerCase(Locale.ROOT);
        } else {
            str2 = "none";
        }
        int length3 = R.length();
        StringBuilder p = AbstractC5894mj.p(length, i6, "AGENTIC pre-tool text dropped chars=", " words=", " waiting=");
        AbstractC8195vw.x(p, i2, " waiting_pieces=", i3, " cancelled_in_flight=");
        p.append(z);
        p.append(" in_flight=");
        p.append(str2);
        p.append(" heard_chars=");
        AbstractC8195vw.t(length3, " at=", str, " round=", p);
        p.append(i);
        interfaceC0543Ff0.l(p.toString());
        return R;
    }

    public static final void K(C8741y7 c8741y7, C8237w6 c8237w6, int i, boolean z) {
        c8741y7.getClass();
        C5009jB1 c5009jB1 = c8237w6.G;
        synchronized (c5009jB1) {
            if (c5009jB1.c) {
                return;
            }
            if (c5009jB1.a && z && Boolean.valueOf(L(c8741y7, c8237w6, i, "end")).booleanValue()) {
                c5009jB1.c = true;
                c5009jB1.d.setLength(0);
                c5009jB1.e = J(c8741y7, c8237w6, i, "end");
            } else {
                c5009jB1.b = false;
                if (c5009jB1.d.length() > 0) {
                    String sb = c5009jB1.d.toString();
                    c5009jB1.d.setLength(0);
                    if (!c8237w6.s) {
                        c8237w6.a.c(sb);
                    }
                }
            }
        }
    }

    public static final boolean L(C8741y7 c8741y7, C8237w6 c8237w6, int i, String str) {
        char c;
        String v0 = c8741y7.v0(c8237w6);
        int i2 = 0;
        while (true) {
            if (i2 >= v0.length()) {
                c = 2;
                break;
            }
            if (Character.isLetterOrDigit(v0.charAt(i2))) {
                String obj = AbstractC1564Pa2.s0(v0).toString();
                if (obj.length() <= 60) {
                    int length = obj.length();
                    int i3 = 0;
                    int i4 = 0;
                    boolean z = false;
                    while (i3 < length) {
                        char charAt = obj.charAt(i3);
                        boolean z2 = Character.isLetterOrDigit(charAt) || Character.getType(charAt) == 6 || Character.getType(charAt) == 8;
                        if (z2 && !z) {
                            i4++;
                        }
                        i3++;
                        z = z2;
                    }
                    if (i4 <= 8) {
                        c = 3;
                    }
                }
                c = 4;
            } else {
                i2++;
            }
        }
        if (c == 3 && str.equals("end")) {
            int length2 = AbstractC1564Pa2.s0(v0).toString().length();
            int length3 = v0.length();
            int i5 = 0;
            int i6 = 0;
            boolean z3 = false;
            while (i5 < length3) {
                char charAt2 = v0.charAt(i5);
                boolean z4 = Character.isLetterOrDigit(charAt2) || Character.getType(charAt2) == 6 || Character.getType(charAt2) == 8;
                if (z4 && !z3) {
                    i6++;
                }
                i5++;
                z3 = z4;
            }
            StringBuilder p = AbstractC5894mj.p(length2, i6, "AGENTIC pre-tool text kept why=work_line chars=", " words=", " at=");
            p.append(str);
            p.append(" round=");
            p.append(i);
            c8741y7.r.l(p.toString());
        }
        return c == 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0239 -> B:11:0x023e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x025e -> B:12:0x0245). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object M(C8741y7 c8741y7, List list, boolean z, CS cs) {
        C4240g7 c4240g7;
        C8741y7 c8741y72;
        int i;
        Iterator it;
        C4240g7 c4240g72;
        int i2;
        int i3;
        List list2;
        boolean z2;
        List list3;
        ZC zc;
        boolean z3;
        NL nl;
        long j;
        C8741y7 c8741y73;
        EnumC7579tT enumC7579tT;
        int i4;
        Iterator it2;
        int i5;
        JSONObject jSONObject;
        B6 b6;
        B6 b62;
        B6 b63;
        JSONObject jSONObject2;
        boolean z4;
        String K0;
        boolean z5 = true;
        c8741y7.getClass();
        if (cs instanceof C4240g7) {
            c4240g7 = (C4240g7) cs;
            int i6 = c4240g7.d0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c4240g7.d0 = i6 - Integer.MIN_VALUE;
                c8741y72 = c8741y7;
                Object obj = c4240g7.b0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c4240g7.d0;
                if (i != 0) {
                    LX2.c(obj);
                    it = list.iterator();
                    c4240g72 = c4240g7;
                    i2 = 0;
                    i3 = 0;
                    list2 = list;
                    z2 = z;
                    while (it.hasNext()) {
                    }
                    return Boolean.valueOf(i2 == 0 ? z5 : false);
                }
                if (i == 1) {
                    long j2 = c4240g7.a0;
                    i5 = c4240g7.Z;
                    int i7 = c4240g7.Y;
                    int i8 = c4240g7.X;
                    boolean z6 = c4240g7.W;
                    nl = c4240g7.V;
                    JSONObject jSONObject3 = c4240g7.U;
                    ZC zc2 = c4240g7.T;
                    Iterator it3 = c4240g7.S;
                    list3 = c4240g7.R;
                    C8741y7 c8741y74 = c4240g7.Q;
                    LX2.c(obj);
                    jSONObject = jSONObject3;
                    z3 = z6;
                    enumC7579tT = enumC7579tT2;
                    i4 = i7;
                    c8741y73 = c8741y74;
                    it2 = it3;
                    zc = zc2;
                    i2 = i8;
                    j = j2;
                    b6 = (B6) obj;
                    if (b6 instanceof C8987z6) {
                    }
                    b63 = b62;
                    long j3 = r8;
                    boolean z7 = z3;
                    c4240g72 = c4240g7;
                    z2 = z7;
                    Iterator it4 = it2;
                    int i9 = i5;
                    c8741y72 = c8741y73;
                    int i10 = i4;
                    c8741y72.e0.remove(zc.a);
                    c8741y72.W.remove(zc.a);
                    if (b63 instanceof C8987z6) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j4 = c4240g7.a0;
                    i5 = c4240g7.Z;
                    i4 = c4240g7.Y;
                    int i11 = c4240g7.X;
                    z3 = c4240g7.W;
                    JSONObject jSONObject4 = c4240g7.U;
                    zc = c4240g7.T;
                    Iterator it5 = c4240g7.S;
                    List list4 = c4240g7.R;
                    c8741y73 = c4240g7.Q;
                    LX2.c(obj);
                    long j5 = j4;
                    jSONObject = jSONObject4;
                    Object x = obj;
                    i2 = i11;
                    EnumC7579tT enumC7579tT3 = enumC7579tT2;
                    it2 = it5;
                    list3 = list4;
                    b63 = new C8737y6((JSONObject) x);
                    long j32 = j5;
                    boolean z72 = z3;
                    c4240g72 = c4240g7;
                    z2 = z72;
                    Iterator it42 = it2;
                    int i92 = i5;
                    c8741y72 = c8741y73;
                    int i102 = i4;
                    c8741y72.e0.remove(zc.a);
                    c8741y72.W.remove(zc.a);
                    if (b63 instanceof C8987z6) {
                        C8737y6 c8737y6 = b63 instanceof C8737y6 ? (C8737y6) b63 : null;
                        JSONObject jSONObject5 = c8737y6 != null ? c8737y6.a : null;
                        if (jSONObject5 == null) {
                            YK1.e("AGENTIC tool ", zc.b, " gave no result in 180s", c8741y72.r);
                        }
                        if (TX2.b(zc.b, "run_tool")) {
                            String optString = jSONObject.optString("tool");
                            if (AbstractC2396Xa2.p(optString)) {
                                optString = jSONObject.optString("name");
                            }
                            c8741y72.n0("ran", Collections.singletonList(optString));
                        }
                        if (jSONObject5 != null) {
                            c8741y72.s0(zc.b, jSONObject, jSONObject5);
                        }
                        if (jSONObject5 == null || (K0 = jSONObject5.toString()) == null) {
                            K0 = c8741y72.K0(c8741y72.b.b("toolTimeoutNote"));
                        }
                        if (jSONObject5 != null && TX2.b(zc.b, "start_screen_share")) {
                            if (!c8741y72.C0()) {
                                K0 = new JSONObject(K0).put("message", jSONObject5.optString("message") + " " + c8741y72.b.b("blindShareNote")).put("llm_model", c8741y72.p0()).put("llm_can_see_images", false).toString();
                            } else if (jSONObject5.optBoolean("success")) {
                                i2 = 1;
                            }
                        }
                        synchronized (c8741y72.C) {
                            c8741y72.D.k(zc.a, K0);
                        }
                        z5 = true;
                        i3 = i102;
                        enumC7579tT2 = enumC7579tT3;
                        list2 = list3;
                        it = it42;
                        while (it.hasNext()) {
                            int i12 = i3 + 1;
                            ZC zc3 = (ZC) it.next();
                            try {
                            } catch (Exception unused) {
                                jSONObject2 = null;
                            }
                            jSONObject2 = new JSONObject(zc3.c);
                            if (jSONObject2 == null) {
                                c8741y72.r.l(AT0.i("AGENTIC tool ", zc3.b, " arguments were not JSON", (z2 && i3 == TK.l(list2)) ? " (the reply was cut at the output ceiling)" : "", " — not run"));
                                synchronized (c8741y72.C) {
                                    c8741y72.D.k(zc3.a, c8741y72.K0(c8741y72.b.b("badArgsNote")));
                                }
                            } else {
                                String str = zc3.b;
                                c8741y72.getClass();
                                String P0 = P0(str, jSONObject2);
                                if (AbstractC0004Aa1.b.contains(P0)) {
                                    synchronized (c8741y72.C) {
                                        z4 = c8741y72.h0;
                                    }
                                    if (z4) {
                                        YK1.e("AGENTIC tool ", P0, " not started - he said stop while the round ran", c8741y72.r);
                                        synchronized (c8741y72.C) {
                                            C8991z7 c8991z7 = c8741y72.D;
                                            String str2 = zc3.a;
                                            ConcurrentHashMap concurrentHashMap = NT1.a;
                                            c8991z7.k(str2, c8741y72.K0(new JSONObject().put("success", false).put("cancelled", z5).put("message", "Ye tool chalaya hi NAHI gaya: user ne isi beech rokne ko kaha tha, isliye kuch bheja NAHI gaya. Dobara tabhi chalana jab user phir se saaf kahe.").toString()));
                                        }
                                    }
                                }
                                NL a = AbstractC6717q03.a();
                                c8741y72.e0.put(zc3.a, a);
                                c8741y72.W.add(zc3.a);
                                c8741y72.R.e(zc3.b);
                                if (!TX2.b(zc3.b, "run_tool") && !TX2.b(zc3.b, "find_tool")) {
                                    c8741y72.n0("used", Collections.singletonList(zc3.b));
                                }
                                c8741y72.r.l("AGENTIC tool " + zc3.b);
                                long currentTimeMillis = System.currentTimeMillis();
                                c8741y72.k.b(zc3.b, zc3.a, jSONObject2);
                                String str3 = zc3.a;
                                c4240g72.Q = c8741y72;
                                c4240g72.R = list2;
                                c4240g72.S = it;
                                c4240g72.T = zc3;
                                c4240g72.U = jSONObject2;
                                c4240g72.V = a;
                                c4240g72.W = z2;
                                c4240g72.X = i2;
                                c4240g72.Y = i12;
                                c4240g72.Z = i3;
                                c4240g72.a0 = currentTimeMillis;
                                c4240g72.d0 = 1;
                                JSONObject jSONObject6 = jSONObject2;
                                Object W = c8741y72.W(a, currentTimeMillis, str3, c4240g72);
                                enumC7579tT = enumC7579tT2;
                                if (W == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c8741y73 = c8741y72;
                                i5 = i3;
                                j = currentTimeMillis;
                                zc = zc3;
                                jSONObject = jSONObject6;
                                list3 = list2;
                                obj = W;
                                i4 = i12;
                                C4240g7 c4240g73 = c4240g72;
                                z3 = z2;
                                c4240g7 = c4240g73;
                                Iterator it6 = it;
                                nl = a;
                                it2 = it6;
                                b6 = (B6) obj;
                                if (b6 instanceof C8987z6) {
                                    b62 = b6;
                                    enumC7579tT3 = enumC7579tT;
                                    j5 = j;
                                } else {
                                    b62 = b6;
                                    EnumC7579tT enumC7579tT4 = enumC7579tT;
                                    C5004jA0 c5004jA0 = nl;
                                    long j6 = j;
                                    c8741y73.f0.put(zc.a, new C1727Qp1(zc.b, new Long(j)));
                                    if (c8741y73.e0.remove(zc.a) == null) {
                                        c8741y73.f0.remove(zc.a);
                                        c4240g7.Q = c8741y73;
                                        c4240g7.R = list3;
                                        c4240g7.S = it2;
                                        c4240g7.T = zc;
                                        c4240g7.U = jSONObject;
                                        c4240g7.V = null;
                                        c4240g7.W = z3;
                                        c4240g7.X = i2;
                                        c4240g7.Y = i4;
                                        c4240g7.Z = i5;
                                        j5 = j6;
                                        c4240g7.a0 = j5;
                                        c4240g7.d0 = 2;
                                        x = c5004jA0.x(c4240g7);
                                        enumC7579tT3 = enumC7579tT4;
                                        if (x == enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        b63 = new C8737y6((JSONObject) x);
                                        long j322 = j5;
                                        boolean z722 = z3;
                                        c4240g72 = c4240g7;
                                        z2 = z722;
                                        Iterator it422 = it2;
                                        int i922 = i5;
                                        c8741y72 = c8741y73;
                                        int i1022 = i4;
                                        c8741y72.e0.remove(zc.a);
                                        c8741y72.W.remove(zc.a);
                                        if (b63 instanceof C8987z6) {
                                            long currentTimeMillis2 = System.currentTimeMillis() - j322;
                                            int size = (list3.size() - i922) - 1;
                                            boolean contains = c8741y72.g0.contains(zc.a);
                                            InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y72.r;
                                            String str4 = zc.b;
                                            String str5 = contains ? ", stop asked - it stops before Send or reports it went" : "";
                                            StringBuilder n = AbstractC8195vw.n("AGENTIC tool ", str4, " still running after ", currentTimeMillis2);
                                            n.append(" ms - user spoke, answering him first (tool not cancelled, ");
                                            n.append(size);
                                            n.append(" later call(s) of the round not run");
                                            n.append(str5);
                                            n.append(")");
                                            interfaceC0543Ff0.l(n.toString());
                                            synchronized (c8741y72.C) {
                                                c8741y72.D.k(zc.a, c8741y72.K0(BP2.h(c8741y72.b, zc.b, currentTimeMillis2, contains)));
                                                Iterator it7 = SK.F(list3, i922 + 1).iterator();
                                                while (it7.hasNext()) {
                                                    c8741y72.D.k(((ZC) it7.next()).a, c8741y72.K0(c8741y72.b.b("toolNotStarted")));
                                                }
                                            }
                                            return Boolean.valueOf(i2 != 0);
                                        }
                                    } else {
                                        enumC7579tT3 = enumC7579tT4;
                                        j5 = j6;
                                    }
                                }
                                b63 = b62;
                                long j3222 = j5;
                                boolean z7222 = z3;
                                c4240g72 = c4240g7;
                                z2 = z7222;
                                Iterator it4222 = it2;
                                int i9222 = i5;
                                c8741y72 = c8741y73;
                                int i10222 = i4;
                                c8741y72.e0.remove(zc.a);
                                c8741y72.W.remove(zc.a);
                                if (b63 instanceof C8987z6) {
                                }
                            }
                            i3 = i12;
                        }
                        return Boolean.valueOf(i2 == 0 ? z5 : false);
                    }
                }
            }
        }
        c8741y72 = c8741y7;
        c4240g7 = new C4240g7(c8741y72, cs);
        Object obj2 = c4240g7.b0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c4240g7.d0;
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:58|f3|66|67|(6:70|(2:71|(2:73|(2:76|77)(1:75))(2:88|89))|78|(3:85|86|87)(2:82|83)|84|68)|90|91|(16:93|1b6|98|(3:128|(3:131|(1:133)(1:134)|129)|135)(1:102)|103|(3:105|(2:108|106)|109)|110|111|(1:113)|114|115|116|117|118|119|(1:122)(8:121|14|(0)|17|18|19|20|21))(0)|140|(0)|110|111|(0)|114|115|116|117|118|119|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f1 A[Catch: all -> 0x0189, TryCatch #5 {all -> 0x0189, blocks: (B:67:0x0112, B:68:0x0123, B:70:0x0129, B:71:0x013c, B:73:0x0142, B:78:0x0157, B:80:0x015d, B:82:0x016b, B:86:0x018c, B:91:0x01ab, B:93:0x01b4, B:94:0x01b6, B:97:0x01bf, B:98:0x01c0, B:100:0x01c6, B:105:0x01f1, B:106:0x01ff, B:108:0x0205, B:110:0x021b, B:128:0x01d0, B:129:0x01d4, B:131:0x01da, B:139:0x01ed, B:96:0x01b7), top: B:66:0x0112, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object N(C8741y7 c8741y7, C8237w6 c8237w6, C5260kB1 c5260kB1, CS cs) {
        C5992n7 c5992n7;
        Object obj;
        int i;
        String str;
        C5260kB1 c5260kB12;
        C8237w6 c8237w62;
        C8741y7 c8741y72;
        String str2;
        String J0;
        Object rk1;
        Throwable a;
        C6238o6 c6238o6;
        C8741y7 c8741y73;
        C6238o6 c6238o62;
        C7700tx0 d;
        ArrayList arrayList;
        boolean z;
        Set t0;
        Object obj2;
        Iterator it;
        c8741y7.getClass();
        if (cs instanceof C5992n7) {
            c5992n7 = (C5992n7) cs;
            int i2 = c5992n7.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5992n7.W = i2 - Integer.MIN_VALUE;
                C5992n7 c5992n72 = c5992n7;
                obj = c5992n72.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5992n72.W;
                if (i != 0) {
                    LX2.c(obj);
                    String str3 = c5260kB1.a;
                    C7987v6 c7987v6 = c8237w6.a;
                    synchronized (c7987v6) {
                        str = c7987v6.j;
                        c7987v6.j = null;
                    }
                    if (str != null) {
                        long currentTimeMillis = c8237w6.v > 0 ? System.currentTimeMillis() - c8237w6.v : -1L;
                        InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                        int length = str3.length();
                        StringBuilder m = AbstractC8195vw.m("AGENTIC first-piece wait_ms=", currentTimeMillis, " via=", str);
                        m.append(" chars=");
                        m.append(length);
                        interfaceC0543Ff0.l(m.toString());
                    }
                    c5992n72.Q = c8741y7;
                    c5992n72.R = c8237w6;
                    c5992n72.S = c5260kB1;
                    c5992n72.T = str3;
                    c5992n72.W = 1;
                    Object Z = Z(c8237w6, false, c5992n72);
                    if (Z == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5260kB12 = c5260kB1;
                    c8237w62 = c8237w6;
                    c8741y72 = c8741y7;
                    str2 = str3;
                    obj = Z;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6238o62 = (C6238o6) c5992n72.S;
                        c8237w62 = c5992n72.R;
                        c8741y73 = c5992n72.Q;
                        try {
                            LX2.c(obj);
                            if (c8741y73.G0 == c6238o62) {
                                c8741y73.G0 = null;
                            }
                            c8741y73.I.d(c8237w62);
                            try {
                                c8741y73.k.h();
                            } catch (Throwable unused) {
                            }
                            return C0589Fq2.a;
                        } catch (Throwable th) {
                            th = th;
                            if (c8741y73.G0 == c6238o62) {
                            }
                            c8741y73.I.d(c8237w62);
                            try {
                                c8741y73.k.h();
                            } catch (Throwable unused2) {
                            }
                            throw th;
                        }
                    }
                    str2 = c5992n72.T;
                    C5260kB1 c5260kB13 = (C5260kB1) c5992n72.S;
                    c8237w62 = c5992n72.R;
                    C8741y7 c8741y74 = c5992n72.Q;
                    LX2.c(obj);
                    c5260kB12 = c5260kB13;
                    c8741y72 = c8741y74;
                }
                if (!((Boolean) obj).booleanValue() && !c5260kB12.b()) {
                    C6707py2 c6707py2 = c8237w62.c;
                    J0 = c8741y72.J0(!c6707py2.h ? AbstractC6644pj.a(str2) : str2);
                    if (J0.length() != 0) {
                        return C0589Fq2.a;
                    }
                    String R0 = c8741y72.R0(c6707py2, J0);
                    if (R0.length() == 0) {
                        return C0589Fq2.a;
                    }
                    C1219Ls1 c1219Ls1 = c8741y72.I;
                    synchronized (c1219Ls1) {
                        try {
                            if (c8237w62 != c1219Ls1.N) {
                                c1219Ls1.N = c8237w62;
                                ((ArrayList) c1219Ls1.R).clear();
                            }
                            ((ArrayList) c1219Ls1.R).add(new C6792qJ1(R0));
                        } finally {
                        }
                    }
                    try {
                        d = AbstractC2422Xh0.d(str2);
                        arrayList = new ArrayList();
                        Iterator it2 = ((List) d.P).iterator();
                        while (it2.hasNext()) {
                            C2318Wh0 c2318Wh0 = (C2318Wh0) it2.next();
                            C7363sb1 c7363sb1 = EnumC7405sm.P;
                            String str4 = c2318Wh0.a;
                            c7363sb1.getClass();
                            Iterator it3 = EnumC7405sm.o0.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it3.next();
                                if (TX2.b(((EnumC7405sm) obj2).N, str4)) {
                                    break;
                                }
                            }
                            EnumC7405sm enumC7405sm = (EnumC7405sm) obj2;
                            if (enumC7405sm == null || !c8741y72.A.contains(c2318Wh0.a)) {
                                it = it2;
                                c8741y72.r.l("AVATAR tag unknown name=" + AbstractC1564Pa2.p0(24, c2318Wh0.a));
                            } else {
                                it = it2;
                                arrayList.add(new C3329cU(new C8405wm(enumC7405sm, c2318Wh0.a, 0), 1, a0(c8741y72, c6707py2, d, R0, c2318Wh0.b)));
                            }
                            it2 = it;
                        }
                    } catch (Throwable th2) {
                        rk1 = new RK1(th2);
                    }
                    try {
                        if (!(!arrayList.isEmpty())) {
                            C4526hF2 c4526hF2 = c8237w62.E;
                            synchronized (c4526hF2) {
                                t0 = SK.t0((LinkedHashSet) c4526hF2.P);
                            }
                            Set set = t0;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it4 = set.iterator();
                                while (it4.hasNext()) {
                                    if (c8741y72.A.contains((String) it4.next())) {
                                    }
                                }
                            }
                            z = false;
                            if (!z) {
                                Set set2 = AbstractC9155zm.a;
                                Iterator it5 = AbstractC9155zm.f((String) d.O).iterator();
                                while (it5.hasNext()) {
                                    C8405wm c8405wm = (C8405wm) it5.next();
                                    arrayList.add(new C3329cU(c8405wm, 2, a0(c8741y72, c6707py2, d, R0, c8405wm.c)));
                                }
                            }
                            rk1 = new C1727Qp1(arrayList, Boolean.valueOf(z));
                            a = SK1.a(rk1);
                            if (a != null) {
                                YK1.e("AVATAR line cues failed (", a.getClass().getSimpleName(), ")", c8741y72.r);
                                rk1 = new C1727Qp1(H30.N, Boolean.FALSE);
                            }
                            C1727Qp1 c1727Qp1 = (C1727Qp1) rk1;
                            c8741y72.k.l(R0, (List) c1727Qp1.N, ((Boolean) c1727Qp1.O).booleanValue());
                            c6238o6 = new C6238o6(c5260kB12, c6707py2);
                            c8741y72.G0 = c6238o6;
                            c5992n72.Q = c8741y72;
                            c5992n72.R = c8237w62;
                            c5992n72.S = c6238o6;
                            c5992n72.T = null;
                            c5992n72.W = 2;
                            if (c8741y72.S0(c8237w62, c6707py2, J0, R0, c5260kB12, c5992n72) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8741y73 = c8741y72;
                            c6238o62 = c6238o6;
                            if (c8741y73.G0 == c6238o62) {
                            }
                            c8741y73.I.d(c8237w62);
                            c8741y73.k.h();
                            return C0589Fq2.a;
                        }
                        c5992n72.Q = c8741y72;
                        c5992n72.R = c8237w62;
                        c5992n72.S = c6238o6;
                        c5992n72.T = null;
                        c5992n72.W = 2;
                        if (c8741y72.S0(c8237w62, c6707py2, J0, R0, c5260kB12, c5992n72) != enumC7579tT) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c8741y73 = c8741y72;
                        c6238o62 = c6238o6;
                        if (c8741y73.G0 == c6238o62) {
                            c8741y73.G0 = null;
                        }
                        c8741y73.I.d(c8237w62);
                        c8741y73.k.h();
                        throw th;
                    }
                    z = true;
                    if (!z) {
                    }
                    rk1 = new C1727Qp1(arrayList, Boolean.valueOf(z));
                    a = SK1.a(rk1);
                    if (a != null) {
                    }
                    C1727Qp1 c1727Qp12 = (C1727Qp1) rk1;
                    c8741y72.k.l(R0, (List) c1727Qp12.N, ((Boolean) c1727Qp12.O).booleanValue());
                    c6238o6 = new C6238o6(c5260kB12, c6707py2);
                    c8741y72.G0 = c6238o6;
                }
                return C0589Fq2.a;
            }
        }
        c5992n7 = new C5992n7(c8741y7, cs);
        C5992n7 c5992n722 = c5992n7;
        obj = c5992n722.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5992n722.W;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
            return C0589Fq2.a;
        }
        C6707py2 c6707py22 = c8237w62.c;
        J0 = c8741y72.J0(!c6707py22.h ? AbstractC6644pj.a(str2) : str2);
        if (J0.length() != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:71:0x004b, B:73:0x0051, B:26:0x0058, B:28:0x005c, B:38:0x006f, B:39:0x0074, B:41:0x007c, B:46:0x0086, B:49:0x00a4, B:54:0x00af, B:57:0x00c7, B:59:0x00cd, B:60:0x00d5, B:61:0x00da, B:62:0x008c, B:67:0x009d), top: B:70:0x004b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N0(C8741y7 c8741y7, String str, boolean z, byte[] bArr, boolean z2, C8487x6 c8487x6, boolean z3, boolean z4, String str2, int i) {
        int i2;
        int C;
        InterfaceC1974Sz0 L0;
        byte[] bArr2 = (i & 4) != 0 ? null : bArr;
        boolean z5 = false;
        boolean z6 = (i & 8) != 0 ? false : z2;
        C8487x6 c8487x62 = (i & 16) != 0 ? null : c8487x6;
        boolean z7 = (i & 32) != 0 ? false : z3;
        boolean z8 = (i & 64) != 0 ? false : z4;
        String str3 = (i & 128) != 0 ? null : str2;
        if (c8741y7.t0 || AbstractC2396Xa2.p(str)) {
            return;
        }
        synchronized (c8741y7.C) {
            if (z) {
                try {
                    if (S91.a(str)) {
                        c8741y7.V();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C8237w6 c8237w6 = c8741y7.X;
            if (c8237w6 == null) {
                L0 = c8741y7.L0(str, z, bArr2, z6, c8487x62, z7, z8, str3);
            } else {
                if (z) {
                    if (bArr2 == null || c8237w6.J == 2) {
                        Set set = S91.a;
                        int i3 = c8237w6.J;
                        if (S91.b(i3, c8237w6.p)) {
                            i2 = (i3 != 2 && S91.c(str)) ? 1 : 2;
                            C = AbstractC8195vw.C(i2);
                            if (C != 0) {
                                InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                                int i4 = c8237w6.J;
                                interfaceC0543Ff0.l("AGENTIC stop said mid-job - cut at once (phase=" + AT0.r(i4) + " rounds=" + c8237w6.p + ")");
                                c8741y7.b0("stop word");
                                L0 = c8741y7.L0(str, z, bArr2, z6, c8487x62, z7, z8, str3);
                            } else if (C == 1) {
                                if (bArr2 != null && c8741y7.F0() == 2) {
                                    c8741y7.t0(new C6488p6(1, str, bArr2));
                                }
                                c8741y7.w0(c8237w6, str);
                            } else if (C == 2) {
                                c8741y7.b0("new input");
                                L0 = c8741y7.L0(str, z, bArr2, z6, c8487x62, z7, z8, str3);
                            }
                            z5 = true;
                        }
                    }
                    i2 = 3;
                    C = AbstractC8195vw.C(i2);
                    if (C != 0) {
                    }
                    z5 = true;
                } else {
                    c8741y7.b0.addLast(str);
                    while (c8741y7.b0.size() > 4) {
                        c8741y7.b0.removeFirst();
                    }
                }
                L0 = null;
            }
        }
        if (z5) {
            c8741y7.k.j();
            c8741y7.k.k();
        }
        if (L0 != null) {
            L0.d();
        }
    }

    public static final void O(C8741y7 c8741y7, C8237w6 c8237w6, String str) {
        c8741y7.getClass();
        C5988n6 c5988n6 = c8237w6.d;
        c5988n6.a(true);
        c5988n6.c("\n" + str);
        c8237w6.a.c("\n" + str + " ");
    }

    public static final void P(C8741y7 c8741y7, C8237w6 c8237w6, String str) {
        c8741y7.getClass();
        C5988n6 c5988n6 = c8237w6.d;
        c5988n6.a(true);
        c5988n6.c(str);
        c8237w6.a.c(str.concat(" "));
    }

    public static String P0(String str, JSONObject jSONObject) {
        if (!TX2.b(str, "run_tool")) {
            return str;
        }
        String optString = jSONObject.optString("tool");
        if (AbstractC2396Xa2.p(optString)) {
            optString = jSONObject.optString("name");
        }
        return AbstractC2396Xa2.p(optString) ? str : optString;
    }

    public static final /* synthetic */ void R(C8741y7 c8741y7, C8237w6 c8237w6) {
        c8741y7.getClass();
        E0(c8237w6);
    }

    public static final String S(C8741y7 c8741y7) {
        C1727Qp1 c1727Qp1;
        String str;
        List<String> q0;
        String str2 = c8741y7.u0;
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        String str3 = c8741y7.U;
        if (str3 == null) {
            str3 = (String) c8741y7.c.a();
            c8741y7.U = str3;
        }
        int L = AbstractC1564Pa2.L(str3, "\n\n## === BADALNE WALA HISSA ===", 0, false, 6);
        if (L < 0) {
            c1727Qp1 = new C1727Qp1(str3, "");
        } else {
            int i = L + 31;
            c1727Qp1 = (i >= str3.length() || str3.charAt(i) == '\n') ? new C1727Qp1(str3.substring(0, L), str3.substring(L + 2)) : new C1727Qp1(str3, "");
        }
        String str4 = (String) c1727Qp1.N;
        String str5 = (String) c1727Qp1.O;
        sb.append(str4);
        sb.append("\n\n");
        sb.append(c8741y7.b.b("addendum"));
        sb.append('\n');
        W7 w7 = c8741y7.b;
        int C = AbstractC8195vw.C(c8741y7.F0());
        if (C == 0) {
            str = "eyesOn";
        } else if (C == 1) {
            str = "eyesBorrowed";
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            str = "eyesOff";
        }
        sb.append(w7.b(str));
        if (!AbstractC2396Xa2.p(c8741y7.i)) {
            sb.append('\n');
            sb.append(c8741y7.i);
        }
        if (!c8741y7.A.isEmpty()) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            String c = C6909qm2.c("avatarGestures", new C1727Qp1("gestures", SK.R(c8741y7.A, ", ", null, null, null, 62)));
            if (c != null) {
                sb.append("\n\n");
                sb.append(c);
            }
        }
        if (c8741y7.E != null) {
            sb.append("\n\n");
            sb.append(c8741y7.b.b("attendRule"));
        }
        if (!AbstractC2396Xa2.p(c8741y7.i0().e)) {
            sb.append("\n\n");
            sb.append(c8741y7.i0().e);
        }
        if (c8741y7.w && c8741y7.n == null && !c8741y7.i0().g && !c8741y7.i0().i) {
            sb.append("\n\n## SCRIPT — Hinglish (final)\nWrite every reply in Roman (Latin) letters: Hinglish is Hindi and English written in the Latin alphabet (\"haan, ho gaya\", \"kya hua yaar?\"). The user's words often reach you in Devanagari only because that is how the speech-to-text writes Hindi; it is not a request for Hindi script, so still answer in Roman letters. Use Devanagari only when the user explicitly asks for Hindi script.");
        }
        C6767qD0 c6767qD0 = c8741y7.n;
        if (c6767qD0 != null) {
            sb.append("\n\n");
            Set set = AbstractC7016rD0.a;
            sb.append("## LANGUAGE LOCK — " + c6767qD0.a + " (final)\n" + AbstractC1815Rl1.g("Reply only in ", c6767qD0.a(), ". Everything here written in Hinglish (tool results, notes, examples, rules) is internal: translate what you tell the user, and never switch to Hindi or Hinglish unless the user speaks a whole turn in it."));
        }
        synchronized (c8741y7.V) {
            q0 = SK.q0(c8741y7.V);
        }
        if (str5.length() > 0 || (!q0.isEmpty())) {
            sb.append("\n\n");
            if (str5.length() == 0) {
                str5 = "## === BADALNE WALA HISSA ===";
            }
            sb.append(str5);
            for (String str6 : q0) {
                sb.append("\n\n");
                sb.append(str6);
            }
        }
        String sb2 = sb.toString();
        c8741y7.u0 = sb2;
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void T(C8741y7 c8741y7, C8237w6 c8237w6, String str, List list, int i) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long longValue;
        boolean z4;
        boolean z5;
        long j2;
        boolean z6;
        int i2;
        String str2;
        WE2 we2;
        String str3;
        Object rk1;
        c8741y7.getClass();
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ZC zc = (ZC) it.next();
            try {
                rk1 = new JSONObject(zc.c);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            JSONObject jSONObject = (JSONObject) rk1;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            arrayList.add(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(P0(zc.b, jSONObject)).toString(), '\"', '`', '\'').toLowerCase(Locale.ROOT));
        }
        C6707py2 c6707py2 = c8237w6.c;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj2 = c8741y7.C;
        synchronized (obj2) {
            try {
                Map map = YE2.a;
                String k0 = c8741y7.k0(c6707py2, c8741y7.Q0(c8237w6, str));
                int i3 = 0;
                while (true) {
                    if (i3 >= k0.length()) {
                        z = false;
                        break;
                    } else {
                        if (Character.isLetter(k0.charAt(i3))) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                }
                z2 = !AbstractC2396Xa2.p(c8237w6.q);
                boolean z7 = c8237w6.s;
                z3 = c8741y7.c0.length() > 0;
                j = -1;
                longValue = c8741y7.L == 0 ? -1L : ((Number) c8741y7.x.a()).longValue() - c8741y7.L;
                if (c8237w6.z == i - 1) {
                    z4 = z7;
                    z5 = true;
                } else {
                    z4 = z7;
                    z5 = false;
                }
                long j3 = c8237w6.A;
                j2 = j3 == 0 ? -1L : currentTimeMillis - j3;
                if (c8741y7.N != 0) {
                    j = currentTimeMillis - c8741y7.N;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
            try {
                if (c8741y7.n == null && c8741y7.D0 == null) {
                    z6 = false;
                    obj = obj2;
                    C3874ef a = YE2.a(new XE2(arrayList, z, z2, z4, z3, longValue, z5, j2, j, z6));
                    i2 = a.O;
                    if (i2 == 1) {
                        if (((String) a.P) != null) {
                            InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                            switch (i2) {
                                case 1:
                                    str2 = "SAY";
                                    break;
                                case 2:
                                    str2 = "NO_SLOW_TOOL";
                                    break;
                                case 3:
                                    str2 = "OFF";
                                    break;
                                case 4:
                                    str2 = "NOT_HIS_TURN";
                                    break;
                                case 5:
                                    str2 = "BRAIN_SPOKE";
                                    break;
                                case 6:
                                    str2 = "HE_SPOKE";
                                    break;
                                case 7:
                                    str2 = "WORDS_WAITING";
                                    break;
                                case 8:
                                    str2 = "HE_IS_SPEAKING";
                                    break;
                                case 9:
                                    str2 = "LAST_ROUND_HAD_ONE";
                                    break;
                                case 10:
                                    str2 = "ONE_THIS_TURN";
                                    break;
                                case 11:
                                    str2 = "TOO_SOON";
                                    break;
                                default:
                                    throw null;
                            }
                            interfaceC0543Ff0.l("AGENTIC work line skipped why=" + str2.toLowerCase(Locale.ROOT) + " tool=" + ((String) a.P));
                            return;
                        }
                        return;
                    }
                    VE2 ve2 = (VE2) a.Q;
                    if (ve2 == null) {
                        return;
                    }
                    char c = c6707py2.g ? (char) 3 : (c6707py2.i || !c8741y7.w) ? (char) 2 : (char) 1;
                    C6527pF2 c6527pF2 = c8741y7.M;
                    synchronized (c6527pF2) {
                        try {
                            List list2 = (List) CP0.c(ve2, YE2.c);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (!((C3886ei) c6527pF2.P).contains(((WE2) obj3).a)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            boolean isEmpty = arrayList2.isEmpty();
                            List list3 = arrayList2;
                            if (isEmpty) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (!TX2.b(((WE2) obj4).a, ((C3886ei) c6527pF2.P).m())) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    list2 = arrayList3;
                                }
                                list3 = list2;
                            }
                            we2 = (WE2) list3.get(((Random) c6527pF2.O).nextInt(list3.size()));
                            ((C3886ei) c6527pF2.P).h(we2.a);
                            while (true) {
                                C3886ei c3886ei = (C3886ei) c6527pF2.P;
                                if (c3886ei.P <= 3) {
                                    break;
                                } else {
                                    c3886ei.o();
                                }
                            }
                        } finally {
                        }
                    }
                    boolean z8 = c8741y7.y;
                    String str4 = c == 1 ? we2.a : we2.b;
                    if (z8) {
                        str4 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str4, "rahi hu", "raha hu", false), "ti hu", "ta hu", false), "रही हूँ", "रहा हूँ", false), "ती हूँ", "ता हूँ", false);
                    }
                    if (c == 3) {
                        str4 = AbstractC5894mj.s("[neutral] ", str4);
                    }
                    c8237w6.z = i;
                    c8237w6.A = currentTimeMillis;
                    c8741y7.N = currentTimeMillis;
                    InterfaceC0543Ff0 interfaceC0543Ff02 = c8741y7.r;
                    String name = ve2.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase = name.toLowerCase(locale);
                    String str5 = (String) a.P;
                    if (c == 1) {
                        str3 = "ROMAN";
                    } else if (c == 2) {
                        str3 = "DEVANAGARI";
                    } else {
                        if (c != 3) {
                            throw null;
                        }
                        str3 = "HUNTER";
                    }
                    String lowerCase2 = str3.toLowerCase(locale);
                    StringBuilder o = AbstractC8195vw.o("AGENTIC work line kind=", lowerCase, " tool=", str5, " round=");
                    o.append(i);
                    o.append(" script=");
                    o.append(lowerCase2);
                    interfaceC0543Ff02.l(o.toString());
                    D0(c8237w6, str4 + " ");
                    E0(c8237w6);
                    c8237w6.a.c(str4 + " ");
                    c8237w6.a.b();
                    return;
                }
                C3874ef a2 = YE2.a(new XE2(arrayList, z, z2, z4, z3, longValue, z5, j2, j, z6));
                i2 = a2.O;
                if (i2 == 1) {
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
            z6 = true;
            obj = obj2;
        }
    }

    public static Object Z(C8237w6 c8237w6, boolean z, CS cs) {
        C8487x6 c8487x6;
        if (!c8237w6.d.f.d0() && (c8487x6 = c8237w6.h) != null) {
            if (z) {
                c8487x6.f = true;
            } else if (c8487x6.e == 0) {
                c8487x6.e = System.currentTimeMillis();
            }
        }
        return c8237w6.d.f.x(cs);
    }

    public static final int a0(C8741y7 c8741y7, C6707py2 c6707py2, C7700tx0 c7700tx0, String str, int i) {
        String str2 = (String) c7700tx0.O;
        String k0 = c8741y7.k0(c6707py2, str2.substring(0, BU2.l(i, 0, str2.length())));
        int length = k0.length() != 0 ? k0.length() + 1 : 0;
        int length2 = str.length();
        return length > length2 ? length2 : length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(C8741y7 c8741y7, String str, CS cs) {
        C6 c6;
        int i;
        String str2;
        Object a;
        O7 o7;
        F82 f82;
        CancellationException cancellationException;
        Object rk1;
        J7 j7;
        AK1 ak1;
        C8741y7 c8741y72 = c8741y7;
        c8741y7.getClass();
        if (cs instanceof C6) {
            c6 = (C6) cs;
            int i2 = c6.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6.U = i2 - Integer.MIN_VALUE;
                Object obj = c6.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6.U;
                if (i != 0) {
                    LX2.c(obj);
                    c6.Q = c8741y72;
                    str2 = str;
                    c6.R = str2;
                    c6.U = 1;
                    a = c8741y72.a.a(c6);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = c6.R;
                    C8741y7 c8741y73 = c6.Q;
                    LX2.c(obj);
                    a = obj;
                    str2 = str3;
                    c8741y72 = c8741y73;
                }
                o7 = (O7) a;
                if (o7 != null) {
                    ak1 = new AK1("", "no_model", false);
                } else {
                    JSONArray put = new JSONArray().put(AbstractC8195vw.q("role", "system").put("content", c8741y72.b.b("hunterRespell"))).put(new JSONObject().put("role", "user").put("content", str2));
                    C1779Rc1 c1779Rc1 = C1779Rc1.S;
                    InterfaceC5580lT interfaceC5580lT = c6.O;
                    C2494Xz0 c2494Xz0 = new C2494Xz0((InterfaceC1974Sz0) interfaceC5580lT.P(c1779Rc1));
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    F82 d = KX2.d(c8741y72.B, null, 0, new D6(atomicBoolean, c2494Xz0, null), 3);
                    try {
                        f82 = d;
                        cancellationException = null;
                        try {
                            rk1 = O7.j(o7, put, null, c2494Xz0, 700, false, null, G1.a0, 48);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                rk1 = new RK1(th);
                                f82.g(cancellationException);
                                c2494Xz0.g(cancellationException);
                                AbstractC3599dY2.d(interfaceC5580lT);
                                j7 = (J7) (!(rk1 instanceof RK1) ? cancellationException : rk1);
                                if (j7 instanceof I7) {
                                }
                                return ak1;
                            } catch (Throwable th2) {
                                f82.g(cancellationException);
                                c2494Xz0.g(cancellationException);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        f82 = d;
                        cancellationException = null;
                    }
                    f82.g(cancellationException);
                    c2494Xz0.g(cancellationException);
                    AbstractC3599dY2.d(interfaceC5580lT);
                    j7 = (J7) (!(rk1 instanceof RK1) ? cancellationException : rk1);
                    if (j7 instanceof I7) {
                        String str4 = "timeout";
                        if (j7 instanceof H7) {
                            if (!atomicBoolean.get()) {
                                H7 h7 = (H7) j7;
                                String str5 = "failed:" + h7.a;
                                EnumC5044jK0 enumC5044jK0 = h7.a;
                                return new AK1("", str5, (enumC5044jK0.c() || enumC5044jK0 == EnumC5044jK0.T || enumC5044jK0 == EnumC5044jK0.V || enumC5044jK0 == EnumC5044jK0.U || enumC5044jK0.b()) ? false : true);
                            }
                            ak1 = new AK1("", "timeout", false);
                        } else if (j7 instanceof G7) {
                            ak1 = new AK1("", "aborted", true);
                        } else {
                            if (j7 != null) {
                                throw new RuntimeException();
                            }
                            if (!atomicBoolean.get()) {
                                Throwable a2 = SK1.a(rk1);
                                str4 = AbstractC5894mj.s("exception:", a2 != null ? a2.getClass().getSimpleName() : cancellationException);
                            }
                            ak1 = new AK1("", str4, !atomicBoolean.get());
                        }
                    } else {
                        C6534pH1 c6534pH1 = AbstractC4998j82.a;
                        I7 i7 = (I7) j7;
                        String a3 = AbstractC4998j82.a(i7.a);
                        String j = AbstractC2396Xa2.p(a3) ? "empty" : !AbstractC6427or0.b(a3) ? "no_devanagari" : AbstractC6427or0.c(a3) ? AbstractC4244g8.j("still_roman:", AbstractC6427or0.e(a3).size()) : "";
                        if (TX2.b(i7.c, "length")) {
                            ak1 = new AK1("", j.length() == 0 ? "cut" : j.concat("+cut"), true);
                        } else {
                            ak1 = new AK1(a3, j, true);
                        }
                    }
                }
                return ak1;
            }
        }
        c6 = new C6(c8741y72, cs);
        Object obj2 = c6.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6.U;
        if (i != 0) {
        }
        o7 = (O7) a;
        if (o7 != null) {
        }
        return ak1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:10:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m(C8741y7 c8741y7, long j, CS cs) {
        E6 e6;
        int i;
        C8741y7 c8741y72;
        long j2;
        long j3;
        c8741y7.getClass();
        if (cs instanceof E6) {
            e6 = (E6) cs;
            int i2 = e6.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e6.V = i2 - Integer.MIN_VALUE;
                Object obj = e6.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = e6.V;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = e6.S;
                    j3 = e6.R;
                    c8741y72 = e6.Q;
                    LX2.c(obj);
                    j2 += 100;
                    if (j2 >= 2500 && c8741y72.s0 <= j3) {
                        e6.Q = c8741y72;
                        e6.R = j3;
                        e6.S = j2;
                        e6.V = 1;
                        if (AbstractC4040fJ2.d(100L, e6) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j2 += 100;
                        if (j2 >= 2500) {
                            return c8741y72.h0();
                        }
                        e6.Q = c8741y72;
                        e6.R = j3;
                        e6.S = j2;
                        e6.V = 1;
                        if (AbstractC4040fJ2.d(100L, e6) == enumC7579tT) {
                        }
                        j2 += 100;
                        if (j2 >= 2500) {
                        }
                    }
                    return c8741y72.h0();
                }
                LX2.c(obj);
                c8741y72 = c8741y7;
                j2 = 0;
                j3 = j;
                if (j2 >= 2500) {
                }
            }
        }
        e6 = new E6(c8741y7, cs);
        Object obj2 = e6.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = e6.V;
        if (i == 0) {
        }
    }

    public static final /* synthetic */ Object n(C8237w6 c8237w6, C8741y7 c8741y7, CS cs) {
        c8741y7.getClass();
        return Z(c8237w6, true, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0182  */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C5738m6 o(C8741y7 c8741y7, C8237w6 c8237w6, O7 o7, JSONArray jSONArray) {
        JSONArray jSONArray2;
        JSONObject jSONObject;
        ?? r8;
        String str;
        String str2;
        c8741y7.getClass();
        C5738m6 c5738m6 = c8237w6.I;
        if (c5738m6 == null) {
            return null;
        }
        c8237w6.I = null;
        JSONArray jSONArray3 = c5738m6.o;
        String R = SK.R(AbstractC6140ni.v(new String[]{c5738m6.j, c5738m6.k, c5738m6.i}), "\n\n", null, null, null, 62);
        String concat = R.length() == 0 ? "" : "\n\n".concat(R);
        if (jSONArray3 != null && TX2.b(c5738m6.g, o7.b)) {
            String str3 = c5738m6.a;
            String str4 = c8237w6.q;
            if (jSONArray3.length() == jSONArray.length()) {
                int length = jSONArray3.length();
                int i = 0;
                while (i < length) {
                    Object opt = jSONArray3.opt(i);
                    Object opt2 = jSONArray.opt(i);
                    if (opt != opt2) {
                        if (i == jSONArray3.length() - 1 && (opt instanceof JSONObject) && (opt2 instanceof JSONObject)) {
                            JSONObject jSONObject2 = (JSONObject) opt;
                            JSONObject jSONObject3 = (JSONObject) opt2;
                            if (str3.length() != 0 && str4.length() != 0) {
                                jSONArray2 = jSONArray3;
                                if (TX2.b(jSONObject2.optString("role"), "user") && TX2.b(jSONObject3.optString("role"), "user") && jSONObject2.length() == 2 && jSONObject3.length() == 2) {
                                    Object opt3 = jSONObject2.opt("content");
                                    String str5 = opt3 instanceof String ? (String) opt3 : null;
                                    if (str5 != null) {
                                        Object opt4 = jSONObject3.opt("content");
                                        String str6 = opt4 instanceof String ? (String) opt4 : null;
                                        if (str6 != null) {
                                            if (concat.length() > 0) {
                                                r8 = 0;
                                                if (AbstractC2396Xa2.m(str5, concat, false) && AbstractC2396Xa2.m(str6, concat, false)) {
                                                    String substring = str5.substring(0, str5.length() - concat.length());
                                                    str2 = str6.substring(0, str6.length() - concat.length());
                                                    str = substring;
                                                }
                                                if ((opt instanceof JSONObject) && (opt2 instanceof JSONObject) && i == 0) {
                                                    jSONObject = (JSONObject) opt;
                                                    if (TX2.b(jSONObject.optString("role"), "system")) {
                                                        JSONObject jSONObject4 = (JSONObject) opt2;
                                                        if (TX2.b(jSONObject4.optString("role"), "system")) {
                                                            Object opt5 = jSONObject.opt("content");
                                                            Object opt6 = jSONObject4.opt("content");
                                                            if ((opt5 instanceof String) && (opt6 instanceof String)) {
                                                                if (!TX2.b(opt5, opt6)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (TX2.b(opt == null ? opt.toString() : null, opt2 == null ? opt2.toString() : null)) {
                                                }
                                            } else {
                                                r8 = 0;
                                                str2 = str6;
                                                str = str5;
                                            }
                                            if (AbstractC2396Xa2.m(str, str3, r8) && AbstractC2396Xa2.m(str2, str4, r8) && str.substring(r8, str.length() - str3.length()).equals(str2.substring(r8, str2.length() - str4.length()))) {
                                            }
                                            if (opt instanceof JSONObject) {
                                                jSONObject = (JSONObject) opt;
                                                if (TX2.b(jSONObject.optString("role"), "system")) {
                                                }
                                            }
                                            if (TX2.b(opt == null ? opt.toString() : null, opt2 == null ? opt2.toString() : null)) {
                                            }
                                        }
                                    }
                                }
                                if (opt instanceof JSONObject) {
                                }
                                if (TX2.b(opt == null ? opt.toString() : null, opt2 == null ? opt2.toString() : null)) {
                                }
                            }
                        }
                        jSONArray2 = jSONArray3;
                        if (opt instanceof JSONObject) {
                        }
                        if (TX2.b(opt == null ? opt.toString() : null, opt2 == null ? opt2.toString() : null)) {
                        }
                    } else {
                        jSONArray2 = jSONArray3;
                    }
                    i++;
                    jSONArray3 = jSONArray2;
                }
                return c5738m6;
            }
        }
        c8741y7.d0(c5738m6, "stale", "");
        return null;
    }

    public static final void r(C8741y7 c8741y7, C8237w6 c8237w6) {
        boolean z;
        c8741y7.getClass();
        C5738m6 c5738m6 = c8237w6.I;
        InterfaceC1974Sz0 interfaceC1974Sz0 = null;
        if (c5738m6 != null) {
            c8237w6.I = null;
            c8741y7.d0(c5738m6, "cut", "");
        }
        synchronized (c8741y7.C) {
            if (c8741y7.X == c8237w6) {
                c8741y7.X = null;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            c8741y7.j.l(Boolean.FALSE);
        }
        if (!z || c8741y7.t0) {
            return;
        }
        c8741y7.r.l("AGENTIC turn done ms=" + (System.currentTimeMillis() - c8237w6.b));
        c8741y7.k.k();
        C1727Qp1 c1727Qp1 = c8237w6.H;
        if (c1727Qp1 != null) {
            c8741y7.q.j((A7) c1727Qp1.N, (String) c1727Qp1.O);
        }
        synchronized (c8741y7.C) {
            try {
                c8741y7.m0();
                String obj = c8741y7.X == null ? AbstractC1564Pa2.s0(c8741y7.c0.toString()).toString() : "";
                if (obj.length() > 0) {
                    c8741y7.c0.setLength(0);
                    c8741y7.r.l("AGENTIC words said mid-job outlived the turn - answered as a turn of their own");
                    interfaceC1974Sz0 = c8741y7.L0(obj, true, null, false, null, false, false, null);
                } else if (c8741y7.X == null && (!c8741y7.b0.isEmpty())) {
                    interfaceC1974Sz0 = c8741y7.L0((String) c8741y7.b0.removeFirst(), false, null, false, null, false, false, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.d();
        }
    }

    public static final void s(C8741y7 c8741y7) {
        Object rk1;
        List q0;
        LinkedHashSet f;
        if (c8741y7.T.compareAndSet(false, true)) {
            try {
                rk1 = (String) c8741y7.d.a();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Throwable a = SK1.a(rk1);
            if (a != null) {
                YK1.e("AGENTIC session note could not be built (", a.getClass().getSimpleName(), ") - the session goes without it", c8741y7.r);
                rk1 = "";
            }
            String str = (String) rk1;
            synchronized (c8741y7.C) {
                c8741y7.D.h(str);
            }
            try {
                WW ww = c8741y7.e;
                C2548Ym2 c2548Ym2 = c8741y7.R;
                synchronized (c2548Ym2) {
                    f = AbstractC7835uU1.f(c2548Ym2.d, c2548Ym2.e);
                }
                C0157Bm2 c0157Bm2 = ((U41) ww.P).b;
                c0157Bm2.i = AbstractC7835uU1.f(c0157Bm2.i, f);
            } catch (Throwable unused) {
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
            int c = c8741y7.R.c();
            C2548Ym2 c2548Ym22 = c8741y7.R;
            synchronized (c2548Ym22) {
                q0 = SK.q0(c2548Ym22.e);
            }
            int size = q0.size();
            int length = str.length();
            StringBuilder p = AbstractC5894mj.p(c, size, "AGENTIC tools frozen now=", " learned=", " note_chars=");
            p.append(length);
            interfaceC0543Ff0.l(p.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010c A[Catch: all -> 0x0083, CancellationException -> 0x0087, TryCatch #1 {all -> 0x0083, blocks: (B:14:0x0105, B:20:0x010c, B:24:0x0110, B:26:0x0116, B:30:0x0139, B:31:0x013e, B:39:0x0061, B:42:0x0079, B:44:0x007f, B:45:0x008a, B:47:0x0094, B:48:0x009c, B:50:0x00d5, B:51:0x00e7, B:53:0x00fa), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t(C8741y7 c8741y7, C5738m6 c5738m6, C2494Xz0 c2494Xz0, C7241s7 c7241s7, C7491t7 c7491t7, CS cs) {
        N6 n6;
        Object obj;
        int i;
        BY by;
        BY V;
        Object x;
        Object g7;
        C8741y7 c8741y72 = c8741y7;
        C5738m6 c5738m62 = c5738m6;
        c8741y7.getClass();
        try {
            if (cs instanceof N6) {
                n6 = (N6) cs;
                int i2 = n6.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    n6.V = i2 - Integer.MIN_VALUE;
                    obj = n6.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = n6.V;
                    if (i != 0) {
                        LX2.c(obj);
                        V = c2494Xz0.V(new O6(c5738m62, 0));
                        try {
                            E03 a = c5738m62.f.a(c7241s7);
                            if (!a.equals(V72.a)) {
                                c5738m62.m = c7491t7;
                                if (c5738m62.l) {
                                    c7491t7.a();
                                }
                                InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y72.r;
                                long currentTimeMillis = c5738m62.h > 0 ? System.currentTimeMillis() - c5738m62.h : 0L;
                                interfaceC0543Ff0.l("AGENTIC spec adopted saved_ms=" + currentTimeMillis + " n=" + c5738m62.c + " kept_chars=" + c5738m62.f.g + " ended=" + c5738m62.f.e.d0());
                                if (a instanceof W72) {
                                    c5738m62.d.g(null);
                                    g7 = new G7(((W72) a).a);
                                    V.a();
                                    return g7;
                                }
                                X72 x72 = c5738m62.f;
                                n6.Q = c8741y72;
                                n6.R = c5738m62;
                                n6.S = V;
                                n6.V = 1;
                                x = x72.a.get() == 1 ? x72.e.x(n6) : null;
                                if (x == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            V.a();
                            return null;
                        } catch (CancellationException e) {
                            e = e;
                            c5738m62.d.g(null);
                            throw e;
                        }
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    by = n6.S;
                    C5738m6 c5738m63 = n6.R;
                    c8741y72 = n6.Q;
                    try {
                        LX2.c(obj);
                        V = by;
                        c5738m62 = c5738m63;
                        x = obj;
                    } catch (CancellationException e2) {
                        e = e2;
                        c5738m62 = c5738m63;
                        c5738m62.d.g(null);
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        by.a();
                        throw th;
                    }
                    g7 = (J7) x;
                    if (g7 != null) {
                        if ((g7 instanceof H7) && c5738m62.f.f == 0) {
                            c8741y72.r.l("AGENTIC spec failed before its first word (" + AbstractC1564Pa2.p0(100, ((H7) g7).b) + ") - the turn sends its own request");
                        }
                        V.a();
                        return g7;
                    }
                    V.a();
                    return null;
                }
            }
            if (i != 0) {
            }
            g7 = (J7) x;
            if (g7 != null) {
            }
            V.a();
            return null;
        } catch (Throwable th2) {
            th = th2;
            by = obj;
        }
        n6 = new N6(c8741y72, cs);
        obj = n6.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = n6.V;
    }

    public static final void u(C8741y7 c8741y7, O7 o7) {
        boolean booleanValue;
        c8741y7.getClass();
        if (TX2.b(o7.b, c8741y7.q0)) {
            return;
        }
        boolean z = c8741y7.q0.length() == 0;
        c8741y7.q0 = o7.b;
        Boolean bool = c8741y7.a.k;
        if (bool == null || (booleanValue = bool.booleanValue()) == c8741y7.i0) {
            return;
        }
        c8741y7.i0 = booleanValue;
        if (!booleanValue) {
            if (!c8741y7.m0) {
                c8741y7.r0 = null;
            }
            synchronized (c8741y7.C) {
                C8991z7 c8991z7 = c8741y7.D;
                synchronized (c8991z7) {
                    c8991z7.d();
                }
            }
        }
        c8741y7.u0 = null;
        if (z) {
            return;
        }
        c8741y7.r.l("AGENTIC brain model is now " + o7.b + " - vision=" + booleanValue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0140, code lost:
    
        if (r34.floatValue() < 0.05f) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(C6484p5 c6484p5, String str, long j, long j2, boolean z, Float f) {
        Object rk1;
        boolean z2;
        int i;
        String str2;
        char c;
        boolean z3;
        Integer valueOf;
        boolean z4;
        boolean z5;
        long j3;
        C5738m6 c5738m6;
        X2 x2;
        try {
            c6484p5.getClass();
            rk1 = (Boolean) C7294sK0.k0.a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        synchronized (this.C) {
            z2 = this.X != null;
        }
        boolean M0 = M0(str);
        Set set = AbstractC1489Oi.a;
        char c2 = (z || (z2 && M0)) ? (char) 1 : (z2 || booleanValue) ? (char) 2 : (char) 3;
        if (f != null) {
            float floatValue = f.floatValue();
            if (((Z2) c6484p5.d) != null) {
                C3472d3 c3472d3 = C3722e3.b;
                if (c3472d3 == null || (x2 = (X2) c3472d3.d) == null) {
                    x2 = new X2();
                }
                i = floatValue < x2.a ? 2 : floatValue >= x2.b ? 1 : 3;
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
                int length = str.length();
                if (c2 != 1) {
                    str2 = "NOW";
                } else if (c2 == 2) {
                    str2 = "VERIFY";
                } else {
                    if (c2 != 3) {
                        throw null;
                    }
                    str2 = "SPECULATE";
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                String b = i == 0 ? AbstractC8195vw.b(i) : "none";
                StringBuilder l = AbstractC8195vw.l("ATTEND line chars=", length, " path=", lowerCase, " named=");
                l.append(z);
                l.append(" busy=");
                l.append(booleanValue);
                l.append(" running=");
                l.append(z2);
                l.append(" model=");
                l.append(b);
                interfaceC0543Ff0.l(l.toString());
                boolean z6 = i != 1;
                if (i != 0 || f == null || f.floatValue() >= 0.75f) {
                    c = 1;
                    z3 = false;
                } else {
                    c = 1;
                    z3 = true;
                }
                if (c2 != c) {
                    N0(this, str, true, null, true, null, z6, z3, null, 148);
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (this.C) {
                    if (z6) {
                        try {
                            this.Q = 0L;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    valueOf = Integer.valueOf(this.O + 1);
                    long j4 = this.Q;
                    z4 = j4 > 0 && currentTimeMillis - j4 <= 20000;
                }
                int intValue = valueOf.intValue();
                if (intValue <= 1) {
                    if (i == 2) {
                        if (f != null) {
                        }
                    }
                    z5 = false;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            z5 = z4;
                        }
                        z5 = false;
                    }
                    z5 = true;
                }
                if (!z5) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (c2 == 2) {
                        j3 = booleanValue ? 4500L : 1500L;
                    } else {
                        j3 = 0;
                    }
                    C8487x6 c8487x6 = new C8487x6(currentTimeMillis2, j3, z6);
                    KX2.d(this.B, null, 0, new C3738e7(c8487x6, c6484p5, j, j2, null), 3);
                    if (c2 == 3) {
                        N0(this, str, true, null, true, c8487x6, z6, z3, null, 132);
                        return;
                    } else {
                        KX2.d(this.B, null, 0, new C3989f7(c8487x6, this, str, z6, z3, null), 3);
                        return;
                    }
                }
                synchronized (this.C) {
                    U("attendAside", str);
                    this.P = true;
                    this.Q = currentTimeMillis;
                    C5738m6 c5738m62 = this.Y;
                    if (c5738m62 != null) {
                        if (!G03.o(c5738m62.a, str)) {
                            c5738m62 = null;
                        }
                        if (c5738m62 != null) {
                            this.Y = null;
                            c5738m6 = c5738m62;
                        }
                    }
                    c5738m6 = null;
                }
                if (c5738m6 != null) {
                    d0(c5738m6, "aside", "");
                }
                InterfaceC0543Ff0 interfaceC0543Ff02 = this.r;
                StringBuilder q = AbstractC5894mj.q("ATTEND silent by=model p=", str.length(), String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f != null ? f.floatValue() : 0.0f)}, 1)), " chars=", " line=");
                q.append(intValue);
                q.append(" side_talk=");
                q.append(z4);
                q.append(" - no request");
                interfaceC0543Ff02.l(q.toString());
                return;
            }
        }
        i = 0;
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.r;
        int length2 = str.length();
        if (c2 != 1) {
        }
        Locale locale2 = Locale.ROOT;
        String lowerCase2 = str2.toLowerCase(locale2);
        String b2 = i == 0 ? AbstractC8195vw.b(i) : "none";
        StringBuilder l2 = AbstractC8195vw.l("ATTEND line chars=", length2, " path=", lowerCase2, " named=");
        l2.append(z);
        l2.append(" busy=");
        l2.append(booleanValue);
        l2.append(" running=");
        l2.append(z2);
        l2.append(" model=");
        l2.append(b2);
        interfaceC0543Ff03.l(l2.toString());
        if (i != 1) {
        }
        if (i != 0) {
        }
        c = 1;
        z3 = false;
        if (c2 != c) {
        }
    }

    public final void B0(C6527pF2 c6527pF2) {
        String str;
        C6707py2 c6707py2 = (C6707py2) c6527pF2.O;
        if (c6707py2 != null) {
            if (c6707py2.h) {
                this.A0 = true;
            }
            this.u0 = null;
            this.w0 = 0;
            this.x0 = false;
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
            C6707py2 c6707py22 = (C6707py2) SK.M((List) c6527pF2.P);
            if (c6707py22 == null || (str = c6707py22.a) == null) {
                str = "-";
            }
            String str2 = c6707py2.a;
            String str3 = c6707py2.d;
            if (str3.length() == 0) {
                str3 = "none";
            }
            boolean z = c6707py2.f;
            StringBuilder o = AbstractC8195vw.o("AGENTIC voice swap ", str, " -> ", str2, " backup=");
            o.append((Object) str3);
            o.append(" tags=");
            o.append(z);
            interfaceC0543Ff0.l(o.toString());
        }
        if (c6707py2 == null && ((List) c6527pF2.P).isEmpty()) {
            return;
        }
        KX2.d(this.B, null, 0, new C6242o7(c6527pF2, c6707py2, this, null), 3);
    }

    public final boolean C0() {
        return F0() != 3;
    }

    public final int F0() {
        boolean z = this.i0;
        boolean z2 = this.m0;
        if (z) {
            return 1;
        }
        return z2 ? 2 : 3;
    }

    public final void G0(C6738q6 c6738q6) {
        C6527pF2 c6527pF2 = (C6527pF2) c6738q6.b;
        String str = null;
        String str2 = c6527pF2 != null ? ((O7) c6527pF2.O).b : null;
        C6527pF2 c6527pF22 = this.l0;
        if (!TX2.b(str2, c6527pF22 != null ? ((O7) c6527pF22.O).b : null)) {
            this.l0 = (C6527pF2) c6738q6.b;
            this.m0 = ((C6527pF2) c6738q6.b) != null && this.b.d;
            this.n0 = 0;
        }
        Boolean bool = this.a.k;
        this.i0 = bool != null ? bool.booleanValue() : c6738q6.a;
        int C = AbstractC8195vw.C(F0());
        if (C == 1) {
            C8991z7 c8991z7 = this.D;
            synchronized (c8991z7) {
                c8991z7.d();
            }
        } else if (C == 2) {
            C8991z7 c8991z72 = this.D;
            synchronized (c8991z72) {
                c8991z72.d();
            }
            this.r0 = null;
            this.o0.clear();
            this.p0 = null;
            synchronized (this.y0) {
                this.y0.clear();
            }
        }
        this.u0 = null;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
        boolean z = this.i0;
        if (this.m0) {
            C6527pF2 c6527pF23 = this.l0;
            if (c6527pF23 != null) {
                str = ((O7) c6527pF23.O).b;
            }
        } else {
            str = "none";
        }
        interfaceC0543Ff0.l("AGENTIC vision swap vision=" + z + " eyes=" + str + " sight=" + AbstractC3830eU.n(F0()).toLowerCase(Locale.ROOT));
    }

    public final boolean H0(C6527pF2 c6527pF2, boolean z) {
        if (this.t0) {
            return false;
        }
        synchronized (this.C) {
            try {
                if (this.t0) {
                    return false;
                }
                C6738q6 c6738q6 = new C6738q6(c6527pF2, z);
                if (this.X != null) {
                    this.F0 = c6738q6;
                    this.r.l("AGENTIC vision swap vision=" + z + ": after this reply");
                } else {
                    this.F0 = null;
                    G0(c6738q6);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String I0(String str, boolean z) {
        String str2;
        String F = AbstractC2442Xm0.e.F(System.currentTimeMillis(), str, z);
        if (F != null) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            str2 = C6909qm2.c("heardSoundsNote", new C1727Qp1("sounds", F));
        } else {
            str2 = null;
        }
        if (z && F != null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
            int i = 0;
            for (int i2 = 0; i2 < F.length(); i2++) {
                if (F.charAt(i2) == '[') {
                    i++;
                }
            }
            interfaceC0543Ff0.l("AGENTIC sound note tags=" + i + " bundle=" + (str2 != null));
        }
        C1671Qb1 c1671Qb1 = AbstractC1775Rb1.a;
        c1671Qb1.c = q0();
        String a = c1671Qb1.a(F, str, z, this.r);
        C4138fi0 a2 = C2885ai0.a(AbstractC4389gi0.b, F, str, z, q0(), this.r);
        if (a2 != null && a2.b) {
            a = null;
        }
        String R = SK.R(AbstractC6140ni.v(new String[]{str2, a, a2 != null ? a2.a : null}), "\n\n", null, null, null, 62);
        if (R.length() == 0) {
            return null;
        }
        return R;
    }

    public final String J0(String str) {
        boolean z;
        List list = AbstractC2490Xy0.a;
        C6534pH1 c6534pH1 = AbstractC4998j82.a;
        String f = AbstractC2422Xh0.f(str);
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = f.length();
            z = this.m;
            if (i >= length) {
                break;
            }
            int codePointAt = f.codePointAt(i);
            i += Character.charCount(codePointAt);
            if (AbstractC7352sY2.b(codePointAt, z)) {
                i2++;
            }
        }
        if (i2 != 0) {
            StringBuilder sb = new StringBuilder(f.length());
            int i3 = 0;
            while (i3 < f.length()) {
                int codePointAt2 = f.codePointAt(i3);
                i3 += Character.charCount(codePointAt2);
                if (!AbstractC7352sY2.b(codePointAt2, z)) {
                    sb.appendCodePoint(codePointAt2);
                }
            }
            f = sb.toString();
        }
        Set set = C1404Nm2.a;
        List list2 = AbstractC2490Xy0.a;
        return AbstractC1564Pa2.s0(AbstractC2490Xy0.c(AbstractC4998j82.a(C1404Nm2.k(AbstractC2490Xy0.c(TG0.a(f), false), 6, false)), false)).toString();
    }

    public final String K0(String str) {
        Set set = AbstractC7016rD0.a;
        C6767qD0 c6767qD0 = this.n;
        if (c6767qD0 == null || AbstractC2396Xa2.p(str)) {
            return str;
        }
        return AbstractC2628Zg2.l(str, " [reply_language: ", AbstractC5894mj.k(c6767qD0.a, " — the message above is internal and written in Hinglish; tell the user in ", c6767qD0.a(), new StringBuilder()), "]");
    }

    public final InterfaceC1974Sz0 L0(String str, boolean z, byte[] bArr, boolean z2, C8487x6 c8487x6, boolean z3, boolean z4, String str2) {
        String str3;
        String str4;
        JSONObject m;
        C6738q6 c6738q6 = this.F0;
        if (c6738q6 != null && this.X == null) {
            this.F0 = null;
            G0(c6738q6);
        }
        this.h0 = false;
        C5738m6 c5738m6 = this.Y;
        if (c5738m6 != null) {
            this.Y = null;
        } else {
            c5738m6 = null;
        }
        String c0 = c0(str, z, true);
        if (z) {
            str4 = I0(str, true);
            str3 = str2;
        } else {
            str3 = str2;
            str4 = null;
        }
        String R = SK.R(AbstractC6140ni.v(new String[]{str3, c0, null, str4}), "\n\n", null, null, null, 62);
        if (R.length() == 0) {
            R = null;
        }
        C5738m6 c5738m62 = (c5738m6 != null && z && bArr == null && TX2.b(R, c5738m6.j) && G03.o(c5738m6.a, str)) ? c5738m6 : null;
        if (c5738m6 != null && c5738m62 == null) {
            d0(c5738m6, "changed", "");
        }
        while (!this.H.isEmpty()) {
            this.D.m((String) this.H.removeFirst(), null);
        }
        j0();
        byte[] h0 = bArr == null ? z ? h0() : null : bArr;
        int i = bArr != null ? 1 : 2;
        if (h0 == null || F0() != 2) {
            m = this.D.m(str, h0 != null ? Base64.getEncoder().encodeToString(h0) : null);
            if (h0 != null) {
                this.p0 = new C6488p6(i, str, h0);
            }
        } else {
            m = this.D.m(str, null);
            t0(new C6488p6(i, str, h0));
        }
        m0();
        C7987v6 c7987v6 = new C7987v6();
        long currentTimeMillis = System.currentTimeMillis();
        C8237w6 c8237w6 = new C8237w6(c7987v6, currentTimeMillis, i0(), new C5988n6(c8487x6 != null, this.E != null, new C5488l6(this, 2)));
        c8237w6.f = m;
        c8237w6.g = z2;
        c8237w6.h = c8487x6;
        c8237w6.o = R;
        c8237w6.I = c5738m62;
        long j = this.E0;
        this.E0 = 0L;
        if (z2 && j > 0) {
            long j2 = currentTimeMillis - j;
            if (0 <= j2 && j2 < 15001) {
                c8237w6.x = j;
            }
        }
        if (z) {
            c8237w6.q = str;
            int i2 = this.O + 1;
            this.O = i2;
            c8237w6.j = i2;
            c8237w6.k = this.P;
            c8237w6.l = z3;
            c8237w6.m = z4;
        }
        if (i0().f || this.z0.c) {
            c8237w6.B = (i0().h || this.A0) ? new C6144nj(0) : new C6144nj(1);
        }
        synchronized (this.y0) {
            this.y0.clear();
        }
        c8237w6.e = KX2.d(this.B, null, 2, new C6991r7(c8237w6, this, null), 1);
        this.X = c8237w6;
        this.j.l(Boolean.TRUE);
        InterfaceC1974Sz0 interfaceC1974Sz0 = c8237w6.e;
        if (interfaceC1974Sz0 != null) {
            return interfaceC1974Sz0;
        }
        return null;
    }

    public final boolean M0(String str) {
        boolean z;
        synchronized (this.C) {
            z = this.X != null;
        }
        if (z) {
            return S91.c(str) || (((this.W.isEmpty() ^ true) || (this.f0.isEmpty() ^ true)) && S91.a(str));
        }
        return false;
    }

    public final boolean O0(InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object rk1;
        C6527pF2 c6527pF2;
        C6527pF2 c6527pF22;
        if (this.t0) {
            return false;
        }
        try {
            rk1 = (C6707py2) interfaceC0959Jf0.j(this.B, new C5488l6(this, 3));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            YK1.e("AGENTIC voice swap refused: the new voice could not be built (", a.getClass().getSimpleName(), ")", this.r);
            return false;
        }
        C6707py2 c6707py2 = (C6707py2) rk1;
        String str = i0().a;
        synchronized (this.C) {
            c6527pF2 = null;
            if (!this.t0) {
                C6957qy2 c6957qy2 = this.z0;
                boolean z = this.X != null;
                Object obj = c6957qy2.b;
                c6957qy2.b = null;
                ArrayList arrayList = new ArrayList(2);
                if (obj != null && obj != c6707py2) {
                    arrayList.add(obj);
                }
                if (z) {
                    c6957qy2.b = c6707py2;
                    c6527pF22 = new C6527pF2(c6527pF2, arrayList, false, 16);
                } else {
                    Object obj2 = c6957qy2.a;
                    c6957qy2.a = c6707py2;
                    if (c6707py2.f) {
                        c6957qy2.c = true;
                    }
                    arrayList.add(0, obj2);
                    c6527pF22 = new C6527pF2(c6707py2, arrayList, false, 16);
                }
                c6527pF2 = c6527pF22;
                B0(c6527pF2);
            }
        }
        if (c6527pF2 != null) {
            if (c6527pF2.O == null) {
                this.r.l(AT0.i("AGENTIC voice swap ", str, " -> ", c6707py2.a, ": after this reply"));
            }
            return true;
        }
        try {
            c6707py2.b.close();
            E72 e72 = c6707py2.c;
            if (e72 != null) {
                e72.close();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String Q0(C8237w6 c8237w6, String str) {
        boolean z;
        String sb;
        Set set = C0885Im2.a;
        if (this.n == null) {
            String str2 = c8237w6.q;
            if (!C0885Im2.b(str2, C0885Im2.d(str2))) {
                z = true;
                C0311Cz0 c0311Cz0 = new C0311Cz0(new C6738q6(z), C3893ej2.i0);
                if (str.length() != 0) {
                    sb = "";
                } else {
                    StringBuilder sb2 = (StringBuilder) c0311Cz0.d;
                    sb2.append(str);
                    try {
                        sb = c0311Cz0.a();
                    } catch (Exception e) {
                        Set set2 = C1404Nm2.a;
                        C1404Nm2.f(e);
                        sb = sb2.toString();
                        sb2.setLength(0);
                        c0311Cz0.a = false;
                    }
                }
                return sb.concat(c0311Cz0.b());
            }
        }
        z = false;
        C0311Cz0 c0311Cz02 = new C0311Cz0(new C6738q6(z), C3893ej2.i0);
        if (str.length() != 0) {
        }
        return sb.concat(c0311Cz02.b());
    }

    public final String R0(C6707py2 c6707py2, String str) {
        if (!c6707py2.f && !this.z0.c) {
            return str;
        }
        if (!c6707py2.h && !this.A0) {
            return AbstractC6427or0.f(str);
        }
        List list = AbstractC6644pj.a;
        return AbstractC1564Pa2.s0(AbstractC6644pj.f(AbstractC6644pj.e(C2085Ub.d0, str))).toString();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S0(C8237w6 c8237w6, C6707py2 c6707py2, String str, String str2, C5260kB1 c5260kB1, CS cs) {
        C8491x7 c8491x7;
        String str3;
        C5260kB1 c5260kB12;
        String str4;
        C8237w6 c8237w62;
        C8741y7 c8741y7;
        C8741y7 c8741y72;
        Object obj;
        C5260kB1 c5260kB13;
        Object obj2;
        C9204zy0 c9204zy0;
        C8491x7 c8491x72;
        C8741y7 c8741y73;
        int i;
        C8237w6 c8237w63;
        C5260kB1 c5260kB14;
        String str5;
        Object obj3;
        Object obj4;
        AbstractC4617hc1 abstractC4617hc1;
        C6707py2 c6707py22 = c6707py2;
        if (cs instanceof C8491x7) {
            c8491x7 = (C8491x7) cs;
            int i2 = c8491x7.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8491x7.Y = i2 - Integer.MIN_VALUE;
                Object obj5 = c8491x7.W;
                Object obj6 = EnumC7579tT.N;
                switch (c8491x7.Y) {
                    case 0:
                        LX2.c(obj5);
                        if (c6707py22.g && AbstractC6427or0.c(str)) {
                            c8491x7.Q = this;
                            c8491x7.R = c8237w6;
                            c8491x7.S = c6707py22;
                            str3 = str2;
                            c8491x7.T = str3;
                            c8491x7.U = c5260kB1;
                            c8491x7.Y = 1;
                            Object z0 = z0(c8237w6, str, c8491x7);
                            if (z0 == obj6) {
                                return obj6;
                            }
                            c8741y72 = this;
                            obj = z0;
                            c8237w62 = c8237w6;
                            c5260kB13 = c5260kB1;
                            str4 = (String) obj;
                            if (str4 != null) {
                                if (!c5260kB13.b()) {
                                    c8491x7.Q = null;
                                    c8491x7.R = null;
                                    c8491x7.S = null;
                                    c8491x7.T = null;
                                    c8491x7.U = null;
                                    c8491x7.Y = 2;
                                    if (c8741y72.X(c8237w62, str3, false, "roman words the respelling did not clear", c8491x7) == obj6) {
                                        return obj6;
                                    }
                                }
                                return C0589Fq2.a;
                            }
                            C8741y7 c8741y74 = c8741y72;
                            c5260kB12 = c5260kB13;
                            c8741y7 = c8741y74;
                            synchronized (c5260kB12) {
                            }
                        } else {
                            str3 = str2;
                            c5260kB12 = c5260kB1;
                            str4 = str;
                            c8237w62 = c8237w6;
                            c8741y7 = this;
                            synchronized (c5260kB12) {
                                int i3 = c5260kB12.c;
                                if (i3 == 4) {
                                    return C0589Fq2.a;
                                }
                                if (i3 == 1) {
                                    c5260kB12.c = 2;
                                }
                                C8491x7 c8491x73 = c8491x7;
                                int i4 = c8237w62.w == 0 ? 1 : 0;
                                if (i4 != 0) {
                                    c8237w62.w = System.currentTimeMillis();
                                }
                                c8741y7.B0 = c6707py22.a;
                                if (!c6707py22.f) {
                                    str4 = str3;
                                } else if (c6707py22.h) {
                                    List list = AbstractC6644pj.a;
                                    String str6 = c8237w62.C;
                                    str4 = AbstractC1564Pa2.s0(str4).toString();
                                    if (str6 != null && str6.length() != 0 && str4.length() != 0 && ((c9204zy0 = (C9204zy0) SK.M(AbstractC6644pj.b(str4))) == null || c9204zy0.N != 0)) {
                                        str4 = AbstractC3830eU.j(str6, " ", str4);
                                    }
                                    ArrayList g = AbstractC6644pj.g(str4);
                                    ListIterator listIterator = g.listIterator(g.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            obj2 = listIterator.previous();
                                            ArrayList h = AbstractC6644pj.h((String) obj2);
                                            String str7 = (String) SK.M(h);
                                            if (str7 != null && !AbstractC6644pj.b.contains(str7)) {
                                                if (!h.isEmpty()) {
                                                    Iterator it = h.iterator();
                                                    while (it.hasNext()) {
                                                        String str8 = (String) it.next();
                                                        List list2 = AbstractC6644pj.a;
                                                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                            Iterator it2 = list2.iterator();
                                                            while (it2.hasNext()) {
                                                                if (AbstractC2396Xa2.u(str8, (String) it2.next(), false)) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    String str9 = (String) obj2;
                                    if (str9 == null) {
                                        str9 = c8237w62.C;
                                    }
                                    c8237w62.C = str9;
                                }
                                if (c6707py22.g) {
                                    Z6 z6 = new Z6(c6707py22, str4, null, 1);
                                    c8491x72 = c8491x73;
                                    c8491x72.Q = c8741y7;
                                    c8491x72.R = c8237w62;
                                    c8491x72.S = str3;
                                    c8491x72.T = c5260kB12;
                                    c8491x72.U = null;
                                    c8491x72.V = i4;
                                    c8491x72.Y = 3;
                                    InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) c8491x72.O.P(C1779Rc1.S);
                                    Object l = interfaceC1974Sz0 == null ? z6.l(c8491x72) : AbstractC5815mP0.c(new C3237c7(z6, c8237w62, c8741y7, interfaceC1974Sz0, null), c8491x72);
                                    if (l == obj6) {
                                        return obj6;
                                    }
                                    c8741y73 = c8741y7;
                                    i = i4;
                                    c8237w63 = c8237w62;
                                    c5260kB14 = c5260kB12;
                                    str5 = str3;
                                    obj4 = l;
                                    abstractC4617hc1 = (AbstractC4617hc1) obj4;
                                    if (!c5260kB14.b()) {
                                        if (i != 0 && !c8237w63.u) {
                                            c8237w63.w = 0L;
                                        }
                                        return C0589Fq2.a;
                                    }
                                    if (TX2.b(abstractC4617hc1, C4115fc1.c)) {
                                        c8741y73.w0 = 0;
                                    } else if (!TX2.b(abstractC4617hc1, C4115fc1.a)) {
                                        if (TX2.b(abstractC4617hc1, C4115fc1.b)) {
                                            c8491x72.Q = null;
                                            c8491x72.R = null;
                                            c8491x72.S = null;
                                            c8491x72.T = null;
                                            c8491x72.Y = 5;
                                            if (c8741y73.X(c8237w63, str5, false, "no audio for this line", c8491x72) == obj6) {
                                                return obj6;
                                            }
                                            return C0589Fq2.a;
                                        }
                                        if (abstractC4617hc1 instanceof C4366gc1) {
                                            String str10 = ((C4366gc1) abstractC4617hc1).a;
                                            c8491x72.Q = null;
                                            c8491x72.R = null;
                                            c8491x72.S = null;
                                            c8491x72.T = null;
                                            c8491x72.Y = 6;
                                            if (c8741y73.X(c8237w63, str5, true, str10, c8491x72) == obj6) {
                                                return obj6;
                                            }
                                            return C0589Fq2.a;
                                        }
                                    }
                                    return C0589Fq2.a;
                                }
                                c8491x72 = c8491x73;
                                E72 e72 = c6707py22.b;
                                c8491x72.Q = c8741y7;
                                c8491x72.R = c8237w62;
                                c8491x72.S = str3;
                                c8491x72.T = c5260kB12;
                                c8491x72.U = null;
                                c8491x72.V = i4;
                                c8491x72.Y = 4;
                                Object j = e72.j(str4, c8491x72);
                                if (j == obj6) {
                                    return obj6;
                                }
                                c8741y73 = c8741y7;
                                i = i4;
                                c8237w63 = c8237w62;
                                c5260kB14 = c5260kB12;
                                str5 = str3;
                                obj3 = j;
                                abstractC4617hc1 = (AbstractC4617hc1) obj3;
                                if (!c5260kB14.b()) {
                                }
                            }
                        }
                        break;
                    case 1:
                        c5260kB13 = c8491x7.U;
                        String str11 = (String) c8491x7.T;
                        C6707py2 c6707py23 = (C6707py2) c8491x7.S;
                        c8237w62 = c8491x7.R;
                        c8741y72 = c8491x7.Q;
                        LX2.c(obj5);
                        obj = obj5;
                        str3 = str11;
                        c6707py22 = c6707py23;
                        str4 = (String) obj;
                        if (str4 != null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj5);
                        return C0589Fq2.a;
                    case 3:
                        i = c8491x7.V;
                        c5260kB14 = (C5260kB1) c8491x7.T;
                        str5 = (String) c8491x7.S;
                        c8237w63 = c8491x7.R;
                        c8741y73 = c8491x7.Q;
                        LX2.c(obj5);
                        c8491x72 = c8491x7;
                        obj4 = obj5;
                        abstractC4617hc1 = (AbstractC4617hc1) obj4;
                        if (!c5260kB14.b()) {
                        }
                        break;
                    case 4:
                        i = c8491x7.V;
                        c5260kB14 = (C5260kB1) c8491x7.T;
                        str5 = (String) c8491x7.S;
                        c8237w63 = c8491x7.R;
                        c8741y73 = c8491x7.Q;
                        LX2.c(obj5);
                        c8491x72 = c8491x7;
                        obj3 = obj5;
                        abstractC4617hc1 = (AbstractC4617hc1) obj3;
                        if (!c5260kB14.b()) {
                        }
                        break;
                    case 5:
                        LX2.c(obj5);
                        return C0589Fq2.a;
                    case 6:
                        LX2.c(obj5);
                        return C0589Fq2.a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8491x7 = new C8491x7(this, cs);
        Object obj52 = c8491x7.W;
        Object obj62 = EnumC7579tT.N;
        switch (c8491x7.Y) {
        }
    }

    public final void T0() {
        E72 e72 = i0().b;
        if (e72 instanceof C8617xc1) {
            try {
                ((C8617xc1) e72).b();
            } catch (Throwable unused) {
            }
        }
        if (e72 instanceof C2227Vk1) {
            try {
                C2227Vk1 c2227Vk1 = (C2227Vk1) e72;
                if (!c2227Vk1.c0 && c2227Vk1.a().length() <= 0 && c2227Vk1.i0 == 0) {
                    KX2.d(c2227Vk1.N, AbstractC7349sY.b, 0, new C1603Pk1(c2227Vk1, null), 2);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void U(String str, String str2) {
        ArrayDeque arrayDeque = this.H;
        arrayDeque.addLast(this.b.a(str, new C1727Qp1("said", AbstractC1564Pa2.p0(300, str2))));
        while (arrayDeque.size() > 8) {
            arrayDeque.removeFirst();
        }
    }

    public final void V() {
        LT1 lt1;
        C8237w6 c8237w6 = this.X;
        if ((c8237w6 != null ? c8237w6.J : 0) == 2) {
            this.h0 = true;
        }
        for (String str : SK.E(SK.d0(SK.q0(this.f0.keySet()), SK.q0(this.W)))) {
            ConcurrentHashMap concurrentHashMap = NT1.a;
            long currentTimeMillis = System.currentTimeMillis();
            MT1 mt1 = (MT1) NT1.a.get(str);
            if (mt1 != null) {
                synchronized (mt1) {
                    try {
                        if (mt1.S == 0) {
                            mt1.S = currentTimeMillis;
                        }
                        long j = mt1.R;
                        lt1 = (j <= 0 || mt1.T) ? new LT1(2, mt1.P, 4) : new LT1(j, 3, mt1.P);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                lt1 = new LT1(1, (String) null, 6);
            }
            if (lt1.a != 1) {
                this.g0.add(str);
                this.r.l("AGENTIC tool " + lt1.b + " cancel requested by=user_stop - " + (lt1.a == 3 ? "too late, already sent at ".concat(NT1.b(lt1.c)) : "will not press Send"));
            }
        }
        if (!this.g0.isEmpty()) {
            this.d0.o(C0589Fq2.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r11v10, types: [ML] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00fa -> B:11:0x00fc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W(NL nl, long j, String str, CS cs) {
        F6 f6;
        C8741y7 c8741y7;
        int i;
        NL nl2;
        F6 f62;
        C8741y7 c8741y72;
        long j2;
        long j3;
        String str2;
        boolean z;
        long j4;
        Long valueOf;
        if (cs instanceof F6) {
            f6 = (F6) cs;
            int i2 = f6.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f6.X = i2 - Integer.MIN_VALUE;
                c8741y7 = this;
                Object obj = f6.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = f6.X;
                int i3 = 1;
                if (i != 0) {
                    LX2.c(obj);
                    nl2 = nl;
                    f62 = f6;
                    c8741y72 = c8741y7;
                    j2 = j + 180000;
                    j3 = j;
                    str2 = str;
                    if (!nl2.d0()) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        return new C8737y6((JSONObject) obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j5 = f6.U;
                    long j6 = f6.T;
                    String str3 = f6.S;
                    ?? r11 = f6.R;
                    c8741y72 = f6.Q;
                    LX2.c(obj);
                    f62 = f6;
                    str2 = str3;
                    j3 = j6;
                    j2 = j5;
                    NL nl3 = r11;
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject == null) {
                        return new C8737y6(jSONObject);
                    }
                    nl2 = nl3;
                    i3 = 1;
                    if (!nl2.d0()) {
                        f62.Q = null;
                        f62.R = null;
                        f62.S = null;
                        f62.X = i3;
                        obj = nl2.x(f62);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return new C8737y6((JSONObject) obj);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    synchronized (c8741y72.C) {
                        z = c8741y72.c0.length() > 0;
                    }
                    boolean contains = c8741y72.g0.contains(str2);
                    long j7 = c8741y72.s;
                    if (contains) {
                        j7 *= 2;
                    }
                    EnumC7579tT enumC7579tT2 = enumC7579tT;
                    if (z) {
                        j4 = currentTimeMillis;
                        valueOf = Long.valueOf(BU2.f((j7 + j3) - j4, 0L));
                    } else {
                        j4 = currentTimeMillis;
                        valueOf = null;
                    }
                    if (valueOf != null && valueOf.longValue() == 0) {
                        return C8987z6.a;
                    }
                    long j8 = j2 - j4;
                    if (j8 <= 0) {
                        return A6.a;
                    }
                    long min = Math.min(j8, valueOf != null ? valueOf.longValue() : j8);
                    I6 i6 = new I6(nl2, c8741y72, null);
                    f62.Q = c8741y72;
                    f62.R = nl2;
                    f62.S = str2;
                    f62.T = j3;
                    f62.U = j2;
                    f62.X = 2;
                    Object e = AbstractC6067nP2.e(min, i6, f62);
                    enumC7579tT = enumC7579tT2;
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    nl3 = nl2;
                    obj = e;
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2 == null) {
                    }
                }
            }
        }
        c8741y7 = this;
        f6 = new F6(c8741y7, cs);
        Object obj2 = f6.V;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i = f6.X;
        int i32 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X(C8237w6 c8237w6, String str, boolean z, String str2, CS cs) {
        J6 j6;
        int i;
        C8741y7 c8741y7;
        C8237w6 c8237w62;
        C6707py2 c6707py2;
        AbstractC4617hc1 abstractC4617hc1;
        if (cs instanceof J6) {
            j6 = (J6) cs;
            int i2 = j6.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j6.X = i2 - Integer.MIN_VALUE;
                Object obj = j6.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = j6.X;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    C6707py2 c6707py22 = c8237w6.c;
                    E72 e72 = c6707py22.c;
                    if (e72 == null) {
                        c8741y7 = this;
                        YK1.e("AGENTIC no voice could say a line (", str2, ")", c8741y7.r);
                        if (!c8741y7.x0) {
                            c8741y7.x0 = true;
                            c8741y7.p.l("Awaaz abhi nahi chal pa rahi — jawab yahan chat me likha hai.");
                        }
                        if (z) {
                            int i3 = c8741y7.w0 + 1;
                            c8741y7.w0 = i3;
                            if (i3 >= 2) {
                                c8237w6.H = new C1727Qp1(A7.Q, str2);
                            }
                        }
                        return c0589Fq2;
                    }
                    if (c8237w6.w == 0) {
                        c8237w6.w = System.currentTimeMillis();
                    }
                    this.B0 = c6707py22.d;
                    j6.Q = this;
                    j6.R = c8237w6;
                    j6.S = str2;
                    j6.T = c6707py22;
                    j6.U = z;
                    j6.X = 1;
                    Object j = e72.j(str, j6);
                    if (j == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8741y7 = this;
                    c8237w62 = c8237w6;
                    c6707py2 = c6707py22;
                    obj = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = j6.U;
                    c6707py2 = j6.T;
                    str2 = j6.S;
                    c8237w62 = j6.R;
                    c8741y7 = j6.Q;
                    LX2.c(obj);
                }
                abstractC4617hc1 = (AbstractC4617hc1) obj;
                if (!(!TX2.b(abstractC4617hc1, C4115fc1.c) ? true : TX2.b(abstractC4617hc1, C4115fc1.a))) {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                    String str3 = c6707py2.a;
                    String str4 = c6707py2.d;
                    StringBuilder o = AbstractC8195vw.o("AGENTIC voice ", str3, " could not say a line (", str2, ") — ");
                    o.append(str4);
                    o.append(" said it");
                    interfaceC0543Ff0.l(o.toString());
                    c8741y7.w0 = 0;
                    return c0589Fq2;
                }
                if (TX2.b(abstractC4617hc1, C4115fc1.b)) {
                    YK1.e("AGENTIC backup voice ", c6707py2.d, " was silent too", c8741y7.r);
                } else if (abstractC4617hc1 instanceof C4366gc1) {
                    c8741y7.r.l("AGENTIC backup voice " + c6707py2.d + " failed too: " + ((C4366gc1) abstractC4617hc1).a);
                }
                c8237w6 = c8237w62;
                YK1.e("AGENTIC no voice could say a line (", str2, ")", c8741y7.r);
                if (!c8741y7.x0) {
                }
                if (z) {
                }
                return c0589Fq2;
            }
        }
        j6 = new J6(this, cs);
        Object obj2 = j6.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = j6.X;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        abstractC4617hc1 = (AbstractC4617hc1) obj2;
        if (!(!TX2.b(abstractC4617hc1, C4115fc1.c) ? true : TX2.b(abstractC4617hc1, C4115fc1.a))) {
        }
    }

    public final void Y() {
        boolean z;
        long longValue = ((Number) this.x.a()).longValue();
        synchronized (this.C) {
            try {
                C8237w6 c8237w6 = this.X;
                r0(c8237w6, longValue);
                z = false;
                if (c8237w6 == null) {
                    i0().a();
                } else {
                    Set set = S91.a;
                    if (S91.b(c8237w6.J, c8237w6.p)) {
                        c8237w6.s = true;
                        c8237w6.a.d();
                        i0().a();
                    } else {
                        b0("barge-in");
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || this.t0) {
            return;
        }
        this.k.k();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void a(byte[] bArr) {
        if (C0()) {
            if (this.r0 == null) {
                if (bArr == null) {
                    return;
                } else {
                    this.r0 = bArr;
                }
            }
            this.s0 = System.currentTimeMillis();
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void b(byte[] bArr) {
    }

    public final void b0(String str) {
        int size;
        C8237w6 c8237w6 = this.X;
        if (c8237w6 == null) {
            return;
        }
        this.X = null;
        this.j.l(Boolean.FALSE);
        InterfaceC1974Sz0 interfaceC1974Sz0 = c8237w6.e;
        if (interfaceC1974Sz0 == null) {
            interfaceC1974Sz0 = null;
        }
        interfaceC1974Sz0.g(null);
        C5738m6 c5738m6 = c8237w6.I;
        if (c5738m6 != null) {
            c8237w6.I = null;
            d0(c5738m6, "cut", "");
        }
        i0().a();
        this.I.b(((Number) this.x.a()).longValue());
        String a = c8237w6.G.a(c8237w6.t.toString());
        if ((!AbstractC2396Xa2.p(a)) && TX2.b(c8237w6.d.e, Boolean.TRUE)) {
            Set set = C1404Nm2.a;
            List list = AbstractC2490Xy0.a;
            String Q0 = Q0(c8237w6, C1404Nm2.k(AbstractC2490Xy0.c(TG0.a(a), false), 6, false));
            if (!(!AbstractC2396Xa2.p(Q0))) {
                Q0 = null;
            }
            if (Q0 != null) {
                this.D.a(Q0);
            }
        }
        C5988n6 c5988n6 = c8237w6.d;
        synchronized (c5988n6) {
            c5988n6.g = true;
            c5988n6.d.setLength(0);
        }
        Set t0 = SK.t0(this.W);
        C8991z7 c8991z7 = this.D;
        synchronized (c8991z7) {
            try {
                ArrayList arrayList = c8991z7.f;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (TX2.b(((JSONObject) next).optString("role"), "tool")) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((JSONObject) it2.next()).optString("tool_call_id"));
                }
                Set t02 = SK.t0(arrayList3);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = c8991z7.f.iterator();
                while (it3.hasNext()) {
                    JSONArray optJSONArray = ((JSONObject) it3.next()).optJSONArray("tool_calls");
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                            String optString = optJSONObject != null ? optJSONObject.optString("id") : null;
                            if (optString == null) {
                                optString = "";
                            }
                            if (optString.length() > 0 && !t02.contains(optString)) {
                                arrayList4.add(optString);
                            }
                        }
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    c8991z7.k(str2, this.b.b(t0.contains(str2) ? "cutToolNote" : "notRunNote"));
                }
                size = arrayList4.size();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e0.clear();
        this.W.clear();
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
        int i2 = c8237w6.J;
        StringBuilder g = AbstractC8232w42.g("AGENTIC turn cut (", str, ") phase=");
        g.append(AT0.r(i2));
        g.append(" owed_tools=");
        g.append(size);
        interfaceC0543Ff0.l(g.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r11 == null) goto L27;
     */
    @Override // defpackage.InterfaceC3945ew2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        List q0;
        String str;
        String str2;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
        String c = this.a.c();
        int c2 = this.R.c();
        C2548Ym2 c2548Ym2 = this.R;
        synchronized (c2548Ym2) {
            q0 = SK.q0(c2548Ym2.e);
        }
        int size = q0.size();
        boolean z = this.i0;
        if (this.m0) {
            C6527pF2 c6527pF2 = this.l0;
            str = c6527pF2 != null ? ((O7) c6527pF2.O).b : null;
        } else {
            str = "none";
        }
        String str3 = i0().a;
        String str4 = i0().d;
        if (str4.length() == 0) {
            str4 = "none";
        }
        boolean z2 = this.E != null;
        XO xo = this.z;
        if (xo != null) {
            String h = xo.h();
            if (AbstractC2396Xa2.p(h)) {
                h = "-";
            }
            str2 = " plan_last=" + ((Object) h);
        }
        str2 = "";
        StringBuilder q = AbstractC5894mj.q("AGENTIC connect model=", c2, c, " tools=", " learned=");
        q.append(size);
        q.append(" vision=");
        q.append(z);
        q.append(" eyes=");
        AbstractC3637di0.o(q, str, " voice=", str3, " backup=");
        q.append((Object) str4);
        q.append(" attend=");
        q.append(z2);
        q.append(str2);
        interfaceC0543Ff0.l(q.toString());
        i0().b.b();
        C0070Ar c0070Ar = this.a;
        AS as = this.B;
        synchronized (c0070Ar) {
            c0070Ar.m = as;
        }
        List list = O7.q;
        LR2.g(0L, c0070Ar.f, c0070Ar.a);
        if (c0070Ar.i == 2) {
            c0070Ar.i();
        }
        KX2.d(this.B, null, 0, new K6(this, null), 3);
        XO xo2 = this.z;
        if (xo2 != null) {
            KX2.d(this.B, null, 0, new L6(this, xo2, null), 3);
        }
        KX2.d(this.B, null, 0, new M6(this, null), 3);
    }

    public final String c0(String str, boolean z, boolean z2) {
        String a;
        String str2;
        C1727Qp1 c1727Qp1 = this.J;
        if (c1727Qp1 == null) {
            return null;
        }
        C6542pJ1 c6542pJ1 = (C6542pJ1) c1727Qp1.N;
        long longValue = ((Number) c1727Qp1.O).longValue();
        if (z2) {
            this.J = null;
        }
        long longValue2 = ((Number) this.x.a()).longValue() - longValue;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
        if (!z || longValue2 > 20000) {
            if (z2) {
                interfaceC0543Ff0.l("AGENTIC cut note dropped why=" + (z ? "stale" : "not_his") + " age_ms=" + longValue2);
            }
            return null;
        }
        Set set = AbstractC7833uU.a;
        W7 w7 = this.b;
        if (w7.h) {
            String str3 = AbstractC7833uU.a(str) == 2 ? "interruptedStopNote" : "interruptedNote";
            String obj = AbstractC1564Pa2.s0(c6542pJ1.a).toString();
            if (obj.length() > 200) {
                int length = obj.length() - 200;
                while (length < obj.length() && !AbstractC5857mZ2.c(obj.charAt(length - 1))) {
                    length++;
                }
                if (length >= obj.length()) {
                    length = obj.length() - 200;
                }
                obj = AbstractC5894mj.s("...", AbstractC1564Pa2.w0(obj.substring(length)).toString());
            }
            C1727Qp1 c1727Qp12 = new C1727Qp1("said", obj);
            String obj2 = AbstractC1564Pa2.s0(c6542pJ1.b).toString();
            if (obj2.length() > 300) {
                int i = 300;
                while (i > 0 && !AbstractC5857mZ2.c(obj2.charAt(i))) {
                    i--;
                }
                obj2 = AbstractC5894mj.j(AbstractC1564Pa2.u0(obj2.substring(0, i != 0 ? i : 300)).toString(), "...");
            }
            a = w7.a(str3, c1727Qp12, new C1727Qp1("left", obj2));
        } else {
            a = null;
        }
        if (a == null) {
            return null;
        }
        if (z2) {
            int a2 = AbstractC7833uU.a(str);
            int length2 = c6542pJ1.a.length();
            int length3 = c6542pJ1.b.length();
            StringBuilder sb = new StringBuilder("AGENTIC cut note kind=");
            if (a2 == 1) {
                str2 = "cut";
            } else {
                if (a2 != 2) {
                    throw null;
                }
                str2 = "stop";
            }
            sb.append(str2);
            sb.append(" said_chars=");
            sb.append(length2);
            sb.append(" left_chars=");
            sb.append(length3);
            sb.append(" age_ms=");
            sb.append(longValue2);
            interfaceC0543Ff0.l(sb.toString());
        }
        return a;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void close() {
        C5738m6 c5738m6;
        ArrayList v;
        this.t0 = true;
        synchronized (this.C) {
            try {
                C8237w6 c8237w6 = this.X;
                if (c8237w6 != null) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = c8237w6.e;
                    if (interfaceC1974Sz0 == null) {
                        interfaceC1974Sz0 = null;
                    }
                    interfaceC1974Sz0.g(null);
                    this.j.l(Boolean.FALSE);
                }
                this.X = null;
                this.b0.clear();
                c5738m6 = this.Y;
                this.Y = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c5738m6 != null) {
            d0(c5738m6, "closed", "");
        }
        this.e0.clear();
        this.f0.clear();
        this.g0.clear();
        synchronized (this.C) {
            C6957qy2 c6957qy2 = this.z0;
            v = AbstractC6140ni.v(new Object[]{c6957qy2.a, c6957qy2.b});
        }
        Iterator it = v.iterator();
        while (it.hasNext()) {
            C6707py2 c6707py2 = (C6707py2) it.next();
            try {
                c6707py2.b.close();
                E72 e72 = c6707py2.c;
                if (e72 != null) {
                    e72.close();
                }
            } catch (Throwable unused) {
            }
        }
        AbstractC5815mP0.b(this.B, null);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        boolean k;
        boolean k2;
        String str4;
        if (this.g0.remove(str)) {
            String optString = jSONObject.optString("sent_at");
            if (jSONObject.optBoolean("cancelled")) {
                str4 = "cancelled before send";
            } else if (jSONObject.optBoolean("stop_too_late")) {
                str4 = optString.length() > 0 ? "too late, already sent at ".concat(optString) : "too late, it ran to its end";
            } else {
                str4 = "not sent - it failed before its Send (success=" + jSONObject.optBoolean("success") + ")";
            }
            this.r.l(AbstractC3830eU.k("AGENTIC tool ", str2, " ", str4));
        }
        ML ml = (ML) this.e0.remove(str);
        if (ml != null) {
            ((NL) ml).h0(jSONObject);
            return;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) this.f0.remove(str);
        if (c1727Qp1 == null) {
            synchronized (this.C) {
                k = this.D.k(str, jSONObject.toString());
            }
            this.r.l("AGENTIC late tool result " + str2 + " " + (k ? "recorded" : "dropped (turn trimmed)"));
            return;
        }
        String str5 = (String) c1727Qp1.N;
        long currentTimeMillis = System.currentTimeMillis() - ((Number) c1727Qp1.O).longValue();
        if (this.t0) {
            return;
        }
        if (!(!str5.equals("wait"))) {
            synchronized (this.C) {
                k2 = this.D.k(str, jSONObject.toString());
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
            String str6 = k2 ? "recorded" : "dropped (turn trimmed)";
            StringBuilder n = AbstractC8195vw.n("AGENTIC late tool result ", str5, " after ", currentTimeMillis);
            n.append(" ms - ");
            n.append(str6);
            n.append(", nothing to report");
            interfaceC0543Ff0.l(n.toString());
            return;
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.r;
        StringBuilder n2 = AbstractC8195vw.n("AGENTIC late tool result ", str5, " after ", currentTimeMillis);
        n2.append(" ms - handed to the model as a note");
        interfaceC0543Ff02.l(n2.toString());
        W7 w7 = this.b;
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        int length = str5.length();
        for (int i = 0; i < length; i++) {
            char charAt = str5.charAt(i);
            if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                sb.append(charAt);
            }
        }
        N0(this, K0(w7.a("toolLate", new C1727Qp1("tool", AbstractC1564Pa2.p0(60, sb.toString())), new C1727Qp1("seconds", String.valueOf(BU2.f(currentTimeMillis / 1000, 1L))), new C1727Qp1("result", AbstractC1564Pa2.p0(6000, jSONObject2)))), false, null, false, null, false, false, null, 252);
    }

    public final void d0(C5738m6 c5738m6, String str, String str2) {
        if (c5738m6.f.a.compareAndSet(0, 2)) {
            c5738m6.d.g(null);
            long currentTimeMillis = System.currentTimeMillis() - c5738m6.e;
            String g = str2.length() > 0 ? AbstractC1815Rl1.g(" (", AbstractC1564Pa2.p0(100, str2), ")") : "";
            StringBuilder g2 = AbstractC8232w42.g("AGENTIC spec dropped why=", str, " n=");
            g2.append(c5738m6.c);
            g2.append(" age_ms=");
            g2.append(currentTimeMillis);
            g2.append(g);
            this.r.l(g2.toString());
        }
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void e(byte[] bArr, boolean z) {
        if (C0()) {
            this.r0 = bArr;
            this.s0 = System.currentTimeMillis();
        }
    }

    public final void e0(String str) {
        this.m0 = false;
        this.r0 = null;
        synchronized (this.C) {
            this.o0.clear();
            this.p0 = null;
        }
        synchronized (this.y0) {
            this.y0.clear();
        }
        this.u0 = null;
        this.p.l(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void f(String str) {
        byte[] h0 = h0();
        this.r.l(AbstractC3830eU.k("AGENTIC look nudge frame=", h0 != null ? AbstractC8195vw.f(h0.length / 1024, "kb") : "none", " sight=", AbstractC3830eU.n(F0()).toLowerCase(Locale.ROOT)));
        N0(this, str, false, h0, false, null, false, false, null, 248);
    }

    public final void f0() {
        boolean e;
        this.i0 = false;
        this.j0 = true;
        synchronized (this.C) {
            e = this.D.e();
        }
        synchronized (this.C) {
            C8991z7 c8991z7 = this.D;
            synchronized (c8991z7) {
                c8991z7.d();
            }
        }
        this.u0 = null;
        if (!this.m0) {
            this.r0 = null;
            synchronized (this.y0) {
                this.y0.clear();
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.p;
            String p0 = p0();
            interfaceC0543Ff0.l((AbstractC2396Xa2.p(p0) ? "Ye LLM model" : AbstractC1815Rl1.g("\"", p0, "\" model")) + " image nahi dekh sakta — is session me photo aur screen share us tak nahi jayenge. Dekhne ke liye Settings → Voice engine me image dekhne wala model chuno.");
            return;
        }
        synchronized (this.C) {
            try {
                C6488p6 c6488p6 = this.p0;
                if (c6488p6 != null) {
                    if (!e) {
                        c6488p6 = null;
                    }
                    if (c6488p6 != null) {
                        t0(new C6488p6(c6488p6.c, c6488p6.b, c6488p6.a));
                    }
                }
                this.p0 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.r;
        C6527pF2 c6527pF2 = this.l0;
        YK1.e("AGENTIC eyes: the brain cannot see - ", c6527pF2 != null ? ((O7) c6527pF2.O).b : null, " describes pictures for it from here on", interfaceC0543Ff02);
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.p;
        C6527pF2 c6527pF22 = this.l0;
        String str = c6527pF22 != null ? ((O7) c6527pF22.O).b : null;
        if (str == null) {
            str = "";
        }
        YK1.e("Ye LLM model image nahi dekh sakta — ab se photo aur screen ko \"Eyes model\" (", str, ") dekh kar ise batayega. Har tasveer pe ek request zyada lagegi.", interfaceC0543Ff03);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final boolean g(String str, byte[] bArr) {
        if (!C0() || this.t0) {
            return false;
        }
        synchronized (this.y0) {
            this.y0.add(new C1727Qp1(str, bArr));
            while (this.y0.size() > 3) {
                this.y0.remove(0);
            }
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x006c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2 A[PHI: r25
      0x00a2: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v2 java.lang.String) binds: [B:69:0x00d8, B:10:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5 A[PHI: r24
      0x00a5: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v2 java.lang.String) binds: [B:69:0x00d8, B:10:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8 A[PHI: r23
      0x00a8: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v2 java.lang.String) binds: [B:69:0x00d8, B:10:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab A[PHI: r22
      0x00ab: PHI (r22v1 java.lang.String) = (r22v0 java.lang.String), (r22v2 java.lang.String) binds: [B:69:0x00d8, B:10:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(C8237w6 c8237w6, H7 h7, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String name;
        this.r.l("AGENTIC llm failed fault=" + h7.a + " " + AbstractC1564Pa2.p0(200, h7.b));
        String e = this.a.e();
        if (z) {
            e = null;
        }
        if (e != null) {
            str2 = "The API key of the agentic mode's LLM was rejected. Open Voice engine in Settings and enter the key again.";
            EnumC5044jK0 enumC5044jK0 = h7.a;
            str3 = "The LLM account has run out of credit. Add balance there, or pick another model in Settings, Voice engine.";
            int ordinal = enumC5044jK0.ordinal();
            str4 = "The chosen LLM model was not found on this provider. Open Voice engine in Settings and pick a model from the list.";
            str5 = "This LLM model cannot use tools, so it will not work in agentic mode. Pick a model with tool calling in Settings, Voice engine.";
            if (ordinal != 4) {
                switch (ordinal) {
                    case 8:
                        str6 = AbstractC1815Rl1.g("Your ", e, " model is not answering right now. Say it once more.");
                        break;
                    case 9:
                        str6 = AbstractC1815Rl1.g("Your ", e, " model is taking far too long right now. Say it once more, or pick a faster model in Settings, Voice engine.");
                        break;
                    case 10:
                        str6 = AbstractC1815Rl1.g("Your ", e, " model sent back an empty answer. Say it once more.");
                        break;
                    default:
                        switch (enumC5044jK0.ordinal()) {
                            case 0:
                                str6 = str2;
                                break;
                            case 1:
                                str6 = str3;
                                break;
                            case 2:
                                str6 = str4;
                                break;
                            case 3:
                                str6 = str5;
                                break;
                            case 4:
                                str6 = "The LLM is rate limiting right now. Say it again in a little while.";
                                break;
                            case 5:
                                str6 = "Today's limit for the free model is used up. It works again tomorrow, or add credit on OpenRouter.";
                                break;
                            case 6:
                                str6 = "This API key's quota for this model is used up for today. It works again tomorrow, or pick another model in Settings, Voice engine.";
                                break;
                            case 7:
                                str6 = "No free model is working right now. Try again in a little while, or pick your own model in Settings, Voice engine.";
                                break;
                            case 8:
                                str6 = "The LLM server is not answering right now. Say it once more.";
                                break;
                            case 9:
                                str6 = "This LLM model is taking far too long right now. Say it once more, or pick a faster model in Settings, Voice engine.";
                                break;
                            case 10:
                                str6 = "The model sent back an empty answer. Say it once more.";
                                break;
                            case 11:
                                str6 = "The LLM refused the request. Check the model and the URL in Settings, Voice engine.";
                                break;
                            case 12:
                                str6 = "The Agentic plan's limit is used up. Normal mode runs until it opens again.";
                                break;
                            case TYPE_UINT32_VALUE:
                                str6 = "This task reached its own limit, so it stopped here. The rest of the conversation goes on.";
                                break;
                            case TYPE_ENUM_VALUE:
                                str6 = "The Agentic plan is not active. Renew it on our website's dashboard - until then normal mode runs.";
                                break;
                            case 15:
                                str6 = "The Agentic plan cannot run on this phone right now. Normal mode runs until then.";
                                break;
                            case 16:
                                str6 = "The Agentic plan's server is busy right now. Say it again in a little while.";
                                break;
                            default:
                                throw new RuntimeException();
                        }
                }
            } else {
                str6 = AbstractC1815Rl1.g("Your ", e, " model is rate limiting right now. Say it again in a little while.");
            }
        } else {
            str2 = "The API key of the agentic mode's LLM was rejected. Open Voice engine in Settings and enter the key again.";
            str3 = "The LLM account has run out of credit. Add balance there, or pick another model in Settings, Voice engine.";
            str4 = "The chosen LLM model was not found on this provider. Open Voice engine in Settings and pick a model from the list.";
            str5 = "This LLM model cannot use tools, so it will not work in agentic mode. Pick a model with tool calling in Settings, Voice engine.";
            switch (h7.a.ordinal()) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case TYPE_UINT32_VALUE:
                    break;
                case TYPE_ENUM_VALUE:
                    break;
                case 15:
                    break;
                case 16:
                    break;
                default:
                    throw new RuntimeException();
            }
        }
        if (this.n == null) {
            str6 = str;
        }
        C5988n6 c5988n6 = c8237w6.d;
        c5988n6.a(true);
        c5988n6.c(str6);
        c8237w6.a.c(str6.concat(" "));
        if (h7.a.b()) {
            A7 a7 = A7.R;
            AbstractC6829qS2 abstractC6829qS2 = h7.f;
            if (abstractC6829qS2 == null || (name = abstractC6829qS2.d()) == null) {
                name = h7.a.name();
            }
            c8237w6.H = new C1727Qp1(a7, name);
            return;
        }
        A7 a72 = A7.O;
        if (z && h7.a.c()) {
            c8237w6.H = new C1727Qp1(a72, h7.a.name());
            return;
        }
        if (h7.a.c()) {
            c8237w6.H = new C1727Qp1(A7.N, h7.a.name());
            return;
        }
        EnumC5044jK0 enumC5044jK02 = h7.a;
        enumC5044jK02.getClass();
        if (enumC5044jK02 != EnumC5044jK0.T && enumC5044jK02 != EnumC5044jK0.V && enumC5044jK02 != EnumC5044jK0.U) {
            int i = this.v0 + 1;
            this.v0 = i;
            if (i < 3) {
                return;
            }
        }
        c8237w6.H = new C1727Qp1(a72, h7.a.name());
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void h(String str) {
        boolean z = false;
        if (this.D0 != null && (AbstractC2396Xa2.u(str, "[DUET START]", false) || AbstractC2396Xa2.u(str, "[DUET END]", false) || AbstractC2396Xa2.u(str, "[DUET IDLE]", false))) {
            N0(this, str, true, null, true, null, true, false, null, 212);
            return;
        }
        if (AbstractC2396Xa2.u(str, "[", false) && !AbstractC2396Xa2.u(str, "[USER]", false)) {
            z = true;
        }
        N0(this, str, !z, null, false, null, false, false, null, 252);
    }

    public final byte[] h0() {
        byte[] bArr = this.r0;
        if (bArr == null || !C0() || System.currentTimeMillis() - this.s0 > 10000) {
            return null;
        }
        return bArr;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void i() {
        boolean z;
        synchronized (this.C) {
            try {
                this.J = null;
                this.I.b(((Number) this.x.a()).longValue());
                if (this.X != null) {
                    b0("interrupt");
                    z = true;
                } else {
                    i0().a();
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            KX2.d(this.B, null, 0, new P6(this, null), 3);
        }
    }

    public final C6707py2 i0() {
        return (C6707py2) this.z0.a;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void j(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        synchronized (this.C) {
            this.D.m(str, null);
        }
    }

    public final boolean j0() {
        StringBuilder sb = this.c0;
        String obj = AbstractC1564Pa2.s0(sb.toString()).toString();
        sb.setLength(0);
        if (obj.length() == 0) {
            return false;
        }
        this.D.m(this.b.a("meanwhile", new C1727Qp1("said", obj)), null);
        this.h0 = false;
        return true;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void k(String str, byte[] bArr) {
        boolean p = AbstractC2396Xa2.p(str);
        W7 w7 = this.b;
        String b = p ? w7.b("photoAsk") : str;
        int C = AbstractC8195vw.C(F0());
        if (C == 0) {
            N0(this, AbstractC3830eU.j(w7.b("photoNote"), " ", b), true, bArr, false, null, false, false, null, 248);
        } else if (C == 1) {
            N0(this, b, true, bArr, false, null, false, false, null, 248);
        } else {
            if (C != 2) {
                return;
            }
            N0(this, AbstractC3830eU.l(w7.b("noVisionNote"), " (llm_model: ", p0(), ") ", b), true, null, false, null, false, false, null, 252);
        }
    }

    public final String k0(C6707py2 c6707py2, String str) {
        if (c6707py2.h) {
            str = AbstractC6644pj.a(str);
        }
        return R0(c6707py2, J0(str));
    }

    public final void l0(C8670xp2 c8670xp2) {
        synchronized (this.G) {
            this.G.addLast(c8670xp2);
            while (this.G.size() > 12) {
                this.G.removeFirst();
            }
        }
    }

    public final void m0() {
        C6527pF2 c6527pF2;
        C6738q6 c6738q6 = this.F0;
        Object obj = null;
        if (c6738q6 != null && this.X == null) {
            this.F0 = null;
            G0(c6738q6);
        }
        C6957qy2 c6957qy2 = this.z0;
        if (c6957qy2.b == null) {
            return;
        }
        boolean z = this.X != null;
        Object obj2 = c6957qy2.b;
        if (obj2 == null || z) {
            c6527pF2 = new C6527pF2(obj, H30.N, false, 16);
        } else {
            c6957qy2.b = null;
            C6707py2 c6707py2 = (C6707py2) obj2;
            Object obj3 = c6957qy2.a;
            c6957qy2.a = c6707py2;
            if (c6707py2.f) {
                c6957qy2.c = true;
            }
            c6527pF2 = new C6527pF2(c6707py2, Collections.singletonList(obj3), false, 16);
        }
        B0(c6527pF2);
    }

    public final void n0(String str, List list) {
        LinkedHashSet f;
        boolean contains;
        boolean add;
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        List E = SK.E(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : E) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !this.f.contains(str2)) {
                C2548Ym2 c2548Ym2 = this.R;
                synchronized (c2548Ym2) {
                    contains = c2548Ym2.d.contains(str2);
                }
                if (!contains && ((JSONObject) ((Map) ((C0021Ae2) this.e.O).getValue()).get(str2)) != null) {
                    synchronized (this.S) {
                        add = this.S.add(str2);
                    }
                    if (add) {
                        arrayList2.add(obj);
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str3 = (String) next;
            C2548Ym2 c2548Ym22 = this.R;
            synchronized (c2548Ym22) {
                f = AbstractC7835uU1.f(c2548Ym22.d, c2548Ym22.e);
            }
            if (!f.contains(str3)) {
                arrayList3.add(next);
            }
        }
        if (!arrayList3.isEmpty()) {
            this.r.l(AT0.i("AGENTIC tools deferred +", SK.R(arrayList3, ",", null, null, null, 62), " (", str, ")"));
        }
        try {
            this.h.l(x0());
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0051 A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:8:0x004a, B:11:0x0083, B:46:0x0051, B:48:0x0061, B:49:0x006c, B:53:0x0044, B:7:0x0032), top: B:6:0x0032, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o0(C6488p6 c6488p6, U6 u6) {
        Object obj;
        Throwable a;
        AbstractC7552tM0 abstractC7552tM0;
        String str;
        C6527pF2 c6527pF2 = this.l0;
        if (c6527pF2 == null || !this.m0) {
            return this.b.b("eyesMissed");
        }
        long currentTimeMillis = System.currentTimeMillis();
        C2494Xz0 c2494Xz0 = new C2494Xz0((InterfaceC1974Sz0) u6.O.P(C1779Rc1.S));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        F82 d = KX2.d(this.B, null, 0, new T6(atomicBoolean, c2494Xz0, null), 3);
        try {
            try {
                obj = c6527pF2.i(Base64.getEncoder().encodeToString(c6488p6.a), c6488p6.b, c2494Xz0);
            } finally {
                a = SK1.a(obj);
                if (a == null) {
                }
                abstractC7552tM0 = (AbstractC7552tM0) obj;
                d.g(null);
                c2494Xz0.g(null);
                AbstractC3599dY2.d(u6.O);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                if (!(abstractC7552tM0 instanceof C7302sM0)) {
                }
            }
            a = SK1.a(obj);
            if (a == null) {
                String simpleName = a.getClass().getSimpleName();
                String message = a.getMessage();
                obj = new C6803qM0(simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(80, message) : null));
            }
            abstractC7552tM0 = (AbstractC7552tM0) obj;
            d.g(null);
            c2494Xz0.g(null);
            AbstractC3599dY2.d(u6.O);
            long currentTimeMillis22 = System.currentTimeMillis() - currentTimeMillis;
            if (!(abstractC7552tM0 instanceof C7302sM0)) {
                this.n0 = 0;
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
                String c = IB0.c(c6488p6.c);
                String str2 = ((O7) c6527pF2.O).b;
                int length = c6488p6.a.length / 1024;
                C7302sM0 c7302sM0 = (C7302sM0) abstractC7552tM0;
                int length2 = c7302sM0.a.length();
                StringBuilder o = AbstractC8195vw.o("AGENTIC eyes: ", c, " described by ", str2, " in ");
                o.append(currentTimeMillis22);
                o.append(" ms (kb=");
                o.append(length);
                o.append(" chars=");
                o.append(length2);
                o.append(")");
                interfaceC0543Ff0.l(o.toString());
                W7 w7 = this.b;
                int i = c6488p6.c;
                if (i == 1) {
                    str = "eyesPhoto";
                } else if (i == 2) {
                    str = "eyesScreen";
                } else {
                    if (i != 3) {
                        throw null;
                    }
                    str = "eyesFile";
                }
                return w7.a(str, new C1727Qp1("seen", c7302sM0.a));
            }
            if (abstractC7552tM0 instanceof C7052rM0) {
                this.r.l(AT0.i("AGENTIC eyes: ", ((O7) c6527pF2.O).b, " will not look at a picture (", ((C7052rM0) abstractC7552tM0).a, ") - eyes off for the session"));
                e0("\"Eyes model\" (" + ((O7) c6527pF2.O).b + ") ne tasveer nahi li — ye model image nahi dekhta, ya iska naam galat hai. Is session me photo aur screen share band hain. Settings → Voice engine me \"Eyes model\" badlo aur wahin Test dabao.");
                return this.b.b("eyesMissed");
            }
            if (!(abstractC7552tM0 instanceof C6803qM0)) {
                throw new RuntimeException();
            }
            this.n0++;
            String str3 = atomicBoolean.get() ? "no answer in 15000 ms" : ((C6803qM0) abstractC7552tM0).a;
            InterfaceC0543Ff0 interfaceC0543Ff02 = this.r;
            String c2 = IB0.c(c6488p6.c);
            int i2 = this.n0;
            StringBuilder n = AbstractC8195vw.n("AGENTIC eyes: ", c2, " not described after ", currentTimeMillis22);
            n.append(" ms (");
            n.append(str3);
            n.append(") misses=");
            n.append(i2);
            interfaceC0543Ff02.l(n.toString());
            int i3 = this.n0;
            if (i3 >= 2) {
                this.r.l(AbstractC8195vw.j("AGENTIC eyes: ", ((O7) c6527pF2.O).b, " did not answer ", i3, " times running - eyes off for the session"));
                e0("\"Eyes model\" (" + ((O7) c6527pF2.O).b + ") do baar jawab nahi de paaya, isliye is session me photo aur screen share band hain. Agli baatcheet me ye phir koshish karega.");
            }
            return this.b.b("eyesMissed");
        } catch (Throwable th) {
            d.g(null);
            c2494Xz0.g(null);
        }
    }

    public final String p0() {
        String str = this.q0;
        if (AbstractC2396Xa2.p(str)) {
            str = AbstractC1564Pa2.m0(this.a.c(), " (");
        }
        if (!(!str.equals("none"))) {
            str = null;
        }
        return str == null ? "" : str;
    }

    public final int q0() {
        boolean z = i0().f;
        boolean z2 = i0().h;
        boolean z3 = this.w && !i0().i;
        if (z2) {
            return 4;
        }
        if (z) {
            return 3;
        }
        return z3 ? 1 : 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (defpackage.S91.b(r38.J, r38.p) != false) goto L147;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f6 A[Catch: all -> 0x012a, TryCatch #0 {all -> 0x012a, blocks: (B:54:0x009b, B:64:0x00c2, B:66:0x00c8, B:67:0x00dd, B:68:0x00f3, B:70:0x00f9, B:71:0x010b, B:73:0x0111, B:75:0x012d, B:77:0x0139, B:79:0x013d, B:86:0x0152, B:90:0x0167, B:96:0x018d, B:98:0x0195, B:105:0x019f, B:107:0x01ac, B:113:0x0175, B:114:0x017d, B:121:0x01bf, B:122:0x01d2, B:124:0x01d8, B:126:0x01e3, B:128:0x01e7, B:132:0x01f6, B:140:0x0201, B:142:0x0215, B:145:0x021d, B:149:0x0241, B:152:0x024b), top: B:53:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0152 A[Catch: all -> 0x012a, TryCatch #0 {all -> 0x012a, blocks: (B:54:0x009b, B:64:0x00c2, B:66:0x00c8, B:67:0x00dd, B:68:0x00f3, B:70:0x00f9, B:71:0x010b, B:73:0x0111, B:75:0x012d, B:77:0x0139, B:79:0x013d, B:86:0x0152, B:90:0x0167, B:96:0x018d, B:98:0x0195, B:105:0x019f, B:107:0x01ac, B:113:0x0175, B:114:0x017d, B:121:0x01bf, B:122:0x01d2, B:124:0x01d8, B:126:0x01e3, B:128:0x01e7, B:132:0x01f6, B:140:0x0201, B:142:0x0215, B:145:0x021d, B:149:0x0241, B:152:0x024b), top: B:53:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(C8237w6 c8237w6, long j) {
        String str;
        C1219Ls1 c1219Ls1;
        String str2;
        long j2;
        boolean z;
        long j3;
        long j4;
        boolean z2;
        int i;
        boolean z3;
        ArrayList d0;
        C6542pJ1 c6542pJ1;
        char c = 1;
        if (c8237w6 != null) {
            Set set = S91.a;
        }
        if (this.D0 == null && this.b.h) {
            if (c8237w6 != null) {
                C1219Ls1 c1219Ls12 = this.I;
                synchronized (c1219Ls12) {
                    z3 = c8237w6 == c1219Ls12.N;
                }
                C8237w6 c8237w62 = z3 ? c8237w6 : null;
                if (c8237w62 != null) {
                    C7987v6 c7987v6 = c8237w62.a;
                    synchronized (c7987v6) {
                        try {
                            ArrayDeque arrayDeque = c7987v6.b;
                            ArrayList arrayList = new ArrayList(UK.t(arrayDeque, 10));
                            Iterator it = arrayDeque.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C7487t6) it.next()).a);
                            }
                            String sb = ((StringBuilder) c7987v6.a.d).toString();
                            if (!(!AbstractC2396Xa2.p(sb))) {
                                sb = null;
                            }
                            d0 = SK.d0(TK.n(sb), arrayList);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    str = SK.R(d0, " ", null, null, new C1(2, this, c8237w62), 30);
                    if (str == null) {
                        str = "";
                    }
                    c1219Ls1 = this.I;
                    long j5 = this.K;
                    synchronized (c1219Ls1) {
                        try {
                            if (!((ArrayList) c1219Ls1.R).isEmpty()) {
                                if (j5 <= 0 || j - 6000 > j5 || j5 > j) {
                                    j5 = j;
                                }
                                long j6 = (j5 - 700) * 1000;
                                int i2 = c1219Ls1.Q;
                                if (i2 >= 20) {
                                    str2 = str;
                                    j2 = BU2.m((c1219Ls1.P / 1000) / i2, 30L, 150L);
                                } else {
                                    str2 = str;
                                    j2 = 65;
                                }
                                long j7 = j2 * 1000;
                                int size = ((ArrayList) c1219Ls1.R).size();
                                Iterator it2 = ((ArrayList) c1219Ls1.R).iterator();
                                int i3 = size;
                                int i4 = 0;
                                int i5 = 0;
                                long j8 = 0;
                                while (it2.hasNext()) {
                                    int i6 = i5 + 1;
                                    C6792qJ1 c6792qJ1 = (C6792qJ1) it2.next();
                                    Iterator it3 = c6792qJ1.b.iterator();
                                    long j9 = 0;
                                    while (it3.hasNext()) {
                                        long[] jArr = (long[]) it3.next();
                                        long j10 = jArr[0];
                                        j9 += BU2.m(j6 - j10, 0L, jArr[c] - j10);
                                    }
                                    j8 += j9;
                                    if (i3 >= ((ArrayList) c1219Ls1.R).size()) {
                                        if (c6792qJ1.d) {
                                            j3 = j7;
                                            if (c6792qJ1.c <= 0) {
                                                z2 = true;
                                                if (!z2) {
                                                    int length = c6792qJ1.a.length();
                                                    long j11 = c6792qJ1.c;
                                                    if (j11 <= 0 || j9 <= 0) {
                                                        j4 = j6;
                                                        i = 0;
                                                    } else {
                                                        boolean z4 = c6792qJ1.d;
                                                        if (z4 && j9 >= j11) {
                                                            i = length;
                                                            j4 = j6;
                                                        } else if (z4) {
                                                            j4 = j6;
                                                            i = (int) ((length * j9) / j11);
                                                        } else {
                                                            j4 = j6;
                                                            i = Math.min((int) (j9 / j3), length - 1);
                                                        }
                                                    }
                                                    if (i < length) {
                                                        String str3 = c6792qJ1.a;
                                                        if (i >= str3.length()) {
                                                            i4 = str3.length();
                                                        } else {
                                                            if (i < 0) {
                                                                i = 0;
                                                            }
                                                            while (i > 0 && !AbstractC5857mZ2.c(str3.charAt(i - 1))) {
                                                                i--;
                                                            }
                                                            i4 = i;
                                                        }
                                                        i3 = i5;
                                                    }
                                                    i5 = i6;
                                                    j7 = j3;
                                                    j6 = j4;
                                                    c = 1;
                                                }
                                            }
                                        } else {
                                            j3 = j7;
                                        }
                                        z2 = false;
                                        if (!z2) {
                                        }
                                    } else {
                                        j3 = j7;
                                    }
                                    j4 = j6;
                                    i5 = i6;
                                    j7 = j3;
                                    j6 = j4;
                                    c = 1;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                StringBuilder sb3 = new StringBuilder();
                                Iterator it4 = ((ArrayList) c1219Ls1.R).iterator();
                                int i7 = 0;
                                while (it4.hasNext()) {
                                    int i8 = i7 + 1;
                                    C6792qJ1 c6792qJ12 = (C6792qJ1) it4.next();
                                    if (i7 < i3) {
                                        if (c6792qJ12.d && c6792qJ12.c <= 0) {
                                            z = true;
                                            if (!z) {
                                                C2366Wt0.f(sb2, c6792qJ12.a);
                                            }
                                        }
                                        z = false;
                                        if (!z) {
                                        }
                                    } else if (i7 == i3) {
                                        C2366Wt0.f(sb2, c6792qJ12.a.substring(0, i4));
                                        C2366Wt0.f(sb3, c6792qJ12.a.substring(i4));
                                    } else {
                                        C2366Wt0.f(sb3, c6792qJ12.a);
                                    }
                                    i7 = i8;
                                }
                                C2366Wt0.f(sb3, str2);
                                String obj = AbstractC1564Pa2.s0(sb2.toString()).toString();
                                String obj2 = AbstractC1564Pa2.s0(sb3.toString()).toString();
                                c6542pJ1 = (obj.length() != 0 && obj2.length() >= 12) ? new C6542pJ1(obj, obj2, i3, ((ArrayList) c1219Ls1.R).size(), j8 / 1000) : null;
                            }
                        } finally {
                        }
                    }
                    this.I.b(j);
                    this.J = c6542pJ1 == null ? new C1727Qp1(c6542pJ1, Long.valueOf(j)) : null;
                    if (c6542pJ1 == null) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
                        int length2 = c6542pJ1.a.length();
                        int length3 = c6542pJ1.b.length();
                        int i9 = c6542pJ1.c + 1;
                        int i10 = c6542pJ1.d;
                        long j12 = c6542pJ1.e;
                        String str4 = c8237w6 == null ? "audio" : "turn";
                        StringBuilder p = AbstractC5894mj.p(length2, length3, "AGENTIC cut heard_chars=", " left_chars=", " line=");
                        AbstractC8195vw.x(p, i9, "/", i10, " played_ms=");
                        p.append(j12);
                        p.append(" via=");
                        p.append(str4);
                        interfaceC0543Ff0.l(p.toString());
                        return;
                    }
                    return;
                }
            }
            str = null;
            if (str == null) {
            }
            c1219Ls1 = this.I;
            long j52 = this.K;
            synchronized (c1219Ls1) {
            }
        }
        this.I.b(j);
        this.J = c6542pJ1 == null ? new C1727Qp1(c6542pJ1, Long.valueOf(j)) : null;
        if (c6542pJ1 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String str2;
        String str3;
        Object rk1;
        boolean add;
        if (!jSONObject2.optBoolean("success")) {
            return;
        }
        String P0 = P0(str, jSONObject);
        int hashCode = P0.hashCode();
        if (hashCode != -1329106259) {
            if (hashCode == 1628312290) {
                if (P0.equals("set_user_name")) {
                    str2 = "nameNow";
                    str3 = (String) this.b.c.get(str2);
                    if (str3 != null || str3.length() <= 0) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        return;
                    }
                    if (TX2.b(str, "run_tool")) {
                        try {
                            rk1 = new JSONObject(jSONObject.optString("args_json"));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object jSONObject3 = new JSONObject();
                        if (rk1 instanceof RK1) {
                            rk1 = jSONObject3;
                        }
                        JSONObject jSONObject4 = (JSONObject) rk1;
                        if (TX2.b(jSONObject.optString("text_arg"), "name")) {
                            jSONObject4.put("name", jSONObject.optString("text"));
                        }
                        jSONObject = jSONObject4;
                    }
                    String k = AbstractC8195vw.k("name", jSONObject);
                    if (k.length() == 0) {
                        return;
                    }
                    String a = this.b.a(str2, new C1727Qp1("name", k));
                    synchronized (this.V) {
                        add = this.V.add(a);
                    }
                    if (add) {
                        this.u0 = null;
                        this.r.l(AbstractC8195vw.j("AGENTIC prompt tail +", P0, " chars=", k.length(), " (the persona is not built again)"));
                        return;
                    }
                    return;
                }
                return;
            }
            if (hashCode != 1878204750 || !P0.equals("create_skill")) {
                return;
            }
        } else if (!P0.equals("install_skill")) {
            return;
        }
        str2 = "skillNow";
        str3 = (String) this.b.c.get(str2);
        if (str3 != null) {
        }
        str3 = null;
        if (str3 != null) {
        }
    }

    public final void t0(C6488p6 c6488p6) {
        ArrayList arrayList = this.o0;
        if (c6488p6.c == 2) {
            YK.y(arrayList, G1.b0);
        }
        arrayList.add(c6488p6);
        while (arrayList.size() > 3) {
            arrayList.remove(0);
        }
    }

    public final boolean u0(long j, String str, boolean z) {
        long j2;
        String sb;
        String str2;
        String str3;
        int size;
        int i;
        Iterator it;
        long j3;
        long j4;
        int i2;
        int i3;
        C6542pJ1 c6542pJ1;
        if (this.t0 || this.D0 != null || AbstractC2396Xa2.p(str)) {
            return false;
        }
        C1219Ls1 c1219Ls1 = this.I;
        synchronized (c1219Ls1) {
            try {
                StringBuilder sb2 = new StringBuilder();
                Iterator it2 = ((ArrayList) c1219Ls1.R).iterator();
                while (true) {
                    j2 = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    C6792qJ1 c6792qJ1 = (C6792qJ1) it2.next();
                    if (c6792qJ1.c > 0) {
                        C2366Wt0.f(sb2, c6792qJ1.a);
                    }
                }
                sb = sb2.toString();
            } finally {
            }
        }
        if (sb.length() == 0) {
            synchronized (this.C) {
                C1727Qp1 c1727Qp1 = this.J;
                if (c1727Qp1 != null) {
                    if (((Number) this.x.a()).longValue() - ((Number) c1727Qp1.O).longValue() > 4000) {
                        c1727Qp1 = null;
                    }
                    sb = (c1727Qp1 == null || (c6542pJ1 = (C6542pJ1) c1727Qp1.N) == null) ? null : c6542pJ1.a;
                }
            }
            if (sb == null) {
                sb = "";
            }
        }
        if (sb.length() == 0) {
            return false;
        }
        if (z) {
            C1219Ls1 c1219Ls12 = this.I;
            synchronized (c1219Ls12) {
                try {
                    Iterator it3 = ((ArrayList) c1219Ls12.R).iterator();
                    long j5 = 0;
                    while (it3.hasNext()) {
                        j5 += ((C6792qJ1) it3.next()).c;
                    }
                    if (j5 <= 0) {
                        str3 = "";
                    } else {
                        long m = BU2.m(j5 - (BU2.f(j, 0L) * 1000), 0L, j5);
                        long j6 = m - 4000000;
                        long j7 = 1500000 + m;
                        int i4 = c1219Ls12.Q;
                        long m2 = (i4 >= 20 ? BU2.m((c1219Ls12.P / 1000) / i4, 30L, 150L) : 65L) * 1000;
                        StringBuilder sb3 = new StringBuilder();
                        Iterator it4 = ((ArrayList) c1219Ls12.R).iterator();
                        long j8 = 0;
                        while (it4.hasNext()) {
                            C6792qJ1 c6792qJ12 = (C6792qJ1) it4.next();
                            long j9 = c6792qJ12.c;
                            if (j9 > j2) {
                                int length = c6792qJ12.a.length();
                                long j10 = j6 - j8;
                                long j11 = j7 - j8;
                                j8 += j9;
                                if (j11 <= 0 || j10 >= j9) {
                                    it = it4;
                                    j3 = j6;
                                    j4 = j7;
                                } else {
                                    String str4 = c6792qJ12.a;
                                    it = it4;
                                    j3 = j6;
                                    j4 = j7;
                                    long j12 = 100;
                                    int a = C1219Ls1.a(c6792qJ12, j10, length, (125 * m2) / j12);
                                    if (a >= str4.length()) {
                                        i2 = str4.length();
                                    } else {
                                        if (a < 0) {
                                            a = 0;
                                        }
                                        while (a > 0 && !AbstractC5857mZ2.c(str4.charAt(a - 1))) {
                                            a--;
                                        }
                                        i2 = a;
                                    }
                                    String str5 = c6792qJ12.a;
                                    int a2 = C1219Ls1.a(c6792qJ12, j11, length, (75 * m2) / j12);
                                    if (a2 >= str5.length()) {
                                        i3 = str5.length();
                                    } else {
                                        if (a2 < 0) {
                                            a2 = 0;
                                        }
                                        if (a2 != 0 && !AbstractC5857mZ2.c(str5.charAt(a2 - 1))) {
                                            while (a2 < str5.length() && !AbstractC5857mZ2.c(str5.charAt(a2))) {
                                                a2++;
                                            }
                                        }
                                        i3 = a2;
                                    }
                                    if (i3 > i2) {
                                        C2366Wt0.f(sb3, c6792qJ12.a.substring(i2, i3));
                                    }
                                }
                                it4 = it;
                                j2 = 0;
                                j6 = j3;
                                j7 = j4;
                            }
                        }
                        str3 = sb3.toString();
                    }
                } finally {
                }
            }
            str2 = str;
        } else {
            str2 = str;
            str3 = null;
        }
        boolean f = AbstractC9070zQ2.f(str2, sb, str3);
        if (f) {
            this.r.l("AGENTIC own voice chars=" + str.length() + " weak=" + z + " left_ms=" + j + " hers_chars=" + sb.length());
        } else if (str3 != null && 1 <= (size = AbstractC0054An.g(str).size()) && size < 3) {
            ArrayList g = AbstractC0054An.g(str);
            ArrayList g2 = AbstractC0054An.g(str3);
            if (g.isEmpty()) {
                i = 0;
            } else {
                Iterator it5 = g.iterator();
                i = 0;
                while (it5.hasNext()) {
                    String str6 = (String) it5.next();
                    if (!g2.isEmpty()) {
                        Iterator it6 = g2.iterator();
                        while (it6.hasNext()) {
                            String str7 = (String) it6.next();
                            if (TX2.b(str6, str7) ? true : (str6.length() < 4 || str7.length() < 4) ? false : AbstractC9070zQ2.d(str6, str7)) {
                                i++;
                                if (i < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
            int size2 = g2.size();
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.r;
            StringBuilder p = AbstractC5894mj.p(size, i, "AGENTIC own check miss words=", " found=", " near_words=");
            p.append(size2);
            p.append(" left_ms=");
            p.append(j);
            interfaceC0543Ff0.l(p.toString());
        }
        return f;
    }

    public final String v0(C8237w6 c8237w6) {
        Object rk1;
        StringBuffer stringBuffer = c8237w6.t;
        try {
            rk1 = k0(c8237w6.c, Q0(c8237w6, stringBuffer.toString()));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = stringBuffer.toString();
        }
        return (String) rk1;
    }

    public final void w0(C8237w6 c8237w6, String str) {
        StringBuilder sb = this.c0;
        sb.append(AbstractC1564Pa2.s0(str).toString());
        sb.append('\n');
        if (c8237w6.J == 2) {
            this.r.l("AGENTIC user spoke while tools were running — kept for the model");
            this.d0.o(C0589Fq2.a);
            return;
        }
        this.r.l(AbstractC8195vw.i("AGENTIC user spoke mid-job (model thinking, round=", c8237w6.p, ") - queued; ", c8237w6.r != null ? "the request in flight is stopped and" : "the next request is", " sent with his words"));
        c8237w6.s = true;
        c8237w6.a.d();
        i0().a();
        InterfaceC1974Sz0 interfaceC1974Sz0 = c8237w6.r;
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
    }

    public final List x0() {
        List q0;
        List list = this.g;
        synchronized (this.S) {
            q0 = SK.q0(this.S);
        }
        ArrayList d0 = SK.d0(q0, list);
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!this.f.contains((String) next)) {
                arrayList.add(next);
            }
        }
        return SK.E(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y0(CS cs, String str, boolean z) {
        Y6 y6;
        int i;
        C8741y7 c8741y7;
        boolean z2;
        long j;
        if (cs instanceof Y6) {
            y6 = (Y6) cs;
            int i2 = y6.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y6.V = i2 - Integer.MIN_VALUE;
                Object obj = y6.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = y6.V;
                if (i != 0) {
                    LX2.c(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    q13 q13Var = q13.W;
                    Z6 z6 = new Z6(this, str, null, 0);
                    y6.Q = this;
                    y6.R = z;
                    y6.S = currentTimeMillis;
                    y6.V = 1;
                    obj = q13Var.J(str, 2, z6, y6);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8741y7 = this;
                    z2 = z;
                    j = currentTimeMillis;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = y6.S;
                    z2 = y6.R;
                    c8741y7 = y6.Q;
                    LX2.c(obj);
                }
                BK1 bk1 = (BK1) obj;
                AbstractC3599dY2.d(y6.O);
                InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                StringBuilder n = AbstractC8195vw.n("AGENTIC respelt a line with Roman words for the voice ", bk1.b, " ms=", System.currentTimeMillis() - j);
                n.append(" ahead=");
                n.append(z2);
                interfaceC0543Ff0.l(n.toString());
                return bk1.a;
            }
        }
        y6 = new Y6(this, cs);
        Object obj2 = y6.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = y6.V;
        if (i != 0) {
        }
        BK1 bk12 = (BK1) obj2;
        AbstractC3599dY2.d(y6.O);
        InterfaceC0543Ff0 interfaceC0543Ff02 = c8741y7.r;
        StringBuilder n2 = AbstractC8195vw.n("AGENTIC respelt a line with Roman words for the voice ", bk12.b, " ms=", System.currentTimeMillis() - j);
        n2.append(" ahead=");
        n2.append(z2);
        interfaceC0543Ff02.l(n2.toString());
        return bk12.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a9 A[PHI: r10
      0x00a9: PHI (r10v9 java.lang.Object) = (r10v7 java.lang.Object), (r10v1 java.lang.Object) binds: [B:25:0x00a6, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z0(C8237w6 c8237w6, String str, CS cs) {
        C3488d7 c3488d7;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C1476Oe2 c1476Oe2;
        C8741y7 c8741y7;
        Throwable th;
        C1476Oe2 c1476Oe22;
        boolean z;
        if (cs instanceof C3488d7) {
            c3488d7 = (C3488d7) cs;
            int i2 = c3488d7.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3488d7.V = i2 - Integer.MIN_VALUE;
                obj = c3488d7.T;
                enumC7579tT = EnumC7579tT.N;
                i = c3488d7.V;
                if (i != 0) {
                    LX2.c(obj);
                    C7987v6 c7987v6 = c8237w6.a;
                    synchronized (c7987v6) {
                        c1476Oe2 = c7987v6.k;
                        c7987v6.k = null;
                    }
                    if (c1476Oe2 != null) {
                        if (TX2.b((String) c1476Oe2.O, str)) {
                            try {
                                ML ml = (ML) c1476Oe2.P;
                                c3488d7.Q = this;
                                c3488d7.R = str;
                                c3488d7.S = c1476Oe2;
                                c3488d7.V = 1;
                                Object x = ((NL) ml).x(c3488d7);
                                if (x == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c8741y7 = this;
                                obj = x;
                                c1476Oe22 = c1476Oe2;
                            } catch (Throwable th2) {
                                c8741y7 = this;
                                th = th2;
                                c1476Oe22 = c1476Oe2;
                                AbstractC3599dY2.d(c3488d7.O);
                                obj = new RK1(th);
                                ((BY) c1476Oe22.R).a();
                                z = obj instanceof RK1;
                                if (!z) {
                                }
                                c3488d7.Q = null;
                                c3488d7.R = null;
                                c3488d7.S = null;
                                c3488d7.V = 2;
                                obj = c8741y7.y0(c3488d7, str, false);
                                if (obj == enumC7579tT) {
                                }
                            }
                        } else {
                            c1476Oe2.k();
                        }
                    }
                    c8741y7 = this;
                    c3488d7.Q = null;
                    c3488d7.R = null;
                    c3488d7.S = null;
                    c3488d7.V = 2;
                    obj = c8741y7.y0(c3488d7, str, false);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                if (i != 1) {
                    if (i == 2) {
                        LX2.c(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1476Oe22 = c3488d7.S;
                str = c3488d7.R;
                c8741y7 = c3488d7.Q;
                try {
                    LX2.c(obj);
                } catch (Throwable th3) {
                    th = th3;
                    AbstractC3599dY2.d(c3488d7.O);
                    obj = new RK1(th);
                    ((BY) c1476Oe22.R).a();
                    z = obj instanceof RK1;
                    if (!z) {
                    }
                    c3488d7.Q = null;
                    c3488d7.R = null;
                    c3488d7.S = null;
                    c3488d7.V = 2;
                    obj = c8741y7.y0(c3488d7, str, false);
                    if (obj == enumC7579tT) {
                    }
                }
                ((BY) c1476Oe22.R).a();
                z = obj instanceof RK1;
                if (!z) {
                    if (z) {
                        return null;
                    }
                    return obj;
                }
                c3488d7.Q = null;
                c3488d7.R = null;
                c3488d7.S = null;
                c3488d7.V = 2;
                obj = c8741y7.y0(c3488d7, str, false);
                if (obj == enumC7579tT) {
                }
            }
        }
        c3488d7 = new C3488d7(this, cs);
        obj = c3488d7.T;
        enumC7579tT = EnumC7579tT.N;
        i = c3488d7.V;
        if (i != 0) {
        }
        ((BY) c1476Oe22.R).a();
        z = obj instanceof RK1;
        if (!z) {
        }
        c3488d7.Q = null;
        c3488d7.R = null;
        c3488d7.S = null;
        c3488d7.V = 2;
        obj = c8741y7.y0(c3488d7, str, false);
        if (obj == enumC7579tT) {
        }
    }
}
