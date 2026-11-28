package defpackage;

import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class EF1 implements InterfaceC1540Ou2 {
    public static final Set b0 = Collections.unmodifiableSet(EnumSet.of(DF1.O, DF1.P));
    public static final Set c0 = Collections.unmodifiableSet(EnumSet.of(DF1.N, DF1.Q, DF1.U, DF1.T, DF1.V));
    public static final C2645Zl d0;
    public static final C7401sl e0;
    public static final C1961Sw f0;
    public static final ExecutorC3081bU1 g0;
    public C4392gj A;
    public C5731m40 B;
    public N2 C;
    public C5731m40 D;
    public N2 E;
    public Uri F;
    public long G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long N;
    public int O;
    public O30 P;
    public final C5640li Q;
    public Throwable R;
    public boolean S;
    public ScheduledFuture T;
    public boolean U;
    public C1017Jt2 V;
    public C1017Jt2 W;
    public double X;
    public int Y;
    public int Z;
    public final C1575Pd1 a;
    public int a0;
    public final Executor b;
    public final ExecutorC3081bU1 c;
    public final C1961Sw d;
    public final C1961Sw e;
    public final Object f = new Object();
    public final boolean g;
    public DF1 h;
    public DF1 i;
    public int j;
    public C0358Dl k;
    public C0358Dl l;
    public long m;
    public C0358Dl n;
    public boolean o;
    public C1813Rl p;
    public C1813Rl q;
    public C2900am r;
    public final ArrayList s;
    public Integer t;
    public Integer u;
    public C5373kd2 v;
    public Surface w;
    public Surface x;
    public MediaMuxer y;
    public final C1575Pd1 z;

    /* JADX WARN: Type inference failed for: r0v12, types: [Sw, java.lang.Object] */
    static {
        C0254Cl c0254Cl = C0254Cl.e;
        WW j = WW.j(Arrays.asList(c0254Cl, C0254Cl.d, C0254Cl.c), new C4901il(c0254Cl, 1));
        C1476Oe2 a = C2645Zl.a();
        a.O = j;
        a.R = -1;
        C2645Zl j2 = a.j();
        d0 = j2;
        C4526hF2 a2 = C7401sl.a();
        a2.Q = -1;
        a2.O = j2;
        e0 = a2.g();
        new RuntimeException("The video frame producer became inactive before any data was received.");
        f0 = new Object();
        g0 = new ExecutorC3081bU1(AbstractC7102rY2.m());
    }

    public EF1(C7401sl c7401sl, C1961Sw c1961Sw, C1961Sw c1961Sw2) {
        this.g = KX.a.b(C5981n40.class) != null;
        this.h = DF1.N;
        this.i = null;
        this.j = 0;
        this.k = null;
        this.l = null;
        this.m = 0L;
        this.n = null;
        this.o = false;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = new ArrayList();
        this.t = null;
        this.u = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.Z = 1;
        this.F = Uri.EMPTY;
        this.G = 0L;
        this.H = 0L;
        this.I = Long.MAX_VALUE;
        this.J = Long.MAX_VALUE;
        this.K = Long.MAX_VALUE;
        this.L = Long.MAX_VALUE;
        this.M = 0L;
        this.N = 0L;
        this.O = 1;
        this.P = null;
        this.Q = new C5640li(60, (C1961Sw) null);
        this.R = null;
        this.S = false;
        this.a0 = 3;
        this.T = null;
        this.U = false;
        this.W = null;
        this.X = 0.0d;
        ExecutorC1143Kz0 m = AbstractC7102rY2.m();
        this.b = m;
        ExecutorC3081bU1 executorC3081bU1 = new ExecutorC3081bU1(m);
        this.c = executorC3081bU1;
        Integer valueOf = Integer.valueOf(c7401sl.c);
        C2645Zl c2645Zl = c7401sl.a;
        if (c2645Zl.d == -1) {
            if (c2645Zl == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            C1476Oe2 c1476Oe2 = new C1476Oe2(6);
            c1476Oe2.O = c2645Zl.a;
            c1476Oe2.P = c2645Zl.b;
            c1476Oe2.Q = c2645Zl.c;
            c1476Oe2.R = Integer.valueOf(c2645Zl.d);
            c1476Oe2.R = Integer.valueOf(d0.d);
            c2645Zl = c1476Oe2.j();
        }
        String str = c2645Zl == null ? " videoSpec" : "";
        C1393Nk c1393Nk = c7401sl.b;
        str = c1393Nk == null ? str.concat(" audioSpec") : str;
        if (!str.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        this.z = new C1575Pd1(new C7401sl(c2645Zl, c1393Nk, valueOf.intValue()));
        this.a = new C1575Pd1(new C0982Jl(this.j, l(this.h), null));
        this.d = c1961Sw;
        this.e = c1961Sw2;
        this.V = new C1017Jt2(c1961Sw, executorC3081bU1, m);
    }

    public static Object k(C1575Pd1 c1575Pd1) {
        try {
            return c1575Pd1.b().get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public static int l(DF1 df1) {
        return (df1 == DF1.R || df1 == DF1.T) ? 1 : 2;
    }

    public static boolean o(HF1 hf1, C0358Dl c0358Dl) {
        return c0358Dl != null && hf1.P == c0358Dl.Y;
    }

    public static void q(V30 v30) {
        if (v30 instanceof C5731m40) {
            C5731m40 c5731m40 = (C5731m40) v30;
            c5731m40.h.execute(new RunnableC2725a40(c5731m40, 5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x0087, B:40:0x0096, B:44:0x00a3, B:52:0x00b9, B:53:0x00c3, B:55:0x00c7, B:56:0x00cf, B:58:0x00ee, B:59:0x00fe, B:60:0x010a, B:62:0x0110, B:75:0x011f), top: B:13:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ee A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x0087, B:40:0x0096, B:44:0x00a3, B:52:0x00b9, B:53:0x00c3, B:55:0x00c7, B:56:0x00cf, B:58:0x00ee, B:59:0x00fe, B:60:0x010a, B:62:0x0110, B:75:0x011f), top: B:13:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0110 A[Catch: all -> 0x005d, LOOP:2: B:60:0x010a->B:62:0x0110, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x0087, B:40:0x0096, B:44:0x00a3, B:52:0x00b9, B:53:0x00c3, B:55:0x00c7, B:56:0x00cf, B:58:0x00ee, B:59:0x00fe, B:60:0x010a, B:62:0x0110, B:75:0x011f), top: B:13:0x0020, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(C0358Dl c0358Dl) {
        C1813Rl c1813Rl;
        Iterator it;
        if (this.y != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        boolean m = m();
        C5640li c5640li = this.Q;
        if (m && c5640li.c()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        O30 o30 = this.P;
        if (o30 == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.P = null;
            long M = o30.M();
            ArrayList arrayList = new ArrayList();
            while (!c5640li.c()) {
                O30 o302 = (O30) c5640li.a();
                if (o302.M() >= M) {
                    arrayList.add(o302);
                }
            }
            long size = o30.size();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                size += ((O30) it2.next()).size();
            }
            long j = this.M;
            int i = 2;
            if (j != 0 && size > j) {
                String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
                r(c0358Dl, 2, null);
                o30.close();
                return;
            }
            try {
                int i2 = ((C7401sl) k(this.z)).c;
                int i3 = 0;
                if (i2 == -1) {
                    C2900am c2900am = this.r;
                    int i4 = e0.c != 1 ? 0 : 1;
                    if (c2900am != null) {
                        int i5 = c2900am.b;
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 == 9) {
                                    i = 1;
                                }
                            }
                        }
                        MediaMuxer m2 = c0358Dl.m(i, new C1653Px(this, 2));
                        c1813Rl = this.q;
                        if (c1813Rl != null) {
                            x(c1813Rl);
                            m2.setOrientationHint(c1813Rl.b);
                        }
                        ((C7651tl) c0358Dl.T.N).getClass();
                        this.u = Integer.valueOf(m2.addTrack((MediaFormat) this.C.O));
                        if (m()) {
                            this.t = Integer.valueOf(m2.addTrack((MediaFormat) this.E.O));
                        }
                        m2.start();
                        this.y = m2;
                        I(o30, c0358Dl);
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            H((O30) it.next(), c0358Dl);
                        }
                        o30.close();
                    }
                    i = i4;
                    MediaMuxer m22 = c0358Dl.m(i, new C1653Px(this, 2));
                    c1813Rl = this.q;
                    if (c1813Rl != null) {
                    }
                    ((C7651tl) c0358Dl.T.N).getClass();
                    this.u = Integer.valueOf(m22.addTrack((MediaFormat) this.C.O));
                    if (m()) {
                    }
                    m22.start();
                    this.y = m22;
                    I(o30, c0358Dl);
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                    }
                    o30.close();
                }
                if (i2 == 1) {
                    i3 = 1;
                }
                i = i3;
                MediaMuxer m222 = c0358Dl.m(i, new C1653Px(this, 2));
                c1813Rl = this.q;
                if (c1813Rl != null) {
                }
                ((C7651tl) c0358Dl.T.N).getClass();
                this.u = Integer.valueOf(m222.addTrack((MediaFormat) this.C.O));
                if (m()) {
                }
                m222.start();
                this.y = m222;
                I(o30, c0358Dl);
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                o30.close();
            } catch (IOException e) {
                r(c0358Dl, 5, e);
                o30.close();
            }
        } catch (Throwable th) {
            try {
                o30.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a  */
    /* JADX WARN: Type inference failed for: r13v9, types: [Si, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(C0358Dl c0358Dl) {
        int i;
        C3397cl c3397cl;
        String str;
        C1801Ri c1801Ri;
        C7401sl c7401sl = (C7401sl) k(this.z);
        C2900am c2900am = this.r;
        int i2 = c7401sl.c;
        String str2 = i2 != 1 ? "audio/mp4a-latm" : "audio/vorbis";
        int i3 = (i2 != 1 ? "audio/mp4a-latm" : "audio/vorbis").equals("audio/mp4a-latm") ? 2 : -1;
        if (c2900am != null && (c3397cl = c2900am.e) != null) {
            str = c3397cl.b;
            if (!Objects.equals(str, "audio/none")) {
                i = c3397cl.f;
                if (i2 != -1) {
                    if (str2.equals(str) && i3 == i) {
                        i = i3;
                    }
                }
                if (str != null) {
                    throw new NullPointerException("Null mimeType");
                }
                C3397cl c3397cl2 = c3397cl != null ? c3397cl : null;
                C1393Nk c1393Nk = c7401sl.b;
                C1289Mk c1289Mk = (C1289Mk) (c3397cl2 != null ? new C7700tx0(2, c1393Nk, c3397cl2) : new C4804iM1(c1393Nk, 9)).get();
                if (this.A != null) {
                    s();
                }
                if (!c0358Dl.W) {
                    throw new AssertionError("Recording does not have audio enabled. Unable to create audio source for recording " + c0358Dl);
                }
                CF1 cf1 = (CF1) c0358Dl.Q.getAndSet(null);
                if (cf1 == null) {
                    throw new AssertionError("One-time audio source creation has already occurred for recording " + c0358Dl);
                }
                C4392gj a = cf1.a(c1289Mk, g0);
                this.A = a;
                String.format("Set up new audio source: 0x%x", Integer.valueOf(a.hashCode()));
                C1393Nk c1393Nk2 = c7401sl.b;
                if (c3397cl2 != null) {
                    c1801Ri = new C1801Ri(str, i, c1393Nk2, c1289Mk, c3397cl2);
                } else {
                    ?? obj = new Object();
                    obj.P = str;
                    obj.N = i;
                    obj.O = 1;
                    obj.Q = c1393Nk2;
                    obj.R = c1289Mk;
                    c1801Ri = obj;
                }
                C1186Lk c1186Lk = (C1186Lk) c1801Ri.get();
                getClass();
                C5731m40 c5731m40 = new C5731m40(this.b, c1186Lk);
                this.D = c5731m40;
                S30 s30 = c5731m40.f;
                if (!(s30 instanceof C4480h40)) {
                    throw new AssertionError("The EncoderInput of audio isn't a ByteBufferInput.");
                }
                C4392gj c4392gj = this.A;
                c4392gj.a.execute(new D7(5, c4392gj, (C4480h40) s30));
                return;
            }
        }
        i = i3;
        c3397cl = null;
        str = str2;
        if (str != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(C0358Dl c0358Dl, boolean z) {
        if (this.n != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        CP2 cp2 = c0358Dl.T;
        if (((C7651tl) cp2.N).a > 0) {
            this.M = Math.round(r1.a * 0.95d);
        } else {
            this.M = 0L;
        }
        C7651tl c7651tl = (C7651tl) cp2.N;
        if (c7651tl.b > 0) {
            this.N = TimeUnit.MILLISECONDS.toNanos(c7651tl.b);
        } else {
            this.N = 0L;
        }
        this.n = c0358Dl;
        int C = AbstractC8195vw.C(this.Z);
        boolean z2 = c0358Dl.W;
        if (C != 0) {
            if (C == 1) {
                this.Z = z2 ? 4 : 3;
            } else if (C == 2 || C == 3 || C == 4 || C == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state ".concat(AbstractC1815Rl1.o(this.Z)));
            }
        } else if (z2) {
            if (((C7401sl) k(this.z)).b.e == 0) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                if (this.n.X) {
                    if (this.D == null) {
                    }
                    this.Z = 4;
                }
                B(c0358Dl);
                this.Z = 4;
            } catch (C4643hj e) {
                e = e;
                this.Z = e instanceof C8458wz0 ? 5 : 6;
                this.R = e;
                E(c0358Dl, false);
                if (m()) {
                }
                this.B.k();
                C0358Dl c0358Dl2 = this.n;
                c0358Dl2.w(new AbstractC1956Su2(c0358Dl2.T, j()));
                if (z) {
                    return;
                } else {
                    return;
                }
            } catch (C8458wz0 e2) {
                e = e2;
                this.Z = e instanceof C8458wz0 ? 5 : 6;
                this.R = e;
                E(c0358Dl, false);
                if (m()) {
                }
                this.B.k();
                C0358Dl c0358Dl22 = this.n;
                c0358Dl22.w(new AbstractC1956Su2(c0358Dl22.T, j()));
                if (z) {
                }
            }
        }
        E(c0358Dl, false);
        if (m()) {
            C4392gj c4392gj = this.A;
            c4392gj.a.execute(new RunnableC3640dj(c4392gj, c0358Dl.S.get(), 0));
            this.D.k();
        }
        this.B.k();
        C0358Dl c0358Dl222 = this.n;
        c0358Dl222.w(new AbstractC1956Su2(c0358Dl222.T, j()));
        if (z || this.n != c0358Dl || this.o) {
            return;
        }
        if (m()) {
            this.D.e();
        }
        this.B.e();
        C0358Dl c0358Dl3 = this.n;
        c0358Dl3.w(new AbstractC1956Su2(c0358Dl3.T, j()));
    }

    public final void D(C0358Dl c0358Dl, final long j, int i, Exception exc) {
        if (this.n != c0358Dl || this.o) {
            return;
        }
        this.o = true;
        this.O = i;
        if (m()) {
            while (true) {
                C5640li c5640li = this.Q;
                if (c5640li.c()) {
                    break;
                } else {
                    c5640li.a();
                }
            }
            final C5731m40 c5731m40 = this.D;
            c5731m40.p.getClass();
            final long p = C0779Hm0.p();
            c5731m40.h.execute(new Runnable() { // from class: c40
                @Override // java.lang.Runnable
                public final void run() {
                    C5731m40 c5731m402 = C5731m40.this;
                    switch (AbstractC8195vw.C(c5731m402.C)) {
                        case 0:
                        case 3:
                        case 7:
                            return;
                        case 1:
                        case 2:
                            int i2 = c5731m402.C;
                            c5731m402.i(4);
                            Long l = (Long) c5731m402.s.getLower();
                            long longValue = l.longValue();
                            if (longValue == Long.MAX_VALUE) {
                                throw new AssertionError("There should be a \"start\" before \"stop\"");
                            }
                            long j2 = j;
                            if (j2 == -1 || j2 < longValue) {
                                j2 = p;
                            }
                            if (j2 < longValue) {
                                throw new AssertionError("The start time should be before the stop time.");
                            }
                            c5731m402.s = Range.create(l, Long.valueOf(j2));
                            AbstractC5285kH2.i(j2);
                            if (i2 == 3 && c5731m402.v != null) {
                                c5731m402.j();
                                return;
                            } else {
                                c5731m402.u = true;
                                c5731m402.w = AbstractC7102rY2.n().schedule(new RunnableC2725a40(c5731m402, 1), 1000L, TimeUnit.MILLISECONDS);
                                return;
                            }
                        case 4:
                        case 5:
                            c5731m402.i(1);
                            return;
                        case 6:
                        case 8:
                            throw new IllegalStateException("Encoder is released");
                        default:
                            throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m402.C)));
                    }
                }
            });
        }
        O30 o30 = this.P;
        if (o30 != null) {
            o30.close();
            this.P = null;
        }
        if (this.a0 != 2) {
            this.T = AbstractC7102rY2.n().schedule(new RunnableC4731i40(21, this, this.B), 1000L, TimeUnit.MILLISECONDS);
        } else {
            q(this.B);
        }
        final C5731m40 c5731m402 = this.B;
        c5731m402.p.getClass();
        final long p2 = C0779Hm0.p();
        c5731m402.h.execute(new Runnable() { // from class: c40
            @Override // java.lang.Runnable
            public final void run() {
                C5731m40 c5731m4022 = C5731m40.this;
                switch (AbstractC8195vw.C(c5731m4022.C)) {
                    case 0:
                    case 3:
                    case 7:
                        return;
                    case 1:
                    case 2:
                        int i2 = c5731m4022.C;
                        c5731m4022.i(4);
                        Long l = (Long) c5731m4022.s.getLower();
                        long longValue = l.longValue();
                        if (longValue == Long.MAX_VALUE) {
                            throw new AssertionError("There should be a \"start\" before \"stop\"");
                        }
                        long j2 = j;
                        if (j2 == -1 || j2 < longValue) {
                            j2 = p2;
                        }
                        if (j2 < longValue) {
                            throw new AssertionError("The start time should be before the stop time.");
                        }
                        c5731m4022.s = Range.create(l, Long.valueOf(j2));
                        AbstractC5285kH2.i(j2);
                        if (i2 == 3 && c5731m4022.v != null) {
                            c5731m4022.j();
                            return;
                        } else {
                            c5731m4022.u = true;
                            c5731m4022.w = AbstractC7102rY2.n().schedule(new RunnableC2725a40(c5731m4022, 1), 1000L, TimeUnit.MILLISECONDS);
                            return;
                        }
                    case 4:
                    case 5:
                        c5731m4022.i(1);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m4022.C)));
                }
            }
        });
    }

    public final void E(final C0358Dl c0358Dl, boolean z) {
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            C6041nJ0 b = OJ2.b(arrayList);
            if (!b.isDone()) {
                b.cancel(true);
            }
            arrayList.clear();
        }
        final int i = 0;
        arrayList.add(AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: wF1
            public final /* synthetic */ EF1 O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i) {
                    case 0:
                        EF1 ef1 = this.O;
                        C5731m40 c5731m40 = ef1.B;
                        C0556Fi1 c0556Fi1 = new C0556Fi1(ef1, c2165Uv, c0358Dl, 3, false);
                        ExecutorC3081bU1 executorC3081bU1 = ef1.c;
                        synchronized (c5731m40.b) {
                            c5731m40.q = c0556Fi1;
                            c5731m40.r = executorC3081bU1;
                        }
                        return "videoEncodingFuture";
                    default:
                        EF1 ef12 = this.O;
                        ef12.getClass();
                        C8953yy c8953yy = new C8953yy(3, ef12, c2165Uv);
                        C4392gj c4392gj = ef12.A;
                        ExecutorC3081bU1 executorC3081bU12 = ef12.c;
                        c4392gj.a.execute(new RunnableC3221c3(c4392gj, executorC3081bU12, new C6527pF2(12, ef12, c8953yy), 1));
                        C5731m40 c5731m402 = ef12.D;
                        C1476Oe2 c1476Oe2 = new C1476Oe2(ef12, c2165Uv, c8953yy, c0358Dl);
                        synchronized (c5731m402.b) {
                            c5731m402.q = c1476Oe2;
                            c5731m402.r = executorC3081bU12;
                        }
                        return "audioEncodingFuture";
                }
            }
        }));
        if (m() && !z) {
            final int i2 = 1;
            arrayList.add(AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: wF1
                public final /* synthetic */ EF1 O;

                {
                    this.O = this;
                }

                @Override // defpackage.InterfaceC2269Vv
                public final Object p(C2165Uv c2165Uv) {
                    switch (i2) {
                        case 0:
                            EF1 ef1 = this.O;
                            C5731m40 c5731m40 = ef1.B;
                            C0556Fi1 c0556Fi1 = new C0556Fi1(ef1, c2165Uv, c0358Dl, 3, false);
                            ExecutorC3081bU1 executorC3081bU1 = ef1.c;
                            synchronized (c5731m40.b) {
                                c5731m40.q = c0556Fi1;
                                c5731m40.r = executorC3081bU1;
                            }
                            return "videoEncodingFuture";
                        default:
                            EF1 ef12 = this.O;
                            ef12.getClass();
                            C8953yy c8953yy = new C8953yy(3, ef12, c2165Uv);
                            C4392gj c4392gj = ef12.A;
                            ExecutorC3081bU1 executorC3081bU12 = ef12.c;
                            c4392gj.a.execute(new RunnableC3221c3(c4392gj, executorC3081bU12, new C6527pF2(12, ef12, c8953yy), 1));
                            C5731m40 c5731m402 = ef12.D;
                            C1476Oe2 c1476Oe2 = new C1476Oe2(ef12, c2165Uv, c8953yy, c0358Dl);
                            synchronized (c5731m402.b) {
                                c5731m402.q = c1476Oe2;
                                c5731m402.r = executorC3081bU12;
                            }
                            return "audioEncodingFuture";
                    }
                }
            }));
        }
        OJ2.a(OJ2.b(arrayList), new C0123Be0(this, 23), AbstractC7102rY2.k());
    }

    public final void F() {
        C0358Dl c0358Dl = this.n;
        if (c0358Dl != null) {
            c0358Dl.w(new AbstractC1956Su2(c0358Dl.T, j()));
        }
    }

    public final void G(DF1 df1) {
        if (!b0.contains(this.h)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.h);
        }
        if (!c0.contains(df1)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + df1);
        }
        if (this.i != df1) {
            this.i = df1;
            this.a.e(new C0982Jl(this.j, l(df1), this.p));
        }
    }

    public final void H(O30 o30, C0358Dl c0358Dl) {
        long size = o30.size() + this.G;
        long j = this.M;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
            r(c0358Dl, 2, null);
            return;
        }
        long M = o30.M();
        long j2 = this.J;
        if (j2 == Long.MAX_VALUE) {
            this.J = M;
            String.format("First audio time: %d (%s)", Long.valueOf(M), AbstractC5285kH2.i(this.J));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(M - Math.min(this.I, j2));
            AbstractC9082zT2.h("There should be a previous data for adjusting the duration.", this.L != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(M - this.L) + nanos;
            long j3 = this.N;
            if (j3 != 0 && nanos2 > j3) {
                String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.N));
                r(c0358Dl, 9, null);
                return;
            }
        }
        this.y.writeSampleData(this.t.intValue(), o30.s(), o30.Z());
        this.G = size;
        this.L = M;
    }

    public final void I(O30 o30, C0358Dl c0358Dl) {
        if (this.u == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = o30.size() + this.G;
        long j = this.M;
        long j2 = 0;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
            r(c0358Dl, 2, null);
            return;
        }
        long M = o30.M();
        long j3 = this.I;
        if (j3 == Long.MAX_VALUE) {
            this.I = M;
            String.format("First video time: %d (%s)", Long.valueOf(M), AbstractC5285kH2.i(this.I));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(M - Math.min(j3, this.J));
            AbstractC9082zT2.h("There should be a previous data for adjusting the duration.", this.K != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(M - this.K) + nanos;
            long j4 = this.N;
            if (j4 != 0 && nanos2 > j4) {
                String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.N));
                r(c0358Dl, 9, null);
                return;
            }
            j2 = nanos;
        }
        this.y.writeSampleData(this.u.intValue(), o30.s(), o30.Z());
        this.G = size;
        this.H = j2;
        this.K = M;
        F();
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final void a(C5373kd2 c5373kd2) {
        c(c5373kd2, 1);
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final InterfaceC3888ei1 b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final void c(C5373kd2 c5373kd2, int i) {
        synchronized (this.f) {
            try {
                Objects.toString(this.h);
                if (this.h == DF1.V) {
                    z(DF1.N);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.execute(new RunnableC7775uF1(this, c5373kd2, i, 0));
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final InterfaceC8690xu2 d(InterfaceC0822Hx interfaceC0822Hx) {
        return new GF1(interfaceC0822Hx);
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final InterfaceC3888ei1 e() {
        return this.z;
    }

    @Override // defpackage.InterfaceC1540Ou2
    public final void f(int i) {
        this.c.execute(new RunnableC3369ce(this, i, 3));
    }

    public final void g(C5373kd2 c5373kd2, int i) {
        C0254Cl c0254Cl;
        if (c5373kd2.a()) {
            return;
        }
        C7525tF1 c7525tF1 = new C7525tF1(this);
        ExecutorC3081bU1 executorC3081bU1 = this.c;
        c5373kd2.c(executorC3081bU1, c7525tF1);
        GF1 gf1 = new GF1(c5373kd2.e.h());
        V10 v10 = c5373kd2.c;
        FF1 d = gf1.d(v10);
        Size size = c5373kd2.b;
        if (d == null) {
            c0254Cl = C0254Cl.i;
        } else {
            TreeMap treeMap = d.b;
            Map.Entry ceilingEntry = treeMap.ceilingEntry(size);
            if (ceilingEntry != null) {
                c0254Cl = (C0254Cl) ceilingEntry.getValue();
            } else {
                Map.Entry floorEntry = treeMap.floorEntry(size);
                c0254Cl = floorEntry != null ? (C0254Cl) floorEntry.getValue() : C0254Cl.i;
            }
        }
        Objects.toString(c0254Cl);
        Objects.toString(size);
        if (c0254Cl != C0254Cl.i) {
            C2900am a = gf1.a(c0254Cl, v10);
            this.r = a;
            if (a == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        Objects.toString(this.B);
        C1017Jt2 c1017Jt2 = this.V;
        c1017Jt2.c();
        OJ2.g((InterfaceFutureC8790yJ0) c1017Jt2.X).a(new RunnableC7775uF1(this, c5373kd2, i, 1), executorC3081bU1);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00cf. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011f A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:26:0x00c3, B:28:0x00c7, B:29:0x00cf, B:33:0x0157, B:53:0x00d8, B:55:0x00dc, B:57:0x00e2, B:60:0x00ed, B:63:0x00f9, B:64:0x0104, B:65:0x0117, B:67:0x011b, B:69:0x011f, B:70:0x012a, B:72:0x012e, B:74:0x0134, B:77:0x013c, B:79:0x0144, B:81:0x0148, B:84:0x0180, B:85:0x0187), top: B:25:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012a A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:26:0x00c3, B:28:0x00c7, B:29:0x00cf, B:33:0x0157, B:53:0x00d8, B:55:0x00dc, B:57:0x00e2, B:60:0x00ed, B:63:0x00f9, B:64:0x0104, B:65:0x0117, B:67:0x011b, B:69:0x011f, B:70:0x012a, B:72:0x012e, B:74:0x0134, B:77:0x013c, B:79:0x0144, B:81:0x0148, B:84:0x0180, B:85:0x0187), top: B:25:0x00c3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i) {
        C1748Qu2 c1748Qu2;
        boolean z;
        C0358Dl c0358Dl;
        if (this.n == null) {
            throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
        }
        MediaMuxer mediaMuxer = this.y;
        int i2 = 1;
        C0358Dl c0358Dl2 = null;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.y.release();
            } catch (IllegalStateException e) {
                e.getMessage();
                if (i == 0) {
                    i = 1;
                }
            }
            this.y = null;
        } else if (i == 0) {
            i = 8;
        }
        this.n.c(this.F);
        CP2 cp2 = this.n.T;
        C0462El j = j();
        Uri uri = this.F;
        AbstractC9082zT2.g(uri, "OutputUri cannot be null.");
        C8401wl c8401wl = new C8401wl(uri);
        C0358Dl c0358Dl3 = this.n;
        int i3 = 0;
        if (i == 0) {
            c1748Qu2 = new C1748Qu2(cp2, j, c8401wl, 0);
        } else {
            AbstractC9082zT2.d("An error type is required.", i != 0);
            c1748Qu2 = new C1748Qu2(cp2, j, c8401wl, i);
        }
        c0358Dl3.w(c1748Qu2);
        C0358Dl c0358Dl4 = this.n;
        this.n = null;
        this.o = false;
        this.t = null;
        this.u = null;
        this.s.clear();
        this.F = Uri.EMPTY;
        this.G = 0L;
        this.H = 0L;
        this.I = Long.MAX_VALUE;
        this.J = Long.MAX_VALUE;
        this.K = Long.MAX_VALUE;
        this.L = Long.MAX_VALUE;
        this.O = 1;
        this.R = null;
        this.X = 0.0d;
        while (true) {
            C5640li c5640li = this.Q;
            if (c5640li.c()) {
                break;
            } else {
                c5640li.a();
            }
        }
        x(null);
        int C = AbstractC8195vw.C(this.Z);
        if (C == 1) {
            throw new AssertionError("Incorrectly finalize recording when audio state is IDLING");
        }
        int i4 = 4;
        if (C == 2 || C == 3) {
            this.Z = 2;
            C4392gj c4392gj = this.A;
            c4392gj.a.execute(new Q9(c4392gj, 3));
        } else if (C == 4 || C == 5) {
            this.Z = 1;
        }
        synchronized (this.f) {
            try {
                if (this.k != c0358Dl4) {
                    throw new AssertionError("Active recording did not match finalized recording on finalize.");
                }
                this.k = null;
                switch (this.h.ordinal()) {
                    case 1:
                        z = false;
                        if (this.a0 != 3) {
                            c0358Dl = this.l;
                            this.l = null;
                            z(DF1.N);
                            i2 = 0;
                        } else if (this.g) {
                            this.x = null;
                            C5373kd2 c5373kd2 = this.v;
                            if (c5373kd2 == null || c5373kd2.a()) {
                                i2 = 0;
                            }
                            G(DF1.N);
                            c0358Dl = null;
                            i4 = 0;
                            i3 = i2;
                            i2 = i4;
                        } else if (this.B != null) {
                            i2 = 0;
                            i4 = 0;
                            c0358Dl2 = p(this.h);
                            c0358Dl = null;
                        } else {
                            c0358Dl = null;
                            i2 = 0;
                            i4 = i2;
                        }
                        break;
                    case 2:
                        z = true;
                        if (this.a0 != 3) {
                        }
                        break;
                    case 3:
                        throw new AssertionError("Unexpected state on finalize of recording: " + this.h);
                    case 4:
                    case 5:
                    case 6:
                        if (this.g) {
                            this.x = null;
                            C5373kd2 c5373kd22 = this.v;
                            if (c5373kd22 == null || c5373kd22.a()) {
                                i2 = 0;
                            }
                            z(DF1.N);
                            c0358Dl = null;
                            z = false;
                            i4 = 0;
                            i3 = i2;
                            i2 = i4;
                            break;
                        } else {
                            z(DF1.Q);
                            c0358Dl = null;
                            z = false;
                            i2 = 0;
                            i4 = i2;
                        }
                        break;
                    case 7:
                        c0358Dl = null;
                        z = false;
                        i4 = 0;
                        break;
                    default:
                        c0358Dl = null;
                        z = false;
                        i2 = 0;
                        i4 = i2;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 != 0) {
            g(this.v, this.Y);
            return;
        }
        if (i2 != 0) {
            u();
            return;
        }
        if (c0358Dl2 != null) {
            if (this.g) {
                throw new AssertionError("Attempt to start a pending recording while the Recorder is waiting for a new surface request.");
            }
            C(c0358Dl2, z);
        } else if (c0358Dl != null) {
            i(c0358Dl, i4);
        }
    }

    public final void i(C0358Dl c0358Dl, int i) {
        Uri uri = Uri.EMPTY;
        c0358Dl.c(uri);
        C0462El a = C0462El.a(0L, 0L, new C1497Ok(1, 0.0d, this.R));
        AbstractC9082zT2.g(uri, "OutputUri cannot be null.");
        C8401wl c8401wl = new C8401wl(uri);
        AbstractC9082zT2.d("An error type is required.", i != 0);
        c0358Dl.w(new C1748Qu2(c0358Dl.T, a, c8401wl, i));
    }

    public final C0462El j() {
        int i;
        long j = this.H;
        long j2 = this.G;
        int i2 = this.Z;
        int C = AbstractC8195vw.C(i2);
        if (C != 0) {
            i = 2;
            if (C != 2) {
                if (C != 3) {
                    i = 4;
                    if (C == 4) {
                        i = 3;
                    } else if (C != 5) {
                        throw new AssertionError("Invalid internal audio state: ".concat(AbstractC1815Rl1.o(i2)));
                    }
                } else {
                    C0358Dl c0358Dl = this.n;
                    if (c0358Dl != null && c0358Dl.S.get()) {
                        i = 5;
                    } else if (!this.S) {
                        i = 0;
                    }
                }
                return C0462El.a(j, j2, new C1497Ok(i, this.X, this.R));
            }
        }
        i = 1;
        return C0462El.a(j, j2, new C1497Ok(i, this.X, this.R));
    }

    public final boolean m() {
        return this.Z == 4;
    }

    public final boolean n() {
        C0358Dl c0358Dl = this.n;
        return c0358Dl != null && c0358Dl.X;
    }

    public final C0358Dl p(DF1 df1) {
        boolean z;
        if (df1 == DF1.P) {
            z = true;
        } else {
            if (df1 != DF1.O) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z = false;
        }
        if (this.k != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        C0358Dl c0358Dl = this.l;
        if (c0358Dl == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.k = c0358Dl;
        this.l = null;
        if (z) {
            z(DF1.S);
        } else {
            z(DF1.R);
        }
        return c0358Dl;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0010. Please report as an issue. */
    public final void r(C0358Dl c0358Dl, int i, IOException iOException) {
        boolean z;
        if (c0358Dl != this.n) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.f) {
            try {
                z = false;
                switch (this.h.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.h);
                    case 4:
                    case 5:
                        z(DF1.T);
                        z = true;
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        if (c0358Dl != this.k) {
                            throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            D(c0358Dl, -1L, i, iOException);
        }
    }

    public final void s() {
        C4392gj c4392gj = this.A;
        if (c4392gj == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.A = null;
        String.format("Releasing audio source: 0x%x", Integer.valueOf(c4392gj.hashCode()));
        OJ2.a(AbstractC4853iY2.b(new N2(c4392gj, 1)), new C2258Vs0(c4392gj, 14), AbstractC7102rY2.k());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000d. Please report as an issue. */
    public final void t(boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.f) {
            try {
                z2 = true;
                z3 = false;
                switch (this.h.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        break;
                    case 1:
                    case 2:
                        G(DF1.U);
                        break;
                    case 4:
                    case 5:
                        AbstractC9082zT2.h("In-progress recording shouldn't be null when in state " + this.h, this.n != null);
                        if (this.k != this.n) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        if (!n()) {
                            z(DF1.U);
                            z3 = true;
                            z2 = false;
                        }
                        break;
                    case 6:
                        z(DF1.U);
                        z2 = false;
                        break;
                    case 7:
                    default:
                        z2 = false;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if (z3) {
                D(this.n, -1L, 4, null);
            }
        } else if (z) {
            v();
        } else {
            u();
        }
    }

    public final void u() {
        C5731m40 c5731m40 = this.D;
        if (c5731m40 != null) {
            c5731m40.h.execute(new RunnableC2725a40(c5731m40, 4));
            this.D = null;
            this.E = null;
        }
        if (this.A != null) {
            s();
        }
        this.Z = 1;
        v();
    }

    public final void v() {
        C5373kd2 c5373kd2;
        C5731m40 c5731m40 = this.B;
        boolean z = true;
        if (c5731m40 != null) {
            C1017Jt2 c1017Jt2 = this.W;
            if (c1017Jt2 != null) {
                AbstractC9082zT2.h(null, ((C5731m40) c1017Jt2.S) == c5731m40);
                Objects.toString(this.B);
                this.W.i();
                this.W = null;
                this.B = null;
                this.C = null;
                y(null);
            } else {
                Objects.toString(c5731m40);
                C1017Jt2 c1017Jt22 = this.V;
                c1017Jt22.c();
                OJ2.g((InterfaceFutureC8790yJ0) c1017Jt22.X);
            }
        }
        synchronized (this.f) {
            try {
                switch (this.h.ordinal()) {
                    case 1:
                    case 2:
                        G(DF1.N);
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (n()) {
                            z = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        z(DF1.N);
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.U = false;
        if (!z || (c5373kd2 = this.v) == null || c5373kd2.a()) {
            return;
        }
        g(this.v, this.Y);
    }

    public final void w() {
        if (b0.contains(this.h)) {
            z(this.i);
        } else {
            throw new AssertionError("Cannot restore non-pending state when in state " + this.h);
        }
    }

    public final void x(C1813Rl c1813Rl) {
        Objects.toString(c1813Rl);
        this.p = c1813Rl;
        synchronized (this.f) {
            this.a.e(new C0982Jl(this.j, l(this.h), c1813Rl));
        }
    }

    public final void y(Surface surface) {
        int hashCode;
        if (this.w == surface) {
            return;
        }
        this.w = surface;
        synchronized (this.f) {
            if (surface != null) {
                try {
                    hashCode = surface.hashCode();
                } finally {
                }
            } else {
                hashCode = 0;
            }
            if (this.j != hashCode) {
                this.j = hashCode;
                this.a.e(new C0982Jl(hashCode, l(this.h), this.p));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(DF1 df1) {
        int i;
        DF1 df12 = this.h;
        if (df12 == df1) {
            throw new AssertionError("Attempted to transition to state " + df1 + ", but Recorder is already in state " + df1);
        }
        Objects.toString(df12);
        Objects.toString(df1);
        Set set = b0;
        if (set.contains(df1)) {
            if (!set.contains(this.h)) {
                if (!c0.contains(this.h)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.h);
                }
                DF1 df13 = this.h;
                this.i = df13;
                i = l(df13);
                this.h = df1;
                if (i == 0) {
                    i = l(df1);
                }
                this.a.e(new C0982Jl(this.j, i, this.p));
            }
        } else if (this.i != null) {
            this.i = null;
        }
        i = 0;
        this.h = df1;
        if (i == 0) {
        }
        this.a.e(new C0982Jl(this.j, i, this.p));
    }
}
