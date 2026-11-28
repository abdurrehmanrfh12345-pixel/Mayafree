package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.EnvironmentalReverb;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: Ox2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1552Ox2 {
    public static final long[] U2 = {400, 1500, 3000, 5000, 8000, 12000, 20000};
    public static final Set V2 = AbstractC7835uU1.h(3, 4, 8, 7, 22, 11, 23, 26, 27, 9, 19, 13);
    public int A;
    public final C6042nJ1 A0;
    public volatile C4804iM1 A1;
    public volatile long A2;
    public int B;
    public int B0;
    public volatile boolean B1;
    public volatile long B2;
    public volatile long C;
    public int C0;
    public volatile boolean C1;
    public volatile boolean C2;
    public volatile long D;
    public final C3230c50 D0;
    public long D1;
    public volatile F82 D2;
    public volatile long E;
    public final C3230c50 E0;
    public long E1;
    public volatile boolean E2;
    public volatile long F;
    public final C0232Cf1 F0;
    public final C3230c50 F1;
    public volatile long F2;
    public final C3428cs2 G;
    public final float[] G0;
    public volatile InterfaceC0439Ef0 G1;
    public final C9202zx2 G2;
    public final C5664lo H;
    public int H0;
    public final AtomicInteger H1;
    public volatile boolean H2;
    public C6164no I;
    public final float[] I0;
    public final AtomicLong I1;
    public volatile boolean I2;
    public long J;
    public final float[] J0;
    public volatile InterfaceC1063Kf0 J1;
    public volatile long J2;
    public final C3886ei K;
    public int K0;
    public volatile long K1;
    public volatile long K2;
    public volatile boolean L;
    public final C1627Pq1 L0;
    public final AtomicInteger L1;
    public volatile boolean L2;
    public final AudioManager M;
    public boolean M0;
    public final AtomicInteger M1;
    public volatile boolean M2;
    public volatile AudioRecord N;
    public C1523Oq1 N0;
    public volatile long N1;
    public volatile InterfaceC0439Ef0 N2;
    public volatile AudioRecord O;
    public boolean O0;
    public volatile boolean O1;
    public volatile InterfaceC0543Ff0 O2;
    public F82 P;
    public boolean P0;
    public int P1;
    public volatile int P2;
    public N91 Q;
    public volatile long Q0;
    public long Q1;
    public long Q2;
    public final int R;
    public int R0;
    public int R1;
    public int R2;
    public AcousticEchoCanceler S;
    public volatile int S0;
    public final P91 S1;
    public volatile int S2;
    public NoiseSuppressor T;
    public volatile int T0;
    public final AudioTimestamp T1;
    public volatile int T2;
    public AutomaticGainControl U;
    public ByteArrayOutputStream U0;
    public AudioRecord U1;
    public volatile AudioTrack V;
    public volatile Future V0;
    public final C1503Ol1 V1;
    public final int W;
    public final ExecutorService W0;
    public final C8513xC1 W1;
    public final ConcurrentLinkedQueue X;
    public final C3230c50 X0;
    public final C3907en0 X1;
    public final AtomicInteger Y;
    public int Y0;
    public final C7413so Y1;
    public F82 Z;
    public final ConcurrentLinkedQueue Z0;
    public final C3230c50[] Z1;
    public final Context a;
    public F82 a0;
    public final AtomicLong a1;
    public final C3230c50 a2;
    public final boolean b;
    public C9126ze2 b0;
    public volatile boolean b1;
    public volatile boolean b2;
    public final C1640Pt2 c;
    public W50 c0;
    public long c1;
    public final AtomicBoolean c2;
    public final InterfaceC0543Ff0 d;
    public volatile P61 d0;
    public boolean d1;
    public boolean d2;
    public final InterfaceC0543Ff0 e;
    public SharedPreferences.OnSharedPreferenceChangeListener e0;
    public volatile long e1;
    public volatile boolean e2;
    public final InterfaceC0543Ff0 f;
    public volatile boolean f0;
    public volatile boolean f1;
    public final AtomicInteger f2;
    public final InterfaceC0543Ff0 g;
    public volatile boolean g0;
    public volatile long g1;
    public final YG1 g2;
    public final InterfaceC0543Ff0 h;
    public volatile String h0;
    public long h1;
    public final C7952ux2 h2;
    public final InterfaceC0543Ff0 i;
    public volatile boolean i0;
    public long i1;
    public volatile long i2;
    public final AS j = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b).I(new C0847Id0(this)));
    public volatile boolean j0;
    public long j1;
    public int j2;
    public volatile boolean k;
    public final AtomicInteger k0;
    public long k1;
    public final AudioTimestamp k2;
    public volatile boolean l;
    public volatile boolean l0;
    public long l1;
    public int l2;
    public volatile float m;
    public volatile C1448Nx2 m0;
    public long m1;
    public boolean m2;
    public volatile boolean n;
    public int n0;
    public volatile long n1;
    public long n2;
    public volatile boolean o;
    public int o0;
    public volatile long o1;
    public volatile boolean o2;
    public volatile boolean p;
    public final C4804iM1 p0;
    public float p1;
    public volatile long p2;
    public volatile boolean q;
    public volatile F82 q0;
    public final C3230c50 q1;
    public volatile long q2;
    public volatile boolean r;
    public final C2979b5 r0;
    public int r1;
    public volatile long r2;
    public volatile boolean s;
    public final C6972r20 s0;
    public FL s1;
    public volatile boolean s2;
    public final T61 t;
    public boolean t0;
    public InterfaceC0439Ef0 t1;
    public volatile long t2;
    public volatile boolean u;
    public C4913io u0;
    public long u1;
    public volatile long u2;
    public volatile long v;
    public final WG1 v0;
    public final C8516xD0 v1;
    public long v2;
    public volatile float w;
    public long w0;
    public volatile boolean w1;
    public volatile int w2;
    public long x;
    public long x0;
    public final C0318Db x1;
    public final ReentrantLock x2;
    public final Object y;
    public boolean y0;
    public final C9202zx2 y1;
    public volatile boolean y2;
    public volatile int z;
    public final C5414ko z0;
    public final RM1 z1;
    public volatile int z2;

    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object, so] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, T61] */
    /* JADX WARN: Type inference failed for: r2v5, types: [lo, java.lang.Object] */
    public C1552Ox2(Context context, float f, boolean z, boolean z2, boolean z3, boolean z4, C1640Pt2 c1640Pt2, C4230g41 c4230g41, C4230g41 c4230g412, C4230g41 c4230g413, C4230g41 c4230g414, C4230g41 c4230g415, C4230g41 c4230g416) {
        this.a = context;
        this.b = z4;
        this.c = c1640Pt2;
        this.d = c4230g41;
        this.e = c4230g412;
        this.f = c4230g413;
        this.g = c4230g414;
        this.h = c4230g415;
        this.i = c4230g416;
        this.k = z;
        this.l = z2;
        this.m = BU2.k(f, 0.0f, 2.0f);
        this.q = z3;
        ?? obj = new Object();
        obj.a = 1;
        obj.d = -1.0f;
        this.t = obj;
        this.x = -1L;
        this.y = new Object();
        this.G = new C3428cs2();
        ?? obj2 = new Object();
        obj2.a = 0.05f;
        obj2.d = 1;
        this.H = obj2;
        this.K = new C3886ei();
        this.M = (AudioManager) context.getSystemService("audio");
        this.R = 16000;
        this.W = 24000;
        this.X = new ConcurrentLinkedQueue();
        this.Y = new AtomicInteger(0);
        this.d0 = P61.O;
        this.j0 = true;
        this.k0 = new AtomicInteger(0);
        this.n0 = -1;
        this.p0 = new C4804iM1(16);
        C2979b5 c2979b5 = new C2979b5(new Y4(new C4073fS(context)), new C9202zx2(this, 0));
        this.r0 = c2979b5;
        this.s0 = new C6972r20(new C5973n20(), c2979b5);
        this.u0 = new C4913io();
        this.v0 = new WG1();
        this.w0 = -1L;
        this.z0 = new C5414ko();
        this.A0 = new C6042nJ1();
        this.D0 = new C3230c50(1000L);
        this.E0 = new C3230c50(1000L);
        this.F0 = new C0232Cf1();
        this.G0 = new float[8];
        float[] fArr = new float[15];
        for (int i = 0; i < 15; i++) {
            fArr[i] = Float.NaN;
        }
        this.I0 = fArr;
        float[] fArr2 = new float[15];
        for (int i2 = 0; i2 < 15; i2++) {
            fArr2[i2] = Float.NaN;
        }
        this.J0 = fArr2;
        this.L0 = new C1627Pq1();
        this.W0 = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(16));
        this.R2 = 1;
        this.X0 = new C3230c50(2000L);
        this.Z0 = new ConcurrentLinkedQueue();
        this.a1 = new AtomicLong(0L);
        this.f1 = true;
        this.i1 = -1L;
        this.m1 = 48000L;
        this.n1 = Long.MIN_VALUE;
        this.o1 = Long.MIN_VALUE;
        this.p1 = -120.0f;
        this.q1 = new C3230c50(2000L);
        this.v1 = new C8516xD0();
        this.x1 = new C0318Db(this, 5);
        this.y1 = new C9202zx2(this, 3);
        this.z1 = new RM1(this, 15);
        this.A1 = new C4804iM1(new IE2(), 4);
        this.E1 = -2305843009213693952L;
        this.F1 = new C3230c50(1000L);
        this.H1 = new AtomicInteger(0);
        this.I1 = new AtomicLong(0L);
        this.S2 = 1;
        this.L1 = new AtomicInteger(0);
        this.M1 = new AtomicInteger(0);
        this.N1 = Long.MIN_VALUE;
        this.O1 = true;
        this.S1 = new P91(this.R);
        this.T1 = new AudioTimestamp();
        this.V1 = new C1503Ol1();
        this.W1 = new C8513xC1();
        this.X1 = new C3907en0(this.R);
        this.Y1 = new Object();
        C3230c50[] c3230c50Arr = new C3230c50[3];
        for (int i3 = 0; i3 < 3; i3++) {
            c3230c50Arr[i3] = new C3230c50(1000L);
        }
        this.Z1 = c3230c50Arr;
        this.a2 = new C3230c50(2000L);
        this.c2 = new AtomicBoolean(false);
        this.f2 = new AtomicInteger(0);
        this.g2 = new YG1(this.W);
        this.h2 = new C7952ux2(this);
        this.k2 = new AudioTimestamp();
        this.o2 = true;
        this.u2 = 24000L;
        this.x2 = new ReentrantLock();
        this.T2 = 1;
        this.G2 = new C9202zx2(this, 4);
        this.N2 = C7690tu2.R;
    }

    public static EnumC3389cj F(int i) {
        if (i == 1) {
            return EnumC3389cj.Q;
        }
        if (i == 2) {
            return EnumC3389cj.P;
        }
        if (i == 3 || i == 4) {
            return EnumC3389cj.O;
        }
        if (i == 7 || i == 26) {
            return EnumC3389cj.N;
        }
        return null;
    }

    public static long N(AudioTrack audioTrack) {
        try {
            return audioTrack.getPlaybackHeadPosition() & 4294967295L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static float V(float[] fArr) {
        float f = Float.NaN;
        for (float f2 : fArr) {
            if (!Float.isNaN(f2) && (Float.isNaN(f) || f2 > f)) {
                f = f2;
            }
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0237 A[Catch: all -> 0x01a0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:39:0x010a, B:42:0x0110, B:44:0x0114, B:46:0x0124, B:61:0x01a6, B:63:0x01aa, B:66:0x01af, B:68:0x01b7, B:70:0x01bb, B:73:0x01c4, B:75:0x01ce, B:93:0x0237, B:99:0x0253, B:185:0x01d6, B:188:0x01dd), top: B:38:0x010a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C1552Ox2 c1552Ox2, int i) {
        Long l;
        C5611la2 c5611la2;
        int i2;
        Object rk1;
        int i3;
        long j;
        int i4;
        long j2;
        Object rk12;
        String str;
        C0123Be0 c0123Be0;
        C0305Cx2 c0305Cx2;
        int i5 = 1;
        int i6 = 2;
        if (!c1552Ox2.U(250L)) {
            return;
        }
        try {
            FL fl = c1552Ox2.s1;
            if (fl != null && c1552Ox2.T2 == 3 && i == c1552Ox2.z2 && !c1552Ox2.C2) {
                long nanoTime = System.nanoTime() / 1000000;
                boolean z = c1552Ox2.C1;
                if (fl.a) {
                    try {
                        if (!fl.h && !z) {
                            try {
                                C0123Be0 c0123Be02 = AbstractC6914qo.a;
                                rk1 = AbstractC6914qo.b(fl.f);
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            C5611la2 c5611la22 = (C5611la2) rk1;
                            boolean z2 = c5611la22 != null && c5611la22.a >= 2000 && c5611la22.b >= -22.0f && c5611la22.c < 3 && (i3 = c5611la22.d) >= 0 && (i3 == 0 || c5611la22.e > 500);
                            if (fl.g && !fl.j && fl.a && !fl.d && !fl.h && z2 && nanoTime - fl.e >= fl.c) {
                                fl.h = true;
                                i2 = fl.f;
                                c5611la2 = c5611la22;
                                if (i2 == 0) {
                                    c1552Ox2.x2.unlock();
                                    if (i2 == 0) {
                                        return;
                                    }
                                    AbstractC6914qo.c(i2);
                                    q0("BARGE words wait extended ms=1500 his_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.a) : null) + " reads=" + (c5611la2 != null ? Integer.valueOf(c5611la2.d) : null) + " read_age_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.e) : null) + " - no fresh reading of his clip");
                                    c0305Cx2 = new C0305Cx2(c1552Ox2, i, i6);
                                } else {
                                    try {
                                        if (fl.a || z || c1552Ox2.R0 >= 2) {
                                            j = nanoTime;
                                        } else {
                                            j = nanoTime;
                                            if (System.nanoTime() - c1552Ox2.Q0 <= 400000000) {
                                                c1552Ox2.R0++;
                                                c1552Ox2.x2.unlock();
                                                q0("BARGE words wait extended ms=1250 why=still_talking n=" + c1552Ox2.R0 + " - his voice is on the clean mic");
                                                c1552Ox2.h(1250L, new C0305Cx2(c1552Ox2, i, i5));
                                                if (i2 == 0) {
                                                    return;
                                                }
                                                AbstractC6914qo.c(i2);
                                                q0("BARGE words wait extended ms=1500 his_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.a) : null) + " reads=" + (c5611la2 != null ? Integer.valueOf(c5611la2.d) : null) + " read_age_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.e) : null) + " - no fresh reading of his clip");
                                                c0305Cx2 = new C0305Cx2(c1552Ox2, i, i6);
                                            }
                                        }
                                        if (fl.g && !fl.j) {
                                            long j3 = j - fl.e;
                                            if (fl.a) {
                                                if (j3 >= fl.c + ((!fl.h || fl.i) ? 0L : 1500L)) {
                                                    fl.j = true;
                                                    if (fl.d) {
                                                        i4 = 2;
                                                    }
                                                    i4 = 3;
                                                }
                                            } else if (j3 >= fl.b) {
                                                fl.j = true;
                                                i4 = 3;
                                            }
                                            if (i4 == 1) {
                                                long nanoTime2 = (System.nanoTime() - c1552Ox2.B2) / 1000000;
                                                boolean z3 = c1552Ox2.y2;
                                                boolean z4 = fl.d;
                                                boolean z5 = fl.a;
                                                int i7 = fl.f;
                                                InterfaceC0439Ef0 interfaceC0439Ef0 = c1552Ox2.t1;
                                                try {
                                                    c1552Ox2.t1 = null;
                                                    if (i4 != 2 || z4) {
                                                        j2 = 0;
                                                    } else {
                                                        c1552Ox2.C2 = true;
                                                        j2 = c1552Ox2.z();
                                                    }
                                                    c1552Ox2.x2.unlock();
                                                    if (i2 != 0) {
                                                        AbstractC6914qo.c(i2);
                                                        q0("BARGE words wait extended ms=1500 his_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.a) : null) + " reads=" + (c5611la2 != null ? Integer.valueOf(c5611la2.d) : null) + " read_age_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.e) : null) + " - no fresh reading of his clip");
                                                        i6 = 2;
                                                        c1552Ox2.h(1500L, new C0305Cx2(c1552Ox2, i, i6));
                                                    }
                                                    int C = AbstractC8195vw.C(i4);
                                                    if (C == 1) {
                                                        if (z4) {
                                                            q0("BARGE words kept=false commit_ms=" + nanoTime2 + " then=cut why=words_timeout");
                                                            c1552Ox2.m0(interfaceC0439Ef0);
                                                            return;
                                                        }
                                                        c1552Ox2.D(j2, z3);
                                                        c1552Ox2.f.l(Float.valueOf(0.0f));
                                                        q0("BARGE cut by=local commit_ms=" + nanoTime2 + "");
                                                        synchronized (c1552Ox2.A0) {
                                                            c1552Ox2.A0.f++;
                                                        }
                                                        return;
                                                    }
                                                    if (C != i6) {
                                                        return;
                                                    }
                                                    if (!z5) {
                                                        h0(c1552Ox2, "no_words", null, true, i6);
                                                        return;
                                                    }
                                                    try {
                                                        rk12 = AbstractC6914qo.b(i7);
                                                    } catch (Throwable th2) {
                                                        rk12 = new RK1(th2);
                                                    }
                                                    C5611la2 c5611la23 = (C5611la2) (rk12 instanceof RK1 ? null : rk12);
                                                    if (!z && c5611la23 != null) {
                                                        long j4 = c5611la23.a;
                                                        if (j4 >= 2000 && c5611la23.c >= 3 && c5611la23.b >= -22.0f) {
                                                            q0("BARGE words kept=false commit_ms=" + nanoTime2 + " then=cut why=still_talking his_ms=" + Long.valueOf(j4) + " words=" + Integer.valueOf(c5611la23.c) + " own_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5611la23.b)}, 1)) + " reads=" + Integer.valueOf(c5611la23.d));
                                                            c1552Ox2.m0(interfaceC0439Ef0);
                                                            return;
                                                        }
                                                    }
                                                    C0123Be0 c0123Be03 = AbstractC6914qo.a;
                                                    if (i7 > 0 && (c0123Be0 = AbstractC6914qo.a) != null) {
                                                        ((C8176vr0) c0123Be0.O).r = "resumed";
                                                        ((C8176vr0) c0123Be0.O).q = i7;
                                                    }
                                                    if (c5611la23 == null) {
                                                        str = "";
                                                    } else {
                                                        str = " his_ms=" + c5611la23.a + " words=" + c5611la23.c + " reads=" + c5611la23.d + " read_age_ms=" + c5611la23.e;
                                                    }
                                                    h0(c1552Ox2, "words_timeout", str, false, 4);
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    l = null;
                                                    c1552Ox2.x2.unlock();
                                                    if (i2 != 0) {
                                                        AbstractC6914qo.c(i2);
                                                        q0("BARGE words wait extended ms=1500 his_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.a) : l) + " reads=" + (c5611la2 != null ? Integer.valueOf(c5611la2.d) : l) + " read_age_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.e) : l) + " - no fresh reading of his clip");
                                                        c1552Ox2.h(1500L, new C0305Cx2(c1552Ox2, i, 2));
                                                    }
                                                    throw th;
                                                }
                                            }
                                            c1552Ox2.x2.unlock();
                                            if (i2 == 0) {
                                                return;
                                            }
                                            AbstractC6914qo.c(i2);
                                            q0("BARGE words wait extended ms=1500 his_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.a) : null) + " reads=" + (c5611la2 != null ? Integer.valueOf(c5611la2.d) : null) + " read_age_ms=" + (c5611la2 != null ? Long.valueOf(c5611la2.e) : null) + " - no fresh reading of his clip");
                                            c0305Cx2 = new C0305Cx2(c1552Ox2, i, i6);
                                        }
                                        i4 = 1;
                                        if (i4 == 1) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        l = null;
                                    }
                                }
                                c1552Ox2.h(1500L, c0305Cx2);
                                return;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        l = null;
                        c5611la2 = null;
                        i2 = 0;
                        c1552Ox2.x2.unlock();
                        if (i2 != 0) {
                        }
                        throw th;
                    }
                }
                c5611la2 = null;
                i2 = 0;
                if (i2 == 0) {
                }
                c1552Ox2.h(1500L, c0305Cx2);
                return;
            }
            c1552Ox2.x2.unlock();
        } catch (Throwable th6) {
            th = th6;
            l = null;
            c5611la2 = null;
            i2 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(C1552Ox2 c1552Ox2, int i, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (c1552Ox2.U(250L)) {
            try {
                FL fl = c1552Ox2.s1;
                if (fl != null && c1552Ox2.T2 == 3 && i == c1552Ox2.z2 && !c1552Ox2.C2) {
                    if (fl.f != 0) {
                        C0123Be0 c0123Be0 = AbstractC6914qo.a;
                        if (AbstractC6914qo.f == fl.f) {
                            z3 = true;
                            long nanoTime = System.nanoTime() / 1000000;
                            if (fl.g && !fl.j && fl.a && !fl.d && !z3 && nanoTime - fl.e >= 1000) {
                                fl.j = true;
                                z4 = 3;
                                z5 = z4;
                                z = true;
                                c1552Ox2.x2.unlock();
                                boolean z6 = z5;
                                z5 = z;
                                z2 = z6;
                            }
                            z4 = true;
                            z5 = z4;
                            z = true;
                            c1552Ox2.x2.unlock();
                            boolean z62 = z5;
                            z5 = z;
                            z2 = z62;
                        }
                    }
                    z3 = false;
                    long nanoTime2 = System.nanoTime() / 1000000;
                    if (fl.g) {
                        fl.j = true;
                        z4 = 3;
                        z5 = z4;
                        z = true;
                        c1552Ox2.x2.unlock();
                        boolean z622 = z5;
                        z5 = z;
                        z2 = z622;
                    }
                    z4 = true;
                    z5 = z4;
                    z = true;
                    c1552Ox2.x2.unlock();
                    boolean z6222 = z5;
                    z5 = z;
                    z2 = z6222;
                }
                z = false;
                c1552Ox2.x2.unlock();
                boolean z62222 = z5;
                z5 = z;
                z2 = z62222;
            } catch (Throwable th) {
                c1552Ox2.x2.unlock();
                throw th;
            }
        } else {
            z2 = 1;
        }
        if (z5) {
            if (z2 == 3) {
                h0(c1552Ox2, "no_speech", null, false, 6);
            } else {
                c1552Ox2.h(BU2.f(j, 1L), new C0305Cx2(c1552Ox2, i, 4));
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:32|33|(1:160)(1:37)|(5:41|(1:43)(1:48)|44|45|(1:47))|(1:50)(1:159)|(1:52)(1:158)|53|54|55|56|(4:101|(1:103)(2:106|(20:108|(1:110)(1:154)|111|112|113|(13:115|116|117|(1:119)(1:150)|120|(1:149)(2:126|(1:148)(1:130))|131|132|(1:134)(1:147)|135|(2:144|(2:146|(2:139|(1:141)(1:142))(1:143)))|137|(0)(0))|151|116|117|(0)(0)|120|(1:122)|149|131|132|(0)(0)|135|(0)|137|(0)(0))(1:155))|104|105)(5:58|59|(1:(3:96|(1:98)(1:100)|99)(1:95))(1:61)|62|(3:64|65|(1:71)(3:67|68|69))(3:74|75|(2:77|(2:79|80)(2:81|82))(1:83)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|(1:(5:(1:(1:(5:12|13|(1:15)(2:19|(1:21)(1:22))|16|17)(2:184|185))(2:186|187))(2:188|189)|23|(2:24|(1:183)(2:26|(2:179|180)(2:28|(3:30|(3:161|162|(3:166|167|168)(2:164|165))(11:32|33|(1:160)(1:37)|(5:41|(1:43)(1:48)|44|45|(1:47))|(1:50)(1:159)|(1:52)(1:158)|53|54|55|56|(4:101|(1:103)(2:106|(20:108|(1:110)(1:154)|111|112|113|(13:115|116|117|(1:119)(1:150)|120|(1:149)(2:126|(1:148)(1:130))|131|132|(1:134)(1:147)|135|(2:144|(2:146|(2:139|(1:141)(1:142))(1:143)))|137|(0)(0))|151|116|117|(0)(0)|120|(1:122)|149|131|132|(0)(0)|135|(0)|137|(0)(0))(1:155))|104|105)(5:58|59|(1:(3:96|(1:98)(1:100)|99)(1:95))(1:61)|62|(3:64|65|(1:71)(3:67|68|69))(3:74|75|(2:77|(2:79|80)(2:81|82))(1:83))))|70)(7:169|170|(1:172)(1:178)|173|174|(1:176)|177))))|16|17)(1:190))(2:278|(4:285|195|196|(32:198|199|200|201|(1:203)|204|(1:206)|207|(1:271)(1:211)|212|213|214|215|216|217|(1:219)|220|221|222|223|(5:225|226|227|(1:229)|230)|234|235|236|(1:238)(3:246|(4:249|250|(1:252)(2:255|(1:257)(1:258))|253)|248)|239|(1:245)(1:243)|244|23|(3:24|(0)(0)|70)|16|17)(3:274|16|17))(2:282|(1:284)))|(1:192)(1:277)|193|194|195|196|(0)(0)))|286|6|(0)(0)|(0)(0)|193|194|195|196|(0)(0)|(2:(0)|(4:87|(5:89|13|(0)(0)|16|17)(0)|72|73))) */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0474, code lost:
    
        r6 = -6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0611, code lost:
    
        r5 = r19;
        r1 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0616, code lost:
    
        r4 = defpackage.W5.a;
        defpackage.W5.c("MIC read rc=" + r0 + " — reopening recorder");
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03f3 A[EDGE_INSN: B:183:0x03f3->B:16:0x03f3 BREAK  A[LOOP:0: B:24:0x03ab->B:70:0x03ab], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Type inference failed for: r0v44, types: [H10, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x065f -> B:13:0x0662). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(C1552Ox2 c1552Ox2, InterfaceC7329sT interfaceC7329sT, int i, F82 f82, CS cs) {
        C0409Dx2 c0409Dx2;
        int i2;
        int incrementAndGet;
        InterfaceC7329sT interfaceC7329sT2;
        int i3;
        Object e;
        int i4;
        C1552Ox2 c1552Ox22;
        C0589Fq2 c0589Fq2;
        int i5;
        boolean z;
        byte[] bArr;
        Object rk1;
        String str;
        C2979b5 c2979b5;
        boolean z2;
        EnumC7579tT enumC7579tT;
        int i6;
        InterfaceC7329sT interfaceC7329sT3;
        byte[] bArr2;
        H10 h10;
        C1552Ox2 c1552Ox23;
        int i7;
        C0409Dx2 c0409Dx22;
        int i8;
        int i9;
        int i10;
        Object rk12;
        AudioRecord audioRecord;
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        int i15;
        int i16;
        long j;
        int i17;
        C0409Dx2 c0409Dx23;
        H10 h102;
        InterfaceC7329sT interfaceC7329sT4;
        byte[] bArr3;
        long j2;
        long a;
        EnumC7579tT enumC7579tT2;
        int i18;
        int i19;
        C9204zy0 v;
        int i20;
        int i21;
        C0409Dx2 c0409Dx24;
        InterfaceC7329sT interfaceC7329sT5;
        EnumC7579tT enumC7579tT3;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        AudioRecord b0;
        C1552Ox2 c1552Ox24 = c1552Ox2;
        c1552Ox2.getClass();
        if (cs instanceof C0409Dx2) {
            c0409Dx2 = (C0409Dx2) cs;
            int i27 = c0409Dx2.a0;
            if ((i27 & Integer.MIN_VALUE) != 0) {
                c0409Dx2.a0 = i27 - Integer.MIN_VALUE;
                Object obj = c0409Dx2.Y;
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                i2 = c0409Dx2.a0;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj);
                    incrementAndGet = ((AtomicInteger) c1552Ox24.p0.O).incrementAndGet();
                    if (f82 == null || !f82.c()) {
                        interfaceC7329sT2 = interfaceC7329sT;
                        i3 = i;
                        i4 = incrementAndGet;
                        InterfaceC7329sT interfaceC7329sT6 = interfaceC7329sT2;
                        c1552Ox22 = c1552Ox24;
                        if (((AtomicInteger) c1552Ox22.p0.O).get() != i4) {
                            c0589Fq2 = c0589Fq22;
                            return c0589Fq2;
                        }
                        try {
                            Process.setThreadPriority(-19);
                        } catch (Throwable unused) {
                        }
                        byte[] bArr4 = new byte[i3];
                        boolean z4 = c1552Ox22.k;
                        boolean z5 = c1552Ox22.q;
                        boolean z6 = c1552Ox22.S != null;
                        int i28 = c1552Ox22.W;
                        String str2 = c1552Ox22.h0;
                        if (str2 == null) {
                            str2 = "comm";
                        }
                        String str3 = str2;
                        boolean M = c1552Ox22.M();
                        if (!c1552Ox22.M() || c1552Ox22.y()) {
                            i5 = i4;
                            z = false;
                        } else {
                            i5 = i4;
                            z = true;
                        }
                        try {
                            bArr = bArr4;
                            try {
                                rk1 = new Integer(c1552Ox22.M.getMode());
                            } catch (Throwable th) {
                                th = th;
                                rk1 = new RK1(th);
                                C0409Dx2 c0409Dx25 = c0409Dx2;
                                Integer num = new Integer(-9);
                                if (rk1 instanceof RK1) {
                                }
                                c0589Fq2 = c0589Fq22;
                                str = "Mic beech me band ho gaya — koi aur app mic use kar rahi hai?";
                                String str4 = "media=" + z4 + " guard=" + z5 + " aec=" + z6 + " play_rate=" + i28 + " src=" + str3 + " comm_mode=" + M + " per_turn=" + z + " audio_mode=" + rk1 + " barge=" + c1552Ox22.d0.N + " barge_route=" + c1552Ox22.f0;
                                File file = W5.a;
                                W5.c("AUDIO path " + str4);
                                Context context = c1552Ox22.a;
                                if (c1552Ox22.I == null) {
                                }
                                c1552Ox22.s0.j();
                                c2979b5 = c1552Ox22.r0;
                                String str5 = c1552Ox22.h0;
                                if (c2979b5.b()) {
                                }
                                c1552Ox22.t0 = z2;
                                List list = R61.a;
                                c1552Ox22.u0 = new C4913io(R61.b(c1552Ox22.h0));
                                if (c1552Ox22.f0) {
                                }
                                enumC7579tT = enumC7579tT4;
                                i6 = i3;
                                WG1 wg1 = c1552Ox22.v0;
                                wg1.i = 0;
                                wg1.j = -2305843009213693952L;
                                wg1.e = Long.MIN_VALUE;
                                C0232Cf1 c0232Cf1 = c1552Ox22.F0;
                                c0232Cf1.c = -120.0f;
                                c0232Cf1.d = Long.MIN_VALUE;
                                AbstractC6140ni.r(c1552Ox22.I0, Float.NaN);
                                AbstractC6140ni.r(c1552Ox22.J0, Float.NaN);
                                C1627Pq1 c1627Pq1 = c1552Ox22.L0;
                                c1627Pq1.l = -2305843009213693952L;
                                c1627Pq1.m = -2305843009213693952L;
                                c1552Ox22.N0 = null;
                                c1552Ox22.w0 = -1L;
                                c1552Ox22.y0 = false;
                                c1552Ox22.e2 = false;
                                c1552Ox22.b2 = false;
                                c1552Ox22.X1.b.clear();
                                C1503Ol1 c1503Ol1 = c1552Ox22.V1;
                                c1503Ol1.c = Long.MIN_VALUE;
                                c1503Ol1.d = Long.MIN_VALUE;
                                C8513xC1 c8513xC1 = c1552Ox22.W1;
                                c8513xC1.e = 0;
                                c8513xC1.f = 0;
                                c1552Ox22.Y1.c();
                                c1552Ox22.d2 = false;
                                c1552Ox22.U1 = null;
                                ?? obj2 = new Object();
                                int i29 = i6;
                                obj2.a = i29;
                                interfaceC7329sT3 = interfaceC7329sT6;
                                bArr2 = bArr;
                                h10 = obj2;
                                c1552Ox23 = c1552Ox22;
                                i7 = i29;
                                c0409Dx22 = c0409Dx25;
                                i8 = 0;
                                i9 = 0;
                                i10 = i5;
                                while (true) {
                                    if (!AbstractC5815mP0.d(interfaceC7329sT3)) {
                                    }
                                }
                                return c0589Fq2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bArr = bArr4;
                        }
                        C0409Dx2 c0409Dx252 = c0409Dx2;
                        Integer num2 = new Integer(-9);
                        if (rk1 instanceof RK1) {
                            rk1 = num2;
                        }
                        c0589Fq2 = c0589Fq22;
                        str = "Mic beech me band ho gaya — koi aur app mic use kar rahi hai?";
                        String str42 = "media=" + z4 + " guard=" + z5 + " aec=" + z6 + " play_rate=" + i28 + " src=" + str3 + " comm_mode=" + M + " per_turn=" + z + " audio_mode=" + rk1 + " barge=" + c1552Ox22.d0.N + " barge_route=" + c1552Ox22.f0;
                        try {
                            File file2 = W5.a;
                            W5.c("AUDIO path " + str42);
                        } catch (Throwable unused2) {
                        }
                        Context context2 = c1552Ox22.a;
                        if (c1552Ox22.I == null) {
                            try {
                                rk12 = new C6164no(context2);
                            } catch (Throwable th3) {
                                rk12 = new RK1(th3);
                            }
                            if (rk12 instanceof RK1) {
                                rk12 = null;
                            }
                            c1552Ox22.I = (C6164no) rk12;
                        }
                        try {
                            c1552Ox22.s0.j();
                        } catch (Throwable unused3) {
                        }
                        c2979b5 = c1552Ox22.r0;
                        String str52 = c1552Ox22.h0;
                        if (c2979b5.b()) {
                            z2 = false;
                        } else {
                            c2979b5.d = new C4913io(R61.b(str52));
                            if (c2979b5.b()) {
                                try {
                                    Y4 y4 = c2979b5.a;
                                    y4.getClass();
                                    y4.b.e(6, TX2.b(str52, "recognition") ? 119 : TX2.b(str52, "unprocessed") ? 60 : 79);
                                } catch (Throwable th4) {
                                    c2979b5.a("threw ".concat(th4.getClass().getSimpleName()));
                                }
                            }
                            WG1 wg12 = c2979b5.f;
                            z2 = false;
                            wg12.i = 0;
                            wg12.j = -2305843009213693952L;
                            wg12.e = Long.MIN_VALUE;
                            c2979b5.h.clear();
                        }
                        c1552Ox22.t0 = z2;
                        List list2 = R61.a;
                        c1552Ox22.u0 = new C4913io(R61.b(c1552Ox22.h0));
                        if (c1552Ox22.f0 || c1552Ox22.h0 == null) {
                            enumC7579tT = enumC7579tT4;
                            i6 = i3;
                        } else {
                            String str6 = c1552Ox22.h0;
                            int a2 = R61.a(c1552Ox22.h0);
                            long j3 = c1552Ox22.z0.a;
                            String f = XU2.f(c1552Ox22.F0.a);
                            String f2 = XU2.f(c1552Ox22.L0.a);
                            C1627Pq1 c1627Pq12 = c1552Ox22.L0;
                            int i30 = c1627Pq12.b;
                            String f3 = XU2.f(c1627Pq12.c);
                            String f4 = XU2.f(c1552Ox22.L0.f);
                            C1627Pq1 c1627Pq13 = c1552Ox22.L0;
                            int i31 = c1627Pq13.g;
                            String f5 = XU2.f(c1627Pq13.h);
                            c1552Ox22.r0.a.getClass();
                            int i32 = Z4.D.A;
                            int i33 = c1552Ox22.L0.i;
                            enumC7579tT = enumC7579tT4;
                            String f6 = XU2.f(-40.0f);
                            i6 = i3;
                            StringBuilder q = AbstractC5894mj.q("BARGE decider source=", a2, str6, " clean_floor_ms=", " grace_ms=");
                            q.append(j3);
                            q.append(" near_dbfs=");
                            q.append(f);
                            q.append(" pause_near_dbfs=");
                            q.append(f2);
                            q.append(" loud_evidence_ms=");
                            q.append(i30);
                            AbstractC3637di0.o(q, " loud_dbfs=", f3, " aec3_pause_near_dbfs=", f4);
                            q.append(" aec3_loud_evidence_ms=");
                            q.append(i31);
                            q.append(" aec3_live_pause_near_dbfs=");
                            q.append(f5);
                            q.append(" dtln_idle_tail_ms=");
                            q.append(i32);
                            q.append(" aec3_quiet_evidence_ms=");
                            q.append(i33);
                            q.append(" pitch=on pitch_clean_dbfs=");
                            q.append(f6);
                            q0(q.toString());
                            c1552Ox22 = c1552Ox22;
                        }
                        WG1 wg13 = c1552Ox22.v0;
                        wg13.i = 0;
                        wg13.j = -2305843009213693952L;
                        wg13.e = Long.MIN_VALUE;
                        C0232Cf1 c0232Cf12 = c1552Ox22.F0;
                        c0232Cf12.c = -120.0f;
                        c0232Cf12.d = Long.MIN_VALUE;
                        AbstractC6140ni.r(c1552Ox22.I0, Float.NaN);
                        AbstractC6140ni.r(c1552Ox22.J0, Float.NaN);
                        C1627Pq1 c1627Pq14 = c1552Ox22.L0;
                        c1627Pq14.l = -2305843009213693952L;
                        c1627Pq14.m = -2305843009213693952L;
                        c1552Ox22.N0 = null;
                        c1552Ox22.w0 = -1L;
                        c1552Ox22.y0 = false;
                        c1552Ox22.e2 = false;
                        c1552Ox22.b2 = false;
                        c1552Ox22.X1.b.clear();
                        C1503Ol1 c1503Ol12 = c1552Ox22.V1;
                        c1503Ol12.c = Long.MIN_VALUE;
                        c1503Ol12.d = Long.MIN_VALUE;
                        C8513xC1 c8513xC12 = c1552Ox22.W1;
                        c8513xC12.e = 0;
                        c8513xC12.f = 0;
                        c1552Ox22.Y1.c();
                        c1552Ox22.d2 = false;
                        c1552Ox22.U1 = null;
                        ?? obj22 = new Object();
                        int i292 = i6;
                        obj22.a = i292;
                        interfaceC7329sT3 = interfaceC7329sT6;
                        bArr2 = bArr;
                        h10 = obj22;
                        c1552Ox23 = c1552Ox22;
                        i7 = i292;
                        c0409Dx22 = c0409Dx252;
                        i8 = 0;
                        i9 = 0;
                        i10 = i5;
                        while (true) {
                            if (!AbstractC5815mP0.d(interfaceC7329sT3)) {
                            }
                        }
                        return c0589Fq2;
                    }
                    C0513Ex2 c0513Ex2 = new C0513Ex2(f82, null);
                    c0409Dx2.Q = c1552Ox24;
                    interfaceC7329sT2 = interfaceC7329sT;
                    c0409Dx2.R = interfaceC7329sT2;
                    i3 = i;
                    c0409Dx2.U = i3;
                    c0409Dx2.V = incrementAndGet;
                    c0409Dx2.a0 = 1;
                    e = AbstractC6067nP2.e(500L, c0513Ex2, c0409Dx2);
                    if (e == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            i8 = c0409Dx2.X;
                            i9 = c0409Dx2.W;
                            int i34 = c0409Dx2.V;
                            int i35 = c0409Dx2.U;
                            H10 h103 = c0409Dx2.T;
                            byte[] bArr5 = c0409Dx2.S;
                            InterfaceC7329sT interfaceC7329sT7 = c0409Dx2.R;
                            C1552Ox2 c1552Ox25 = c0409Dx2.Q;
                            LX2.c(obj);
                            bArr2 = bArr5;
                            c0589Fq2 = c0589Fq22;
                            str = "Mic beech me band ho gaya — koi aur app mic use kar rahi hai?";
                            i10 = i34;
                            i7 = i35;
                            interfaceC7329sT3 = interfaceC7329sT7;
                            c0409Dx22 = c0409Dx2;
                            c1552Ox23 = c1552Ox25;
                            h10 = h103;
                            enumC7579tT = enumC7579tT4;
                        } else {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i8 = c0409Dx2.X;
                                i9 = c0409Dx2.W;
                                int i36 = c0409Dx2.V;
                                int i37 = c0409Dx2.U;
                                H10 h104 = c0409Dx2.T;
                                byte[] bArr6 = c0409Dx2.S;
                                InterfaceC7329sT interfaceC7329sT8 = c0409Dx2.R;
                                C1552Ox2 c1552Ox26 = c0409Dx2.Q;
                                LX2.c(obj);
                                i25 = i36;
                                c0589Fq2 = c0589Fq22;
                                interfaceC7329sT3 = interfaceC7329sT8;
                                bArr2 = bArr6;
                                String str7 = "Mic beech me band ho gaya — koi aur app mic use kar rahi hai?";
                                i7 = i37;
                                c0409Dx22 = c0409Dx2;
                                h10 = h104;
                                enumC7579tT3 = enumC7579tT4;
                                c1552Ox23 = c1552Ox26;
                                b0 = c1552Ox23.b0(i7);
                                if (b0 != null) {
                                    c1552Ox23.W("reopen", str7);
                                } else {
                                    c1552Ox23.s(b0);
                                    if (AbstractC5815mP0.d(interfaceC7329sT3)) {
                                        str = str7;
                                        enumC7579tT = enumC7579tT3;
                                        i10 = i25;
                                    } else {
                                        c1552Ox23.x(b0);
                                    }
                                }
                                return c0589Fq2;
                            }
                            i8 = c0409Dx2.X;
                            i9 = c0409Dx2.W;
                            int i38 = c0409Dx2.V;
                            int i39 = c0409Dx2.U;
                            H10 h105 = c0409Dx2.T;
                            byte[] bArr7 = c0409Dx2.S;
                            InterfaceC7329sT interfaceC7329sT9 = c0409Dx2.R;
                            C1552Ox2 c1552Ox27 = c0409Dx2.Q;
                            LX2.c(obj);
                            bArr2 = bArr7;
                            c0589Fq2 = c0589Fq22;
                            interfaceC7329sT3 = interfaceC7329sT9;
                            i7 = i39;
                            c0409Dx22 = c0409Dx2;
                            c1552Ox23 = c1552Ox27;
                            h10 = h105;
                            str = "Mic beech me band ho gaya — koi aur app mic use kar rahi hai?";
                            enumC7579tT = enumC7579tT4;
                            i10 = i38;
                        }
                        while (true) {
                            if (!AbstractC5815mP0.d(interfaceC7329sT3)) {
                                break;
                            }
                            if (((AtomicInteger) c1552Ox23.p0.O).get() != i10) {
                                try {
                                    W5.c("MIC capture loop superseded - a newer one owns the mic");
                                    break;
                                } catch (Throwable unused4) {
                                }
                            } else {
                                AudioRecord audioRecord2 = c1552Ox23.O;
                                if (audioRecord2 == null) {
                                    audioRecord = c1552Ox23.N;
                                    if (audioRecord != null) {
                                        EnumC7579tT enumC7579tT5 = enumC7579tT;
                                        boolean z7 = c1552Ox23.f0 && c1552Ox23.h0 != null;
                                        if (!z7 && (i26 = h10.b) > 0) {
                                            int i40 = h10.c;
                                            C9204zy0 v2 = i26 > i40 ? BU2.v(i40, i26) : null;
                                            h10.b = 0;
                                            h10.c = 0;
                                            if (v2 != null) {
                                                c1552Ox23.L((v2.O + 1) - v2.N, AbstractC6140ni.m(bArr2, v2.N, v2.O + 1));
                                            }
                                        }
                                        int i41 = z7 ? h10.b : 0;
                                        int i42 = audioRecord.read(bArr2, i41, z7 ? Math.min(640, h10.a - h10.b) : bArr2.length);
                                        if (i42 <= 0) {
                                            int i43 = i8;
                                            int i44 = i42;
                                            i20 = i10;
                                            i21 = i7;
                                            c0409Dx24 = c0409Dx22;
                                            interfaceC7329sT5 = interfaceC7329sT3;
                                            enumC7579tT3 = enumC7579tT5;
                                            i9++;
                                            if (i44 > 0) {
                                                i23 = 1;
                                                i22 = i43;
                                            } else if (i44 == -6 || i9 >= 25) {
                                                i22 = i43;
                                                i23 = i22 < 1 ? 3 : 4;
                                            } else {
                                                i22 = i43;
                                                i23 = 2;
                                            }
                                            int C = AbstractC8195vw.C(i23);
                                            if (C != 1) {
                                                if (C == 2) {
                                                    break;
                                                }
                                                if (C == 3) {
                                                    c1552Ox23.x(audioRecord);
                                                    c1552Ox23.W("read rc=" + i44, str);
                                                    break;
                                                }
                                                i8 = i22;
                                                enumC7579tT = enumC7579tT3;
                                                i10 = i20;
                                                i7 = i21;
                                                c0409Dx22 = c0409Dx24;
                                                interfaceC7329sT3 = interfaceC7329sT5;
                                            } else {
                                                String str8 = str;
                                                i7 = i21;
                                                c0409Dx22 = c0409Dx24;
                                                interfaceC7329sT3 = interfaceC7329sT5;
                                                c0409Dx22.Q = c1552Ox23;
                                                c0409Dx22.R = interfaceC7329sT3;
                                                c0409Dx22.S = bArr2;
                                                c0409Dx22.T = h10;
                                                c0409Dx22.U = i7;
                                                c0409Dx22.V = i20;
                                                c0409Dx22.W = i9;
                                                c0409Dx22.X = i22;
                                                c0409Dx22.a0 = 3;
                                                if (AbstractC4040fJ2.d(20L, c0409Dx22) == enumC7579tT3) {
                                                    break;
                                                }
                                                i8 = i22;
                                                str = str8;
                                                enumC7579tT = enumC7579tT3;
                                                i10 = i20;
                                            }
                                        } else {
                                            if (!z7) {
                                                c1552Ox23.L(i42, bArr2);
                                                i16 = i8;
                                                i11 = i10;
                                                i12 = i7;
                                                c0409Dx23 = c0409Dx22;
                                                interfaceC7329sT4 = interfaceC7329sT3;
                                                enumC7579tT2 = enumC7579tT5;
                                            } else {
                                                if (((AtomicInteger) c1552Ox23.p0.O).get() != i10) {
                                                    break;
                                                }
                                                AudioTimestamp audioTimestamp = c1552Ox23.T1;
                                                AudioRecord audioRecord3 = c1552Ox23.U1;
                                                P91 p91 = c1552Ox23.S1;
                                                i11 = i10;
                                                i12 = i7;
                                                if (audioRecord != audioRecord3) {
                                                    c1552Ox23.U1 = audioRecord;
                                                    p91.b = 0L;
                                                    i13 = 0;
                                                    p91.h = 0;
                                                    p91.i = 0;
                                                    p91.j = false;
                                                    p91.d = 0L;
                                                    p91.e = 0L;
                                                } else {
                                                    i13 = 0;
                                                }
                                                long nanoTime = System.nanoTime();
                                                if (audioRecord.getTimestamp(audioTimestamp, i13) == 0) {
                                                    z3 = true;
                                                    i14 = i42 / 2;
                                                    long j4 = audioTimestamp.framePosition;
                                                    i15 = i42;
                                                    long j5 = audioTimestamp.nanoTime;
                                                    i16 = i8;
                                                    j = p91.b;
                                                    if (i14 >= 0) {
                                                        c0409Dx23 = c0409Dx22;
                                                        h102 = h10;
                                                        i17 = 0;
                                                    } else {
                                                        i17 = i14;
                                                        c0409Dx23 = c0409Dx22;
                                                        h102 = h10;
                                                    }
                                                    p91.b = i17 + j;
                                                    interfaceC7329sT4 = interfaceC7329sT3;
                                                    bArr3 = bArr2;
                                                    long f7 = BU2.f(i14, 0L) * 1000000000;
                                                    int i45 = p91.a;
                                                    long j6 = nanoTime - (f7 / i45);
                                                    long j7 = p91.c;
                                                    j2 = j6 - j7;
                                                    if (z3 || j5 <= 0 || j5 - nanoTime > 5000000) {
                                                        a = p91.a(j, j2, false);
                                                    } else {
                                                        long j8 = (((j - j4) * 1000000000) / i45) + j5;
                                                        long j9 = j6 - j8;
                                                        if (j9 < -20000000 || j9 > 1000000000) {
                                                            a = p91.a(j, j2, false);
                                                        } else {
                                                            p91.c = ((j9 - j7) / 8) + j7;
                                                            a = p91.a(j, j8, true);
                                                        }
                                                    }
                                                    enumC7579tT2 = enumC7579tT5;
                                                    if (c1552Ox23.o(a, bArr3, i41, i15)) {
                                                        h10 = h102;
                                                    } else {
                                                        h10 = h102;
                                                        h10.c = i41 + i15;
                                                    }
                                                    i18 = i41 + i15;
                                                    h10.b = i18;
                                                    i19 = h10.a;
                                                    if (i18 >= i19) {
                                                        int i46 = h10.c;
                                                        h10.b = 0;
                                                        h10.c = 0;
                                                        if (i46 < i19) {
                                                            v = BU2.v(i46, i19);
                                                            if (v != null) {
                                                                int i47 = v.N;
                                                                if (i47 == 0) {
                                                                    bArr2 = bArr3;
                                                                    c1552Ox23.L(bArr2.length, bArr2);
                                                                } else {
                                                                    bArr2 = bArr3;
                                                                    c1552Ox23.L((v.O + 1) - v.N, AbstractC6140ni.m(bArr2, i47, v.O + 1));
                                                                }
                                                            } else {
                                                                bArr2 = bArr3;
                                                            }
                                                        }
                                                    }
                                                    v = null;
                                                    if (v != null) {
                                                    }
                                                }
                                                z3 = false;
                                                i14 = i42 / 2;
                                                long j42 = audioTimestamp.framePosition;
                                                i15 = i42;
                                                long j52 = audioTimestamp.nanoTime;
                                                i16 = i8;
                                                j = p91.b;
                                                if (i14 >= 0) {
                                                }
                                                p91.b = i17 + j;
                                                interfaceC7329sT4 = interfaceC7329sT3;
                                                bArr3 = bArr2;
                                                long f72 = BU2.f(i14, 0L) * 1000000000;
                                                int i452 = p91.a;
                                                long j62 = nanoTime - (f72 / i452);
                                                long j72 = p91.c;
                                                j2 = j62 - j72;
                                                if (z3) {
                                                }
                                                a = p91.a(j, j2, false);
                                                enumC7579tT2 = enumC7579tT5;
                                                if (c1552Ox23.o(a, bArr3, i41, i15)) {
                                                }
                                                i18 = i41 + i15;
                                                h10.b = i18;
                                                i19 = h10.a;
                                                if (i18 >= i19) {
                                                }
                                                v = null;
                                                if (v != null) {
                                                }
                                            }
                                            enumC7579tT = enumC7579tT2;
                                            i10 = i11;
                                            i7 = i12;
                                            i8 = i16;
                                            c0409Dx22 = c0409Dx23;
                                            interfaceC7329sT3 = interfaceC7329sT4;
                                            i9 = 0;
                                        }
                                    } else {
                                        c0409Dx22.Q = c1552Ox23;
                                        c0409Dx22.R = interfaceC7329sT3;
                                        c0409Dx22.S = bArr2;
                                        c0409Dx22.T = h10;
                                        c0409Dx22.U = i7;
                                        c0409Dx22.V = i10;
                                        c0409Dx22.W = i9;
                                        c0409Dx22.X = i8;
                                        c0409Dx22.a0 = 2;
                                        EnumC7579tT enumC7579tT6 = enumC7579tT;
                                        if (AbstractC4040fJ2.d(20L, c0409Dx22) == enumC7579tT6) {
                                            return enumC7579tT6;
                                        }
                                        enumC7579tT = enumC7579tT6;
                                    }
                                } else {
                                    c1552Ox23.O = null;
                                    int i48 = h10.b;
                                    int i49 = h10.c;
                                    C9204zy0 v3 = i48 > i49 ? BU2.v(i49, i48) : null;
                                    h10.b = 0;
                                    h10.c = 0;
                                    if (v3 != null) {
                                        c1552Ox23.L((v3.O + 1) - v3.N, AbstractC6140ni.m(bArr2, v3.N, v3.O + 1));
                                    }
                                    R91.a.b(audioRecord2, null, 2500);
                                }
                            }
                        }
                        return c0589Fq2;
                    }
                    int i50 = c0409Dx2.V;
                    int i51 = c0409Dx2.U;
                    InterfaceC7329sT interfaceC7329sT10 = c0409Dx2.R;
                    C1552Ox2 c1552Ox28 = c0409Dx2.Q;
                    LX2.c(obj);
                    incrementAndGet = i50;
                    c1552Ox24 = c1552Ox28;
                    i3 = i51;
                    interfaceC7329sT2 = interfaceC7329sT10;
                    e = obj;
                }
                boolean z8 = e == null;
                File file3 = W5.a;
                W5.c("MIC capture loop waited for the one before it left=" + z8);
                i4 = incrementAndGet;
                InterfaceC7329sT interfaceC7329sT62 = interfaceC7329sT2;
                c1552Ox22 = c1552Ox24;
                if (((AtomicInteger) c1552Ox22.p0.O).get() != i4) {
                }
            }
        }
        c0409Dx2 = new C0409Dx2(c1552Ox24, cs);
        Object obj3 = c0409Dx2.Y;
        EnumC7579tT enumC7579tT42 = EnumC7579tT.N;
        i2 = c0409Dx2.a0;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        if (i2 != 0) {
        }
        if (e == null) {
        }
        File file32 = W5.a;
        W5.c("MIC capture loop waited for the one before it left=" + z8);
        i4 = incrementAndGet;
        InterfaceC7329sT interfaceC7329sT622 = interfaceC7329sT2;
        c1552Ox22 = c1552Ox24;
        if (((AtomicInteger) c1552Ox22.p0.O).get() != i4) {
        }
        c1552Ox23.x(audioRecord);
        h10.b = 0;
        h10.c = 0;
        c0409Dx22 = c0409Dx24;
        c0409Dx22.Q = c1552Ox23;
        interfaceC7329sT3 = interfaceC7329sT5;
        c0409Dx22.R = interfaceC7329sT3;
        c0409Dx22.S = bArr2;
        c0409Dx22.T = h10;
        i7 = i21;
        c0409Dx22.U = i7;
        c0409Dx22.V = i20;
        c0409Dx22.W = 0;
        c0409Dx22.X = i24;
        c0409Dx22.a0 = 4;
        if (AbstractC4040fJ2.d(400L, c0409Dx22) != enumC7579tT3) {
            i25 = i20;
            i8 = i24;
            i9 = 0;
            b0 = c1552Ox23.b0(i7);
            if (b0 != null) {
            }
            return c0589Fq2;
        }
        return enumC7579tT3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(11:5|6|(1:(1:9)(2:42|43))(4:44|(2:50|(1:52))|33|34)|10|(9:13|14|(1:16)(1:37)|17|18|(1:20)|21|(2:23|(2:25|26)(1:28))(1:29)|11)|41|30|31|32|33|34))|53|6|(0)(0)|10|(1:11)|41|30|31|32|33|34) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C1552Ox2 c1552Ox2, CS cs) {
        C0617Fx2 c0617Fx2;
        int i;
        long currentTimeMillis;
        C1552Ox2 c1552Ox22;
        QG1 obj;
        Object rk1;
        c1552Ox2.getClass();
        if (cs instanceof C0617Fx2) {
            c0617Fx2 = (C0617Fx2) cs;
            int i2 = c0617Fx2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0617Fx2.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c0617Fx2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0617Fx2.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj2);
                    if (!c1552Ox2.u && c1552Ox2.M() && !c1552Ox2.L2) {
                        currentTimeMillis = System.currentTimeMillis();
                        c1552Ox2.I("turn");
                        if (c1552Ox2.u) {
                            c1552Ox22 = c1552Ox2;
                            obj = new Object();
                        }
                    }
                    return c0589Fq2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                currentTimeMillis = c0617Fx2.S;
                QG1 qg1 = c0617Fx2.R;
                C1552Ox2 c1552Ox23 = c0617Fx2.Q;
                LX2.c(obj2);
                c1552Ox22 = c1552Ox23;
                obj = qg1;
                while (System.currentTimeMillis() - currentTimeMillis < 300) {
                    try {
                        rk1 = Boolean.valueOf(c1552Ox22.M.getMode() == 3);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj3 = Boolean.TRUE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj3;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    obj.N = booleanValue;
                    if (booleanValue) {
                        break;
                    }
                    c0617Fx2.Q = c1552Ox22;
                    c0617Fx2.R = obj;
                    c0617Fx2.S = currentTimeMillis;
                    c0617Fx2.V = 1;
                    if (AbstractC4040fJ2.d(10L, c0617Fx2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                File file = W5.a;
                W5.c("COMM in force=" + obj.N + " after " + currentTimeMillis2 + " ms");
                return c0589Fq2;
            }
        }
        c0617Fx2 = new C0617Fx2(c1552Ox2, cs);
        Object obj22 = c0617Fx2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0617Fx2.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        while (System.currentTimeMillis() - currentTimeMillis < 300) {
        }
        long currentTimeMillis22 = System.currentTimeMillis() - currentTimeMillis;
        File file2 = W5.a;
        W5.c("COMM in force=" + obj.N + " after " + currentTimeMillis22 + " ms");
        return c0589Fq22;
    }

    public static final void e(C1552Ox2 c1552Ox2, byte[] bArr, int i, AudioTrack audioTrack, boolean z) {
        boolean z2;
        long j;
        long j2;
        C7952ux2 c7952ux2;
        VG1 vg1;
        int i2;
        boolean z3;
        long j3;
        long j4;
        Object rk1;
        C1552Ox2 c1552Ox22 = c1552Ox2;
        c1552Ox2.getClass();
        if (i <= 0 || audioTrack == null) {
            return;
        }
        c1552Ox22.e0(true);
        int i3 = i / 2;
        long nanoTime = System.nanoTime();
        try {
            z2 = audioTrack.getTimestamp(c1552Ox22.k2);
        } catch (Throwable unused) {
            z2 = false;
        }
        long N = N(audioTrack);
        YG1 yg1 = c1552Ox22.g2;
        AudioTimestamp audioTimestamp = c1552Ox22.k2;
        long j5 = audioTimestamp.framePosition;
        long j6 = audioTimestamp.nanoTime;
        C7952ux2 c7952ux22 = c1552Ox22.h2;
        int i4 = (i3 * 2) / 2;
        if (i4 <= 0) {
            yg1.getClass();
            i2 = i3;
            j4 = nanoTime;
        } else {
            VG1 vg12 = yg1.c;
            long j7 = vg12.b;
            int i5 = i4 * 2;
            int i6 = i5 / 2;
            XG1 xg1 = yg1.d;
            if (i6 <= 0) {
                xg1.getClass();
                vg1 = vg12;
                i2 = i3;
                j = j6;
                j2 = j5;
                z3 = z2;
                j3 = N;
                c7952ux2 = c7952ux22;
            } else {
                j = j6;
                if (j7 != xg1.P) {
                    xg1.O = j7;
                    xg1.P = j7;
                }
                int i7 = xg1.N;
                int i8 = i6 - i7;
                j2 = j5;
                if (i8 < 0) {
                    i8 = 0;
                }
                long j8 = i8 + j7;
                int i9 = i8 * 2;
                int i10 = i6 - i8;
                c7952ux2 = c7952ux22;
                int i11 = i9;
                while (i10 > 0) {
                    VG1 vg13 = vg12;
                    int i12 = (int) (j8 % i7);
                    int min = Math.min(i10, i7 - i12);
                    int i13 = i3;
                    int i14 = min * 2;
                    System.arraycopy(bArr, i11, (byte[]) xg1.Q, i12 * 2, i14);
                    j8 += min;
                    i11 += i14;
                    i10 -= min;
                    vg12 = vg13;
                    z2 = z2;
                    N = N;
                    i3 = i13;
                }
                vg1 = vg12;
                i2 = i3;
                z3 = z2;
                j3 = N;
                long j9 = i6 + j7;
                xg1.P = j9;
                xg1.O = Math.max(xg1.O, j9 - i7);
            }
            long j10 = j3;
            C7952ux2 c7952ux23 = c7952ux2;
            j4 = nanoTime;
            long a = yg1.c.a(j7, j3, z3, j2, j, j4, i4, z);
            VG1 vg14 = vg1;
            boolean z4 = vg14.j;
            if (i4 > 0) {
                long j11 = i4;
                vg14.b += j11;
                vg14.l += j11;
            }
            nanoTime = z4 ? a : yg1.h + a;
            long j12 = yg1.e;
            if (j12 == -2305843009213693952L) {
                C1552Ox2 c1552Ox23 = c7952ux23.N;
                if (!c1552Ox23.i0) {
                    try {
                        c1552Ox23.s0.g(bArr, 0, i5, c1552Ox23.W, nanoTime);
                    } catch (Throwable th) {
                        c1552Ox23.l("detector", th);
                    }
                }
            } else {
                if (!z4 && yg1.g == -2305843009213693952L) {
                    yg1.g = a - (((j7 - j12) * 1000000000) / yg1.a);
                }
                if (z4) {
                    yg1.c(j7, nanoTime, true, c7952ux23);
                } else if (yg1.b(j4, j10)) {
                    yg1.c(j7, nanoTime, false, c7952ux23);
                }
            }
            c1552Ox22 = c1552Ox2;
        }
        (c1552Ox22.g2.c.j ? c1552Ox22.L1 : c1552Ox22.M1).incrementAndGet();
        c1552Ox2.Y();
        if (c1552Ox22.O1) {
            c1552Ox22.O1 = false;
            c1552Ox22.N1 = (nanoTime - j4) / 1000000;
        }
        c1552Ox22.v2 = j4;
        if (c1552Ox22.d1) {
            if (c1552Ox22.n1 == Long.MAX_VALUE) {
                c1552Ox22.n1 = nanoTime;
            }
            c1552Ox22.o1 = ((i2 * 1000000000) / c1552Ox22.W) + nanoTime + 300000000;
        }
        synchronized (c1552Ox22.z0) {
            C5414ko c5414ko = c1552Ox22.z0;
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis > c5414ko.e) {
                c5414ko.e = currentTimeMillis;
            }
        }
        try {
            rk1 = Integer.valueOf(audioTrack.getUnderrunCount());
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        Object valueOf = Integer.valueOf(c1552Ox22.l2);
        if (rk1 instanceof RK1) {
            rk1 = valueOf;
        }
        c1552Ox22.l2 = ((Number) rk1).intValue();
    }

    public static final void f(C1552Ox2 c1552Ox2, AudioTrack audioTrack) {
        if (audioTrack == null) {
            c1552Ox2.getClass();
            return;
        }
        if (c1552Ox2.i1 < 0 || c1552Ox2.f1) {
            return;
        }
        long N = N(audioTrack);
        if (N < c1552Ox2.i1) {
            c1552Ox2.i1 = 0L;
        }
        c1552Ox2.e1 = c1552Ox2.h1 + BU2.m(Math.max(((N - c1552Ox2.i1) * 2) - c1552Ox2.k1, c1552Ox2.j1 - c1552Ox2.m1), 0L, c1552Ox2.j1);
    }

    public static void h0(C1552Ox2 c1552Ox2, String str, String str2, boolean z, int i) {
        String str3 = (i & 2) != 0 ? "" : str2;
        boolean z2 = (i & 4) != 0 ? false : z;
        if (c1552Ox2.C1) {
            c1552Ox2.G(str, str3);
            return;
        }
        if (c1552Ox2.U(250L)) {
            try {
                if (c1552Ox2.T2 == 3 && !c1552Ox2.C2) {
                    c1552Ox2.T2 = 1;
                    c1552Ox2.z2++;
                    int i2 = c1552Ox2.z2;
                    c1552Ox2.t1 = null;
                    c1552Ox2.s1 = null;
                    if (z2) {
                        C8516xD0 c8516xD0 = c1552Ox2.v1;
                        long j = c1552Ox2.B2 / 1000000;
                        long j2 = c1552Ox2.u1;
                        c8516xD0.b = j;
                        c8516xD0.c = j2;
                    } else {
                        c1552Ox2.v1.b = -2305843009213693952L;
                    }
                    c1552Ox2.w1 = z2;
                    c1552Ox2.y2 = false;
                    long nanoTime = System.nanoTime();
                    try {
                        AudioTrack audioTrack = c1552Ox2.V;
                        if (audioTrack != null) {
                            audioTrack.play();
                        }
                    } catch (Throwable unused) {
                    }
                    long j3 = (nanoTime - c1552Ox2.B2) / 1000000;
                    c1552Ox2.p2 = nanoTime;
                    long f = BU2.f(c1552Ox2.q2 - c1552Ox2.t2, 0L);
                    c1552Ox2.x2.unlock();
                    F82 f82 = c1552Ox2.D2;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    if (!c1552Ox2.i0) {
                        try {
                            c1552Ox2.s0.a(nanoTime);
                        } catch (Throwable th) {
                            c1552Ox2.l("detector", th);
                        }
                    }
                    if (c1552Ox2.z2 == i2) {
                        c1552Ox2.s2 = true;
                    }
                    synchronized (c1552Ox2.z0) {
                        C5414ko c5414ko = c1552Ox2.z0;
                        long currentTimeMillis = System.currentTimeMillis();
                        c5414ko.c = Math.max(c5414ko.c, c5414ko.a + currentTimeMillis);
                        c5414ko.d = currentTimeMillis;
                        c5414ko.f = false;
                    }
                    c1552Ox2.b2 = true;
                    c1552Ox2.e2 = true;
                    q0(XU2.h(j3, (f * 1000) / c1552Ox2.W, str, "") + str3);
                    c1552Ox2.X(str, false);
                }
            } finally {
                c1552Ox2.x2.unlock();
            }
        }
    }

    public static C3139bj i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EnumC3389cj F = F(((Number) it.next()).intValue());
            if (F != null) {
                arrayList2.add(F);
            }
        }
        Set t0 = SK.t0(arrayList2);
        return new C3139bj(t0.contains(EnumC3389cj.N), t0.contains(EnumC3389cj.O), t0.contains(EnumC3389cj.P), t0.contains(EnumC3389cj.Q));
    }

    public static float i0(int i, byte[] bArr) {
        if (i < 2) {
            return 0.0f;
        }
        int i2 = 0;
        double d = 0.0d;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= i) {
                break;
            }
            int i5 = (bArr[i4] << 8) | (bArr[i2] & 255);
            d += i5 * i5;
            i3++;
            i2 += 2;
        }
        if (i3 == 0) {
            return 0.0f;
        }
        return BU2.k((float) (Math.sqrt(d / i3) / 32768.0d), 0.0f, 1.0f);
    }

    public static void q0(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    public static String s0(C4862ib c4862ib, float f) {
        boolean z = c4862ib.O;
        String str = z ? "enter" : "leave";
        String format = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String str2 = z ? " - her pauses came to nothing; the transcriber's words alone stop her now" : " - back to the fast path";
        StringBuilder g = AbstractC8232w42.g("BARGE words_only ", str, " why=");
        g.append((String) c4862ib.P);
        g.append(" ");
        return AbstractC5894mj.n(g, (String) c4862ib.Q, " music_vol=", format, str2);
    }

    public final void A(InterfaceC0439Ef0 interfaceC0439Ef0) {
        int i = this.W;
        AtomicLong atomicLong = this.I1;
        AtomicInteger atomicInteger = this.H1;
        atomicInteger.incrementAndGet();
        try {
            interfaceC0439Ef0.a();
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet > 0) {
                    q0("BARGE cut tail_dropped_ms=" + ((andSet * 1000) / (i * 2)));
                }
            }
        }
    }

    public final void B() {
        Object rk1;
        String str;
        Object obj;
        int i = 1;
        this.d0 = P61.ON_AEC3;
        if (this.e0 == null) {
            Context context = this.a;
            SharedPreferencesOnSharedPreferenceChangeListenerC1721Qo sharedPreferencesOnSharedPreferenceChangeListenerC1721Qo = new SharedPreferencesOnSharedPreferenceChangeListenerC1721Qo(new C9202zx2(this, i), i);
            try {
                context.getApplicationContext().getSharedPreferences("maya_media_barge", 0).registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC1721Qo);
                obj = sharedPreferencesOnSharedPreferenceChangeListenerC1721Qo;
            } catch (Throwable th) {
                obj = new RK1(th);
            }
            boolean z = obj instanceof RK1;
            Object obj2 = obj;
            if (z) {
                obj2 = null;
            }
            this.e0 = (SharedPreferences.OnSharedPreferenceChangeListener) obj2;
        }
        boolean Z = Z();
        List list = R61.a;
        char c = this.d0 != P61.OFF ? !this.k ? (char) 3 : this.b ? (char) 5 : !Z ? (char) 4 : (char) 1 : (char) 2;
        this.f0 = c == 1;
        this.g0 = true;
        this.j0 = Z;
        if (this.k) {
            P61 p61 = this.d0;
            boolean z2 = c == 1;
            StringBuilder sb = new StringBuilder("BARGE route mode=");
            sb.append(p61.N);
            sb.append(" taken=");
            sb.append(z2);
            sb.append(" why=");
            switch (c) {
                case 1:
                    str = "own_speaker";
                    break;
                case 2:
                    str = "setting_off";
                    break;
                case 3:
                    str = "not_media_mode";
                    break;
                case 4:
                    str = "external_output";
                    break;
                case 5:
                    str = "shared_mic";
                    break;
                case 6:
                    str = "echo_probe";
                    break;
                default:
                    throw null;
            }
            sb.append(str);
            q0(sb.toString());
        }
        if (!this.f0) {
            C1448Nx2 c1448Nx2 = this.m0;
            if (c1448Nx2 == null) {
                return;
            }
            this.m0 = null;
            try {
                this.M.unregisterAudioDeviceCallback(c1448Nx2);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (this.m0 == null) {
            C1448Nx2 c1448Nx22 = new C1448Nx2(this);
            try {
                this.M.registerAudioDeviceCallback(c1448Nx22, null);
                rk1 = C0589Fq2.a;
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            if (!(rk1 instanceof RK1)) {
                this.m0 = c1448Nx22;
            }
        }
        C0123Be0 c0123Be0 = AbstractC6914qo.a;
        AbstractC6914qo.b = this.x1;
        AbstractC6914qo.g = this.y1;
        AbstractC6914qo.h = this.z1;
        if (this.B1) {
            return;
        }
        this.B1 = true;
        KX2.d(this.j, AbstractC7349sY.b, 0, new C0721Gx2(this, null), 2);
    }

    public final void C() {
        AcousticEchoCanceler acousticEchoCanceler = this.S;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        this.S = null;
        NoiseSuppressor noiseSuppressor = this.T;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
        this.T = null;
        AutomaticGainControl automaticGainControl = this.U;
        if (automaticGainControl != null) {
            automaticGainControl.release();
        }
        this.U = null;
    }

    public final void D(long j, boolean z) {
        if (!this.f0 || this.i0) {
            return;
        }
        try {
            C6972r20 c6972r20 = this.s0;
            c6972r20.b(j);
            if (z) {
                c6972r20.a(j);
            }
        } catch (Throwable th) {
            l("detector", th);
        }
    }

    public final void E(int i) {
        try {
            C6972r20 c6972r20 = this.s0;
            long j = i;
            c6972r20.a.c(4, j);
            C2979b5 c2979b5 = c6972r20.b;
            if (c2979b5.b()) {
                try {
                    c2979b5.a.b.e(4, j);
                } catch (Throwable th) {
                    c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th2) {
            l("detector", th2);
        }
    }

    public final void G(String str, String str2) {
        C0123Be0 c0123Be0;
        if (U(250L)) {
            try {
                if (this.T2 == 3 && !this.C2 && this.C1) {
                    this.T2 = 1;
                    this.C1 = false;
                    this.z2++;
                    FL fl = this.s1;
                    int i = fl != null ? fl.f : 0;
                    this.t1 = null;
                    this.s1 = null;
                    this.v1.b = -2305843009213693952L;
                    this.w1 = false;
                    long nanoTime = (System.nanoTime() - this.B2) / 1000000;
                    this.x2.unlock();
                    F82 f82 = this.D2;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    if (!str.equals("own_voice") && !str.equals("other_voice")) {
                        C0123Be0 c0123Be02 = AbstractC6914qo.a;
                        if (i > 0 && (c0123Be0 = AbstractC6914qo.a) != null) {
                            ((C8176vr0) c0123Be0.O).r = "resumed";
                            ((C8176vr0) c0123Be0.O).q = i;
                        }
                    }
                    synchronized (this.z0) {
                        C5414ko c5414ko = this.z0;
                        long currentTimeMillis = System.currentTimeMillis();
                        c5414ko.c = Math.max(c5414ko.c, c5414ko.a + currentTimeMillis);
                        c5414ko.d = currentTimeMillis;
                        c5414ko.f = false;
                    }
                    this.b2 = true;
                    this.e2 = true;
                    if (C6042nJ1.n.contains(str)) {
                        synchronized (this.A0) {
                            this.A0.l++;
                        }
                    }
                    StringBuilder n = AbstractC8195vw.n("BARGE listen end why=", str, " listen_ms=", nanoTime);
                    n.append(" - she never stopped");
                    n.append(str2);
                    q0(n.toString());
                    X(str, true);
                }
            } finally {
                this.x2.unlock();
            }
        }
    }

    public final void H(byte[] bArr) {
        if (this.p) {
            return;
        }
        if (this.H1.get() > 0) {
            this.I1.addAndGet(bArr.length);
            return;
        }
        if (!this.f0 || bArr.length <= 4800) {
            this.X.add(bArr);
        } else {
            int i = 0;
            while (i < bArr.length) {
                int min = Math.min(4800, bArr.length - i) + i;
                this.X.add(AbstractC6140ni.m(bArr, i, min));
                i = min;
            }
        }
        this.Y.addAndGet(bArr.length);
        this.a1.addAndGet(bArr.length);
    }

    public final void I(String str) {
        boolean z;
        if (System.currentTimeMillis() < C8356wZ2.R) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.F2 > 10000) {
                this.F2 = currentTimeMillis;
                try {
                    File file = W5.a;
                    W5.c("COMM held back (" + str + ") - a system screen was opened");
                } catch (Throwable unused) {
                }
            }
            g("held back: ".concat(str));
            return;
        }
        synchronized (this.y) {
            if (this.u || !M() || this.L2) {
                return;
            }
            try {
                this.M.setMode(3);
                z = false;
            } catch (Exception unused2) {
                z = true;
            }
            if (!z) {
                this.u = true;
                this.v = System.currentTimeMillis();
                this.w = 0.0f;
            }
            if (z) {
                g("comm refused: ".concat(str));
                return;
            }
            this.E2 = y();
            j0();
            if (this.z != 0) {
                g("comm on: ".concat(str));
            }
            F82 f82 = this.a0;
            if (f82 == null || !f82.c()) {
                this.a0 = KX2.d(this.j, null, 0, new C1344Mx2(this, null), 3);
            }
            try {
                File file2 = W5.a;
                W5.c("COMM on (" + str + ") pinned=" + this.E2);
            } catch (Throwable unused3) {
            }
        }
    }

    public final void J() {
        long j;
        boolean T = T();
        try {
            boolean z = this.y2;
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.t1;
            this.t1 = null;
            this.s1 = null;
            this.v1.b = -2305843009213693952L;
            this.w1 = false;
            if (this.T2 != 3 || this.C2) {
                if (this.T2 == 2) {
                    this.T2 = 1;
                    this.z2++;
                    this.e2 = true;
                    this.b2 = true;
                }
                j = -1;
            } else {
                this.C2 = true;
                j = (System.nanoTime() - this.B2) / 1000000;
            }
            long z2 = z();
            if (T) {
                this.x2.unlock();
            }
            D(z2, z);
            this.f.l(Float.valueOf(0.0f));
            if (j >= 0) {
                q0("BARGE cut by=engine commit_ms=" + j + "");
                synchronized (this.A0) {
                    this.A0.f++;
                }
            }
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
        } catch (Throwable th) {
            if (T) {
                this.x2.unlock();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(float f, int i, byte[] bArr) {
        int i2;
        long j;
        int i3 = 2;
        this.g.l(Float.valueOf(f));
        this.K2 = System.currentTimeMillis();
        C3428cs2 c3428cs2 = this.G;
        boolean z = C3678ds2.g.d;
        if (c3428cs2.d != z) {
            c3428cs2.d = z;
            if (!z) {
                c3428cs2.k = true;
            }
        }
        C3428cs2 c3428cs22 = this.G;
        long j2 = c3428cs22.f;
        C9202zx2 c9202zx2 = new C9202zx2(this, i3);
        if (i <= 0) {
            j = j2;
            i2 = 1;
        } else {
            long f2 = BU2.f(i / 32, 1L);
            float max = Math.max(0.012f, c3428cs22.l * 3.0f);
            float max2 = Math.max(0.008f, c3428cs22.l * 1.8f);
            if (c3428cs22.g) {
                if (f >= max2) {
                    c3428cs22.i = 0L;
                } else {
                    long j3 = c3428cs22.i + f2;
                    c3428cs22.i = j3;
                    if (!c3428cs22.j && j3 >= c3428cs22.b) {
                        c3428cs22.j = true;
                        c3428cs22.g = false;
                        c3428cs22.h = 0L;
                        i2 = 3;
                        if (c3428cs22.d) {
                            if (c3428cs22.k) {
                                c3428cs22.a(c9202zx2);
                            }
                            c3428cs22.e = true;
                            c9202zx2.l(Arrays.copyOf(bArr, i));
                            j = j2;
                        } else {
                            if (c3428cs22.g) {
                                j = j2;
                            } else {
                                j = j2;
                                if (c3428cs22.i >= c3428cs22.a) {
                                    if (c3428cs22.e) {
                                        c3428cs22.e = false;
                                    }
                                    byte[] copyOf = Arrays.copyOf(bArr, i);
                                    C3886ei c3886ei = c3428cs22.m;
                                    c3886ei.h(copyOf);
                                    c3428cs22.n += i;
                                    int i4 = c3428cs22.c * 32;
                                    while (c3428cs22.n > i4 && (!c3886ei.isEmpty())) {
                                        byte[] bArr2 = (byte[]) c3886ei.first();
                                        int i5 = ((c3428cs22.n - i4) + 1) & (-2);
                                        if (bArr2.length <= i5) {
                                            c3886ei.o();
                                            c3428cs22.n -= bArr2.length;
                                        } else {
                                            c3886ei.set(0, AbstractC6140ni.m(bArr2, i5, bArr2.length));
                                            c3428cs22.n -= i5;
                                        }
                                    }
                                    c3428cs22.f += f2;
                                }
                            }
                            if (!c3428cs22.e) {
                                c3428cs22.e = true;
                                c3428cs22.a(c9202zx2);
                            }
                            c9202zx2.l(Arrays.copyOf(bArr, i));
                        }
                    }
                }
                i2 = 1;
                if (c3428cs22.d) {
                }
            } else {
                if (f >= max) {
                    long j4 = c3428cs22.h + f2;
                    c3428cs22.h = j4;
                    if (j4 >= 150) {
                        c3428cs22.g = true;
                        c3428cs22.i = 0L;
                        c3428cs22.j = false;
                        i2 = 2;
                        if (c3428cs22.d) {
                        }
                    }
                } else {
                    c3428cs22.h = 0L;
                    c3428cs22.i += f2;
                    float f3 = c3428cs22.l;
                    c3428cs22.l = BU2.k(f < f3 ? AbstractC4244g8.c(f, f3, 0.25f, f3) : AbstractC4244g8.c(f, f3, 0.02f, f3), 0.002f, 0.08f);
                }
                i2 = 1;
                if (c3428cs22.d) {
                }
            }
        }
        long j5 = this.G.f - j;
        if (j5 > 0) {
            AtomicInteger atomicInteger = AbstractC8766yD0.a;
            if (j5 > 0) {
                AbstractC8766yD0.i.addAndGet(j5);
            }
        }
        int C = AbstractC8195vw.C(i2);
        if (C == 1) {
            this.H2 = true;
            AbstractC8766yD0.c("vad", "speech-start");
        } else {
            if (C != 2) {
                return;
            }
            this.H2 = false;
            AbstractC8766yD0.c("vad", "speech-end");
            AbstractC8766yD0.h.set(SystemClock.elapsedRealtime());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x018c, code lost:
    
        if ((r5 - r27.v) < (r27.k ? 2500 : 700)) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(int i, byte[] bArr) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C6164no c6164no;
        C7738u60 c7738u60;
        float f;
        long j;
        boolean z5;
        boolean z6;
        List<byte[]> q0;
        String str;
        T61 t61;
        int i3;
        C1727Qp1 c1727Qp1;
        boolean z7;
        AudioTrack audioTrack;
        int i4 = 5;
        boolean z8 = SystemClock.elapsedRealtime() < WO2.d;
        if (z8 != this.o) {
            this.o = z8;
            File file = W5.a;
            W5.c(z8 ? "MIC held for a Voice Guardian sample — nothing sent to Maya" : "MIC back after the Voice Guardian sample");
        }
        if (this.n || z8) {
            this.g.l(Float.valueOf(0.0f));
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.e;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(Integer.valueOf(i));
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < this.E) {
            AbstractC8766yD0.a(i / 32);
            this.g.l(Float.valueOf(0.0f));
            return;
        }
        if (c0()) {
            AbstractC8766yD0.a(i / 32);
            this.g.l(Float.valueOf(0.0f));
            return;
        }
        try {
            audioTrack = this.V;
        } catch (Throwable unused) {
        }
        if (audioTrack != null) {
            i2 = audioTrack.getPlaybackHeadPosition();
            int i5 = i2 - this.A;
            this.A = i2;
            z = i5 < 600;
            if (z) {
                this.B = 0;
            } else {
                this.C = currentTimeMillis;
                this.B++;
            }
            z2 = !this.r || currentTimeMillis - this.D < 800 || currentTimeMillis - this.C < 350;
            if (this.L && !z2) {
                C5664lo c5664lo = this.H;
                c5664lo.c = false;
                c5664lo.b = 0;
                c5664lo.e = 0;
                synchronized (this.K) {
                    this.K.clear();
                }
                if (this.f0) {
                    r();
                }
            }
            this.L = z2;
            float i0 = i0(i, bArr);
            if (this.f0 && z2 && currentTimeMillis - this.Q2 >= 480) {
                C6745q72 c6745q72 = C6745q72.a;
                if (C6745q72.f != null) {
                    InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                    this.Q2 = currentTimeMillis;
                    try {
                        c1727Qp1 = this.r0.a.c(975);
                    } catch (Throwable unused2) {
                        c1727Qp1 = null;
                    }
                    if (c1727Qp1 != null) {
                        long nanoTime = System.nanoTime();
                        if (nanoTime - ((Number) c1727Qp1.N).longValue() <= 300000000) {
                            try {
                                C6745q72 c6745q722 = C6745q72.a;
                                byte[] bArr2 = (byte[]) c1727Qp1.O;
                                boolean p0 = p0(nanoTime);
                                C9202zx2 c9202zx2 = new C9202zx2(this, i4);
                                if (C6745q72.f != null) {
                                    InterfaceC0543Ff0 interfaceC0543Ff03 = AbstractC2442Xm0.a;
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7 && !p0 && bArr2.length >= 31200) {
                                    float[] fArr = new float[15600];
                                    int length = (bArr2.length / 2) - 15600;
                                    int i6 = 0;
                                    for (int i7 = 15600; i6 < i7; i7 = 15600) {
                                        int i8 = (length + i6) * 2;
                                        fArr[i6] = ((short) ((bArr2[i8] & 255) | (bArr2[i8 + 1] << 8))) / 32768.0f;
                                        i6++;
                                    }
                                    Future b = C6745q72.b(0L, fArr);
                                    if (b != null) {
                                        C6745q72.j.execute(new RunnableC0618Fy(b, currentTimeMillis, c9202zx2));
                                    }
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                }
            }
            if (!this.f0 && k(bArr, i, i0, z2)) {
                return;
            }
            if (z2 && M()) {
                if (this.u) {
                }
                z3 = true;
                if (this.k && z3 && this.u && z) {
                    this.w = Math.max(this.w, i0);
                }
                if ((!this.q || z3) && z2) {
                    if (this.k && this.s && this.S != null && this.B >= 3 && (i3 = (t61 = this.t).a) == 1) {
                        if (i3 == 1) {
                            int i9 = t61.b + 1;
                            t61.b = i9;
                            if (i0 > 0.01f) {
                                t61.c++;
                            }
                            if (i9 >= 15) {
                                float f2 = t61.c / i9;
                                if (f2 <= 0.34f) {
                                    t61.a = 2;
                                    t61.d = f2;
                                } else if (f2 >= 0.67f) {
                                    t61.a = 3;
                                    t61.d = f2;
                                }
                                t61.b = 0;
                                t61.c = 0;
                                i3 = t61.a;
                            }
                        }
                        if (i3 != 1) {
                            try {
                                File file2 = W5.a;
                                W5.c("ECHO media mode: her voice at the mic is " + (i3 == 2 ? "cancelled by the phone - she can be interrupted" : "NOT cancelled on this phone - mic stays shut while she speaks") + " loud_share=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(t61.d)}, 1)));
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                    z4 = this.S == null && !z3 && (!this.k || (this.s && this.t.a == 2));
                    C6164no c6164no2 = this.I;
                    c6164no = (c6164no2 != null || c6164no2.a == null || c6164no2.b) ? null : c6164no2;
                    if (c6164no != null) {
                        f = i0;
                        j = currentTimeMillis;
                        c7738u60 = null;
                    } else {
                        f = i0;
                        j = currentTimeMillis;
                        c7738u60 = new C7738u60(c6164no, this, bArr, i, 3);
                    }
                    float f3 = !this.k ? this.w * 3.0f : 0.0f;
                    if (z4) {
                        C5664lo c5664lo2 = this.H;
                        float f4 = f < f3 ? 0.0f : f;
                        if (!c5664lo2.c) {
                            if (f4 <= Math.max(0.015f, c5664lo2.a * 4.0f)) {
                                int i10 = c5664lo2.b;
                                if (i10 >= 2) {
                                    c5664lo2.e = i10;
                                }
                                c5664lo2.b = 0;
                            } else {
                                int i11 = c5664lo2.b + 1;
                                c5664lo2.b = i11;
                                if (i11 >= 2 && (c7738u60 == null || i11 >= 25 || ((Boolean) c7738u60.a()).booleanValue())) {
                                    c5664lo2.c = true;
                                    c5664lo2.d = c7738u60 == null ? 1 : c5664lo2.b >= 25 ? 3 : 2;
                                }
                            }
                        }
                        z5 = true;
                        if (z4) {
                            C5664lo c5664lo3 = this.H;
                            int i12 = c5664lo3.e;
                            c5664lo3.e = 0;
                            if (i12 > 0) {
                                z6 = z5;
                                long j2 = j;
                                if (j2 - this.J > 2000) {
                                    this.J = j2;
                                    try {
                                        File file3 = W5.a;
                                        W5.c("BARGE not a voice: loud for " + (i12 * 100) + " ms while she spoke - she carries on (best speech prob " + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6164no != null ? c6164no.e : -1.0f)}, 1)) + ")");
                                    } catch (Throwable unused5) {
                                    }
                                }
                                if (z6) {
                                    if (z4) {
                                        synchronized (this.K) {
                                            try {
                                                if (this.H.b != 0) {
                                                    this.K.h(Arrays.copyOf(bArr, i));
                                                    while (true) {
                                                        C3886ei c3886ei = this.K;
                                                        if (c3886ei.P <= 5) {
                                                            break;
                                                        } else {
                                                            c3886ei.o();
                                                        }
                                                    }
                                                } else {
                                                    this.K.clear();
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                    AbstractC8766yD0.a(i / 32);
                                    this.g.l(Float.valueOf(0.0f));
                                    return;
                                }
                                synchronized (this.K) {
                                    if (this.K.isEmpty()) {
                                        q0 = null;
                                    } else {
                                        q0 = SK.q0(this.K);
                                        this.K.clear();
                                    }
                                }
                                if (q0 != null) {
                                    AbstractC8766yD0.c("vad", "barge-in");
                                    try {
                                        File file4 = W5.a;
                                        int i13 = this.H.d;
                                        if (i13 == 1) {
                                            str = "LEVEL";
                                        } else if (i13 == 2) {
                                            str = "SPEECH";
                                        } else {
                                            if (i13 != 3) {
                                                throw null;
                                            }
                                            str = "LOUD_ANYWAY";
                                        }
                                        W5.c("BARGE open by=" + str.toLowerCase(Locale.ROOT) + " after_ms=" + ((q0.size() + 1) * 100) + " best_speech_prob=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6164no != null ? c6164no.e : -1.0f)}, 1)) + (this.k ? " media comm_ms=" + (System.currentTimeMillis() - this.v) + " echo_peak=" + String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(this.w)}, 1)) + " level=" + String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)) : ""));
                                    } catch (Throwable unused6) {
                                    }
                                    for (byte[] bArr3 : q0) {
                                        K(i0(bArr3.length, bArr3), bArr3.length, bArr3);
                                    }
                                }
                            }
                        }
                        z6 = z5;
                        if (z6) {
                        }
                    }
                    z5 = false;
                    if (z4) {
                    }
                    z6 = z5;
                    if (z6) {
                    }
                } else {
                    f = i0;
                    if (!z2) {
                        C5664lo c5664lo4 = this.H;
                        float f5 = c5664lo4.a;
                        float f6 = f < f5 ? f : (f5 * 1.02f) + 1.0E-4f;
                        c5664lo4.a = f6;
                        c5664lo4.a = BU2.k(f6, 5.0E-4f, 0.05f);
                    }
                }
                K(f, i, bArr);
                return;
            }
            z3 = false;
            if (this.k) {
                this.w = Math.max(this.w, i0);
            }
            if (this.q) {
            }
            if (this.k) {
                if (i3 == 1) {
                }
                if (i3 != 1) {
                }
            }
            if (this.S == null) {
            }
            C6164no c6164no22 = this.I;
            if (c6164no22 != null) {
            }
            if (c6164no != null) {
            }
            if (!this.k) {
            }
            if (z4) {
            }
            z5 = false;
            if (z4) {
            }
            z6 = z5;
            if (z6) {
            }
        }
        i2 = 0;
        int i52 = i2 - this.A;
        this.A = i2;
        if (i52 < 600) {
        }
        if (z) {
        }
        if (this.r) {
        }
        if (this.L) {
            C5664lo c5664lo5 = this.H;
            c5664lo5.c = false;
            c5664lo5.b = 0;
            c5664lo5.e = 0;
            synchronized (this.K) {
            }
        }
        this.L = z2;
        float i02 = i0(i, bArr);
        if (this.f0) {
            C6745q72 c6745q723 = C6745q72.a;
            if (C6745q72.f != null) {
            }
        }
        if (!this.f0) {
        }
        if (z2) {
            if (this.u) {
            }
            z3 = true;
            if (this.k) {
            }
            if (this.q) {
            }
            if (this.k) {
            }
            if (this.S == null) {
            }
            C6164no c6164no222 = this.I;
            if (c6164no222 != null) {
            }
            if (c6164no != null) {
            }
            if (!this.k) {
            }
            if (z4) {
            }
            z5 = false;
            if (z4) {
            }
            z6 = z5;
            if (z6) {
            }
        }
        z3 = false;
        if (this.k) {
        }
        if (this.q) {
        }
        if (this.k) {
        }
        if (this.S == null) {
        }
        C6164no c6164no2222 = this.I;
        if (c6164no2222 != null) {
        }
        if (c6164no != null) {
        }
        if (!this.k) {
        }
        if (z4) {
        }
        z5 = false;
        if (z4) {
        }
        z6 = z5;
        if (z6) {
        }
    }

    public final boolean M() {
        return !this.k || this.s;
    }

    public final float O() {
        float V = V(this.J0);
        float f = this.F0.c;
        if (f <= -120.0f) {
            f = Float.NaN;
        }
        return Float.isNaN(V) ? f : Float.isNaN(f) ? V : Math.max(V, f);
    }

    public final boolean P(long j, String str) {
        Object rk1;
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.J1;
        if (interfaceC1063Kf0 == null) {
            return false;
        }
        try {
            rk1 = (Boolean) interfaceC1063Kf0.i(str, Long.valueOf(j), Boolean.valueOf(this.S2 == 2));
            rk1.getClass();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final boolean Q(InterfaceC0439Ef0 interfaceC0439Ef0) {
        boolean z;
        if (!this.f0 || this.T2 != 3 || !T()) {
            return false;
        }
        try {
            FL fl = this.s1;
            if (fl != null && this.T2 == 3 && !this.C2 && !(z = fl.j)) {
                if (fl.g && !z && !fl.a) {
                    fl.j = true;
                }
                this.t1 = interfaceC0439Ef0;
                this.x2.unlock();
                q0("BARGE engine interruption held - waiting for his words");
                return true;
            }
            return false;
        } finally {
            this.x2.unlock();
        }
    }

    public final boolean R() {
        return this.r || System.currentTimeMillis() - this.D < 600 || System.currentTimeMillis() - this.C < 350;
    }

    public final void S(String str, boolean z) {
        synchronized (this.y) {
            if (this.u) {
                this.u = false;
                long currentTimeMillis = System.currentTimeMillis() - this.v;
                if (z) {
                    g(str);
                }
                F82 f82 = this.a0;
                if (f82 != null) {
                    f82.g(null);
                }
                this.a0 = null;
                try {
                    int i = Build.VERSION.SDK_INT;
                    AudioManager audioManager = this.M;
                    if (i >= 31) {
                        M9.v(audioManager);
                    } else {
                        if (audioManager.isBluetoothScoOn()) {
                            audioManager.setBluetoothScoOn(false);
                            audioManager.stopBluetoothSco();
                        }
                        audioManager.setSpeakerphoneOn(false);
                    }
                } catch (Exception unused) {
                }
                try {
                    this.M.setMode(0);
                } catch (Exception unused2) {
                }
                try {
                    File file = W5.a;
                    W5.c("COMM off (" + str + ") held_ms=" + currentTimeMillis);
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public final boolean T() {
        return TX2.b(Looper.myLooper(), Looper.getMainLooper()) ? this.x2.tryLock() : U(100L);
    }

    public final boolean U(long j) {
        try {
            return this.x2.tryLock(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            return false;
        }
    }

    public final void W(String str, String str2) {
        try {
            File file = W5.a;
            W5.c("MIC " + str + " failed — giving up");
        } catch (Throwable unused) {
        }
        this.g.l(Float.valueOf(0.0f));
        try {
            this.h.l(str2);
        } catch (Throwable unused2) {
        }
    }

    public final void X(String str, boolean z) {
        String str2;
        synchronized (this.A0) {
            try {
                if (this.A0.a(str)) {
                    C6042nJ1 c6042nJ1 = this.A0;
                    str2 = "BARGE escalate cries=" + c6042nJ1.b + " false=" + c6042nJ1.c + " dips=" + c6042nJ1.d + " bar_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(-20.0f)}, 1)) + " why=" + str + (z ? " listen=1 - two listens of this reply came to nothing" : " - this reply stopped twice for nothing");
                } else {
                    str2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str2 != null) {
            q0(str2);
        }
    }

    public final void Y() {
        long j = this.g2.k;
        if (j != -2305843009213693952L) {
            long abs = Math.abs(j) / 1000000;
            if (abs > this.i2) {
                this.i2 = abs;
            }
        }
        this.w2 = this.g2.c.e;
        this.r2 = this.g2.c.c;
        this.q2 = this.g2.c.b;
    }

    public final boolean Z() {
        try {
            for (AudioDeviceInfo audioDeviceInfo : this.M.getDevices(2)) {
                if (V2.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf A[Catch: all -> 0x00ed, TryCatch #3 {all -> 0x00ed, blocks: (B:46:0x00a2, B:48:0x00b2, B:50:0x00b6, B:52:0x00ba, B:54:0x00bf, B:56:0x00c3, B:59:0x00c8, B:61:0x00cf, B:89:0x00f0, B:91:0x00f8, B:96:0x011f, B:99:0x0108, B:101:0x010f, B:104:0x0118), top: B:45:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(String str) {
        long j;
        boolean z;
        long j2;
        long j3;
        char c;
        Object rk1;
        if (this.f0) {
            if (this.T2 == 3 || this.w1) {
                int length = str.length();
                boolean z2 = false;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = str.charAt(i2);
                    if (charAt == '<' || charAt == '[') {
                        i++;
                    } else if (charAt == '>' || charAt == ']') {
                        if (i > 0) {
                            i--;
                        }
                    } else if (i == 0 && Character.isLetterOrDigit(charAt)) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O2;
                        if (interfaceC0543Ff0 != null && this.P2 < 3) {
                            this.P2++;
                            try {
                                Object obj = (Boolean) interfaceC0543Ff0.l(str);
                                obj.getClass();
                                rk1 = obj;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z3 = rk1 instanceof RK1;
                            Object obj2 = rk1;
                            if (z3) {
                                obj2 = bool;
                            }
                            boolean booleanValue = ((Boolean) obj2).booleanValue();
                            int length2 = str.length();
                            String str2 = this.T2 == 3 ? "commit" : "late";
                            int i3 = this.P2;
                            StringBuilder p = AbstractC5894mj.p(booleanValue ? 1 : 0, length2, "BARGE live_words own=", " chars=", " state=");
                            p.append(str2);
                            p.append(" n=");
                            p.append(i3);
                            q0(p.toString());
                        }
                        if (!T()) {
                            return;
                        }
                        try {
                            long nanoTime = System.nanoTime() / 1000000;
                            FL fl = this.s1;
                            if (fl == null || this.T2 != 3 || this.C2) {
                                C8516xD0 c8516xD0 = this.v1;
                                long j4 = c8516xD0.b;
                                if (j4 != -2305843009213693952L) {
                                    j = nanoTime - j4;
                                    long j5 = this.a1.get();
                                    long j6 = c8516xD0.b;
                                    if (j6 == -2305843009213693952L) {
                                        z = false;
                                    } else {
                                        boolean z4 = nanoTime - j6 <= c8516xD0.a && j5 == c8516xD0.c;
                                        c8516xD0.b = -2305843009213693952L;
                                        z = z4;
                                    }
                                    if (!z) {
                                        j = -1;
                                    }
                                    this.w1 = false;
                                    j2 = 0;
                                    j3 = -1;
                                    this.x2.unlock();
                                    if (j3 >= 0) {
                                        D(j2, z2);
                                        this.f.l(Float.valueOf(0.0f));
                                        q0("BARGE cut by=local commit_ms=" + j3 + " why=".concat("words"));
                                        synchronized (this.A0) {
                                            this.A0.f++;
                                        }
                                        return;
                                    }
                                    if (j >= 0) {
                                        q0("BARGE cut by=local commit_ms=" + j + " why=".concat("late_words"));
                                        synchronized (this.A0) {
                                            this.A0.f++;
                                        }
                                        J();
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                if (fl.g && !fl.j && !fl.a) {
                                    fl.j = true;
                                    c = 2;
                                    if (c == 2) {
                                        long nanoTime2 = (System.nanoTime() - this.B2) / 1000000;
                                        boolean z5 = this.y2;
                                        this.t1 = null;
                                        this.C2 = true;
                                        this.v1.b = -2305843009213693952L;
                                        this.w1 = false;
                                        j2 = z();
                                        z2 = z5;
                                        j3 = nanoTime2;
                                        j = -1;
                                        this.x2.unlock();
                                        if (j3 >= 0) {
                                        }
                                    }
                                }
                                c = 1;
                                if (c == 2) {
                                }
                            }
                            j2 = 0;
                            j = -1;
                            j3 = -1;
                            this.x2.unlock();
                            if (j3 >= 0) {
                            }
                        } catch (Throwable th2) {
                            this.x2.unlock();
                            throw th2;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AudioRecord b0(int i) {
        AudioRecord audioRecord;
        AudioRecord audioRecord2;
        AudioRecord.Builder builder;
        int i2;
        String str;
        String R;
        if (!this.g0) {
            B();
        }
        AudioRecord audioRecord3 = null;
        int i3 = 3;
        if (this.f0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = R61.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    audioRecord2 = null;
                    break;
                }
                Q61 q61 = (Q61) it.next();
                try {
                    builder = new AudioRecord.Builder();
                    int ordinal = q61.ordinal();
                    if (ordinal == 0) {
                        i2 = 1;
                    } else {
                        if (ordinal != 1) {
                            throw new RuntimeException();
                            break;
                        }
                        i2 = 6;
                    }
                } catch (Throwable unused) {
                }
                try {
                    AudioRecord.Builder bufferSizeInBytes = builder.setAudioSource(i2).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.R).setChannelMask(16).setEncoding(2).build()).setBufferSizeInBytes(i);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 30) {
                        bufferSizeInBytes.setPrivacySensitive(false);
                    }
                    audioRecord2 = bufferSizeInBytes.build();
                    try {
                        if (audioRecord2.getState() == 1) {
                            audioRecord2.startRecording();
                            if (audioRecord2.getRecordingState() == i3) {
                                this.h0 = q61.N;
                                String str2 = q61.N;
                                String str3 = i4 >= 30 ? "false" : "default";
                                if (arrayList.isEmpty()) {
                                    R = "-";
                                    str = str3;
                                } else {
                                    str = str3;
                                    R = SK.R(arrayList, ",", null, null, null, 62);
                                }
                                q0("BARGE mic source=" + str2 + " privacy_sensitive=" + str + " refused=" + R);
                                break;
                            }
                            try {
                                audioRecord2.stop();
                            } catch (Throwable unused2) {
                            }
                            try {
                                audioRecord2.release();
                            } catch (Throwable unused3) {
                            }
                            arrayList.add(q61.N);
                        } else {
                            try {
                                audioRecord2.release();
                            } catch (Throwable unused4) {
                            }
                            arrayList.add(q61.N);
                        }
                    } catch (Throwable unused5) {
                        String str4 = q61.N;
                        if (audioRecord2 != null) {
                            try {
                                audioRecord2.release();
                            } catch (Throwable unused6) {
                            }
                        }
                        arrayList.add(q61.N);
                        i3 = 3;
                    }
                } catch (Throwable unused7) {
                    audioRecord2 = null;
                    String str42 = q61.N;
                    if (audioRecord2 != null) {
                    }
                    arrayList.add(q61.N);
                    i3 = 3;
                }
            }
            if (audioRecord2 != null) {
                return audioRecord2;
            }
            try {
                W5.c("BARGE raw mic refused - the ordinary microphone this time, shut while she speaks");
            } catch (Throwable unused8) {
            }
        }
        this.h0 = null;
        try {
            try {
                audioRecord = new AudioRecord(7, this.R, 16, 2, i);
            } catch (Throwable unused9) {
                audioRecord = null;
            }
            try {
                if (audioRecord.getState() != 1) {
                    audioRecord.getState();
                    audioRecord.release();
                } else {
                    audioRecord.startRecording();
                    if (audioRecord.getRecordingState() != 3) {
                        audioRecord.getRecordingState();
                        try {
                            audioRecord.stop();
                        } catch (Throwable unused10) {
                        }
                        audioRecord.release();
                    } else {
                        audioRecord3 = audioRecord;
                    }
                }
            } catch (Throwable unused11) {
                if (audioRecord != null) {
                    audioRecord.release();
                }
                return audioRecord3;
            }
        } catch (Throwable unused12) {
        }
        return audioRecord3;
    }

    public final boolean c0() {
        long j = AbstractC1515Oo1.a.get();
        boolean z = false;
        if (j == 0) {
            return false;
        }
        boolean z2 = (this.H2 && System.currentTimeMillis() - this.K2 < 2000) || this.H.c || this.T2 != 1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j > 0 && !z2 && elapsedRealtime < j + 250) {
            z = true;
        }
        if (z != this.I2) {
            this.I2 = z;
            long currentTimeMillis = System.currentTimeMillis();
            if (z && currentTimeMillis - this.J2 > 10000) {
                this.J2 = currentTimeMillis;
                try {
                    File file = W5.a;
                    W5.c("MIC held for a game sound (dice, pieces) - not sent, not a barge-in; playing=" + this.r);
                } catch (Throwable unused) {
                }
            }
        }
        return z;
    }

    public final void d0() {
        W50 w50;
        AudioTrack audioTrack = this.V;
        if (audioTrack == null || (w50 = this.c0) == null || this.n || this.r || this.Y.get() > 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.F < 4000) {
            return;
        }
        long max = Math.max(this.C, this.D);
        if (max > 0) {
            long j = currentTimeMillis - max;
            if (0 <= j && j < 1500) {
                return;
            }
        }
        this.F = currentTimeMillis;
        KX2.d(this.j, w50, 0, new C0825Hx2(this, audioTrack, null), 2);
    }

    public final void e0(boolean z) {
        long bufferSizeInFrames;
        Object rk1;
        int underrunCount;
        Object rk12;
        AudioTrack audioTrack = this.V;
        boolean z2 = false;
        if (this.o2 && z) {
            this.o2 = false;
            long N = audioTrack != null ? N(audioTrack) : 0L;
            if (audioTrack != null) {
                try {
                    bufferSizeInFrames = audioTrack.getBufferSizeInFrames();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
            } else {
                bufferSizeInFrames = 0;
            }
            rk1 = Long.valueOf(bufferSizeInFrames);
            if (rk1 instanceof RK1) {
                rk1 = 0L;
            }
            long longValue = ((Number) rk1).longValue();
            if (longValue > 0) {
                this.u2 = longValue;
            }
            YG1 yg1 = this.g2;
            long nanoTime = System.nanoTime();
            long j = this.u2;
            VG1 vg1 = yg1.c;
            vg1.b = 0L;
            vg1.c = N;
            vg1.f = nanoTime;
            vg1.g = N;
            if (j > 0) {
                vg1.d = j;
            }
            vg1.k = N;
            vg1.l = 0L;
            vg1.m = nanoTime;
            vg1.n = false;
            XG1 xg1 = yg1.d;
            xg1.O = 0L;
            xg1.P = 0L;
            yg1.e = -2305843009213693952L;
            yg1.m = -2305843009213693952L;
            yg1.n = false;
            yg1.a(0L, nanoTime);
            this.r2 = this.g2.c.c;
            this.q2 = 0L;
            this.s2 = false;
            if (audioTrack != null) {
                try {
                    underrunCount = audioTrack.getUnderrunCount();
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
            } else {
                underrunCount = 0;
            }
            rk12 = Integer.valueOf(underrunCount);
            if (rk12 instanceof RK1) {
                rk12 = 0;
            }
            this.l2 = ((Number) rk12).intValue();
        }
        long j2 = this.p2;
        if (j2 != this.n2) {
            this.n2 = j2;
            if (!this.s2) {
                YG1 yg12 = this.g2;
                long N2 = audioTrack != null ? N(audioTrack) : 0L;
                VG1 vg12 = yg12.c;
                vg12.f = j2;
                if (N2 != Long.MIN_VALUE) {
                    vg12.g = N2;
                }
                yg12.a(vg12.b, j2);
            }
        }
        if (this.s2 && audioTrack != null && !this.o2) {
            this.s2 = false;
            YG1 yg13 = this.g2;
            long j3 = this.t2;
            long nanoTime2 = System.nanoTime();
            long N3 = N(audioTrack);
            VG1 vg13 = yg13.c;
            vg13.f = nanoTime2;
            if (N3 != Long.MIN_VALUE) {
                vg13.g = N3;
            }
            yg13.a(BU2.i(j3, vg13.b), nanoTime2);
        }
        if (this.g2.e == -2305843009213693952L || audioTrack == null || this.o2) {
            return;
        }
        try {
            z2 = audioTrack.getTimestamp(this.k2);
        } catch (Throwable unused) {
        }
        boolean z3 = z2;
        YG1 yg14 = this.g2;
        long N4 = N(audioTrack);
        AudioTimestamp audioTimestamp = this.k2;
        long j4 = audioTimestamp.framePosition;
        long j5 = audioTimestamp.nanoTime;
        long nanoTime3 = System.nanoTime();
        C7952ux2 c7952ux2 = this.h2;
        if (yg14.e != -2305843009213693952L) {
            VG1 vg14 = yg14.c;
            long j6 = vg14.b;
            long a = vg14.a(j6, N4, z3, j4, j5, nanoTime3, 0, false);
            if (yg14.c.j) {
                yg14.c(j6, a, true, c7952ux2);
            } else if (yg14.b(nanoTime3, N4)) {
                yg14.c(j6, a + yg14.h, false, c7952ux2);
            }
        }
        Y();
    }

    public final void f0() {
        try {
            this.r0.a.i(TX2.b(Looper.myLooper(), Looper.getMainLooper()) ? 0L : 50L);
        } catch (Throwable unused) {
        }
    }

    public final void g(String str) {
        Object rk1;
        EnumC3389cj enumC3389cj;
        Object rk12;
        String str2;
        List m;
        int i;
        boolean z;
        boolean z2;
        AudioTrack audioTrack = this.V;
        if (audioTrack == null) {
            return;
        }
        try {
            rk1 = AbstractC6140ni.K(this.M.getDevices(2));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        List list = (List) rk1;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
        }
        Set set = AbstractC7133rg1.a;
        boolean z3 = this.k;
        boolean z4 = this.u;
        boolean z5 = this.L2;
        boolean z6 = this.l;
        AudioDeviceInfo audioDeviceInfo = null;
        if (z5 || z3 || z4) {
            enumC3389cj = null;
        } else {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (AbstractC7133rg1.a.contains(Integer.valueOf(((Number) it2.next()).intValue()))) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (AbstractC7133rg1.b.contains(Integer.valueOf(((Number) it3.next()).intValue()))) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            boolean contains = arrayList.contains(2);
            boolean contains2 = arrayList.contains(1);
            if (z) {
                enumC3389cj = EnumC3389cj.N;
            } else if (z2) {
                enumC3389cj = EnumC3389cj.O;
            } else {
                enumC3389cj = EnumC3389cj.Q;
                if (!z6 || !contains2) {
                    EnumC3389cj enumC3389cj2 = EnumC3389cj.P;
                    if (contains || !contains2) {
                        enumC3389cj = enumC3389cj2;
                    }
                }
            }
        }
        if (enumC3389cj != null) {
            Set set2 = AbstractC7133rg1.a;
            int ordinal = enumC3389cj.ordinal();
            if (ordinal == 0) {
                m = TK.m(26, 27, 8, 23);
            } else if (ordinal == 1) {
                m = TK.m(3, 4, 22);
            } else if (ordinal == 2) {
                m = Collections.singletonList(2);
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                m = Collections.singletonList(1);
            }
            Iterator it4 = m.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    i = -1;
                    break;
                } else {
                    i = arrayList.indexOf(Integer.valueOf(((Number) it4.next()).intValue()));
                    if (i >= 0) {
                        break;
                    }
                }
            }
            audioDeviceInfo = (AudioDeviceInfo) SK.N(i, list);
        }
        int id = audioDeviceInfo != null ? audioDeviceInfo.getId() : 0;
        if (id == this.z) {
            return;
        }
        try {
            rk12 = Boolean.valueOf(audioTrack.setPreferredDevice(audioDeviceInfo));
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj2;
        }
        boolean booleanValue = ((Boolean) rk12).booleanValue();
        if (booleanValue) {
            this.z = id;
        }
        try {
            File file = W5.a;
            if (audioDeviceInfo != null) {
                str2 = "COMM pin to=" + enumC3389cj + " type=" + audioDeviceInfo.getType() + " ok=" + booleanValue + " (" + str + ")";
            } else {
                str2 = "COMM pin cleared want=" + enumC3389cj + " ok=" + booleanValue + " (" + str + ")";
            }
            W5.c(str2);
        } catch (Throwable unused) {
        }
    }

    public final float g0(long j) {
        try {
            return Y4.e(this.r0.a, j - 1100000000, j - 100000000);
        } catch (Throwable unused) {
            return Float.NaN;
        }
    }

    public final void h(long j, InterfaceC0439Ef0 interfaceC0439Ef0) {
        F82 f82 = this.D2;
        if (f82 != null) {
            f82.g(null);
        }
        this.D2 = KX2.d(this.j, null, 0, new C0097Ax2(j, interfaceC0439Ef0, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:389:0x0888, code lost:
    
        if (r1.n(r40, r2) != false) goto L451;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07be A[LOOP:1: B:297:0x07b8->B:299:0x07be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x086a A[LOOP:2: B:314:0x0864->B:316:0x086a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(int i, C3159bo c3159bo, float f, boolean z, long j) {
        float f2;
        boolean z2;
        boolean z3;
        String str;
        int incrementAndGet;
        Object rk1;
        Object rk12;
        boolean z4;
        int i2;
        int i3;
        int i4;
        float f3;
        long j2;
        float f4;
        String str2;
        long j3;
        byte[] bArr;
        ArrayList<byte[]> c;
        String str3;
        String str4;
        Y4 y4;
        String str5;
        int i5;
        boolean z5;
        boolean z6;
        float f5;
        String str6;
        float f6;
        String str7;
        int i6;
        boolean z7;
        int i7;
        long a;
        long j4;
        int i8;
        C1523Oq1 c1523Oq1;
        String str8;
        long j5;
        int C;
        boolean z8;
        int i9;
        String format;
        int i10;
        String str9;
        C1552Ox2 c1552Ox2 = this;
        long j6 = j;
        if (c1552Ox2.C1 && c1552Ox2.T2 == 3) {
            c1552Ox2.e2 = true;
            return false;
        }
        if (i != 2 || c3159bo == null) {
            f2 = f;
        } else {
            long j7 = c3159bo.a / 1000000;
            synchronized (c1552Ox2.A0) {
                C6042nJ1 c6042nJ1 = c1552Ox2.A0;
                z6 = c6042nJ1.b >= c6042nJ1.a;
            }
            C0123Be0 c0123Be0 = AbstractC6914qo.a;
            boolean z9 = !(AbstractC6914qo.a != null) || c1552Ox2.L0.a(j7) < 250 || f < 0.5f;
            boolean h = c1552Ox2.s0.h(c3159bo.a);
            C1627Pq1 c1627Pq1 = c1552Ox2.L0;
            float V = V(c1552Ox2.I0);
            float O = O();
            boolean p0 = c1552Ox2.p0(c3159bo.a);
            boolean c2 = c1552Ox2.s0.c();
            if (c2) {
                f5 = c1627Pq1.f;
                if (z9) {
                    float f7 = c1627Pq1.h;
                    if (!Float.isNaN(f7)) {
                        f5 = Math.max(f5, f7);
                    }
                }
            } else {
                f5 = c1627Pq1.a;
            }
            float f8 = c1627Pq1.k;
            if (c2 && !Float.isNaN(f8)) {
                float f9 = c1627Pq1.j;
                if (!Float.isNaN(f9) && !Float.isNaN(O) && O >= f9 && f8 > f5) {
                    str6 = "loud";
                    f5 = f8;
                    if (z6) {
                        f6 = -20.0f;
                        if (-20.0f > f5) {
                            str6 = "escalated";
                            str7 = p0 ? "tag" : (Float.isNaN(O) || O < c1627Pq1.c) ? "0" : "1";
                            i6 = c2 ? c1627Pq1.g : c1627Pq1.b;
                            if (c2) {
                                i7 = c1627Pq1.i;
                                z7 = z9;
                            } else {
                                z7 = z9;
                                i7 = 0;
                            }
                            a = c1627Pq1.a(j7);
                            if (!Float.isNaN(V) || V >= f6) {
                                j4 = j7;
                                i8 = ((!str7.equals("0") || a >= ((long) i6)) && (!str7.equals("0") || a >= ((long) i7))) ? 1 : 3;
                            } else {
                                j4 = j7;
                                i8 = 2;
                            }
                            if (str7.equals("0") || i7 <= 0) {
                                i7 = i6;
                            }
                            str8 = c2 ? "aec3" : "band";
                            c1523Oq1 = new C1523Oq1(i8, V, O, a, str7, f6, i7, str8, str6);
                            if (h && i8 != 1) {
                                if (c1552Ox2.E0.a(j6)) {
                                    if (i8 == 1) {
                                        str9 = "ALLOW";
                                    } else if (i8 == 2) {
                                        str9 = "QUIET";
                                    } else {
                                        if (i8 != 3) {
                                            throw null;
                                        }
                                        str9 = "SHORT";
                                    }
                                    Locale locale = Locale.ROOT;
                                    String lowerCase = str9.toLowerCase(locale);
                                    String i11 = c1552Ox2.s0.i();
                                    String format2 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(V)}, 1));
                                    String format3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(O)}, 1));
                                    String format4 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f6)}, 1));
                                    StringBuilder o = AbstractC8195vw.o("BARGE pitch at=pause was=", lowerCase, i11, " est_db=", format2);
                                    AbstractC3637di0.o(o, " her_db=", format3, " gate_db=", format4);
                                    YK1.f(o, " run_ms=", a, " bar=");
                                    o.append(str6);
                                    q0(o.toString());
                                }
                                c1523Oq1 = new C1523Oq1(1, V, O, a, str7, f6, i7, str8, str6);
                            }
                            c1552Ox2 = this;
                            c1552Ox2.P0 = h;
                            if (h && c1523Oq1.a == 1 && c1552Ox2.s0.c() && AbstractC6914qo.a != null && !z7) {
                                j5 = j4;
                                float g0 = c1552Ox2.g0(c3159bo.a - (c1552Ox2.L0.a(j5) * 1000000));
                                synchronized (c1552Ox2.z0) {
                                    i10 = c1552Ox2.z0.g;
                                }
                                if (i10 > 0 && !Float.isNaN(g0) && g0 < 6.0f) {
                                    c1552Ox2.C0++;
                                    c1552Ox2.e2 = true;
                                    if (!c1552Ox2.D0.a(j)) {
                                        return false;
                                    }
                                    Locale locale2 = Locale.ROOT;
                                    String format5 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(g0)}, 1));
                                    String format6 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1523Oq1.b)}, 1));
                                    String format7 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1523Oq1.c)}, 1));
                                    StringBuilder o2 = AbstractC8195vw.o("BARGE blind at=pause removed_db=", format5, " est_db=", format6, " her_db=");
                                    o2.append(format7);
                                    o2.append(" - the canceller is not taking her off");
                                    q0(o2.toString());
                                    return false;
                                }
                                j6 = j;
                            } else {
                                j6 = j;
                                j5 = j4;
                            }
                            C = AbstractC8195vw.C(c1523Oq1.a);
                            if (C == 0) {
                                c1552Ox2.N0 = c1523Oq1;
                                if (TX2.b(c1523Oq1.h, "aec3") && c1523Oq1.a == 1) {
                                    float f10 = c1523Oq1.b;
                                    if (!Float.isNaN(f10) && f10 >= c1523Oq1.f && c1523Oq1.d >= 250) {
                                        f2 = f;
                                        if (f2 >= 0.5f) {
                                            z8 = true;
                                            c1552Ox2.O0 = z8;
                                        }
                                        z8 = false;
                                        c1552Ox2.O0 = z8;
                                    }
                                }
                                f2 = f;
                                z8 = false;
                                c1552Ox2.O0 = z8;
                            } else {
                                if (C == 1) {
                                    c1552Ox2.Y1.m++;
                                    c1552Ox2.e2 = true;
                                    synchronized (c1552Ox2.A0) {
                                        C6042nJ1 c6042nJ12 = c1552Ox2.A0;
                                        String str10 = c1523Oq1.i;
                                        c6042nJ12.getClass();
                                        if (str10.equals("escalated")) {
                                            c6042nJ12.g++;
                                        } else if (str10.equals("loud")) {
                                            c6042nJ12.h++;
                                        }
                                    }
                                    if (!c1552Ox2.q1.a(j6)) {
                                        return false;
                                    }
                                    float f11 = -120.0f;
                                    float f12 = -120.0f;
                                    for (float f13 : c1552Ox2.G0) {
                                        if (f13 > f12) {
                                            f12 = f13;
                                        }
                                    }
                                    float f14 = c1523Oq1.b;
                                    float f15 = c1552Ox2.F0.c;
                                    if (f15 <= -120.0f) {
                                        f11 = f12;
                                    } else if (f12 > f15) {
                                        double pow = Math.pow(10.0d, f12 / 10.0d) - Math.pow(10.0d, r2.c / 10.0d);
                                        if (pow > 0.0d) {
                                            f11 = (float) (Math.log10(pow) * 10.0d);
                                        }
                                    }
                                    q0(XU2.d("pause", f14, f12, f15, "bands", Float.valueOf(f11), Float.valueOf(c1523Oq1.f), c1523Oq1.h) + " bar=" + c1523Oq1.i);
                                    return false;
                                }
                                if (C == 2) {
                                    c1552Ox2.Y0++;
                                    c1552Ox2.e2 = true;
                                    if (!c1552Ox2.X0.a(j6)) {
                                        return false;
                                    }
                                    q0(AbstractC5894mj.m(new StringBuilder("BARGE short at=pause need_ms="), c1523Oq1.g, XU2.e(c1523Oq1, false)) + " bar=" + c1523Oq1.i);
                                    return false;
                                }
                                f2 = f;
                            }
                            if (t0()) {
                                float g02 = c1552Ox2.g0(c3159bo.a - (c1552Ox2.L0.a(j5) * 1000000));
                                if (!Float.isNaN(g02) && g02 >= 20.0f) {
                                    if (!z) {
                                        return false;
                                    }
                                    boolean m = c1552Ox2.m(c3159bo, f2, g02);
                                    if (!m) {
                                        c1552Ox2.e2 = true;
                                    }
                                    return m;
                                }
                                c1552Ox2.e2 = true;
                                if (j6 - c1552Ox2.E1 >= 2500) {
                                    c1552Ox2.E1 = j6;
                                    synchronized (c1552Ox2.A0) {
                                        c1552Ox2.A0.m++;
                                    }
                                }
                                if (!c1552Ox2.F1.a(j6)) {
                                    return false;
                                }
                                if (Float.isNaN(g02)) {
                                    format = "-";
                                    i9 = 1;
                                } else {
                                    Locale locale3 = Locale.ROOT;
                                    Object[] objArr = {Float.valueOf(g02)};
                                    i9 = 1;
                                    format = String.format(locale3, "%.1f", Arrays.copyOf(objArr, 1));
                                }
                                Locale locale4 = Locale.ROOT;
                                String format8 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(20.0f)}, i9));
                                String format9 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1523Oq1.b)}, i9));
                                String format10 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1523Oq1.c)}, i9));
                                StringBuilder o3 = AbstractC8195vw.o("BARGE listen refused why=blind removed_db=", format, " need_db=", format8, " est_db=");
                                o3.append(format9);
                                o3.append(" her_db=");
                                o3.append(format10);
                                o3.append(" - she plays on");
                                q0(o3.toString());
                                return false;
                            }
                        }
                    }
                    f6 = f5;
                    if (p0) {
                    }
                    if (c2) {
                    }
                    if (c2) {
                    }
                    a = c1627Pq1.a(j7);
                    if (Float.isNaN(V)) {
                    }
                    j4 = j7;
                    if (str7.equals("0")) {
                    }
                    if (str7.equals("0")) {
                    }
                    i7 = i6;
                    if (c2) {
                    }
                    c1523Oq1 = new C1523Oq1(i8, V, O, a, str7, f6, i7, str8, str6);
                    if (h) {
                        if (c1552Ox2.E0.a(j6)) {
                        }
                        c1523Oq1 = new C1523Oq1(1, V, O, a, str7, f6, i7, str8, str6);
                    }
                    c1552Ox2 = this;
                    c1552Ox2.P0 = h;
                    if (h) {
                    }
                    j6 = j;
                    j5 = j4;
                    C = AbstractC8195vw.C(c1523Oq1.a);
                    if (C == 0) {
                    }
                    if (t0()) {
                    }
                }
            }
            str6 = "base";
            if (z6) {
            }
            f6 = f5;
            if (p0) {
            }
            if (c2) {
            }
            if (c2) {
            }
            a = c1627Pq1.a(j7);
            if (Float.isNaN(V)) {
            }
            j4 = j7;
            if (str7.equals("0")) {
            }
            if (str7.equals("0")) {
            }
            i7 = i6;
            if (c2) {
            }
            c1523Oq1 = new C1523Oq1(i8, V, O, a, str7, f6, i7, str8, str6);
            if (h) {
            }
            c1552Ox2 = this;
            c1552Ox2.P0 = h;
            if (h) {
            }
            j6 = j;
            j5 = j4;
            C = AbstractC8195vw.C(c1523Oq1.a);
            if (C == 0) {
            }
            if (t0()) {
            }
        }
        if (i == 3) {
            C0232Cf1 c0232Cf1 = c1552Ox2.F0;
            float f16 = c1552Ox2.p1;
            boolean z10 = f16 >= c0232Cf1.a || (c1552Ox2.P0 && f16 >= -40.0f);
            boolean z11 = c1552Ox2.O0 && c1552Ox2.s0.c();
            C0123Be0 c0123Be02 = AbstractC6914qo.a;
            int i12 = z10 ? 1 : (z11 && (AbstractC6914qo.a != null)) ? 2 : 3;
            if (i12 == 3) {
                c1552Ox2.Y1.m++;
                if (c1552Ox2.q1.a(j6)) {
                    float f17 = c1552Ox2.p1;
                    C0232Cf1 c0232Cf12 = c1552Ox2.F0;
                    q0(XU2.d("commit", f17, f17, c0232Cf12.c, "clean", null, Float.valueOf(c0232Cf12.a), null));
                }
                if (!c1552Ox2.p(50L, -1, "far")) {
                    return false;
                }
                c1552Ox2.Y1.a(4);
                return false;
            }
            c1552Ox2.R2 = i12;
        }
        int C2 = AbstractC8195vw.C(i);
        if (C2 == 0) {
            return false;
        }
        if (C2 == 1) {
            if (c3159bo != null) {
                if (z) {
                }
            }
            z2 = false;
        } else if (C2 == 2) {
            if (c1552Ox2.U(50L)) {
                long nanoTime = System.nanoTime();
                try {
                    if (c1552Ox2.T2 != 2) {
                        c1552Ox2.x2.unlock();
                    } else {
                        c1552Ox2.T2 = 3;
                        c1552Ox2.C1 = false;
                        c1552Ox2.B2 = nanoTime;
                        c1552Ox2.C2 = false;
                        long j8 = (nanoTime - c1552Ox2.A2) / 1000000;
                        c1552Ox2.z2++;
                        int i13 = c1552Ox2.z2;
                        C0123Be0 c0123Be03 = AbstractC6914qo.a;
                        FL fl = new FL(AbstractC6914qo.a != null);
                        C0123Be0 c0123Be04 = AbstractC6914qo.a;
                        if (c0123Be04 == null) {
                            incrementAndGet = 0;
                        } else {
                            incrementAndGet = AbstractC6914qo.e.incrementAndGet();
                            ((C8176vr0) c0123Be04.O).m = incrementAndGet;
                        }
                        fl.e = nanoTime / 1000000;
                        fl.f = incrementAndGet;
                        fl.g = true;
                        fl.j = false;
                        fl.h = false;
                        fl.i = false;
                        c1552Ox2.s1 = fl;
                        c1552Ox2.R0 = 0;
                        c1552Ox2.u1 = c1552Ox2.a1.get();
                        c1552Ox2.v1.b = -2305843009213693952L;
                        c1552Ox2.w1 = false;
                        c1552Ox2.P2 = 0;
                        c1552Ox2.V0 = null;
                        c1552Ox2.T0 = incrementAndGet;
                        try {
                            C2172Uw2 c2172Uw2 = C2172Uw2.a;
                            rk1 = Boolean.valueOf(C2172Uw2.z() && C2172Uw2.t());
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                            rk1 = obj;
                        }
                        c1552Ox2.U0 = ((Boolean) rk1).booleanValue() ? new ByteArrayOutputStream() : null;
                        c1552Ox2.t1 = null;
                        c1552Ox2.x2.unlock();
                        try {
                            C2172Uw2 c2172Uw22 = C2172Uw2.a;
                        } catch (Throwable th2) {
                            rk12 = new RK1(th2);
                        }
                        if (C2172Uw2.z() && C2172Uw2.t() && !TX2.b(C2172Uw2.B(), "everyone")) {
                            z5 = false;
                            rk12 = Boolean.valueOf(z5);
                            Object obj2 = Boolean.FALSE;
                            if (rk12 instanceof RK1) {
                                rk12 = obj2;
                            }
                            boolean booleanValue = ((Boolean) rk12).booleanValue();
                            z4 = fl.a;
                            if (z4 || fl.d || !booleanValue) {
                                c1552Ox2.h(!z4 ? fl.c : fl.b, new C0305Cx2(c1552Ox2, i13, 0));
                            } else {
                                c1552Ox2.h(1000L, new C0201Bx2(c1552Ox2, i13, fl, 0));
                            }
                            i2 = c1552Ox2.R2;
                            c1552Ox2.R2 = 1;
                            c1552Ox2.S2 = i2;
                            C8513xC1 c8513xC1 = c1552Ox2.W1;
                            C3657dn0 c3657dn0 = (C3657dn0) c1552Ox2.X1.b.k();
                            long j9 = c3657dn0 == null ? c3657dn0.a : -1L;
                            long nanoTime2 = System.nanoTime();
                            i3 = c8513xC1.e;
                            int i14 = 0;
                            float f18 = 0.0f;
                            i4 = 0;
                            while (i4 < i3) {
                                long j10 = c8513xC1.c[i4];
                                if (j9 <= j10 && j10 <= nanoTime2) {
                                    float f19 = c8513xC1.d[i4];
                                    if (f19 >= 0.0f) {
                                        f18 += f19;
                                        i5 = 1;
                                        i14++;
                                        i4 += i5;
                                    }
                                }
                                i5 = 1;
                                i4 += i5;
                            }
                            f3 = i14 != 0 ? -1.0f : f18 / i14;
                            long j11 = c1552Ox2.A2 + 300000000;
                            String str11 = "cleaned";
                            long j12 = 0;
                            if (i2 != 2 || c1552Ox2.s0.c()) {
                                C3657dn0 c3657dn02 = (C3657dn0) c1552Ox2.X1.b.k();
                                j2 = c3657dn02 == null ? c3657dn02.a : -1L;
                                if (0 <= j2 && j2 < j11) {
                                    y4 = c1552Ox2.r0.a;
                                    if (y4.G.tryLock()) {
                                        try {
                                            if (y4.i == null && y4.F != Long.MIN_VALUE) {
                                                long g = y4.b.g(j2);
                                                long g2 = y4.b.g(j11);
                                                if (g2 > g) {
                                                    j3 = j8;
                                                    if (g < y4.E || g2 > y4.F) {
                                                        f4 = f3;
                                                        str2 = "cleaned";
                                                        bArr = null;
                                                        if (bArr != null) {
                                                            c1552Ox2.X1.d(j11);
                                                            c = SK.d0(c1552Ox2.X1.c(Long.MIN_VALUE), Collections.singletonList(bArr));
                                                            c1552Ox2.S0 = bArr.length;
                                                            str4 = str2;
                                                            str3 = str4;
                                                        } else {
                                                            c = c1552Ox2.X1.c(Long.MIN_VALUE);
                                                            str3 = "raw";
                                                            str4 = str2;
                                                        }
                                                    } else {
                                                        int i15 = (int) (g2 - g);
                                                        bArr = new byte[i15 * 2];
                                                        int i16 = 0;
                                                        while (i16 < i15) {
                                                            float f20 = f3;
                                                            String str12 = str11;
                                                            long j13 = (i16 + g) % 64000;
                                                            long j14 = g;
                                                            short s = y4.D[(int) (j13 + ((((j13 ^ 64000) & ((-j13) | j13)) >> 63) & 64000))];
                                                            int i17 = i16 * 2;
                                                            bArr[i17] = (byte) (s & 255);
                                                            bArr[i17 + 1] = (byte) (s >> 8);
                                                            i16++;
                                                            f3 = f20;
                                                            str11 = str12;
                                                            g = j14;
                                                        }
                                                        f4 = f3;
                                                        str2 = str11;
                                                        if (bArr != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            f4 = f3;
                                            str2 = "cleaned";
                                            j3 = j8;
                                            bArr = null;
                                            if (bArr != null) {
                                            }
                                        } finally {
                                            y4.G.unlock();
                                        }
                                    }
                                }
                                f4 = f3;
                                str2 = "cleaned";
                                j3 = j8;
                                bArr = null;
                                if (bArr != null) {
                                }
                            } else {
                                c = c1552Ox2.X1.c(Long.MIN_VALUE);
                                str3 = "onset";
                                f4 = f3;
                                str4 = "cleaned";
                                j3 = j8;
                            }
                            if (!str3.equals(str4)) {
                                c1552Ox2.S0 = 0;
                            }
                            while (c.iterator().hasNext()) {
                                j12 = (((byte[]) r2.next()).length / 2) + j12;
                            }
                            AbstractC8766yD0.c("vad", "barge-in");
                            String g3 = XU2.g(c1552Ox2.u0.b);
                            StringBuilder m2 = AbstractC8195vw.m("BARGE commit pause_ms=", j3, " preroll=", str3);
                            m2.append(" sent_ms=");
                            m2.append((j12 * 1000) / c1552Ox2.R);
                            m2.append(g3);
                            String sb = m2.toString();
                            String str13 = !fl.a ? "words" : "engine";
                            String f21 = XU2.f(c1552Ox2.p1);
                            String b = AbstractC1815Rl1.b(i2);
                            String j15 = f4 >= 0.0f ? "-" : XU2.j(f4);
                            if (c1552Ox2.s0.c()) {
                                str5 = "";
                            } else {
                                float f22 = c1552Ox2.r0.a.k;
                                str5 = " erle_db=" + ((Object) (Float.isNaN(f22) ? "-" : XU2.f(f22)));
                            }
                            StringBuilder h2 = AbstractC8232w42.h(sb, " wait=", str13, " clean_db=", f21);
                            AbstractC3637di0.o(h2, " by=", b, " silero_mean=", j15);
                            h2.append(str5);
                            q0(h2.toString());
                            for (byte[] bArr2 : c) {
                                c1552Ox2.K(i0(bArr2.length, bArr2), bArr2.length, bArr2);
                            }
                            z2 = true;
                        }
                        z5 = true;
                        rk12 = Boolean.valueOf(z5);
                        Object obj22 = Boolean.FALSE;
                        if (rk12 instanceof RK1) {
                        }
                        boolean booleanValue2 = ((Boolean) rk12).booleanValue();
                        z4 = fl.a;
                        if (z4) {
                        }
                        c1552Ox2.h(!z4 ? fl.c : fl.b, new C0305Cx2(c1552Ox2, i13, 0));
                        i2 = c1552Ox2.R2;
                        c1552Ox2.R2 = 1;
                        c1552Ox2.S2 = i2;
                        C8513xC1 c8513xC12 = c1552Ox2.W1;
                        C3657dn0 c3657dn03 = (C3657dn0) c1552Ox2.X1.b.k();
                        if (c3657dn03 == null) {
                        }
                        long nanoTime22 = System.nanoTime();
                        i3 = c8513xC12.e;
                        int i142 = 0;
                        float f182 = 0.0f;
                        i4 = 0;
                        while (i4 < i3) {
                        }
                        if (i142 != 0) {
                        }
                        long j112 = c1552Ox2.A2 + 300000000;
                        String str112 = "cleaned";
                        long j122 = 0;
                        if (i2 != 2) {
                        }
                        C3657dn0 c3657dn022 = (C3657dn0) c1552Ox2.X1.b.k();
                        if (c3657dn022 == null) {
                        }
                        if (0 <= j2) {
                            y4 = c1552Ox2.r0.a;
                            if (y4.G.tryLock()) {
                            }
                        }
                        f4 = f3;
                        str2 = "cleaned";
                        j3 = j8;
                        bArr = null;
                        if (bArr != null) {
                        }
                        if (!str3.equals(str4)) {
                        }
                        while (c.iterator().hasNext()) {
                        }
                        AbstractC8766yD0.c("vad", "barge-in");
                        String g32 = XU2.g(c1552Ox2.u0.b);
                        StringBuilder m22 = AbstractC8195vw.m("BARGE commit pause_ms=", j3, " preroll=", str3);
                        m22.append(" sent_ms=");
                        m22.append((j122 * 1000) / c1552Ox2.R);
                        m22.append(g32);
                        String sb2 = m22.toString();
                        if (!fl.a) {
                        }
                        String f212 = XU2.f(c1552Ox2.p1);
                        String b2 = AbstractC1815Rl1.b(i2);
                        if (f4 >= 0.0f) {
                        }
                        if (c1552Ox2.s0.c()) {
                        }
                        StringBuilder h22 = AbstractC8232w42.h(sb2, " wait=", str13, " clean_db=", f212);
                        AbstractC3637di0.o(h22, " by=", b2, " silero_mean=", j15);
                        h22.append(str5);
                        q0(h22.toString());
                        while (r0.hasNext()) {
                        }
                        z2 = true;
                    }
                } catch (Throwable th3) {
                    c1552Ox2.x2.unlock();
                    throw th3;
                }
            }
            z2 = false;
        } else {
            if (C2 != 3) {
                throw new RuntimeException();
            }
            z2 = c1552Ox2.p(50L, -1, "decider");
        }
        if (z2) {
            c1552Ox2.Y1.a(i);
            z3 = true;
        } else {
            z3 = true;
            c1552Ox2.e2 = true;
            if (c1552Ox2.a2.a(j)) {
                int i18 = c1552Ox2.T2;
                if (i18 == 1) {
                    str = "NONE";
                } else if (i18 == 2) {
                    str = "PAUSED";
                } else {
                    if (i18 != 3) {
                        throw null;
                    }
                    str = "COMMITTED";
                }
                q0("BARGE ignored action=" + AbstractC5894mj.t(i) + " state=" + str.toLowerCase(Locale.ROOT));
            }
        }
        if (z2 && i == 3) {
            return z3;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0052, code lost:
    
        if (r4 != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        Object obj;
        try {
            try {
                int i = Build.VERSION.SDK_INT;
                EnumC3389cj enumC3389cj = EnumC3389cj.P;
                EnumC3389cj enumC3389cj2 = EnumC3389cj.Q;
                EnumC3389cj enumC3389cj3 = EnumC3389cj.N;
                if (i < 31) {
                    boolean z = this.l;
                    if (t()) {
                        enumC3389cj = enumC3389cj3;
                    } else if (z) {
                        enumC3389cj = enumC3389cj2;
                    }
                    if (enumC3389cj == enumC3389cj3) {
                        this.M.startBluetoothSco();
                        this.M.setBluetoothScoOn(true);
                    } else {
                        if (this.M.isBluetoothScoOn()) {
                            try {
                                this.M.stopBluetoothSco();
                            } catch (Throwable unused) {
                            }
                            this.M.setBluetoothScoOn(false);
                        }
                        this.M.setSpeakerphoneOn(enumC3389cj != enumC3389cj2);
                    }
                    enumC3389cj.toString();
                    return;
                }
                List p = M9.p(this.M);
                boolean z2 = this.l;
                ArrayList arrayList = new ArrayList(UK.t(p, 10));
                Iterator it = p.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
                }
                C3139bj i2 = i(arrayList);
                if (i2.a) {
                    enumC3389cj = enumC3389cj3;
                } else if (i2.b) {
                    enumC3389cj = EnumC3389cj.O;
                } else {
                    boolean z3 = i2.d;
                    if (z2) {
                    }
                    if (!i2.c && z3) {
                        enumC3389cj = enumC3389cj2;
                    }
                }
                Iterator it2 = p.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it2.next();
                        if (F(((AudioDeviceInfo) obj).getType()) == enumC3389cj) {
                            break;
                        }
                    }
                }
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                if (!(audioDeviceInfo != null ? this.M.setCommunicationDevice(audioDeviceInfo) : false)) {
                    this.M.setSpeakerphoneOn(!this.l);
                }
                if (audioDeviceInfo != null) {
                    audioDeviceInfo.getType();
                }
                enumC3389cj.toString();
            } catch (Exception unused2) {
                this.M.setSpeakerphoneOn(true ^ this.l);
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(byte[] bArr, int i, float f, boolean z) {
        boolean z2;
        char c;
        Object rk1;
        boolean z3;
        boolean z4 = this.T2 == 3;
        boolean z5 = z4 && this.C2;
        if (z5) {
            long j = this.a1.get() - this.K1;
            int i2 = this.W;
            if (i2 > 0 && j >= (i2 * 600) / 1000) {
                if (U(50L)) {
                    try {
                        if (this.T2 == 3 && this.C2) {
                            long j2 = this.a1.get() - this.K1;
                            int i3 = this.W;
                            if (i3 <= 0 || j2 < (i3 * 600) / 1000) {
                                this.x2.unlock();
                                z3 = false;
                            } else {
                                this.T2 = 1;
                                this.C1 = false;
                                this.z2++;
                                this.s1 = null;
                                this.t1 = null;
                                long nanoTime = (System.nanoTime() - this.B2) / 1000000;
                                this.x2.unlock();
                                F82 f82 = this.D2;
                                if (f82 != null) {
                                    f82.g(null);
                                }
                                this.U0 = null;
                                this.e2 = true;
                                this.b2 = true;
                                synchronized (this.z0) {
                                    C5414ko c5414ko = this.z0;
                                    long currentTimeMillis = System.currentTimeMillis();
                                    c5414ko.c = Math.max(c5414ko.c, c5414ko.a + currentTimeMillis);
                                    c5414ko.d = currentTimeMillis;
                                    c5414ko.f = true;
                                }
                                synchronized (this.A0) {
                                    this.A0.b = 0;
                                }
                                q0("BARGE commit over why=new_reply after_commit_ms=" + nanoTime);
                                z3 = true;
                            }
                        }
                        z3 = this.T2 == 1;
                    } finally {
                        this.x2.unlock();
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    z2 = true;
                    c = (z4 || (z5 && z2)) ? !z ? (char) 2 : (char) 3 : (char) 1;
                    if (c != 1 && this.C1 && !this.C2) {
                        C1727Qp1 v = v(this.D1);
                        if (v != null) {
                            Number number = (Number) v.N;
                            if (number.longValue() > this.D1) {
                                this.D1 = number.longValue();
                            }
                            byte[] bArr2 = (byte[]) v.O;
                            if (!(bArr2.length == 0)) {
                                K(i0(bArr2.length, bArr2), bArr2.length, bArr2);
                            }
                        }
                        return true;
                    }
                    if (c == 1) {
                        if (c == 3) {
                            return false;
                        }
                        AbstractC8766yD0.a(i / 32);
                        this.g.l(Float.valueOf(0.0f));
                        return true;
                    }
                    K(f, i, bArr);
                    ByteArrayOutputStream byteArrayOutputStream = this.U0;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.write(bArr, 0, i);
                        if (byteArrayOutputStream.size() >= (this.R * 2000) / 1000) {
                            final byte[] byteArray = byteArrayOutputStream.toByteArray();
                            this.U0 = null;
                            int i4 = this.T0;
                            try {
                                rk1 = this.W0.submit(new Callable() { // from class: vx2
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return C1552Ox2.this.q(0, "early", byteArray);
                                    }
                                });
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            this.V0 = (Future) (rk1 instanceof RK1 ? null : rk1);
                            q0("BARGE speaker early seq=" + i4 + " plain_ms=" + ((byteArray.length * 1000) / (this.R * 2)));
                        }
                    }
                    return true;
                }
            }
        }
        z2 = false;
        if (z4) {
        }
        if (c != 1) {
        }
        if (c == 1) {
        }
    }

    public final void k0() {
        byte[] bArr;
        R91 r91 = R91.a;
        synchronized (r91) {
            try {
                C3886ei c3886ei = R91.c;
                if (!c3886ei.isEmpty()) {
                    if (System.currentTimeMillis() - R91.h > 20000) {
                        synchronized (r91) {
                            c3886ei.clear();
                            R91.d = 0;
                            r91.d();
                        }
                    } else {
                        bArr = new byte[R91.d * 2];
                        Iterator<E> it = c3886ei.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            for (short s : (short[]) it.next()) {
                                int i2 = i + 1;
                                bArr[i] = (byte) (s & 255);
                                i += 2;
                                bArr[i2] = (byte) ((s >> 8) & 255);
                            }
                        }
                        R91 r912 = R91.a;
                        R91.c.clear();
                        R91.d = 0;
                        r912.d();
                    }
                }
                bArr = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bArr == null) {
            R91.j = 0;
        } else {
            int i3 = 0;
            while (i3 < bArr.length) {
                int min = Math.min(i3 + 3200, bArr.length);
                byte[] m = AbstractC6140ni.m(bArr, i3, min);
                if (!this.n && SystemClock.elapsedRealtime() >= WO2.d) {
                    this.d.l(m);
                }
                i3 = min;
            }
            int length = ((bArr.length / 2) * 1000) / 16000;
            R91.j = length;
            AtomicInteger atomicInteger = AbstractC8766yD0.a;
            AbstractC8766yD0.c("t2.7", "preroll-flushed ms=" + length);
        }
        if (this.L2) {
            return;
        }
        if (this.b) {
            if (this.Q != null) {
                return;
            }
            C1219Ls1 c1219Ls1 = O91.a;
            N91 c = O91.c("voice-manager", new C7952ux2(this));
            this.Q = c;
            if (c != null) {
                if (this.u) {
                    j0();
                    return;
                }
                return;
            }
        }
        F82 f82 = this.P;
        if (f82 == null || !f82.c()) {
            int i4 = this.R;
            int max = Math.max(AudioRecord.getMinBufferSize(i4, 16, 2), (i4 / 10) * 2);
            F82 f822 = this.q0;
            AudioRecord b0 = b0(max);
            if (b0 == null) {
                F82 d = KX2.d(this.j, null, 0, new C0929Ix2(this, max, f822, null), 3);
                this.P = d;
                this.q0 = d;
            } else {
                s(b0);
                F82 d2 = KX2.d(this.j, null, 0, new C1033Jx2(this, max, f822, null), 3);
                this.P = d2;
                this.q0 = d2;
            }
        }
    }

    public final void l(String str, Throwable th) {
        this.i0 = true;
        if (this.c2.compareAndSet(false, true)) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            String p0 = message != null ? AbstractC1564Pa2.p0(80, message) : null;
            StringBuilder o = AbstractC8195vw.o("BARGE ", str, " threw ", simpleName, ": ");
            o.append(p0);
            o.append(" - path off for this session, mic shut while she speaks");
            q0(o.toString());
        }
    }

    public final void l0() {
        if (this.V != null) {
            return;
        }
        boolean z = this.L2;
        B();
        this.s = this.k && !this.f0 && Z();
        T61 t61 = this.t;
        t61.a = 1;
        t61.b = 0;
        t61.c = 0;
        t61.d = -1.0f;
        C8356wZ2.S = this.G2;
        if (M() && !z && y()) {
            I("session");
        }
        this.V = u();
        this.o2 = true;
        this.g1 = this.a1.get();
        this.f1 = true;
        if (this.u) {
            j0();
        }
        if (this.c != null) {
            AudioTrack audioTrack = this.V;
            this.b0 = JR2.a(audioTrack != null ? audioTrack.getAudioSessionId() : 0);
        }
        W50 w50 = this.c0;
        if (w50 == null) {
            W50 w502 = new W50(Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP(this, 3)));
            this.c0 = w502;
            w50 = w502;
        }
        this.Z = KX2.d(this.j, w50, 0, new C1240Lx2(this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(C3159bo c3159bo, float f, float f2) {
        int incrementAndGet;
        Object rk1;
        C1727Qp1 v;
        long j;
        int i;
        String str;
        boolean z;
        int i2 = 3;
        int i3 = 1;
        if (this.V == null || !U(50L)) {
            return false;
        }
        long nanoTime = System.nanoTime();
        try {
            if (this.T2 != 1) {
                return false;
            }
            this.T2 = 3;
            this.C1 = true;
            this.B2 = nanoTime;
            this.C2 = false;
            this.z2++;
            int i4 = this.z2;
            FL fl = new FL(true);
            C0123Be0 c0123Be0 = AbstractC6914qo.a;
            C0123Be0 c0123Be02 = AbstractC6914qo.a;
            if (c0123Be02 == null) {
                incrementAndGet = 0;
            } else {
                incrementAndGet = AbstractC6914qo.e.incrementAndGet();
                ((C8176vr0) c0123Be02.O).m = incrementAndGet;
            }
            fl.e = nanoTime / 1000000;
            fl.f = incrementAndGet;
            fl.g = true;
            fl.j = false;
            fl.h = false;
            fl.i = false;
            this.s1 = fl;
            this.R0 = 0;
            this.u1 = this.a1.get();
            this.v1.b = -2305843009213693952L;
            this.w1 = false;
            this.P2 = 0;
            this.V0 = null;
            this.T0 = incrementAndGet;
            this.U0 = null;
            this.t1 = null;
            this.S2 = 2;
            try {
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (C2172Uw2.z() && C2172Uw2.t() && !TX2.b(C2172Uw2.B(), "everyone")) {
                z = false;
                rk1 = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                if (((Boolean) rk1).booleanValue()) {
                    h(fl.a ? fl.c : fl.b, new C0305Cx2(this, i4, i2));
                } else {
                    h(1000L, new C0201Bx2(this, i4, fl, i3));
                }
                C8952yx2 w = w(c3159bo);
                long j2 = w.b;
                this.D1 = j2;
                v = v(j2);
                if (v != null) {
                    this.D1 = Math.max(this.D1, ((Number) v.N).longValue());
                    byte[] bArr = (byte[]) v.O;
                    if (!(bArr.length == 0)) {
                        j = ((bArr.length / 2) * 1000) / this.R;
                        K(i0(bArr.length, bArr), bArr.length, bArr);
                        this.b2 = true;
                        this.e2 = true;
                        synchronized (this.A0) {
                            C6042nJ1 c6042nJ1 = this.A0;
                            c6042nJ1.j++;
                            i = c6042nJ1.b;
                        }
                        C1523Oq1 c1523Oq1 = this.N0;
                        long j3 = (nanoTime - w.a) / 1000000;
                        String str2 = w.c;
                        String f3 = XU2.f(f2);
                        String f4 = c1523Oq1 != null ? XU2.f(c1523Oq1.b) : "-";
                        String f5 = c1523Oq1 != null ? XU2.f(c1523Oq1.c) : "-";
                        String j4 = XU2.j(f);
                        if (c1523Oq1 == null || (str = c1523Oq1.i) == null) {
                            str = "-";
                        }
                        StringBuilder m = AbstractC8195vw.m("BARGE listen onset_ms=", j3, " onset_by=", str2);
                        AbstractC3637di0.o(m, " removed_db=", f3, " est_db=", f4);
                        AbstractC3637di0.o(m, " her_db=", f5, " prob=", j4);
                        YK1.f(m, " sent_ms=", j, " bar=");
                        m.append(str);
                        m.append(" cries=");
                        m.append(i);
                        m.append(" - she plays on, the words decide");
                        q0(m.toString());
                        return j > 0;
                    }
                }
                j = 0;
                this.b2 = true;
                this.e2 = true;
                synchronized (this.A0) {
                }
            }
            z = true;
            rk1 = Boolean.valueOf(z);
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
            }
            if (((Boolean) rk1).booleanValue()) {
            }
            C8952yx2 w2 = w(c3159bo);
            long j22 = w2.b;
            this.D1 = j22;
            v = v(j22);
            if (v != null) {
            }
            j = 0;
            this.b2 = true;
            this.e2 = true;
            synchronized (this.A0) {
            }
        } finally {
            this.x2.unlock();
        }
    }

    public final void m0(InterfaceC0439Ef0 interfaceC0439Ef0) {
        if (interfaceC0439Ef0 == null) {
            interfaceC0439Ef0 = this.G1;
        }
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        } else {
            J();
        }
    }

    public final boolean n(C3159bo c3159bo, float f) {
        String str;
        Integer valueOf;
        AudioTrack audioTrack = this.V;
        if (audioTrack == null || !U(50L)) {
            return false;
        }
        long nanoTime = System.nanoTime();
        try {
            if (this.T2 != 1) {
                return false;
            }
            try {
                audioTrack.pause();
            } catch (Throwable unused) {
            }
            this.p1 = -120.0f;
            this.y2 = true;
            this.T2 = 2;
            this.A2 = nanoTime;
            long j = 0;
            this.t2 = BU2.f(N(audioTrack) - this.r2, 0L);
            this.z2++;
            int i = this.z2;
            try {
                this.s0.f(nanoTime);
            } catch (Throwable th) {
                l("detector", th);
            }
            h(this.u0.a.v, new C0305Cx2(this, i, 5));
            C8952yx2 w = w(c3159bo);
            this.X1.d(w.b);
            synchronized (this.A0) {
                this.A0.e++;
            }
            long j2 = (nanoTime - w.a) / 1000000;
            while (this.X1.b.iterator().hasNext()) {
                j += ((C3657dn0) r4.next()).b.length / 2;
            }
            long j3 = (j * 1000) / r1.a;
            String str2 = this.u0.b;
            C1523Oq1 c1523Oq1 = this.N0;
            String f2 = XU2.f(c3159bo.c);
            String j4 = XU2.j(f);
            String g = XU2.g(str2);
            String e = c1523Oq1 == null ? "" : XU2.e(c1523Oq1, true);
            StringBuilder f3 = AbstractC8232w42.f(j2, "BARGE pause onset_ms=", " bands=");
            AbstractC8195vw.t(c3159bo.b, " excess=", f2, " prob=", f3);
            f3.append(j4);
            f3.append(" held_ms=");
            f3.append(j3);
            String g2 = AbstractC6454oy.g(f3, g, e);
            String str3 = w.c;
            String format = Float.isNaN(w.d) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(w.d)}, 1));
            String s = this.P0 ? AbstractC5894mj.s(" by_pitch=1", this.s0.i()) : "";
            String format2 = Float.isNaN(w.e) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(w.e)}, 1));
            C1523Oq1 c1523Oq12 = this.N0;
            if (c1523Oq12 == null || (str = c1523Oq12.i) == null) {
                str = "-";
            }
            synchronized (this.A0) {
                valueOf = Integer.valueOf(this.A0.b);
            }
            StringBuilder h = AbstractC8232w42.h(g2, " onset_by=", str3, " echo_before_db=", format);
            AbstractC3637di0.o(h, s, " onset_bar_db=", format2, " bar=");
            h.append(str);
            h.append(" cries=");
            h.append(valueOf);
            q0(h.toString());
            return true;
        } finally {
            this.x2.unlock();
        }
    }

    public final void n0() {
        this.G.b();
        C5664lo c5664lo = this.H;
        c5664lo.c = false;
        c5664lo.b = 0;
        c5664lo.a = 0.05f;
        synchronized (this.K) {
            this.K.clear();
        }
        this.L = false;
        C1219Ls1 c1219Ls1 = O91.a;
        O91.b(this.Q);
        this.Q = null;
        F82 f82 = this.P;
        if (f82 != null) {
            f82.g(null);
        }
        this.P = null;
        C();
        AudioRecord audioRecord = this.N;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Throwable unused) {
            }
            try {
                audioRecord.release();
            } catch (Throwable unused2) {
            }
        }
        this.N = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0291 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x08a5 A[Catch: all -> 0x08c0, TryCatch #0 {all -> 0x08c0, blocks: (B:213:0x0886, B:234:0x0894, B:236:0x08a1, B:237:0x08a5, B:239:0x08b7), top: B:212:0x0886 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x044d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0532 A[Catch: all -> 0x04f1, TryCatch #9 {all -> 0x04f1, blocks: (B:427:0x04d7, B:428:0x04dd, B:430:0x04e3, B:432:0x04eb, B:433:0x04f4, B:435:0x050b, B:436:0x0515, B:438:0x051d, B:441:0x0522, B:445:0x0532, B:446:0x053c, B:448:0x0540, B:450:0x054e, B:451:0x0557, B:454:0x0562, B:455:0x0567, B:460:0x0576, B:462:0x0580, B:465:0x0591), top: B:426:0x04d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0540 A[Catch: all -> 0x04f1, TryCatch #9 {all -> 0x04f1, blocks: (B:427:0x04d7, B:428:0x04dd, B:430:0x04e3, B:432:0x04eb, B:433:0x04f4, B:435:0x050b, B:436:0x0515, B:438:0x051d, B:441:0x0522, B:445:0x0532, B:446:0x053c, B:448:0x0540, B:450:0x054e, B:451:0x0557, B:454:0x0562, B:455:0x0567, B:460:0x0576, B:462:0x0580, B:465:0x0591), top: B:426:0x04d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x054e A[Catch: all -> 0x04f1, TryCatch #9 {all -> 0x04f1, blocks: (B:427:0x04d7, B:428:0x04dd, B:430:0x04e3, B:432:0x04eb, B:433:0x04f4, B:435:0x050b, B:436:0x0515, B:438:0x051d, B:441:0x0522, B:445:0x0532, B:446:0x053c, B:448:0x0540, B:450:0x054e, B:451:0x0557, B:454:0x0562, B:455:0x0567, B:460:0x0576, B:462:0x0580, B:465:0x0591), top: B:426:0x04d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x058d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(long j, byte[] bArr, int i, int i2) {
        boolean z;
        boolean z2;
        P61 p61;
        boolean z3;
        long j2;
        String str;
        long N;
        long j3;
        long j4;
        float k;
        boolean z4;
        int i3;
        long j5;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i4;
        C4913io c4913io;
        int C;
        int b;
        float f;
        boolean z10;
        boolean z11;
        boolean z12;
        C3159bo c3159bo;
        Iterator it;
        int c;
        boolean z13;
        long j6;
        float f2;
        C0232Cf1 c0232Cf1;
        long j7;
        long j8;
        int c2;
        float f3;
        long j9;
        long j10;
        float f4;
        boolean z14;
        WY1 wy1;
        WY1 wy12;
        int i5;
        Object rk1;
        if (this.b2) {
            this.b2 = false;
            this.X1.b.clear();
        }
        if (this.e2) {
            this.e2 = false;
            try {
                this.u0.d();
            } catch (Throwable th) {
                l("decider", th);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z15 = this.n || SystemClock.elapsedRealtime() < WO2.d || currentTimeMillis < this.E || c0();
        P61 p612 = this.d0;
        if (this.h0 != null && p612 != P61.OFF && !this.i0) {
            if (this.l0) {
                this.l0 = false;
                boolean Z = Z();
                if (Z != this.j0) {
                    this.j0 = Z;
                    q0("BARGE output own_speaker=" + Z);
                }
            }
            int i6 = this.o0 - 1;
            this.o0 = i6;
            if (i6 <= 0) {
                this.o0 = 5;
                try {
                    rk1 = Integer.valueOf(this.M.getStreamVolume(3));
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                boolean z16 = rk1 instanceof RK1;
                Object obj = rk1;
                if (z16) {
                    obj = -1;
                }
                int intValue = ((Number) obj).intValue();
                if (intValue >= 0) {
                    int i7 = this.n0;
                    this.n0 = intValue;
                    if (i7 < 0) {
                        this.k0.incrementAndGet();
                    } else if (intValue != i7) {
                        q0("BARGE output music_volume=" + i7 + "->" + intValue);
                        int i8 = intValue > i7 ? 1 : -1;
                        while (i7 != intValue) {
                            i7 += i8;
                            List list = R61.a;
                            E(R61.c(i7, this.m, this.j0));
                        }
                    }
                }
            }
            int andSet = this.k0.getAndSet(0);
            for (int i9 = 0; i9 < andSet; i9++) {
                List list2 = R61.a;
                E(R61.c(this.n0, this.m, this.j0));
            }
        }
        boolean z17 = (z15 || this.h0 == null || p612 == P61.OFF || this.i0 || !this.j0) ? false : true;
        if (z17) {
            p612.getClass();
            if (p612 == P61.ON || p612 == P61.ON_AEC3) {
                z = true;
                z2 = this.s0.g;
                p612.getClass();
                p61 = P61.ON_AEC3;
                if (p612 != p61) {
                    j2 = currentTimeMillis;
                    z3 = true;
                } else {
                    z3 = false;
                    j2 = currentTimeMillis;
                }
                if (z2 != z3) {
                    this.s0.g = p612 == p61;
                    this.e2 = true;
                    C1627Pq1 c1627Pq1 = this.L0;
                    c1627Pq1.l = -2305843009213693952L;
                    c1627Pq1.m = -2305843009213693952L;
                }
                str = !this.i0 ? "broken" : z15 ? "mic" : !this.j0 ? "route" : "setting";
                if (!z && this.T2 == 2) {
                    p(50L, -1, str);
                }
                if (!z && this.C1 && this.T2 == 3 && !this.C2) {
                    G(str, "");
                }
                boolean z18 = !this.r || j2 - this.D < 800 || j2 - this.C < 350;
                AudioTrack audioTrack = this.V;
                N = audioTrack == null ? N(audioTrack) : -1L;
                j3 = this.w0;
                if (N == j3) {
                    if (j3 < 0 || N <= j3) {
                        j4 = j2;
                    } else {
                        j4 = j2;
                        this.x0 = j4;
                    }
                    this.w0 = N;
                } else {
                    j4 = j2;
                }
                boolean z19 = this.y2 && (this.r || j4 - this.x0 < 150);
                if (i2 >= 2) {
                    int i10 = i + i2;
                    double d = 0.0d;
                    int i11 = i;
                    int i12 = 0;
                    while (true) {
                        int i13 = i11 + 1;
                        if (i13 >= i10) {
                            break;
                        }
                        int i14 = (bArr[i13] << 8) | (bArr[i11] & 255);
                        d += i14 * i14;
                        i12++;
                        i11 += 2;
                    }
                    if (i12 != 0) {
                        k = BU2.k((float) (Math.sqrt(d / i12) / 32768.0d), 0.0f, 1.0f);
                        boolean z20 = k >= 0.03f;
                        float log10 = k <= 1.0E-6f ? -120.0f : (float) (Math.log10(k) * 20.0d);
                        float[] fArr = this.G0;
                        int i15 = this.H0;
                        fArr[i15] = log10;
                        this.H0 = (i15 + 1) % fArr.length;
                        if (this.T2 == 2) {
                            z4 = z20;
                            long nanoTime = System.nanoTime() - this.A2;
                            List list3 = R61.a;
                            if (nanoTime >= R61.a(this.h0) * 1000000 && log10 > this.p1) {
                                this.p1 = log10;
                            }
                        } else {
                            z4 = z20;
                        }
                        i3 = this.s0.a.s;
                        if (i3 != this.r1) {
                            this.r1 = i3;
                            if (z19) {
                                WG1 wg1 = this.v0;
                                long nanoTime2 = (System.nanoTime() / 1000000) + 1500;
                                if (nanoTime2 > wg1.e) {
                                    wg1.e = nanoTime2;
                                }
                            }
                        }
                        if (z && z18 && this.T2 != 3) {
                            C3907en0 c3907en0 = this.X1;
                            c3907en0.getClass();
                            i5 = i2 - (i2 & 1);
                            if (i5 > 0) {
                                j5 = j;
                                c3907en0.b.h(new C3657dn0(AbstractC6140ni.m(bArr, i, i5 + i), j5));
                                if (z17) {
                                    z5 = z18;
                                    z6 = z;
                                    z7 = false;
                                } else {
                                    boolean z21 = z18 || this.T2 != 1;
                                    if (z21) {
                                        C6164no c6164no = this.I;
                                        if (c6164no == null || c6164no.a == null || c6164no.b) {
                                            c6164no = null;
                                        }
                                        if (c6164no != null) {
                                            if (this.d2) {
                                                f = log10;
                                            } else {
                                                c6164no.g = 0;
                                                try {
                                                    wy12 = c6164no.a;
                                                } catch (Throwable unused) {
                                                }
                                                if (wy12 != null) {
                                                    f = log10;
                                                    try {
                                                        Arrays.fill(wy12.b, 0.0f);
                                                        Arrays.fill(wy12.c, 0.0f);
                                                    } catch (Throwable unused2) {
                                                    }
                                                    C8513xC1 c8513xC1 = this.W1;
                                                    c8513xC1.e = 0;
                                                    c8513xC1.f = 0;
                                                    this.d2 = true;
                                                }
                                                f = log10;
                                                C8513xC1 c8513xC12 = this.W1;
                                                c8513xC12.e = 0;
                                                c8513xC12.f = 0;
                                                this.d2 = true;
                                            }
                                            WY1 wy13 = c6164no.a;
                                            if (wy13 != null && !c6164no.b) {
                                                int i16 = i + i2;
                                                int i17 = i;
                                                int i18 = 0;
                                                while (true) {
                                                    if (i17 + 1 >= i16) {
                                                        break;
                                                    }
                                                    int i19 = i16;
                                                    float[] fArr2 = c6164no.f;
                                                    z5 = z18;
                                                    int i20 = c6164no.g;
                                                    z6 = z;
                                                    int i21 = i20 + 1;
                                                    c6164no.g = i21;
                                                    fArr2[i20] = ((bArr[i17] & 255) | (bArr[r6] << 8)) / 32768.0f;
                                                    i17 += 2;
                                                    int i22 = i18 + 1;
                                                    if (i21 == 512) {
                                                        c6164no.g = 0;
                                                        try {
                                                            float a = wy13.a(fArr2, 0);
                                                            C8513xC1 c8513xC13 = this.W1;
                                                            long j11 = ((i18 - 511) * 62500) + j5;
                                                            int i23 = c8513xC13.f;
                                                            wy1 = wy13;
                                                            c8513xC13.c[i23] = j11;
                                                            c8513xC13.d[i23] = a;
                                                            int i24 = c8513xC13.a;
                                                            c8513xC13.f = (i23 + 1) % i24;
                                                            int i25 = c8513xC13.e;
                                                            if (i25 < i24) {
                                                                c8513xC13.e = i25 + 1;
                                                            }
                                                        } catch (Throwable unused3) {
                                                            c6164no.b = true;
                                                        }
                                                    } else {
                                                        wy1 = wy13;
                                                    }
                                                    i18 = i22;
                                                    i16 = i19;
                                                    wy13 = wy1;
                                                    z18 = z5;
                                                    z = z6;
                                                }
                                            }
                                        } else {
                                            f = log10;
                                        }
                                        z5 = z18;
                                        z6 = z;
                                    } else {
                                        f = log10;
                                        z5 = z18;
                                        z6 = z;
                                        this.d2 = false;
                                    }
                                    this.r0.a.o = z21;
                                    this.s0.i = z21;
                                    try {
                                        boolean z22 = z21;
                                        List<C3159bo> e = this.s0.e(j, bArr, i, i2);
                                        if (e.isEmpty()) {
                                            z10 = false;
                                            z7 = false;
                                        } else {
                                            C6972r20 c6972r20 = this.s0;
                                            C6972r20 c6972r202 = c6972r20 instanceof InterfaceC2594Yy0 ? c6972r20 : null;
                                            boolean c3 = c6972r20.c();
                                            if (c3 != this.M0) {
                                                this.M0 = c3;
                                                AbstractC6140ni.r(this.I0, Float.NaN);
                                                C1627Pq1 c1627Pq12 = this.L0;
                                                c1627Pq12.l = -2305843009213693952L;
                                                c1627Pq12.m = -2305843009213693952L;
                                            }
                                            this.I0[this.K0] = c6972r202 != null ? c6972r202.d() : Float.NaN;
                                            this.J0[this.K0] = c6972r202 != null ? c6972r202.a.u : Float.NaN;
                                            this.K0 = (this.K0 + 1) % 15;
                                            long nanoTime3 = System.nanoTime() / 1000000;
                                            synchronized (this.z0) {
                                                z11 = j4 < this.z0.c;
                                            }
                                            if (z11 && z19 && this.s0.c()) {
                                                long j12 = ((C3159bo) e.get(e.size() - 1)).a;
                                                synchronized (this.z0) {
                                                    j9 = this.z0.d;
                                                }
                                                long j13 = j4 - j9;
                                                try {
                                                    j10 = j13;
                                                } catch (Throwable unused4) {
                                                    j10 = j13;
                                                }
                                                try {
                                                    f4 = Y4.e(this.r0.a, j12 - (BU2.m(j13, 0L, 400L) * 1000000), j12);
                                                } catch (Throwable unused5) {
                                                    f4 = Float.NaN;
                                                    synchronized (this.z0) {
                                                    }
                                                }
                                                synchronized (this.z0) {
                                                    C5414ko c5414ko = this.z0;
                                                    if (c5414ko.f && j4 < c5414ko.c && j4 - c5414ko.d >= 700 && !Float.isNaN(f4) && f4 >= 30.0f) {
                                                        c5414ko.c = j4;
                                                        c5414ko.g++;
                                                        z14 = true;
                                                    }
                                                    z14 = false;
                                                }
                                                if (z14) {
                                                    StringBuilder m = AbstractC8195vw.m("BARGE grace ended after_ms=", j10, " removed_db=", String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1)));
                                                    m.append(" - her reference is in place");
                                                    q0(m.toString());
                                                    z12 = false;
                                                    if (this.s0.c()) {
                                                        C2979b5 c2979b5 = this.r0;
                                                        C8513xC1 c8513xC14 = this.W1;
                                                        if (c2979b5.b()) {
                                                            try {
                                                                Iterator it2 = c2979b5.h.iterator();
                                                                while (it2.hasNext()) {
                                                                    C3159bo c3159bo2 = (C3159bo) it2.next();
                                                                    if (z22) {
                                                                        c2979b5.e.b(c3159bo2);
                                                                    }
                                                                    int a2 = c2979b5.f.a(c3159bo2.a / 1000000, c3159bo2.d, z19, z4);
                                                                    if (a2 == 3) {
                                                                        c2979b5.e.k++;
                                                                    }
                                                                    c2979b5.f.getClass();
                                                                    if (a2 != 1 && !c3159bo2.e) {
                                                                        c3159bo = C3159bo.a(c3159bo2, 0, 0.0f, true, 15);
                                                                        if (z12 && z19) {
                                                                            if (z22) {
                                                                                c2979b5.e.l++;
                                                                            }
                                                                            if (!c3159bo.e) {
                                                                                it = it2;
                                                                                c3159bo = C3159bo.a(c3159bo, 0, 0.0f, true, 15);
                                                                                float a3 = c8513xC14 != null ? c8513xC14.a(c3159bo2.a) : -1.0f;
                                                                                c = c2979b5.d.c(c3159bo, a3, nanoTime3);
                                                                                if (c != 1) {
                                                                                    if (z22) {
                                                                                        c2979b5.e.a(c);
                                                                                    }
                                                                                    int C2 = AbstractC8195vw.C(c);
                                                                                    if (c2979b5.g[C2 != 1 ? C2 != 2 ? (char) 2 : (char) 1 : (char) 0].a(nanoTime3)) {
                                                                                        c2979b5.b.l(XU2.c(c, c3159bo2, a3, c2979b5.a.t));
                                                                                    } else {
                                                                                        c2979b5.e.j++;
                                                                                    }
                                                                                }
                                                                                it2 = it;
                                                                            }
                                                                        }
                                                                        it = it2;
                                                                        if (c8513xC14 != null) {
                                                                        }
                                                                        c = c2979b5.d.c(c3159bo, a3, nanoTime3);
                                                                        if (c != 1) {
                                                                        }
                                                                        it2 = it;
                                                                    }
                                                                    c3159bo = c3159bo2;
                                                                    if (z12) {
                                                                        if (z22) {
                                                                        }
                                                                        if (!c3159bo.e) {
                                                                        }
                                                                    }
                                                                    it = it2;
                                                                    if (c8513xC14 != null) {
                                                                    }
                                                                    c = c2979b5.d.c(c3159bo, a3, nanoTime3);
                                                                    if (c != 1) {
                                                                    }
                                                                    it2 = it;
                                                                }
                                                            } finally {
                                                                try {
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                        if (this.s0.g && !this.t0) {
                                                            this.t0 = true;
                                                            String str2 = this.r0.c;
                                                            if (str2 == null) {
                                                                str2 = "not running";
                                                            }
                                                            q0("BARGE canceller fallback why=" + XU2.i(str2) + " front=band");
                                                        }
                                                    } else {
                                                        C2979b5 c2979b52 = this.r0;
                                                    }
                                                    z13 = true;
                                                    boolean z23 = false;
                                                    for (C3159bo c3159bo3 : e) {
                                                        boolean z24 = (!c3159bo3.d || c3159bo3.b > 1 || c3159bo3.e) ? false : z13;
                                                        float a4 = this.W1.a(c3159bo3.a);
                                                        C1503Ol1 c1503Ol1 = this.V1;
                                                        long j14 = c3159bo3.a;
                                                        if (c3159bo3.b < c1503Ol1.a) {
                                                            j8 = j4;
                                                        } else {
                                                            j8 = j4;
                                                            if (c1503Ol1.c == Long.MIN_VALUE || j14 - c1503Ol1.d > c1503Ol1.b) {
                                                                c1503Ol1.c = j14;
                                                            }
                                                            c1503Ol1.d = j14;
                                                        }
                                                        if (z22) {
                                                            this.Y1.b(c3159bo3);
                                                        }
                                                        int a5 = this.v0.a(c3159bo3.a / 1000000, c3159bo3.d, z19, z4);
                                                        if (a5 == 3) {
                                                            this.Y1.k++;
                                                            if (!this.y0) {
                                                                this.y0 = true;
                                                                int i26 = c3159bo3.b;
                                                                String format = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c3159bo3.c)}, 1));
                                                                String valueOf = this.N1 == Long.MIN_VALUE ? "-" : String.valueOf(this.N1);
                                                                StringBuilder l = AbstractC8195vw.l("BARGE no_ref bands=", i26, " excess=", format, " ref_lead_ms=");
                                                                l.append(valueOf);
                                                                l.append(" - repaired");
                                                                q0(l.toString());
                                                                try {
                                                                    this.s0.a(nanoTime3 * 1000000);
                                                                } catch (Throwable th3) {
                                                                    l("detector", th3);
                                                                }
                                                            }
                                                        }
                                                        this.v0.getClass();
                                                        C3159bo a6 = (a5 == 1 || c3159bo3.e) ? c3159bo3 : C3159bo.a(c3159bo3, 0, 0.0f, true, 15);
                                                        try {
                                                            if (z12 && z19) {
                                                                if (z22) {
                                                                    this.Y1.l++;
                                                                }
                                                                if (!a6.e) {
                                                                    a6 = C3159bo.a(a6, 0, 0.0f, true, 15);
                                                                    if (!z19 && this.T2 == 1 && !a6.e && this.s0.h(c3159bo3.a)) {
                                                                        a6 = C3159bo.a(a6, Math.max(a6.b, 20), Math.max(a6.c, 30.0f), false, 25);
                                                                    }
                                                                    if (this.T2 != 1 && this.y2 && a4 >= 0.6f) {
                                                                        this.Q0 = System.nanoTime();
                                                                    }
                                                                    C1627Pq1 c1627Pq13 = this.L0;
                                                                    long j15 = a6.a / 1000000;
                                                                    int i27 = a6.b;
                                                                    if (!a6.e) {
                                                                        c1627Pq13.getClass();
                                                                    } else if (i27 >= c1627Pq13.d) {
                                                                        long j16 = c1627Pq13.m;
                                                                        if (j16 == -2305843009213693952L || j15 - j16 > c1627Pq13.e) {
                                                                            c1627Pq13.l = j15;
                                                                        }
                                                                        c1627Pq13.m = j15;
                                                                    }
                                                                    c2 = this.u0.c(a6, a4, nanoTime3);
                                                                    if (c2 != 1) {
                                                                        if (z6) {
                                                                            f3 = f;
                                                                            if (j(c2, c3159bo3, a4, z5, nanoTime3)) {
                                                                                f = f3;
                                                                                z13 = z24;
                                                                                j4 = j8;
                                                                                z23 = true;
                                                                            } else {
                                                                                f = f3;
                                                                                z13 = z24;
                                                                                j4 = j8;
                                                                            }
                                                                        } else {
                                                                            if (z22) {
                                                                                this.Y1.a(c2);
                                                                            }
                                                                            int C3 = AbstractC8195vw.C(c2);
                                                                            if (this.Z1[C3 != 1 ? C3 != 2 ? (char) 2 : (char) 1 : (char) 0].a(nanoTime3)) {
                                                                                String t = AbstractC5894mj.t(c2);
                                                                                float f5 = c3159bo3.c;
                                                                                Locale locale = Locale.ROOT;
                                                                                String format2 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1));
                                                                                String format3 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(a4)}, 1));
                                                                                StringBuilder g = AbstractC8232w42.g("BARGE shadow would=", t, " bands=");
                                                                                AbstractC8195vw.t(c3159bo3.b, " excess=", format2, " prob=", g);
                                                                                g.append(format3);
                                                                                g.append(" ref=");
                                                                                g.append(c3159bo3.d ? 1 : 0);
                                                                                q0(g.toString());
                                                                            } else {
                                                                                this.Y1.j++;
                                                                            }
                                                                        }
                                                                    }
                                                                    f3 = f;
                                                                    f = f3;
                                                                    z13 = z24;
                                                                    j4 = j8;
                                                                }
                                                            }
                                                            c2 = this.u0.c(a6, a4, nanoTime3);
                                                            if (c2 != 1) {
                                                            }
                                                            f3 = f;
                                                            f = f3;
                                                            z13 = z24;
                                                            j4 = j8;
                                                        } catch (Throwable th4) {
                                                            z7 = false;
                                                            l("decider", th4);
                                                        }
                                                        if (!z19) {
                                                        }
                                                        if (this.T2 != 1) {
                                                            this.Q0 = System.nanoTime();
                                                        }
                                                        C1627Pq1 c1627Pq132 = this.L0;
                                                        long j152 = a6.a / 1000000;
                                                        int i272 = a6.b;
                                                        if (!a6.e) {
                                                        }
                                                    }
                                                    j6 = j4;
                                                    f2 = f;
                                                    z7 = false;
                                                    if (z13 && z19) {
                                                        c0232Cf1 = this.F0;
                                                        j7 = c0232Cf1.d;
                                                        if (j7 != Long.MIN_VALUE) {
                                                            float f6 = c0232Cf1.c;
                                                            if (f6 > -120.0f) {
                                                                c0232Cf1.c = f6 - ((c0232Cf1.b * ((float) BU2.f(j6 - j7, 0L))) / 1000.0f);
                                                            }
                                                        }
                                                        c0232Cf1.d = j6;
                                                        if (f2 > c0232Cf1.c) {
                                                            c0232Cf1.c = f2;
                                                        }
                                                    }
                                                    z10 = z23;
                                                }
                                            }
                                            z12 = z11;
                                            if (this.s0.c()) {
                                            }
                                            z13 = true;
                                            boolean z232 = false;
                                            while (r34.hasNext()) {
                                            }
                                            j6 = j4;
                                            f2 = f;
                                            z7 = false;
                                            if (z13) {
                                                c0232Cf1 = this.F0;
                                                j7 = c0232Cf1.d;
                                                if (j7 != Long.MIN_VALUE) {
                                                }
                                                c0232Cf1.d = j6;
                                                if (f2 > c0232Cf1.c) {
                                                }
                                            }
                                            z10 = z232;
                                        }
                                    } catch (Throwable th5) {
                                        z7 = false;
                                        l("detector", th5);
                                        z10 = false;
                                    }
                                    if (z10) {
                                        z8 = true;
                                        if (z6 && this.T2 == 2) {
                                            long nanoTime4 = System.nanoTime() / 1000000;
                                            try {
                                                c4913io = this.u0;
                                                C = AbstractC8195vw.C(c4913io.A);
                                            } catch (Throwable th6) {
                                                l("decider", th6);
                                                i4 = 1;
                                            }
                                            if (C != 1) {
                                                long j17 = nanoTime4 - c4913io.n;
                                                C5163jo c5163jo = c4913io.a;
                                                if (j17 >= (c5163jo.v - c5163jo.w) - c4913io.z) {
                                                    b = c4913io.b(nanoTime4);
                                                    i4 = b;
                                                    if (i4 != 1 && j(i4, null, -1.0f, z5, nanoTime4)) {
                                                        z9 = true;
                                                        if (z6) {
                                                            C3907en0 c3907en02 = this.X1;
                                                            long j18 = this.T2 == 2 ? 4000L : 1900L;
                                                            C3657dn0 c3657dn0 = (C3657dn0) c3907en02.b.m();
                                                            if (c3657dn0 != null) {
                                                                c3907en02.d(((((c3657dn0.b.length / 2) * 1000000000) / c3907en02.a) + c3657dn0.a) - (j18 * 1000000));
                                                            }
                                                        }
                                                        return z9;
                                                    }
                                                }
                                            } else if (C == 2 && nanoTime4 - c4913io.x >= c4913io.a.C) {
                                                c4913io.g();
                                            }
                                            b = 1;
                                            i4 = b;
                                            if (i4 != 1) {
                                                z9 = true;
                                                if (z6) {
                                                }
                                                return z9;
                                            }
                                        }
                                        z9 = z8;
                                        if (z6) {
                                        }
                                        return z9;
                                    }
                                }
                                z8 = z7;
                                if (z6) {
                                    long nanoTime42 = System.nanoTime() / 1000000;
                                    c4913io = this.u0;
                                    C = AbstractC8195vw.C(c4913io.A);
                                    if (C != 1) {
                                    }
                                    b = 1;
                                    i4 = b;
                                    if (i4 != 1) {
                                    }
                                }
                                z9 = z8;
                                if (z6) {
                                }
                                return z9;
                            }
                        }
                        j5 = j;
                        if (z17) {
                        }
                        z8 = z7;
                        if (z6) {
                        }
                        z9 = z8;
                        if (z6) {
                        }
                        return z9;
                    }
                }
                k = 0.0f;
                if (k >= 0.03f) {
                }
                if (k <= 1.0E-6f) {
                }
                float[] fArr3 = this.G0;
                int i152 = this.H0;
                fArr3[i152] = log10;
                this.H0 = (i152 + 1) % fArr3.length;
                if (this.T2 == 2) {
                }
                i3 = this.s0.a.s;
                if (i3 != this.r1) {
                }
                if (z) {
                    C3907en0 c3907en03 = this.X1;
                    c3907en03.getClass();
                    i5 = i2 - (i2 & 1);
                    if (i5 > 0) {
                    }
                }
                j5 = j;
                if (z17) {
                }
                z8 = z7;
                if (z6) {
                }
                z9 = z8;
                if (z6) {
                }
                return z9;
            }
        }
        z = false;
        z2 = this.s0.g;
        p612.getClass();
        p61 = P61.ON_AEC3;
        if (p612 != p61) {
        }
        if (z2 != z3) {
        }
        if (!this.i0) {
        }
        if (!z) {
            p(50L, -1, str);
        }
        if (!z) {
            G(str, "");
        }
        if (this.r) {
        }
        AudioTrack audioTrack2 = this.V;
        if (audioTrack2 == null) {
        }
        j3 = this.w0;
        if (N == j3) {
        }
        if (this.y2) {
        }
        if (i2 >= 2) {
        }
        k = 0.0f;
        if (k >= 0.03f) {
        }
        if (k <= 1.0E-6f) {
        }
        float[] fArr32 = this.G0;
        int i1522 = this.H0;
        fArr32[i1522] = log10;
        this.H0 = (i1522 + 1) % fArr32.length;
        if (this.T2 == 2) {
        }
        i3 = this.s0.a.s;
        if (i3 != this.r1) {
        }
        if (z) {
        }
        j5 = j;
        if (z17) {
        }
        z8 = z7;
        if (z6) {
        }
        z9 = z8;
        if (z6) {
        }
        return z9;
    }

    public final void o0() {
        F82 f82 = this.D2;
        if (f82 != null) {
            f82.g(null);
        }
        this.D2 = null;
        boolean T = T();
        try {
            if (this.T2 != 1) {
                this.z2++;
            }
            this.T2 = 1;
            this.C1 = false;
            this.y2 = false;
            this.t1 = null;
            this.s1 = null;
            this.v1.b = -2305843009213693952L;
            this.w1 = false;
            if (T) {
                this.x2.unlock();
            }
            this.e2 = true;
            this.b2 = true;
            C1448Nx2 c1448Nx2 = this.m0;
            if (c1448Nx2 != null) {
                this.m0 = null;
                try {
                    this.M.unregisterAudioDeviceCallback(c1448Nx2);
                } catch (Throwable unused) {
                }
            }
            this.r = false;
            this.D = 0L;
            C9126ze2 c9126ze2 = this.b0;
            if (c9126ze2 != null) {
                EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c9126ze2.O;
                try {
                    environmentalReverb.setEnabled(false);
                } catch (Throwable unused2) {
                }
                try {
                    environmentalReverb.release();
                } catch (Throwable unused3) {
                }
            }
            this.b0 = null;
            C1640Pt2 c1640Pt2 = this.c;
            if (c1640Pt2 != null) {
                Arrays.fill(c1640Pt2.c, 0.0f);
                c1640Pt2.e = 0;
                c1640Pt2.g = 0.0f;
            }
            F82 f822 = this.Z;
            if (f822 != null) {
                f822.g(null);
            }
            this.Z = null;
            this.g1 = this.a1.get();
            this.f1 = true;
            this.X.clear();
            this.Y.set(0);
            this.Z0.clear();
            this.b1 = true;
            AudioTrack audioTrack = this.V;
            if (audioTrack != null) {
                audioTrack.stop();
                audioTrack.release();
            }
            this.V = null;
            this.z = 0;
            S("stop", false);
        } catch (Throwable th) {
            if (T) {
                this.x2.unlock();
            }
            throw th;
        }
    }

    public final boolean p(long j, int i, String str) {
        F82 f82;
        if (!U(j)) {
            return false;
        }
        try {
            if (this.T2 == 2 && (i < 0 || i == this.z2)) {
                this.T2 = 1;
                this.z2++;
                int i2 = this.z2;
                this.y2 = false;
                long nanoTime = System.nanoTime();
                try {
                    AudioTrack audioTrack = this.V;
                    if (audioTrack != null) {
                        audioTrack.play();
                    }
                } catch (Throwable unused) {
                }
                long j2 = (nanoTime - this.A2) / 1000000;
                this.p2 = nanoTime;
                long f = BU2.f(this.q2 - this.t2, 0L);
                this.x2.unlock();
                if (!this.i0) {
                    try {
                        this.s0.a(nanoTime);
                    } catch (Throwable th) {
                        l("detector", th);
                    }
                }
                if (this.z2 == i2) {
                    this.s2 = true;
                }
                if (i < 0 && (f82 = this.D2) != null) {
                    f82.g(null);
                }
                synchronized (this.z0) {
                    C5414ko c5414ko = this.z0;
                    long currentTimeMillis = System.currentTimeMillis();
                    c5414ko.c = Math.max(c5414ko.c, c5414ko.a + currentTimeMillis);
                    c5414ko.d = currentTimeMillis;
                    c5414ko.f = false;
                }
                this.b2 = true;
                if (!str.equals("decider")) {
                    this.e2 = true;
                }
                q0(XU2.h(j2, (f * 1000) / this.W, str, str.equals("decider") ? this.u0.b : ""));
                X(str, false);
                return true;
            }
            return false;
        } finally {
            this.x2.unlock();
        }
    }

    public final boolean p0(long j) {
        long j2 = this.n1;
        return j2 != Long.MAX_VALUE && j2 != Long.MIN_VALUE && j >= j2 && j <= this.o1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (r9.equals("IDENTIFIED") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        if (r2 >= 0.4f) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC5914mo q(int i, String str, byte[] bArr) {
        EnumC5914mo enumC5914mo = EnumC5914mo.UNSURE;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = bArr.length / 2;
            float[] fArr = new float[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                fArr[i2] = ((short) ((bArr[i3 + 1] << 8) | (bArr[i3] & 255))) / 32768.0f;
            }
            try {
                float[] fArr2 = (float[]) C2994b82.d.p(this.a).c(fArr).N;
                long length2 = (fArr2.length * 1000) / 16000;
                if (!(length2 >= 800)) {
                    q0("BARGE speaker verdict=skip why=short speech_ms=" + length2 + " clip_ms=" + (bArr.length / 32) + " skipped_ms=" + i + " from=" + str);
                    return EnumC5914mo.SKIP;
                }
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                C1860Rw2 v = C2172Uw2.v(fArr2);
                int i4 = v.h;
                String s = AbstractC2628Zg2.s(i4);
                int hashCode = s.hashCode();
                EnumC5914mo enumC5914mo2 = EnumC5914mo.OTHER;
                float f = v.c;
                switch (hashCode) {
                    case -1786897874:
                        if (s.equals("UNSURE")) {
                            if (!Float.isNaN(f)) {
                                break;
                            }
                        }
                        enumC5914mo2 = enumC5914mo;
                        break;
                    case -1133340517:
                        break;
                    case 2213685:
                        if (!s.equals("HELD")) {
                            enumC5914mo2 = enumC5914mo;
                            break;
                        }
                        enumC5914mo2 = EnumC5914mo.KNOWN;
                        break;
                    case 645093329:
                        if (!s.equals("NOT_ENROLLED")) {
                            enumC5914mo2 = enumC5914mo;
                            break;
                        }
                        break;
                    default:
                        enumC5914mo2 = enumC5914mo;
                        break;
                }
                String str2 = enumC5914mo2.N;
                String s2 = AbstractC2628Zg2.s(i4);
                Locale locale = Locale.ROOT;
                q0("BARGE speaker verdict=" + str2 + " conf=" + s2.toLowerCase(locale) + " score=" + String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)) + " speech_ms=" + length2 + " ms=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " skipped_ms=" + i + " from=" + str);
                return enumC5914mo2;
            } catch (Throwable th) {
                th = th;
                q0("BARGE speaker verdict=unsure why=".concat(th.getClass().getSimpleName()));
                return enumC5914mo;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x078f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x073b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        long j;
        int i;
        int i2;
        boolean z;
        Object obj;
        String str;
        int i3;
        String str2;
        int i4;
        int i5;
        String s;
        String str3;
        int i6;
        Object rk1;
        Object rk12;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean t0;
        C6042nJ1 c6042nJ1;
        String sb;
        Object rk13;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        String str4;
        boolean z4;
        C4862ib c4862ib;
        int i19;
        int i20;
        int i21;
        C2979b5 c2979b5;
        String str5;
        if (this.T2 == 2) {
            p(50L, -1, "window");
        }
        if (this.T2 == 3 && U(50L)) {
            try {
                if (this.T2 == 3) {
                    this.T2 = 1;
                    this.C1 = false;
                    this.z2++;
                    this.s1 = null;
                    this.t1 = null;
                }
            } finally {
            }
        }
        if (this.w1 && U(50L)) {
            try {
                this.v1.b = -2305843009213693952L;
                this.w1 = false;
            } finally {
            }
        }
        try {
            this.u0.d();
        } catch (Throwable th) {
            l("decider", th);
        }
        this.e2 = false;
        this.X1.b.clear();
        C1503Ol1 c1503Ol1 = this.V1;
        c1503Ol1.c = Long.MIN_VALUE;
        c1503Ol1.d = Long.MIN_VALUE;
        this.d2 = false;
        int andSet = this.f2.getAndSet(0);
        for (int i22 = 0; i22 < andSet; i22++) {
            this.Y1.f++;
        }
        synchronized (this.A0) {
            C6042nJ1 c6042nJ12 = this.A0;
            j = this.Y1.b * 10;
            int i23 = c6042nJ12.l;
            int i24 = c6042nJ12.m;
            int i25 = i23 + i24;
            i = c6042nJ12.c + c6042nJ12.d + i24;
            i2 = c6042nJ12.f;
            if (c6042nJ12.i <= 0) {
                z = i25 >= c6042nJ12.a;
            }
        }
        int i26 = this.s0.a.s;
        long j2 = this.s0.a.g.l;
        int i27 = this.w2;
        int i28 = this.g2.l;
        int andSet2 = this.L1.getAndSet(0);
        int andSet3 = this.M1.getAndSet(0);
        int i29 = i27 - this.R1;
        String valueOf = this.N1 == Long.MIN_VALUE ? "-" : String.valueOf(this.N1);
        if (this.s0.a.r) {
            obj = -1;
            str = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.s0.a.q)}, 1));
        } else {
            obj = -1;
            str = "-";
        }
        String str6 = str;
        int i30 = i26 - this.P1;
        boolean z5 = z;
        long j3 = j2 - this.Q1;
        long j4 = this.i2;
        YG1 yg1 = this.g2;
        long j5 = yg1.i / 1000000;
        int i31 = i28 - this.j2;
        long j6 = yg1.c.h / 1000000;
        P91 p91 = this.S1;
        long j7 = p91.d;
        long j8 = p91.e / 1000000;
        p91.d = 0L;
        p91.e = 0L;
        StringBuilder f = AbstractC8232w42.f(j7, " mic_late=", " mic_late_ms=");
        f.append(j8);
        String sb2 = f.toString();
        int i32 = this.g2.c.o;
        int i33 = this.Y0;
        String str7 = this.s0.c() ? "aec3" : "band";
        C6972r20 c6972r20 = this.s0;
        if (c6972r20.j != null) {
            s = AbstractC5894mj.s(" pitch=off:", c6972r20.j);
            i3 = i28;
            i5 = i32;
            i4 = i33;
            str2 = str7;
        } else {
            C2239Vn1 c2239Vn1 = c6972r20.h;
            int i34 = c2239Vn1.G;
            int i35 = c2239Vn1.H;
            i3 = i28;
            int i36 = c2239Vn1.I;
            str2 = str7;
            i4 = i33;
            i5 = i32;
            StringBuilder p = AbstractC5894mj.p(i34, i35, "pitch_frames=", " pitch_flagged=", " pitch_fired=");
            p.append(i36);
            String sb3 = p.toString();
            c2239Vn1.G = 0;
            c2239Vn1.H = 0;
            c2239Vn1.I = 0;
            s = AbstractC5894mj.s(" ", sb3);
        }
        String str8 = s;
        if (this.s0.c()) {
            C2979b5 c2979b52 = this.r0;
            str3 = c2979b52.b() ? c2979b52.d() : "";
        } else {
            str3 = "";
        }
        String str9 = str3;
        synchronized (this.z0) {
            i6 = this.z0.g;
        }
        try {
            rk1 = Integer.valueOf(this.M.getStreamMaxVolume(3));
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        int intValue = ((Number) rk1).intValue();
        try {
            rk12 = (String) this.N2.a();
        } catch (Throwable th3) {
            rk12 = new RK1(th3);
        }
        boolean z6 = rk12 instanceof RK1;
        Object obj2 = rk12;
        if (z6) {
            obj2 = "-";
        }
        CharSequence charSequence = (CharSequence) obj2;
        boolean p2 = AbstractC2396Xa2.p(charSequence);
        CharSequence charSequence2 = charSequence;
        if (p2) {
            charSequence2 = "-";
        }
        String replace = ((String) charSequence2).replace(' ', '_');
        synchronized (this.A0) {
            try {
                C6042nJ1 c6042nJ13 = this.A0;
                i7 = c6042nJ13.e;
                i8 = c6042nJ13.b;
                i9 = c6042nJ13.c;
                i10 = c6042nJ13.d;
                i11 = c6042nJ13.f;
                i12 = i8 >= c6042nJ13.a ? 1 : 0;
                i13 = c6042nJ13.g;
                i14 = c6042nJ13.h;
                z2 = ((IE2) this.A1.O).a;
                t0 = t0();
                c6042nJ1 = this.A0;
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                String str10 = " reply_pauses=" + i7 + " cries=" + i8 + " false_commits=" + i9 + " dips=" + i10 + " cuts=" + i11 + " escalated=" + i12 + " esc_refused=" + i13 + " loud_refused=" + i14 + " words_only=" + (z2 ? 1 : 0) + " wo_applies=" + (t0 ? 1 : 0) + " listens=" + c6042nJ1.j + " listen_cuts=" + c6042nJ1.k + " listen_empty=" + c6042nJ1.l + " listen_blind=" + c6042nJ1.m + " escalations=" + c6042nJ1.i;
                C1552Ox2 c1552Ox2 = this;
                C6042nJ1 c6042nJ14 = c1552Ox2.A0;
                c6042nJ14.b = 0;
                c6042nJ14.c = 0;
                c6042nJ14.d = 0;
                c6042nJ14.e = 0;
                c6042nJ14.f = 0;
                c6042nJ14.g = 0;
                c6042nJ14.h = 0;
                c6042nJ14.i = 0;
                c6042nJ14.j = 0;
                c6042nJ14.k = 0;
                c6042nJ14.l = 0;
                c6042nJ14.m = 0;
                int i37 = i6 - c1552Ox2.B0;
                int i38 = c1552Ox2.n0;
                float f2 = c1552Ox2.m;
                Locale locale = Locale.ROOT;
                String format = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
                boolean z7 = c1552Ox2.j0;
                C6972r20 c6972r202 = c1552Ox2.s0;
                String str11 = str10 + " grace_proven=" + i37 + " music_vol=" + i38 + "/" + intValue + " track_vol=" + format + " own_speaker=" + (z7 ? 1 : 0) + " voice=" + replace + " delay_follows=" + c6972r202.d + " delay_refused=" + c6972r202.e + " blind_refused=" + c1552Ox2.C0;
                c1552Ox2.C0 = 0;
                c1552Ox2.B0 = i6;
                StringBuilder p3 = AbstractC5894mj.p(andSet2, andSet3, " ref_ts=", " ref_fb=", " rebases=");
                AbstractC8195vw.t(i29, " lead_ms=", valueOf, " delay_ms=", p3);
                AbstractC6454oy.h(i30, str6, " stale_cuts=", " dropped_ref=", p3);
                p3.append(j3);
                YK1.f(p3, " place_err_ms=", j4, " restart_ms=");
                p3.append(j5);
                p3.append(" held_deadline=");
                p3.append(i31);
                p3.append(" latency_ms=");
                p3.append(j6);
                p3.append((Object) sb2);
                p3.append(" ref_stalls=");
                p3.append(i5);
                p3.append(" short=");
                p3.append(i4);
                AbstractC3637di0.o(p3, " front=", str2, str8, str9);
                p3.append(str11);
                String sb4 = p3.toString();
                c1552Ox2.Y0 = 0;
                c1552Ox2.i2 = 0L;
                c1552Ox2.j2 = i3;
                c1552Ox2.P1 = i26;
                c1552Ox2.Q1 = j2;
                c1552Ox2.R1 = i27;
                C7413so c7413so = c1552Ox2.Y1;
                if (c7413so.a != 0) {
                    P61 p61 = c1552Ox2.d0;
                    c7413so.getClass();
                    int ordinal = p61.ordinal();
                    if (ordinal == 2 || ordinal == 3) {
                        int i39 = c7413so.a;
                        int i40 = c7413so.b;
                        int i41 = c7413so.c;
                        int i42 = c7413so.d;
                        int i43 = c7413so.e;
                        int i44 = c7413so.f;
                        int i45 = c7413so.g;
                        String format2 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c7413so.h)}, 1));
                        int i46 = c7413so.i;
                        int i47 = c7413so.k;
                        int i48 = c7413so.l;
                        int i49 = c7413so.m;
                        StringBuilder p4 = AbstractC5894mj.p(i39, i40, "BARGE on turn frames=", " ref_frames=", " pauses=");
                        AbstractC8195vw.x(p4, i41, " commits=", i42, " resumes=");
                        AbstractC8195vw.x(p4, i43, " deadlines=", i44, " max_bands=");
                        AbstractC8195vw.t(i45, " max_excess=", format2, " calibrating=", p4);
                        AbstractC8195vw.x(p4, i46, " no_ref=", i47, " grace=");
                        p4.append(i48);
                        p4.append(" far=");
                        p4.append(i49);
                        p4.append(sb4);
                        sb = p4.toString();
                    } else {
                        int i50 = c7413so.a;
                        int i51 = c7413so.b;
                        int i52 = c7413so.c;
                        int i53 = c7413so.d;
                        int i54 = c7413so.e;
                        int i55 = c7413so.g;
                        String format3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c7413so.h)}, 1));
                        int i56 = c7413so.j;
                        int i57 = c7413so.i;
                        int i58 = c7413so.k;
                        int i59 = c7413so.l;
                        int i60 = c7413so.m;
                        StringBuilder p5 = AbstractC5894mj.p(i50, i51, "BARGE shadow turn frames=", " ref_frames=", " would_pause=");
                        AbstractC8195vw.x(p5, i52, " would_commit=", i53, " would_resume=");
                        AbstractC8195vw.x(p5, i54, " max_bands=", i55, " max_excess=");
                        AbstractC6454oy.h(i56, format3, " lines_dropped=", " calibrating=", p5);
                        AbstractC8195vw.x(p5, i57, " no_ref=", i58, " grace=");
                        p5.append(i59);
                        p5.append(" far=");
                        p5.append(i60);
                        p5.append(sb4);
                        sb = p5.toString();
                    }
                    q0(sb);
                    c1552Ox2 = this;
                    P61 p612 = c1552Ox2.d0;
                    p612.getClass();
                    if ((p612 == P61.ON || p612 == P61.ON_AEC3) && c1552Ox2.M2) {
                        C4804iM1 c4804iM1 = c1552Ox2.A1;
                        try {
                            rk13 = Integer.valueOf(c1552Ox2.M.getStreamMaxVolume(3));
                        } catch (Throwable th5) {
                            rk13 = new RK1(th5);
                        }
                        int intValue2 = ((Number) (rk13 instanceof RK1 ? obj : rk13)).intValue();
                        int i61 = c1552Ox2.n0;
                        float f3 = (intValue2 <= 0 || i61 < 0) ? Float.NaN : i61 / intValue2;
                        String e = C0779Hm0.e((IE2) c4804iM1.O);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (j >= 2000) {
                            IE2 ie2 = (IE2) c4804iM1.O;
                            boolean z8 = ie2.a;
                            int i62 = ie2.c;
                            if (!z8) {
                                List m0 = SK.m0(6, SK.e0(new HE2(i, i2, z5), ie2.g));
                                int i63 = ie2.f + 1;
                                if (i62 <= 0 || i63 < 100) {
                                    i15 = i63;
                                    i16 = i62;
                                } else {
                                    i16 = 0;
                                    i15 = 0;
                                }
                                if (m0.size() >= 2) {
                                    if (m0.isEmpty()) {
                                        i18 = 2;
                                        i17 = 0;
                                    } else {
                                        Iterator it = m0.iterator();
                                        i17 = 0;
                                        while (it.hasNext()) {
                                            if (((HE2) it.next()).c && (i17 = i17 + 1) < 0) {
                                                TK.r();
                                                throw null;
                                            }
                                        }
                                        i18 = 2;
                                    }
                                    if (i17 >= i18) {
                                        Iterator it2 = m0.iterator();
                                        int i64 = 0;
                                        while (it2.hasNext()) {
                                            i64 += ((HE2) it2.next()).a;
                                        }
                                        Iterator it3 = m0.iterator();
                                        int i65 = 0;
                                        while (it3.hasNext()) {
                                            i65 += ((HE2) it3.next()).b;
                                        }
                                        if (i64 >= Math.max(1, i65) * 3) {
                                            z3 = true;
                                            if (z3) {
                                                str4 = null;
                                                z4 = true;
                                                c4804iM1.O = C4804iM1.w(c4804iM1, ie2, 0L, i16, 0, i15, m0, 10);
                                                c4862ib = null;
                                            } else {
                                                if (m0.isEmpty()) {
                                                    i19 = 0;
                                                } else {
                                                    Iterator it4 = m0.iterator();
                                                    i19 = 0;
                                                    while (it4.hasNext()) {
                                                        if (((HE2) it4.next()).c && (i19 = i19 + 1) < 0) {
                                                            TK.r();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                str4 = null;
                                                Iterator it5 = m0.iterator();
                                                int i66 = 0;
                                                while (it5.hasNext()) {
                                                    i66 += ((HE2) it5.next()).a;
                                                }
                                                Iterator it6 = m0.iterator();
                                                int i67 = 0;
                                                while (it6.hasNext()) {
                                                    i67 += ((HE2) it6.next()).b;
                                                }
                                                int i68 = i16 + 1;
                                                c4804iM1.O = new IE2(true, currentTimeMillis, i68, 0, f3, 0, H30.N);
                                                int size = m0.size();
                                                StringBuilder p6 = AbstractC5894mj.p(i19, i66, "escalated=", " false=", " cuts=");
                                                AbstractC8195vw.x(p6, i67, " window=", size, " entries=");
                                                p6.append(i68);
                                                z4 = true;
                                                c4862ib = new C4862ib("stutter", p6.toString(), true);
                                            }
                                            if (c4862ib != null) {
                                            }
                                            if (!C0779Hm0.e((IE2) c4804iM1.O).equals(e)) {
                                            }
                                            c2979b5 = c1552Ox2.r0;
                                            C7413so c7413so2 = c2979b5.e;
                                            if (c2979b5.b()) {
                                            }
                                            str5 = str4;
                                            if (str5 != null) {
                                            }
                                            c1552Ox2.Y1.c();
                                            WG1 wg1 = c1552Ox2.v0;
                                            wg1.i = 0;
                                            wg1.j = -2305843009213693952L;
                                            wg1.e = Long.MIN_VALUE;
                                            c1552Ox2.y0 = false;
                                        }
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                }
                                if (c4862ib != null) {
                                }
                                if (!C0779Hm0.e((IE2) c4804iM1.O).equals(e)) {
                                }
                                c2979b5 = c1552Ox2.r0;
                                C7413so c7413so22 = c2979b5.e;
                                if (c2979b5.b()) {
                                }
                                str5 = str4;
                                if (str5 != null) {
                                }
                                c1552Ox2.Y1.c();
                                WG1 wg12 = c1552Ox2.v0;
                                wg12.i = 0;
                                wg12.j = -2305843009213693952L;
                                wg12.e = Long.MIN_VALUE;
                                c1552Ox2.y0 = false;
                            }
                            if (!Float.isNaN(f3)) {
                                float f4 = ie2.e;
                                if (!Float.isNaN(f4) && f3 <= f4 - 0.2f) {
                                    c4862ib = c4804iM1.A("volume_down", AbstractC3830eU.k("vol=", AbstractC8195vw.f((int) (f3 * 100.0f), "%"), " entry_vol=", AbstractC8195vw.f((int) (f4 * 100.0f), "%")));
                                    str4 = null;
                                    z4 = true;
                                    if (c4862ib != null) {
                                        q0(s0(c4862ib, f3));
                                    }
                                    if (!C0779Hm0.e((IE2) c4804iM1.O).equals(e)) {
                                        try {
                                            c1552Ox2.a.getApplicationContext().getSharedPreferences("maya_barge_words_only", 0).edit().putString("state", C0779Hm0.e((IE2) c4804iM1.O)).apply();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    c2979b5 = c1552Ox2.r0;
                                    C7413so c7413so222 = c2979b5.e;
                                    if (c2979b5.b()) {
                                        try {
                                            c2979b5.d.d();
                                            WG1 wg13 = c2979b5.f;
                                            wg13.i = 0;
                                            wg13.j = -2305843009213693952L;
                                            wg13.e = Long.MIN_VALUE;
                                            String b = c7413so222.a == 0 ? z4 : false ? str4 : XU2.b(c7413so222, c2979b5.d());
                                            c7413so222.c();
                                            str5 = b;
                                        } catch (Throwable th6) {
                                            c2979b5.a("turn threw ".concat(th6.getClass().getSimpleName()));
                                        }
                                        if (str5 != null) {
                                            q0(str5);
                                        }
                                        c1552Ox2.Y1.c();
                                        WG1 wg122 = c1552Ox2.v0;
                                        wg122.i = 0;
                                        wg122.j = -2305843009213693952L;
                                        wg122.e = Long.MIN_VALUE;
                                        c1552Ox2.y0 = false;
                                    }
                                    str5 = str4;
                                    if (str5 != null) {
                                    }
                                    c1552Ox2.Y1.c();
                                    WG1 wg1222 = c1552Ox2.v0;
                                    wg1222.i = 0;
                                    wg1222.j = -2305843009213693952L;
                                    wg1222.e = Long.MIN_VALUE;
                                    c1552Ox2.y0 = false;
                                }
                            }
                            if (z5) {
                                i20 = 1;
                                i21 = 0;
                            } else {
                                i20 = 1;
                                i21 = ie2.d + 1;
                            }
                            int l = 10 << BU2.l(i62 - i20, 0, 2);
                            if (i21 >= l) {
                                c4862ib = c4804iM1.A("clean_turns", AbstractC3637di0.k(i21, l, "clean=", " need="));
                                str4 = null;
                                z4 = true;
                                if (c4862ib != null) {
                                }
                                if (!C0779Hm0.e((IE2) c4804iM1.O).equals(e)) {
                                }
                                c2979b5 = c1552Ox2.r0;
                                C7413so c7413so2222 = c2979b5.e;
                                if (c2979b5.b()) {
                                }
                                str5 = str4;
                                if (str5 != null) {
                                }
                                c1552Ox2.Y1.c();
                                WG1 wg12222 = c1552Ox2.v0;
                                wg12222.i = 0;
                                wg12222.j = -2305843009213693952L;
                                wg12222.e = Long.MIN_VALUE;
                                c1552Ox2.y0 = false;
                            }
                            c4804iM1.O = C4804iM1.w(c4804iM1, ie2, 0L, 0, i21, 0, null, 54);
                        }
                        c4862ib = null;
                        str4 = null;
                        z4 = true;
                        if (c4862ib != null) {
                        }
                        if (!C0779Hm0.e((IE2) c4804iM1.O).equals(e)) {
                        }
                        c2979b5 = c1552Ox2.r0;
                        C7413so c7413so22222 = c2979b5.e;
                        if (c2979b5.b()) {
                        }
                        str5 = str4;
                        if (str5 != null) {
                        }
                        c1552Ox2.Y1.c();
                        WG1 wg122222 = c1552Ox2.v0;
                        wg122222.i = 0;
                        wg122222.j = -2305843009213693952L;
                        wg122222.e = Long.MIN_VALUE;
                        c1552Ox2.y0 = false;
                    }
                }
                str4 = null;
                z4 = true;
                c2979b5 = c1552Ox2.r0;
                C7413so c7413so222222 = c2979b5.e;
                if (c2979b5.b()) {
                }
                str5 = str4;
                if (str5 != null) {
                }
                c1552Ox2.Y1.c();
                WG1 wg1222222 = c1552Ox2.v0;
                wg1222222.i = 0;
                wg1222222.j = -2305843009213693952L;
                wg1222222.e = Long.MIN_VALUE;
                c1552Ox2.y0 = false;
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public final long r0() {
        long j;
        if (!this.C1 || this.y2) {
            j = this.t2;
        } else {
            AudioTrack audioTrack = this.V;
            j = audioTrack != null ? BU2.f(N(audioTrack) - this.r2, 0L) : this.t2;
        }
        return (((this.Y.get() / 2) + BU2.f(this.q2 - j, 0L)) * 1000) / this.W;
    }

    public final void s(AudioRecord audioRecord) {
        int audioSessionId;
        this.N = audioRecord;
        if (this.h0 == null && (audioSessionId = audioRecord.getAudioSessionId()) != 0) {
            try {
                AutomaticGainControl automaticGainControl = null;
                if (AcousticEchoCanceler.isAvailable()) {
                    AcousticEchoCanceler create = AcousticEchoCanceler.create(audioSessionId);
                    if (create != null) {
                        create.setEnabled(true);
                    } else {
                        create = null;
                    }
                    this.S = create;
                }
                if (NoiseSuppressor.isAvailable()) {
                    NoiseSuppressor create2 = NoiseSuppressor.create(audioSessionId);
                    if (create2 != null) {
                        create2.setEnabled(true);
                    } else {
                        create2 = null;
                    }
                    this.T = create2;
                }
                if (AutomaticGainControl.isAvailable()) {
                    AutomaticGainControl create3 = AutomaticGainControl.create(audioSessionId);
                    if (create3 != null) {
                        create3.setEnabled(true);
                        automaticGainControl = create3;
                    }
                    this.U = automaticGainControl;
                }
            } catch (Exception unused) {
            }
        }
        if (this.u) {
            j0();
        }
    }

    public final boolean t() {
        AudioManager audioManager = this.M;
        if (!audioManager.isBluetoothScoAvailableOffCall()) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
            if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        boolean z = ((IE2) this.A1.O).a;
        C0123Be0 c0123Be0 = AbstractC6914qo.a;
        return z && (AbstractC6914qo.a != null) && this.s0.c();
    }

    public final AudioTrack u() {
        int minBufferSize = AudioTrack.getMinBufferSize(this.W, 4, 2);
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        if (this.k) {
            builder.setUsage(1);
            builder.setContentType(1);
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setAllowedCapturePolicy(1);
            }
        } else {
            builder.setUsage(2);
            builder.setContentType(1);
        }
        AudioTrack build = new AudioTrack.Builder().setAudioAttributes(builder.build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.W).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(minBufferSize, this.W * 2)).setTransferMode(1).build();
        build.setVolume(Math.min(this.m, 1.0f));
        build.play();
        return build;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1727Qp1 v(long j) {
        C1727Qp1 c1727Qp1;
        int i;
        try {
            c1727Qp1 = this.r0.a.c((int) BU2.m(((System.nanoTime() - j) / 1000000) + 100, 20L, 3000L));
        } catch (Throwable unused) {
            c1727Qp1 = null;
        }
        if (c1727Qp1 == null) {
            return null;
        }
        byte[] bArr = (byte[]) c1727Qp1.O;
        int length = bArr.length / 2;
        Object obj = c1727Qp1.N;
        long longValue = ((Number) obj).longValue();
        if (length > 0) {
            if (longValue <= j) {
                i = length;
            } else {
                long j2 = longValue - (length * 62500);
                if (j > j2) {
                    i = BU2.l((int) ((j - j2) / 62500), 0, length);
                }
            }
            return new C1727Qp1(obj, i < length ? new byte[0] : AbstractC6140ni.m(bArr, i * 2, length * 2));
        }
        i = 0;
        return new C1727Qp1(obj, i < length ? new byte[0] : AbstractC6140ni.m(bArr, i * 2, length * 2));
    }

    public final C8952yx2 w(C3159bo c3159bo) {
        long j;
        C1727Qp1 c1727Qp1;
        float f;
        float f2;
        float f3;
        String str;
        long j2;
        long max;
        long j3 = this.u0.c;
        if (j3 > 0) {
            j = j3 * 1000000;
        } else {
            j = c3159bo.a;
            long j4 = this.V1.c;
            if (j4 != Long.MIN_VALUE) {
                j = j4;
            }
        }
        long j5 = j - 100000000;
        String str2 = "decider";
        if (this.s0.c()) {
            try {
                c1727Qp1 = this.r0.a.c(1600);
            } catch (Throwable unused) {
                c1727Qp1 = null;
            }
            int k = c1727Qp1 == null ? 0 : C3841eW2.k(0.0f, 14, (byte[]) c1727Qp1.O);
            if (c1727Qp1 != null && k > 0) {
                Number number = (Number) c1727Qp1.N;
                long longValue = number.longValue() - (k * 1000000);
                float g0 = g0(longValue);
                float O = O();
                float max2 = (Float.isNaN(O) || Float.isNaN(g0)) ? -45.0f : Math.max(-45.0f, (O - g0) + 10.0f);
                Object obj = c1727Qp1.O;
                if (max2 <= -45.0f || (k = C3841eW2.k(max2, 12, (byte[]) obj)) <= 0) {
                    f = max2;
                } else {
                    f = max2;
                    longValue = number.longValue() - (k * 1000000);
                    g0 = g0(longValue);
                }
                if (k <= 0) {
                    str2 = "residue";
                } else if (longValue < j && g0 < 20.0f) {
                    str2 = "untrusted";
                } else if (longValue < j) {
                    long longValue2 = number.longValue() - ((((byte[]) obj).length / 2) * 62500);
                    f2 = f;
                    f3 = g0;
                    str = "clean";
                    j2 = longValue;
                    max = Math.max(longValue - 100000000, longValue2);
                    return new C8952yx2(j2, max, str, f3, f2);
                }
                f2 = f;
                j2 = j;
                f3 = g0;
                max = j5;
                str = str2;
                return new C8952yx2(j2, max, str, f3, f2);
            }
        }
        j2 = j;
        f3 = Float.NaN;
        f2 = Float.NaN;
        max = j5;
        str = str2;
        return new C8952yx2(j2, max, str, f3, f2);
    }

    public final void x(AudioRecord audioRecord) {
        if (this.N == audioRecord) {
            this.N = null;
        }
        C();
        try {
            audioRecord.stop();
        } catch (Throwable unused) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y() {
        EnumC3389cj enumC3389cj;
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return t();
            }
            List p = M9.p(this.M);
            ArrayList arrayList = new ArrayList(UK.t(p, 10));
            Iterator it = p.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
            }
            boolean z = this.l;
            C3139bj i = i(arrayList);
            boolean z2 = i.a;
            EnumC3389cj enumC3389cj2 = EnumC3389cj.N;
            if (z2) {
                enumC3389cj = enumC3389cj2;
            } else if (i.b) {
                enumC3389cj = EnumC3389cj.O;
            } else {
                EnumC3389cj enumC3389cj3 = EnumC3389cj.Q;
                boolean z3 = i.d;
                if (!z || !z3) {
                    enumC3389cj = EnumC3389cj.P;
                    if (!i.c && z3) {
                    }
                }
                enumC3389cj = enumC3389cj3;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final long z() {
        this.y2 = false;
        this.r = false;
        this.D = 0L;
        this.g1 = this.a1.get();
        this.f1 = true;
        this.K1 = this.a1.get();
        this.X.clear();
        this.Y.set(0);
        this.Z0.clear();
        this.b1 = true;
        C1640Pt2 c1640Pt2 = this.c;
        if (c1640Pt2 != null) {
            Arrays.fill(c1640Pt2.c, 0.0f);
            c1640Pt2.e = 0;
            c1640Pt2.g = 0.0f;
        }
        long nanoTime = System.nanoTime();
        AudioTrack audioTrack = this.V;
        if (audioTrack != null) {
            audioTrack.pause();
        }
        AudioTrack audioTrack2 = this.V;
        if (audioTrack2 != null) {
            audioTrack2.flush();
        }
        AudioTrack audioTrack3 = this.V;
        if (audioTrack3 != null) {
            audioTrack3.play();
        }
        this.o2 = true;
        return nanoTime;
    }
}
