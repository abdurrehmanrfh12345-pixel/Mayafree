package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: l8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5496l8 implements InterfaceC5420kp1 {
    public static final C5496l8 a = new Object();
    public static final M92 b;
    public static final M92 c;
    public static final C2564Yq2 d;
    public static final M92 e;
    public static final M92 f;
    public static final AS g;
    public static final C4625he1 h;
    public static final Object i;
    public static C5842mW j;
    public static int k;
    public static volatile long l;
    public static volatile String m;
    public static volatile int n;
    public static volatile long o;
    public static volatile long p;
    public static volatile long q;
    public static volatile boolean r;
    public static volatile boolean s;
    public static volatile C2740a8 t;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, l8] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, Yq2] */
    static {
        C2923ar2 c2923ar2 = C2923ar2.a;
        M92 b2 = AbstractC8066vP2.b(c2923ar2);
        b = b2;
        c = b2;
        ?? obj = new Object();
        obj.a = c2923ar2;
        d = obj;
        M92 b3 = AbstractC8066vP2.b(Boolean.FALSE);
        e = b3;
        f = b3;
        g = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        h = SN2.a();
        i = new Object();
        m = "";
    }

    public static final AbstractC3925er2 c(int i2, Context context, String str, boolean z) {
        M92 m92;
        Boolean bool;
        AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) b.getValue();
        if (z || !TX2.b(str, m) || SystemClock.elapsedRealtime() >= l || (abstractC3925er2 instanceof C2923ar2) || (!(abstractC3925er2 instanceof C3424cr2) && n < i2)) {
            M92 m922 = e;
            Boolean bool2 = Boolean.TRUE;
            m922.getClass();
            m922.j(null, bool2);
            try {
                try {
                    abstractC3925er2 = e(context, i2, str, abstractC3925er2);
                    m922.j(null, Boolean.FALSE);
                } catch (Exception e2) {
                    File file = W5.a;
                    String simpleName = e2.getClass().getSimpleName();
                    String message = e2.getMessage();
                    W5.c("AGENTIC unlock threw " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(80, message) : null));
                    m = str;
                    n = i2;
                    l = SystemClock.elapsedRealtime() + 15000;
                    if (abstractC3925er2 instanceof C3424cr2) {
                        m92 = e;
                        bool = Boolean.FALSE;
                    } else {
                        abstractC3925er2 = new C3674dr2(3);
                        M92 m923 = b;
                        m923.getClass();
                        m923.j(null, abstractC3925er2);
                        d.c(abstractC3925er2);
                        m92 = e;
                        bool = Boolean.FALSE;
                    }
                    m92.getClass();
                    m92.j(null, bool);
                }
            } catch (Throwable th) {
                M92 m924 = e;
                Boolean bool3 = Boolean.FALSE;
                m924.getClass();
                m924.j(null, bool3);
                throw th;
            }
        }
        return abstractC3925er2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:1|(1:3)(1:234)|4|(3:6|(1:8)|(22:10|11|12|13|14|15|(1:17)|18|(2:(1:228)|229)|26|(7:27|(1:29)(1:226)|(2:33|(4:35|36|(1:38)(1:224)|(2:222|223)(5:40|(1:221)(1:44)|45|46|(1:48)(1:49))))|225|36|(0)(0)|(0)(0))|50|(1:52)(1:220)|(3:(1:57)|58|(1:60))|61|(17:63|(1:65)|66|(1:68)|69|(3:71|(1:73)(1:165)|74)(4:166|(2:(1:177)|178)|172|(1:174)(1:175))|75|76|(1:78)(1:164)|79|80|(14:134|135|(5:138|139|140|141|136)|148|149|(2:152|150)|153|154|(2:157|155)|158|159|144|(1:146)|147)(4:82|83|84|85)|86|(1:88)(1:131)|89|(1:91)|92)(2:179|(3:181|(6:190|191|192|(1:194)|(1:196)(1:198)|197)(4:183|(1:185)|186|(1:189))|188)(2:201|(10:203|(2:205|(2:207|(1:209)(2:214|215))(1:216))(1:217)|210|(1:212)|213|94|(7:96|(1:98)(2:127|(1:129))|99|100|101|103|104)(1:130)|105|(3:107|108|109)|112)(2:218|219)))|93|94|(0)(0)|105|(0)|112))|233|11|12|13|14|15|(0)|18|(1:20)|(0)|229|26|(8:27|(0)(0)|(3:31|33|(0))|225|36|(0)(0)|(0)(0)|48)|50|(0)(0)|(4:54|(0)|58|(0))|61|(0)(0)|93|94|(0)(0)|105|(0)|112|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0052, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0053, code lost:
    
        r13 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0483  */
    /* JADX WARN: Type inference failed for: r0v72, types: [int] */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC3925er2 e(Context context, int i2, String str, AbstractC3925er2 abstractC3925er2) {
        C2044Tq2 c2044Tq2;
        C6484p5 h2;
        Object rk1;
        C1727Qp1 c1727Qp1;
        String str2;
        int i3;
        AbstractC5929mr2 w;
        C5429kr2 c5429kr2;
        int i4;
        C5178jr2 c5178jr2;
        boolean z;
        String str3;
        String str4;
        C2044Tq2 c2044Tq22;
        C2044Tq2 c2044Tq23;
        C2044Tq2 c2044Tq24;
        AbstractC3925er2 abstractC3925er22;
        W7 w7;
        String g2;
        C2356Wq2 c2356Wq2;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        Object obj;
        ?? r0;
        long j2;
        long j3;
        long m2;
        String str5;
        String str6;
        long j4;
        long j5;
        C2356Wq2 c2356Wq22;
        W7 w72;
        Long l2 = null;
        C3424cr2 c3424cr2 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
        if (c3424cr2 != null) {
            if (o <= 0) {
                c3424cr2 = null;
            }
            if (c3424cr2 != null) {
                c2044Tq2 = new C2044Tq2(c3424cr2.a, p + (SystemClock.elapsedRealtime() - o), q);
                h2 = h(context);
                InterfaceC4176fr2 interfaceC4176fr2 = (InterfaceC4176fr2) h2.c;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) h2.d;
                long j6 = ((C2252Vq2) interfaceC0439Ef0.a()).b;
                ((C2740a8) interfaceC4176fr2).b();
                rk1 = null;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                c1727Qp1 = (C1727Qp1) rk1;
                if (c2044Tq2 != null || (c2356Wq22 = (C2356Wq2) c2044Tq2.c) == null || (w72 = c2356Wq22.a) == null || (str2 = w72.b) == null) {
                    if (c1727Qp1 != null) {
                        AbstractC8232w42.l(c1727Qp1.N);
                    }
                    str2 = "";
                }
                i3 = 0;
                while (true) {
                    int i5 = i3 + 1;
                    w = h2.w(str2, l2);
                    c5429kr2 = !(w instanceof C5429kr2) ? (C5429kr2) w : null;
                    if (c5429kr2 != null && c5429kr2.a == 4) {
                        j5 = c5429kr2.c;
                        if (j5 > 0) {
                            w = h2.w(str2, Long.valueOf(j5));
                            i4 = i3 + 2;
                            if (i4 >= (i2 < 1 ? 1 : i2)) {
                                break;
                            }
                            if (!(w instanceof C5679lr2) || ((C5679lr2) w).a == 2) {
                                str6 = str2;
                                j4 = -1;
                            } else {
                                str6 = str2;
                                j4 = YP2.a[BU2.l(i4 - 1, 0, 1)];
                            }
                            if (j4 < 0) {
                                break;
                            }
                            ((InterfaceC0543Ff0) h2.f).l(Long.valueOf(j4));
                            str2 = str6;
                            l2 = null;
                            i3 = i4;
                        }
                    }
                    i4 = i5;
                    if (i4 >= (i2 < 1 ? 1 : i2)) {
                    }
                }
                c5178jr2 = !(w instanceof C5178jr2) ? (C5178jr2) w : null;
                if (c5178jr2 != null && c5178jr2.d == null) {
                    if (c1727Qp1 != null) {
                        AbstractC8232w42.l(c1727Qp1.N);
                    }
                    if (C6484p5.x(c5178jr2, c2044Tq2) == null) {
                        i4++;
                        w = h2.w("", null);
                    }
                }
                z = w instanceof C5178jr2;
                InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) h2.e;
                if (!z) {
                    C5178jr2 c5178jr22 = (C5178jr2) w;
                    long j7 = ((C2252Vq2) ((InterfaceC0439Ef0) h2.d).a()).b - j6;
                    if (c1727Qp1 != null) {
                        AbstractC8232w42.l(c1727Qp1.N);
                    }
                    Object x = C6484p5.x(c5178jr22, c2044Tq2);
                    if (x == null) {
                        x = new V7(1, "no pack");
                    }
                    if (x instanceof U7) {
                        U7 u7 = (U7) x;
                        g2 = c5178jr22.d != null ? "wire" : "kept";
                        w7 = u7.a;
                    } else {
                        V7 v7 = (V7) x;
                        if (c2044Tq2 == null || (c2356Wq2 = (C2356Wq2) c2044Tq2.c) == null || (w7 = c2356Wq2.a) == null) {
                            if (c1727Qp1 != null) {
                                AbstractC8232w42.l(c1727Qp1.N);
                            }
                            w7 = null;
                        }
                        int i6 = v7.a;
                        if (w7 == null) {
                            String B = AbstractC8195vw.B(i6);
                            Locale locale = Locale.ROOT;
                            StringBuilder g3 = AbstractC8232w42.g("AGENTIC unlock refused reason=rules_unusable detail=", B.toLowerCase(locale), ":");
                            AbstractC6454oy.h(i4, v7.b, " sealed_copy=none attempts=", " ms=", g3);
                            g3.append(j7);
                            interfaceC0543Ff02.l(g3.toString());
                            c2044Tq24 = new C2044Tq2(new C3174br2(5, AbstractC8195vw.B(i6).toLowerCase(locale)), 30000L);
                        } else {
                            g2 = AbstractC1815Rl1.g("held(", AbstractC8195vw.B(i6).toLowerCase(Locale.ROOT), ")");
                        }
                    }
                    W7 w73 = w7;
                    String str7 = g2;
                    C2356Wq2 c2356Wq23 = new C2356Wq2(c5178jr22.a, w73, c5178jr22.g, c5178jr22.h, c5178jr22.i);
                    Long l3 = c5178jr22.f;
                    long m3 = l3 == null ? 259200000L : BU2.m(l3.longValue(), 0L, 259200L) * 1000;
                    List<byte[]> list = c5178jr22.i;
                    Map map = c5178jr22.h;
                    if (m3 > 0) {
                        try {
                            byte[] bArr = c5178jr22.a;
                            JSONObject jSONObject = new JSONObject();
                            Iterator it = w73.c.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                Iterator it2 = it;
                                interfaceC0543Ff0 = interfaceC0543Ff02;
                                try {
                                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                                    it = it2;
                                    interfaceC0543Ff02 = interfaceC0543Ff0;
                                } catch (Throwable th) {
                                    th = th;
                                    obj = new RK1(th);
                                    Object obj2 = Boolean.FALSE;
                                    if (obj instanceof RK1) {
                                    }
                                    r0 = ((Boolean) obj).booleanValue();
                                    j2 = c5178jr22.e;
                                    if (j2 > 0) {
                                    }
                                    str5 = c5178jr22.g;
                                    if (str5.length() == 0) {
                                    }
                                    int size = map.size();
                                    int size2 = list.size();
                                    StringBuilder sb = new StringBuilder("AGENTIC unlock ok tier=");
                                    sb.append((Object) str5);
                                    sb.append(" rules=v");
                                    sb.append(w73.a);
                                    sb.append("/");
                                    AbstractC3637di0.o(sb, w73.b, " pack=", str7, " kid=");
                                    sb.append(c2356Wq23.h);
                                    sb.append(" ttl_s=");
                                    sb.append(m2 / 1000);
                                    YK1.f(sb, " grace_h=", m3 / 3600000, " sealed=");
                                    AbstractC8195vw.x(sb, r0, " packs=", size, " prev=");
                                    AbstractC8195vw.x(sb, size2, " attempts=", i4, " ms=");
                                    sb.append(j3);
                                    interfaceC0543Ff0.l(sb.toString());
                                    c2044Tq24 = new C2044Tq2(new C3424cr2(c2356Wq23, 1, 0L), m2, m3);
                                    c2044Tq22 = c2044Tq24;
                                    str3 = null;
                                    abstractC3925er22 = (AbstractC3925er2) c2044Tq22.c;
                                    if (abstractC3925er22 instanceof C3424cr2) {
                                    }
                                    m = str;
                                    n = i2;
                                    l = SystemClock.elapsedRealtime() + c2044Tq22.a;
                                    b.i(abstractC3925er22);
                                    if (d.c(abstractC3925er22)) {
                                    }
                                    return abstractC3925er22;
                                }
                            }
                            interfaceC0543Ff0 = interfaceC0543Ff02;
                            jSONObject.toString();
                            Arrays.copyOf(bArr, bArr.length);
                            LinkedHashMap linkedHashMap = new LinkedHashMap(CP0.e(map.size()));
                            for (Iterator it3 = map.entrySet().iterator(); it3.hasNext(); it3 = it3) {
                                Map.Entry entry2 = (Map.Entry) it3.next();
                                Object key = entry2.getKey();
                                byte[] bArr2 = (byte[]) entry2.getValue();
                                linkedHashMap.put(key, Arrays.copyOf(bArr2, bArr2.length));
                            }
                            ArrayList arrayList = new ArrayList(UK.t(list, 10));
                            for (byte[] bArr3 : list) {
                                arrayList.add(Arrays.copyOf(bArr3, bArr3.length));
                            }
                            interfaceC4176fr2.getClass();
                            obj = Boolean.FALSE;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC0543Ff0 = interfaceC0543Ff02;
                        }
                        Object obj22 = Boolean.FALSE;
                        if (obj instanceof RK1) {
                            obj = obj22;
                        }
                        r0 = ((Boolean) obj).booleanValue();
                    } else {
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        try {
                            ((C2740a8) interfaceC4176fr2).b();
                        } catch (Throwable unused) {
                        }
                        r0 = 0;
                    }
                    j2 = c5178jr22.e;
                    if (j2 > 0) {
                        j3 = j7;
                        m2 = 3600000;
                    } else {
                        j3 = j7;
                        m2 = BU2.m(BU2.i(j2, 86400L) * 1000, 60000L, 86400000L);
                    }
                    str5 = c5178jr22.g;
                    if (str5.length() == 0) {
                        str5 = "-";
                    }
                    int size3 = map.size();
                    int size22 = list.size();
                    StringBuilder sb2 = new StringBuilder("AGENTIC unlock ok tier=");
                    sb2.append((Object) str5);
                    sb2.append(" rules=v");
                    sb2.append(w73.a);
                    sb2.append("/");
                    AbstractC3637di0.o(sb2, w73.b, " pack=", str7, " kid=");
                    sb2.append(c2356Wq23.h);
                    sb2.append(" ttl_s=");
                    sb2.append(m2 / 1000);
                    YK1.f(sb2, " grace_h=", m3 / 3600000, " sealed=");
                    AbstractC8195vw.x(sb2, r0, " packs=", size3, " prev=");
                    AbstractC8195vw.x(sb2, size22, " attempts=", i4, " ms=");
                    sb2.append(j3);
                    interfaceC0543Ff0.l(sb2.toString());
                    c2044Tq24 = new C2044Tq2(new C3424cr2(c2356Wq23, 1, 0L), m2, m3);
                } else {
                    if (!(w instanceof C5429kr2)) {
                        if (!(w instanceof C5679lr2)) {
                            throw new RuntimeException();
                        }
                        C5679lr2 c5679lr2 = (C5679lr2) w;
                        int i7 = c5679lr2.a;
                        if (i7 == 1) {
                            str3 = null;
                            str4 = "OFFLINE";
                        } else if (i7 == 2) {
                            str3 = null;
                            str4 = "BUSY";
                        } else {
                            if (i7 != 3) {
                                throw null;
                            }
                            str4 = "SERVER";
                            str3 = null;
                        }
                        C2044Tq2 r2 = h2.r(c1727Qp1, c2044Tq2, "unreachable cause=".concat(str4.toLowerCase(Locale.ROOT)), i4, ((C2252Vq2) ((InterfaceC0439Ef0) h2.d).a()).b - j6);
                        if (r2 == null) {
                            r2 = new C2044Tq2(new C3674dr2(c5679lr2.a), 15000L);
                        }
                        c2044Tq22 = r2;
                        abstractC3925er22 = (AbstractC3925er2) c2044Tq22.c;
                        if (abstractC3925er22 instanceof C3424cr2) {
                            o = 0L;
                            p = 0L;
                            q = 0L;
                        } else {
                            C3424cr2 c3424cr22 = (C3424cr2) abstractC3925er22;
                            if (c3424cr22.b == 1) {
                                o = SystemClock.elapsedRealtime();
                                p = 0L;
                                q = c2044Tq22.b;
                            } else if (o == 0) {
                                o = SystemClock.elapsedRealtime();
                                p = c3424cr22.c;
                                q = c2044Tq22.b;
                            }
                            C2356Wq2 c2356Wq24 = c3424cr22.a;
                            C8356wZ2 c8356wZ2 = C8356wZ2.Q;
                            try {
                                c8356wZ2.B(context, c2356Wq24);
                            } catch (Exception e2) {
                                File file = W5.a;
                                String simpleName = e2.getClass().getSimpleName();
                                String message = e2.getMessage();
                                W5.c("AGENTIC key migration threw " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(80, message) : str3) + " - plaintext kept for the next unlock");
                            }
                            try {
                                c8356wZ2.I(context, c2356Wq24);
                            } catch (Exception e3) {
                                File file2 = W5.a;
                                String simpleName2 = e3.getClass().getSimpleName();
                                String message2 = e3.getMessage();
                                W5.c("AGENTIC key re-seal threw " + simpleName2 + ": " + (message2 != null ? AbstractC1564Pa2.p0(80, message2) : str3) + " - stored key left as it was");
                            }
                        }
                        m = str;
                        n = i2;
                        l = SystemClock.elapsedRealtime() + c2044Tq22.a;
                        b.i(abstractC3925er22);
                        if (d.c(abstractC3925er22)) {
                            r = true;
                            W5.c("AGENTIC unlock lost while running -> handing the session to normal mode");
                            try {
                                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                C3160bo0.c(context);
                            } catch (Throwable unused2) {
                            }
                        }
                        return abstractC3925er22;
                    }
                    C5429kr2 c5429kr22 = (C5429kr2) w;
                    long j8 = ((C2252Vq2) ((InterfaceC0439Ef0) h2.d).a()).b - j6;
                    int i8 = c5429kr22.a;
                    String str8 = c5429kr22.b;
                    C3174br2 c3174br2 = new C3174br2(i8, str8);
                    if (AbstractC2628Zg2.f(i8)) {
                        try {
                            ((C2740a8) interfaceC4176fr2).b();
                        } catch (Throwable unused3) {
                        }
                        String lowerCase = AbstractC2628Zg2.p(c5429kr22.a).toLowerCase(Locale.ROOT);
                        String p0 = AbstractC1564Pa2.p0(40, str8);
                        if (p0.length() == 0) {
                            p0 = "-";
                        }
                        String str9 = c1727Qp1 != null ? "deleted" : "none";
                        StringBuilder sb3 = new StringBuilder("AGENTIC unlock refused reason=");
                        sb3.append(lowerCase);
                        sb3.append(" detail=");
                        sb3.append((Object) p0);
                        sb3.append(" sealed_copy=");
                        AbstractC6454oy.h(i4, str9, " attempts=", " ms=", sb3);
                        sb3.append(j8);
                        interfaceC0543Ff02.l(sb3.toString());
                        c2044Tq23 = new C2044Tq2(c3174br2, 60000L);
                    } else {
                        c2044Tq23 = h2.r(c1727Qp1, c2044Tq2, AbstractC1815Rl1.g("refused reason=", AbstractC2628Zg2.p(i8).toLowerCase(Locale.ROOT), str8.length() > 0 ? ":".concat(AbstractC1564Pa2.p0(24, str8)) : ""), i4, j8);
                        if (c2044Tq23 == null) {
                            c2044Tq23 = new C2044Tq2(c3174br2, 30000L);
                        }
                    }
                    c2044Tq24 = c2044Tq23;
                }
                c2044Tq22 = c2044Tq24;
                str3 = null;
                abstractC3925er22 = (AbstractC3925er2) c2044Tq22.c;
                if (abstractC3925er22 instanceof C3424cr2) {
                }
                m = str;
                n = i2;
                l = SystemClock.elapsedRealtime() + c2044Tq22.a;
                b.i(abstractC3925er22);
                if (d.c(abstractC3925er22)) {
                }
                return abstractC3925er22;
            }
        }
        c2044Tq2 = null;
        h2 = h(context);
        InterfaceC4176fr2 interfaceC4176fr22 = (InterfaceC4176fr2) h2.c;
        InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) h2.d;
        long j62 = ((C2252Vq2) interfaceC0439Ef02.a()).b;
        ((C2740a8) interfaceC4176fr22).b();
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
        c1727Qp1 = (C1727Qp1) rk1;
        if (c2044Tq2 != null) {
        }
        if (c1727Qp1 != null) {
        }
        str2 = "";
        i3 = 0;
        while (true) {
            int i52 = i3 + 1;
            w = h2.w(str2, l2);
            if (!(w instanceof C5429kr2)) {
            }
            if (c5429kr2 != null) {
                j5 = c5429kr2.c;
                if (j5 > 0) {
                }
            }
            i4 = i52;
            if (i4 >= (i2 < 1 ? 1 : i2)) {
            }
            ((InterfaceC0543Ff0) h2.f).l(Long.valueOf(j4));
            str2 = str6;
            l2 = null;
            i3 = i4;
        }
        if (!(w instanceof C5178jr2)) {
        }
        if (c5178jr2 != null) {
            if (c1727Qp1 != null) {
            }
            if (C6484p5.x(c5178jr2, c2044Tq2) == null) {
            }
        }
        z = w instanceof C5178jr2;
        InterfaceC0543Ff0 interfaceC0543Ff022 = (InterfaceC0543Ff0) h2.e;
        if (!z) {
        }
        c2044Tq22 = c2044Tq24;
        str3 = null;
        abstractC3925er22 = (AbstractC3925er2) c2044Tq22.c;
        if (abstractC3925er22 instanceof C3424cr2) {
        }
        m = str;
        n = i2;
        l = SystemClock.elapsedRealtime() + c2044Tq22.a;
        b.i(abstractC3925er22);
        if (d.c(abstractC3925er22)) {
        }
        return abstractC3925er22;
    }

    public static Object g(int i2, int i3, long j2, CS cs, Context context, boolean z) {
        C5496l8 c5496l8 = a;
        if ((i3 & 2) != 0) {
            i2 = 3;
        }
        int i4 = i2;
        boolean z2 = (i3 & 4) != 0 ? false : z;
        if ((i3 & 8) != 0) {
            int i5 = i4 < 1 ? 1 : i4;
            int i6 = 2;
            long j3 = 0;
            if (2 <= i5) {
                while (true) {
                    j3 += YP2.a[BU2.l(i6 - 2, 0, 1)];
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
            j2 = 3000 + (i5 * 15000) + j3;
        }
        return c5496l8.f(i4, j2, cs, context, z2);
    }

    public static C6484p5 h(Context context) {
        C2740a8 c2740a8 = t;
        if (c2740a8 == null) {
            c2740a8 = new C2740a8(context);
            t = c2740a8;
        }
        return new C6484p5(new C4495h8(context, 0), c2740a8, new E0(context, 10));
    }

    public static void i(Context context) {
        KX2.d(g, null, 0, new C4746i8(context.getApplicationContext(), null), 3);
    }

    public static InterfaceC5592lW j(int i2, Context context, String str, boolean z) {
        synchronized (i) {
            C5842mW c5842mW = j;
            if (c5842mW != null) {
                if (!c5842mW.c() || k < i2) {
                    c5842mW = null;
                }
                if (c5842mW != null) {
                    return c5842mW;
                }
            }
            C5842mW b2 = KX2.b(g, null, new C4995j8(context, i2, str, z, null), 3);
            j = b2;
            k = i2;
            return b2;
        }
    }

    @Override // defpackage.InterfaceC5420kp1
    public final EnumC5169jp1 a(String str) {
        return d.a(str);
    }

    @Override // defpackage.InterfaceC5420kp1
    public final byte[] b(String str) {
        return d.b(str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r7 = defpackage.W5.a;
        defpackage.AbstractC8195vw.v("AGENTIC unlock start: the sealed copy could not be looked at (", r6.getClass().getSimpleName(), ")");
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, CS cs) {
        C2991b8 c2991b8;
        int i2;
        if (cs instanceof C2991b8) {
            c2991b8 = (C2991b8) cs;
            int i3 = c2991b8.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2991b8.S = i3 - Integer.MIN_VALUE;
                Object obj = c2991b8.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2991b8.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    C3241c8 c3241c8 = new C3241c8(KX2.b(g, null, new C3492d8(context, null), 3), null);
                    c2991b8.S = 1;
                    if (AbstractC6067nP2.e(6000L, c3241c8, c2991b8) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            }
        }
        c2991b8 = new C2991b8(this, cs);
        Object obj2 = c2991b8.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c2991b8.S;
        if (i2 != 0) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(2:3|(16:5|6|7|(1:(1:(5:11|12|(1:14)|16|17)(2:19|20))(1:21))(3:91|(1:99)(2:95|(1:97))|98)|22|(5:82|83|84|(1:86)|87)|24|(1:81)(1:28)|29|(1:80)(1:33)|34|(1:79)(1:37)|38|(1:(1:71)(1:44))(1:(1:78)(1:73))|45|(2:47|(2:49|(1:(1:54)(2:52|53))(8:(1:63)(1:58)|59|60|(1:62)|12|(0)|16|17))(3:(1:69)(1:66)|67|68))(1:70)))|104|6|7|(0)(0)|22|(0)|24|(1:26)|81|29|(1:31)|80|34|(0)|79|38|(0)(0)|45|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0032, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x018f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x002f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0173, code lost:
    
        r1 = defpackage.W5.a;
        defpackage.W5.c("AGENTIC unlock failed unexpectedly: ".concat(r0.getClass().getSimpleName()));
        r0 = (defpackage.AbstractC3925er2) defpackage.C5496l8.b.getValue();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0169 A[Catch: Exception -> 0x002f, CancellationException -> 0x0032, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0032, Exception -> 0x002f, blocks: (B:11:0x002a, B:12:0x0165, B:14:0x0169, B:60:0x0145), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r6v1, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i2, long j2, CS cs, Context context, boolean z) {
        C3742e8 c3742e8;
        int i3;
        AbstractC3925er2 abstractC3925er2;
        Context applicationContext;
        long elapsedRealtime;
        int i4;
        long j3;
        boolean z2;
        int i5;
        C5496l8 c5496l8;
        String b2;
        String str;
        String rk1;
        int C;
        if (cs instanceof C3742e8) {
            c3742e8 = (C3742e8) cs;
            int i6 = c3742e8.Y;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c3742e8.Y = i6 - Integer.MIN_VALUE;
                Object obj = c3742e8.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c3742e8.Y;
                if (i3 != 0) {
                    LX2.c(obj);
                    applicationContext = context.getApplicationContext();
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    if (s || !(b.getValue() instanceof C2923ar2)) {
                        i4 = i2;
                        j3 = j2;
                        z2 = z;
                    } else {
                        c3742e8.Q = this;
                        c3742e8.R = applicationContext;
                        i4 = i2;
                        c3742e8.S = i4;
                        z2 = z;
                        c3742e8.T = z2;
                        j3 = j2;
                        c3742e8.U = j3;
                        c3742e8.V = elapsedRealtime;
                        c3742e8.Y = 1;
                        if (d(applicationContext, c3742e8) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    i5 = i4;
                    c5496l8 = this;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        abstractC3925er2 = (AbstractC3925er2) obj;
                        if (abstractC3925er2 == null) {
                            abstractC3925er2 = (AbstractC3925er2) b.getValue();
                        }
                        return abstractC3925er2;
                    }
                    elapsedRealtime = c3742e8.V;
                    j3 = c3742e8.U;
                    z2 = c3742e8.T;
                    i5 = c3742e8.S;
                    applicationContext = c3742e8.R;
                    c5496l8 = c3742e8.Q;
                    LX2.c(obj);
                }
                AbstractC3925er2 abstractC3925er22 = (AbstractC3925er2) b.getValue();
                c5496l8.getClass();
                b2 = AX1.b(applicationContext);
                str = "";
                if (b2.length() != 0) {
                    try {
                        rk1 = SK.R(AbstractC6140ni.G(6, MessageDigest.getInstance("SHA-256").digest(b2.getBytes(GC.a))), "", null, null, G1.f0, 30);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    str = rk1 instanceof RK1 ? "" : rk1;
                }
                boolean z3 = abstractC3925er22 instanceof C2923ar2;
                boolean z4 = z3 && !str.equals(m);
                boolean z5 = !(abstractC3925er22 instanceof C3674dr2) && i5 > n;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                long j4 = l;
                boolean z6 = !z2 || z5;
                C = AbstractC8195vw.C(!(abstractC3925er22 instanceof C3424cr2) ? (z6 || z4 || elapsedRealtime2 >= j4) ? 2 : 1 : (z6 || z4 || z3 || elapsedRealtime2 >= j4) ? 3 : 4);
                if (C != 0) {
                    return abstractC3925er22;
                }
                if (C == 1) {
                    j(3, applicationContext, str, z2 || z4);
                    return abstractC3925er22;
                }
                if (C != 2) {
                    if (C == 3) {
                        return abstractC3925er22;
                    }
                    throw new RuntimeException();
                }
                InterfaceC5592lW j5 = j(i5, applicationContext, str, z2 || z5 || z4);
                long f2 = BU2.f(j3 - (SystemClock.elapsedRealtime() - elapsedRealtime), 1L);
                C3993f8 c3993f8 = new C3993f8(j5, null);
                c3742e8.Q = null;
                c3742e8.R = null;
                c3742e8.Y = 2;
                obj = AbstractC6067nP2.e(f2, c3993f8, c3742e8);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC3925er2 = (AbstractC3925er2) obj;
                if (abstractC3925er2 == null) {
                }
                return abstractC3925er2;
            }
        }
        c3742e8 = new C3742e8(this, cs);
        Object obj2 = c3742e8.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c3742e8.Y;
        if (i3 != 0) {
        }
        AbstractC3925er2 abstractC3925er222 = (AbstractC3925er2) b.getValue();
        c5496l8.getClass();
        b2 = AX1.b(applicationContext);
        str = "";
        if (b2.length() != 0) {
        }
        boolean z32 = abstractC3925er222 instanceof C2923ar2;
        if (z32) {
        }
        if (abstractC3925er222 instanceof C3674dr2) {
        }
        long elapsedRealtime22 = SystemClock.elapsedRealtime();
        long j42 = l;
        if (z2) {
        }
        C = AbstractC8195vw.C(!(abstractC3925er222 instanceof C3424cr2) ? (z6 || z4 || elapsedRealtime22 >= j42) ? 2 : 1 : (z6 || z4 || z32 || elapsedRealtime22 >= j42) ? 3 : 4);
        if (C != 0) {
        }
    }
}
