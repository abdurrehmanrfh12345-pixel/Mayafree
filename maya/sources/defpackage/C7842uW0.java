package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* renamed from: uW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7842uW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public YJ0 R;
    public X7 S;
    public String T;
    public boolean U;
    public boolean V;
    public long W;
    public int X;
    public final /* synthetic */ MayaForegroundService Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7842uW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7842uW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7842uW0(this.Y, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x023e, code lost:
    
        if (r8.H0(r12, r6) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01db, code lost:
    
        if (r13 == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00e0, code lost:
    
        if (r2 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x00a7, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r9) != false) goto L32;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x036c A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:15:0x036c, B:17:0x0376, B:25:0x0031, B:26:0x0351, B:28:0x0357, B:31:0x035e, B:32:0x0394, B:35:0x0036, B:36:0x02ff, B:38:0x0305, B:41:0x030d, B:43:0x032c, B:44:0x032f, B:47:0x03a2, B:157:0x02ea), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0357 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:15:0x036c, B:17:0x0376, B:25:0x0031, B:26:0x0351, B:28:0x0357, B:31:0x035e, B:32:0x0394, B:35:0x0036, B:36:0x02ff, B:38:0x0305, B:41:0x030d, B:43:0x032c, B:44:0x032f, B:47:0x03a2, B:157:0x02ea), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0305 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:15:0x036c, B:17:0x0376, B:25:0x0031, B:26:0x0351, B:28:0x0357, B:31:0x035e, B:32:0x0394, B:35:0x0036, B:36:0x02ff, B:38:0x0305, B:41:0x030d, B:43:0x032c, B:44:0x032f, B:47:0x03a2, B:157:0x02ea), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032c A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001c, B:15:0x036c, B:17:0x0376, B:25:0x0031, B:26:0x0351, B:28:0x0357, B:31:0x035e, B:32:0x0394, B:35:0x0036, B:36:0x02ff, B:38:0x0305, B:41:0x030d, B:43:0x032c, B:44:0x032f, B:47:0x03a2, B:157:0x02ea), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0350 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0381 -> B:12:0x0384). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x013d -> B:51:0x0140). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object i;
        boolean z;
        String e;
        boolean z2;
        YJ0 yj0;
        X7 x7;
        long j;
        MayaForegroundService mayaForegroundService;
        YJ0 yj02;
        MayaForegroundService mayaForegroundService2;
        C7456sy2 c7456sy2;
        MayaForegroundService mayaForegroundService3;
        U41 u41;
        X7 a;
        C8741y7 c8741y7;
        C6232o41 c6232o41;
        X7 x72;
        boolean z3;
        F82 f82;
        U41 u412;
        long j2;
        long j3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.X;
        try {
            if (i2 == 0) {
                LX2.c(obj);
                IW1 d = IW1.g.d(this.Y.getApplicationContext());
                this.X = 1;
                i = AbstractC7070rQ2.i(d.f, this);
                if (i == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            LX2.c(obj);
                            if (!this.Y.i2 && !this.Y.d0) {
                                M92 m92 = MayaForegroundService.D5;
                                EnumC5732m41 enumC5732m41 = EnumC5732m41.O;
                                m92.getClass();
                                m92.j(null, enumC5732m41);
                                this.Y.j2 = null;
                                MayaForegroundService mayaForegroundService4 = this.Y;
                                mayaForegroundService4.b2 = 0;
                                mayaForegroundService4.u3("profile-swap");
                                u412 = this.Y.O;
                                if (u412 != null) {
                                    u412.b0(true);
                                }
                                MayaForegroundService mayaForegroundService5 = this.Y;
                                mayaForegroundService5.O = null;
                                mayaForegroundService5.S2 = null;
                                this.Y.T2 = false;
                                this.Y.U2 = false;
                                this.Y.V2 = "";
                                this.X = 4;
                                if (AbstractC4040fJ2.d(800L, this) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (!this.Y.i2) {
                                    MayaForegroundService.g3(this.Y, true, false, 2);
                                    j2 = 12000;
                                    j3 = 0;
                                    if (j3 < j2) {
                                    }
                                    M92 m922 = MayaForegroundService.a7;
                                    Boolean bool = Boolean.FALSE;
                                    m922.getClass();
                                    m922.j(null, bool);
                                    return C0589Fq2.a;
                                }
                                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                                M92 m923 = MayaForegroundService.a7;
                                Boolean bool2 = Boolean.FALSE;
                                m923.getClass();
                                m923.j(null, bool2);
                                return c0589Fq2;
                            }
                            C0589Fq2 c0589Fq22 = C0589Fq2.a;
                            M92 m924 = MayaForegroundService.a7;
                            Boolean bool3 = Boolean.FALSE;
                            m924.getClass();
                            m924.j(null, bool3);
                            return c0589Fq22;
                        }
                        if (i2 == 4) {
                            LX2.c(obj);
                            if (!this.Y.i2 && !this.Y.d0) {
                                MayaForegroundService.g3(this.Y, true, false, 2);
                                j2 = 12000;
                                j3 = 0;
                                if (j3 < j2) {
                                }
                                M92 m9222 = MayaForegroundService.a7;
                                Boolean bool4 = Boolean.FALSE;
                                m9222.getClass();
                                m9222.j(null, bool4);
                                return C0589Fq2.a;
                            }
                            C0589Fq2 c0589Fq23 = C0589Fq2.a;
                            M92 m9232 = MayaForegroundService.a7;
                            Boolean bool22 = Boolean.FALSE;
                            m9232.getClass();
                            m9232.j(null, bool22);
                            return c0589Fq23;
                        }
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j4 = this.W;
                        LX2.c(obj);
                        j3 = j4;
                        j2 = 12000;
                        long j5 = 200;
                        j3 += j5;
                        if (j3 < j2 || MayaForegroundService.D5.getValue() != EnumC5732m41.O) {
                            M92 m92222 = MayaForegroundService.a7;
                            Boolean bool42 = Boolean.FALSE;
                            m92222.getClass();
                            m92222.j(null, bool42);
                            return C0589Fq2.a;
                        }
                        this.W = j3;
                        this.X = 5;
                        j5 = 200;
                        if (AbstractC4040fJ2.d(200L, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j3 += j5;
                        if (j3 < j2) {
                        }
                        M92 m922222 = MayaForegroundService.a7;
                        Boolean bool422 = Boolean.FALSE;
                        m922222.getClass();
                        m922222.j(null, bool422);
                        return C0589Fq2.a;
                    }
                    j = this.W;
                    z = this.V;
                    z2 = this.U;
                    e = this.T;
                    x7 = this.S;
                    yj0 = this.R;
                    LX2.c(obj);
                    long j6 = 200;
                    j += j6;
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.O != null && (f82 = mayaForegroundService.c2) != null && f82.c() && j < 12000 && !this.Y.i2) {
                        this.R = yj0;
                        this.S = x7;
                        this.T = e;
                        this.U = z2;
                        this.V = z;
                        this.W = j;
                        this.X = 2;
                        j6 = 200;
                        if (AbstractC4040fJ2.d(200L, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j += j6;
                        mayaForegroundService = this.Y;
                        if (mayaForegroundService.O != null) {
                        }
                        yj02 = this.Y.S2;
                        if (!this.Y.i2) {
                            mayaForegroundService2 = this.Y;
                            if (mayaForegroundService2.O != null) {
                                if (yj02 == yj0) {
                                    a = x7.a(u41.M.a);
                                    c8741y7 = u41.Y;
                                    if (c8741y7 != null) {
                                        if (x72.c().equals(a.c())) {
                                        }
                                        c7456sy2 = null;
                                        if (c7456sy2 != null) {
                                        }
                                    }
                                }
                                c7456sy2 = null;
                                if (c7456sy2 == null) {
                                }
                                M92 m925 = MayaForegroundService.a7;
                                Boolean bool5 = Boolean.TRUE;
                                m925.getClass();
                                m925.j(null, bool5);
                                File file = W5.a;
                                if (yj02 != null) {
                                }
                                String name = yj0.name();
                                if (this.Y.V2.length() > 0) {
                                }
                                if (e.length() > 0) {
                                }
                                StringBuilder o = AbstractC8195vw.o("LIVE profile swap ", r2, " -> ", name, " agentic=");
                                o.append(r5);
                                o.append("->");
                                o.append(r6);
                                W5.c(o.toString());
                                mayaForegroundService3 = this.Y;
                                this.R = null;
                                this.S = null;
                                this.T = null;
                                this.X = 3;
                                if (mayaForegroundService3.y1(15000L, this) == enumC7579tT) {
                                }
                                if (!this.Y.i2) {
                                }
                                C0589Fq2 c0589Fq222 = C0589Fq2.a;
                                M92 m9242 = MayaForegroundService.a7;
                                Boolean bool32 = Boolean.FALSE;
                                m9242.getClass();
                                m9242.j(null, bool32);
                                return c0589Fq222;
                            }
                        }
                        M92 m926 = MayaForegroundService.a7;
                        Boolean bool6 = Boolean.FALSE;
                        m926.getClass();
                        m926.j(null, bool6);
                        return C0589Fq2.a;
                    }
                    yj02 = this.Y.S2;
                    if (!this.Y.i2 && !this.Y.d0) {
                        mayaForegroundService2 = this.Y;
                        if (mayaForegroundService2.O != null && (yj02 != yj0 || mayaForegroundService2.T2 != z2 || this.Y.U2 != z || !TX2.b(this.Y.V2, e))) {
                            if (yj02 == yj0 && this.Y.T2 == z2 && this.Y.U2 == z && this.Y.V2.length() > 0 && x7 != null && (u41 = this.Y.O) != null) {
                                a = x7.a(u41.M.a);
                                c8741y7 = u41.Y;
                                if (c8741y7 != null && (c6232o41 = u41.a0) != null && (x72 = u41.Z) != null) {
                                    if (x72.c().equals(a.c())) {
                                        boolean z4 = !TX2.b(x72.h(), a.h());
                                        boolean z5 = !x72.d().equals(a.d());
                                        c7456sy2 = new C7456sy2(z4, z5);
                                        if (!z4) {
                                        }
                                        if (c7456sy2 != null) {
                                            if (u41.S) {
                                                int C = AbstractC8195vw.C(a.g());
                                                if (C != 0) {
                                                    if (C != 1 && C != 2) {
                                                        if (C != 3) {
                                                            if (C != 4 && C != 5) {
                                                                throw new RuntimeException();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!c7456sy2.a || c8741y7.O0((InterfaceC0959Jf0) c6232o41.l(a))) {
                                                if (c7456sy2.b) {
                                                    boolean z6 = a.a.f;
                                                    C6527pF2 y = C0767Hj0.P.y(a, P31.a0);
                                                    if (c8741y7.z != null) {
                                                        synchronized (c8741y7.C) {
                                                            C6738q6 c6738q6 = c8741y7.F0;
                                                            z3 = c6738q6 != null ? c6738q6.a : c8741y7.i0;
                                                        }
                                                        z6 = z3;
                                                    }
                                                }
                                                u41.Z = a;
                                                if (c7456sy2 == null && x7 != null) {
                                                    if (c7456sy2.a) {
                                                        File file2 = W5.a;
                                                        W5.c("LIVE voice swap in session voice=".concat(AbstractC4244g8.a(x7.g())));
                                                    }
                                                    if (c7456sy2.b) {
                                                        File file3 = W5.a;
                                                        C3233c6 c3233c6 = x7.a;
                                                        boolean z7 = c3233c6.f;
                                                        String str = c3233c6.g;
                                                        if (AbstractC2396Xa2.p(str)) {
                                                            str = "none";
                                                        }
                                                        W5.c("LIVE vision swap in session vision=" + z7 + " eyes=" + ((Object) str));
                                                    }
                                                    this.Y.V2 = e;
                                                    M92 m927 = MayaForegroundService.a7;
                                                    Boolean bool7 = Boolean.FALSE;
                                                    m927.getClass();
                                                    m927.j(null, bool7);
                                                    return C0589Fq2.a;
                                                }
                                                M92 m9252 = MayaForegroundService.a7;
                                                Boolean bool52 = Boolean.TRUE;
                                                m9252.getClass();
                                                m9252.j(null, bool52);
                                                File file4 = W5.a;
                                                String name2 = yj02 != null ? yj02.name() : null;
                                                String name3 = yj0.name();
                                                boolean z8 = this.Y.V2.length() > 0;
                                                boolean z9 = e.length() > 0;
                                                StringBuilder o2 = AbstractC8195vw.o("LIVE profile swap ", name2, " -> ", name3, " agentic=");
                                                o2.append(z8);
                                                o2.append("->");
                                                o2.append(z9);
                                                W5.c(o2.toString());
                                                mayaForegroundService3 = this.Y;
                                                this.R = null;
                                                this.S = null;
                                                this.T = null;
                                                this.X = 3;
                                                if (mayaForegroundService3.y1(15000L, this) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                if (!this.Y.i2) {
                                                    M92 m928 = MayaForegroundService.D5;
                                                    EnumC5732m41 enumC5732m412 = EnumC5732m41.O;
                                                    m928.getClass();
                                                    m928.j(null, enumC5732m412);
                                                    this.Y.j2 = null;
                                                    MayaForegroundService mayaForegroundService42 = this.Y;
                                                    mayaForegroundService42.b2 = 0;
                                                    mayaForegroundService42.u3("profile-swap");
                                                    u412 = this.Y.O;
                                                    if (u412 != null) {
                                                    }
                                                    MayaForegroundService mayaForegroundService52 = this.Y;
                                                    mayaForegroundService52.O = null;
                                                    mayaForegroundService52.S2 = null;
                                                    this.Y.T2 = false;
                                                    this.Y.U2 = false;
                                                    this.Y.V2 = "";
                                                    this.X = 4;
                                                    if (AbstractC4040fJ2.d(800L, this) == enumC7579tT) {
                                                    }
                                                    if (!this.Y.i2) {
                                                    }
                                                    C0589Fq2 c0589Fq232 = C0589Fq2.a;
                                                    M92 m92322 = MayaForegroundService.a7;
                                                    Boolean bool222 = Boolean.FALSE;
                                                    m92322.getClass();
                                                    m92322.j(null, bool222);
                                                    return c0589Fq232;
                                                }
                                                C0589Fq2 c0589Fq2222 = C0589Fq2.a;
                                                M92 m92422 = MayaForegroundService.a7;
                                                Boolean bool322 = Boolean.FALSE;
                                                m92422.getClass();
                                                m92422.j(null, bool322);
                                                return c0589Fq2222;
                                            }
                                        }
                                    }
                                    c7456sy2 = null;
                                    if (c7456sy2 != null) {
                                    }
                                }
                            }
                            c7456sy2 = null;
                            if (c7456sy2 == null) {
                            }
                            M92 m92522 = MayaForegroundService.a7;
                            Boolean bool522 = Boolean.TRUE;
                            m92522.getClass();
                            m92522.j(null, bool522);
                            File file42 = W5.a;
                            if (yj02 != null) {
                            }
                            String name32 = yj0.name();
                            if (this.Y.V2.length() > 0) {
                            }
                            if (e.length() > 0) {
                            }
                            StringBuilder o22 = AbstractC8195vw.o("LIVE profile swap ", name2, " -> ", name32, " agentic=");
                            o22.append(z8);
                            o22.append("->");
                            o22.append(z9);
                            W5.c(o22.toString());
                            mayaForegroundService3 = this.Y;
                            this.R = null;
                            this.S = null;
                            this.T = null;
                            this.X = 3;
                            if (mayaForegroundService3.y1(15000L, this) == enumC7579tT) {
                            }
                            if (!this.Y.i2) {
                            }
                            C0589Fq2 c0589Fq22222 = C0589Fq2.a;
                            M92 m924222 = MayaForegroundService.a7;
                            Boolean bool3222 = Boolean.FALSE;
                            m924222.getClass();
                            m924222.j(null, bool3222);
                            return c0589Fq22222;
                        }
                    }
                    M92 m9262 = MayaForegroundService.a7;
                    Boolean bool62 = Boolean.FALSE;
                    m9262.getClass();
                    m9262.j(null, bool62);
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                i = obj;
            }
            V41 v41 = (V41) i;
            List list = U41.R0;
            YJ0 a2 = S03.a(v41);
            Context applicationContext = this.Y.getApplicationContext();
            String str2 = v41.b0;
            UU1 uu1 = IW1.g;
            if (str2 == null) {
                str2 = "hinglish";
            }
            uu1.getClass();
            C7266sD0 g = UU1.g(str2);
            String str3 = g.c;
            String str4 = g.g;
            if (str4 == null || AbstractC2396Xa2.p(str4)) {
                str4 = "hi-IN";
                if (!g.e) {
                    if (str3 != null) {
                    }
                }
            }
            str3 = str4;
            if (AbstractC6177nr0.g(str3.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str3, "en-IN"))) {
                if (!C0767Hj0.X) {
                    boolean z10 = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(applicationContext);
                    if (z10) {
                        C0767Hj0.X = true;
                    }
                }
                z = true;
                AbstractC2983b6 s = C0767Hj0.s(6, this.Y.getApplicationContext(), false);
                Z5 z52 = !(s instanceof Z5) ? (Z5) s : null;
                X7 x73 = z52 == null ? z52.a : null;
                e = x73 == null ? x73.e() : null;
                if (e == null) {
                    e = "";
                }
                z2 = true;
                yj0 = a2;
                x7 = x73;
                j = 0;
                mayaForegroundService = this.Y;
                if (mayaForegroundService.O != null) {
                }
                yj02 = this.Y.S2;
                if (!this.Y.i2) {
                }
                M92 m92622 = MayaForegroundService.a7;
                Boolean bool622 = Boolean.FALSE;
                m92622.getClass();
                m92622.j(null, bool622);
                return C0589Fq2.a;
            }
            z = false;
            AbstractC2983b6 s2 = C0767Hj0.s(6, this.Y.getApplicationContext(), false);
            if (!(s2 instanceof Z5)) {
            }
            if (z52 == null) {
            }
            if (x73 == null) {
            }
            if (e == null) {
            }
            z2 = true;
            yj0 = a2;
            x7 = x73;
            j = 0;
            mayaForegroundService = this.Y;
            if (mayaForegroundService.O != null) {
            }
            yj02 = this.Y.S2;
            if (!this.Y.i2) {
            }
            M92 m926222 = MayaForegroundService.a7;
            Boolean bool6222 = Boolean.FALSE;
            m926222.getClass();
            m926222.j(null, bool6222);
            return C0589Fq2.a;
        } catch (Throwable th) {
            M92 m929 = MayaForegroundService.a7;
            Boolean bool8 = Boolean.FALSE;
            m929.getClass();
            m929.j(null, bool8);
            throw th;
        }
    }
}
