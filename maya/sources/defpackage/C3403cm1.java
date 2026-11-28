package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3403cm1 implements InterfaceC8166vo2 {
    public static final C5744m71 u;
    public static final C0021Ae2 v;
    public final String a;
    public final String b;
    public final List c;
    public final W7 d;
    public final InterfaceC7666to2 e;
    public final InterfaceC0543Ff0 f;
    public final C0868Ii1 g;
    public final InterfaceC0439Ef0 h;
    public final String i;
    public final C4184ft2 j;
    public ByteArrayOutputStream k;
    public boolean l;
    public long m;
    public volatile ExecutorService n;
    public volatile ExecutorService o;
    public volatile TE1 p;
    public volatile boolean q;
    public volatile boolean r;
    public int s;
    public volatile boolean t;

    static {
        Pattern pattern = C5744m71.d;
        u = AbstractC7583tU.c("application/json; charset=utf-8");
        v = new C0021Ae2(C6864qb1.W);
    }

    public C3403cm1(String str, String str2, String str3, List list, W7 w7, InterfaceC7666to2 interfaceC7666to2) {
        P31 p31 = P31.U;
        C0868Ii1 c0868Ii1 = (C0868Ii1) v.getValue();
        C3153bm1 c3153bm1 = C3153bm1.V;
        this.a = str;
        this.b = str3;
        this.c = list;
        this.d = w7;
        this.e = interfaceC7666to2;
        this.f = p31;
        this.g = c0868Ii1;
        this.h = c3153bm1;
        this.i = AbstractC5894mj.j(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str2).toString(), '/'), "/chat/completions");
        this.j = new C4184ft2(null, 31);
        this.k = new ByteArrayOutputStream();
        this.n = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("openrouter-ears", 2));
        this.o = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("openrouter-ears-signal", 2));
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean a() {
        return this.t;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean b(byte[] bArr) {
        if (!this.t || this.q) {
            return false;
        }
        AbstractC5825mR2 b = this.j.b(bArr);
        if (!b.equals(C3432ct2.a)) {
            if (b instanceof C3682dt2) {
                this.k = new ByteArrayOutputStream();
                Iterator it = ((C3682dt2) b).a.iterator();
                while (it.hasNext()) {
                    this.k.write((byte[]) it.next());
                }
                this.l = false;
            } else {
                try {
                    if (b instanceof C3182bt2) {
                        C3182bt2 c3182bt2 = (C3182bt2) b;
                        this.k.write(c3182bt2.a);
                        if (c3182bt2.b >= 350) {
                            long longValue = ((Number) this.h.a()).longValue();
                            if (!this.l || longValue - this.m >= 200) {
                                this.l = true;
                                this.m = longValue;
                                this.o.execute(new RunnableC2647Zl1(this, 2));
                            }
                        }
                    } else if (b instanceof C2931at2) {
                        C2931at2 c2931at2 = (C2931at2) b;
                        this.k.write(c2931at2.a);
                        final byte[] byteArray = this.k.toByteArray();
                        this.k = new ByteArrayOutputStream();
                        final long j = c2931at2.b;
                        if (j >= 250) {
                            final boolean z = c2931at2.c;
                            final long longValue2 = ((Number) this.h.a()).longValue();
                            this.n.execute(new Runnable() { // from class: am1
                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Can't wrap try/catch for region: R(9:21|(17:22|23|24|25|(2:27|(1:29)(1:30))|31|32|33|34|35|36|37|38|39|(1:41)(1:146)|(1:43)|44)|(4:46|(3:50|(1:52)(1:121)|54)|122|54)(8:123|124|125|(1:127)|128|(2:130|(3:132|(1:134)(1:141)|(1:136)(1:(1:138)(7:139|140|56|57|58|59|(2:110|111)(2:61|(3:104|105|(2:107|108)(1:109))(4:63|(2:65|(5:71|72|73|74|(2:77|78)(1:76)))(2:102|103)|83|84))))))|142|(0)(0))|55|56|57|58|59|(0)(0)) */
                                /* JADX WARN: Code restructure failed: missing block: B:113:0x0295, code lost:
                                
                                    r0 = e;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:116:0x0293, code lost:
                                
                                    r0 = e;
                                 */
                                /* JADX WARN: Failed to find 'out' block for switch in B:84:0x03c3. Please report as an issue. */
                                /* JADX WARN: Removed duplicated region for block: B:110:0x03fa A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:136:0x0274  */
                                /* JADX WARN: Removed duplicated region for block: B:137:0x0277  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x02dd  */
                                /* JADX WARN: Removed duplicated region for block: B:96:0x03db  */
                                /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Type inference failed for: r9v16 */
                                /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Throwable, TE1] */
                                /* JADX WARN: Type inference failed for: r9v19 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    C3403cm1 c3403cm1;
                                    String str;
                                    String simpleName;
                                    int i;
                                    int i2;
                                    int i3;
                                    JK1 f;
                                    String y;
                                    int i4;
                                    Object rk1;
                                    String str2;
                                    ?? r9;
                                    C3403cm1 c3403cm12 = C3403cm1.this;
                                    byte[] bArr2 = byteArray;
                                    long j2 = j;
                                    boolean z2 = z;
                                    long j3 = longValue2;
                                    if (c3403cm12.q || c3403cm12.r) {
                                        return;
                                    }
                                    Base64.Encoder encoder = Base64.getEncoder();
                                    List list = AbstractC2543Yl1.a;
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr2.length + 44);
                                    Charset charset = GC.b;
                                    byteArrayOutputStream.write("RIFF".getBytes(charset));
                                    AbstractC2543Yl1.b(byteArrayOutputStream, bArr2.length + 36);
                                    byteArrayOutputStream.write("WAVE".getBytes(charset));
                                    byteArrayOutputStream.write("fmt ".getBytes(charset));
                                    AbstractC2543Yl1.b(byteArrayOutputStream, 16);
                                    AbstractC2543Yl1.c(byteArrayOutputStream, 1);
                                    AbstractC2543Yl1.c(byteArrayOutputStream, 1);
                                    AbstractC2543Yl1.b(byteArrayOutputStream, 16000);
                                    AbstractC2543Yl1.b(byteArrayOutputStream, 32000);
                                    AbstractC2543Yl1.c(byteArrayOutputStream, 2);
                                    AbstractC2543Yl1.c(byteArrayOutputStream, 16);
                                    byteArrayOutputStream.write("data".getBytes(charset));
                                    AbstractC2543Yl1.b(byteArrayOutputStream, bArr2.length);
                                    byteArrayOutputStream.write(bArr2);
                                    String encodeToString = encoder.encodeToString(byteArrayOutputStream.toByteArray());
                                    String str3 = c3403cm12.b;
                                    List list2 = c3403cm12.c;
                                    W7 w7 = c3403cm12.d;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("model", str3);
                                    jSONObject.put("temperature", 0);
                                    jSONObject.put("max_tokens", 400);
                                    boolean z3 = z2;
                                    JSONArray put = new JSONArray().put(AbstractC8195vw.q("role", "system").put("content", w7.b("sttSystem")));
                                    JSONObject q = AbstractC8195vw.q("role", "user");
                                    JSONArray jSONArray = new JSONArray();
                                    long j4 = j2;
                                    JSONObject q2 = AbstractC8195vw.q("type", "text");
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : list2) {
                                        if (!AbstractC2396Xa2.p((String) obj)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    String R = SK.R(SK.l0(arrayList, 3), ", ", null, null, null, 62);
                                    jSONObject.put("messages", put.put(q.put("content", jSONArray.put(q2.put("text", R.length() == 0 ? w7.b("sttAsk") : w7.a("sttAskHint", new C1727Qp1("languages", R)))).put(AbstractC8195vw.q("type", "input_audio").put("input_audio", AbstractC8195vw.A("data", encodeToString, "format", "wav"))))));
                                    String jSONObject2 = jSONObject.toString();
                                    int i5 = 0;
                                    for (int i6 = 2; i5 < i6; i6 = 2) {
                                        long longValue3 = ((Number) c3403cm12.h.a()).longValue();
                                        try {
                                            OJ1 oj1 = new OJ1();
                                            oj1.f(c3403cm12.i);
                                            oj1.c.p("Authorization", "Bearer " + c3403cm12.a);
                                            C5744m71 c5744m71 = C3403cm1.u;
                                            try {
                                                Charset charset2 = GC.a;
                                                if (c5744m71 != null) {
                                                    Charset a = c5744m71.a(null);
                                                    if (a == null) {
                                                        Pattern pattern = C5744m71.d;
                                                        c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                                                    } else {
                                                        charset2 = a;
                                                    }
                                                }
                                                byte[] bytes = jSONObject2.getBytes(charset2);
                                                int length = bytes.length;
                                                C3403cm1 c3403cm13 = c3403cm12;
                                                C5744m71 c5744m712 = c5744m71;
                                                try {
                                                    AbstractC1013Js2.c(bytes.length, 0, length);
                                                    oj1.d("POST", new RJ1(c5744m712, length, bytes, 0));
                                                    c3403cm1 = c3403cm13;
                                                    try {
                                                        try {
                                                            TE1 b2 = c3403cm1.g.b(oj1.a());
                                                            c3403cm1.p = b2;
                                                            f = b2.f();
                                                            try {
                                                                YE1 ye1 = f.T;
                                                                y = ye1 != null ? ye1.y() : null;
                                                                if (y == null) {
                                                                    y = "";
                                                                }
                                                                i4 = 5;
                                                            } catch (Throwable th) {
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th2) {
                                                                    PZ2.s(f, th);
                                                                    throw th2;
                                                                }
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            c3403cm1.p = null;
                                                            throw th;
                                                        }
                                                    } catch (InterruptedIOException e) {
                                                        e = e;
                                                        str = "";
                                                        simpleName = e.getClass().getSimpleName();
                                                        c3403cm1.p = null;
                                                        i = 6;
                                                        if (c3403cm1.q) {
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        str = "";
                                                        simpleName = e.getClass().getSimpleName();
                                                        c3403cm1.p = null;
                                                        i = 7;
                                                        if (c3403cm1.q) {
                                                        }
                                                    }
                                                } catch (InterruptedIOException e3) {
                                                    e = e3;
                                                    c3403cm1 = c3403cm13;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    c3403cm1 = c3403cm13;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    c3403cm1 = c3403cm13;
                                                }
                                            } catch (InterruptedIOException e5) {
                                                e = e5;
                                                c3403cm1 = c3403cm12;
                                                str = "";
                                                simpleName = e.getClass().getSimpleName();
                                                c3403cm1.p = null;
                                                i = 6;
                                                if (c3403cm1.q) {
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                c3403cm1 = c3403cm12;
                                                str = "";
                                                simpleName = e.getClass().getSimpleName();
                                                c3403cm1.p = null;
                                                i = 7;
                                                if (c3403cm1.q) {
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                c3403cm1 = c3403cm12;
                                                c3403cm1.p = null;
                                                throw th;
                                            }
                                        } catch (InterruptedIOException e7) {
                                            e = e7;
                                        } catch (Exception e8) {
                                            e = e8;
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                        if (f.c()) {
                                            try {
                                                rk1 = new JSONObject(y);
                                            } catch (Throwable th7) {
                                                rk1 = new RK1(th7);
                                            }
                                            if (rk1 instanceof RK1) {
                                                rk1 = null;
                                            }
                                            JSONObject jSONObject3 = (JSONObject) rk1;
                                            if (jSONObject3 != null) {
                                                List list3 = AbstractC2543Yl1.a;
                                                JSONObject optJSONObject = jSONObject3.optJSONObject("error");
                                                if (optJSONObject != null) {
                                                    String optString = optJSONObject.optString("message");
                                                    str2 = optString.length() == 0 ? "error " + optJSONObject.optInt("code") : optString;
                                                    if (jSONObject3 != null) {
                                                        simpleName = "reply was not json";
                                                    } else if (str2 != null) {
                                                        simpleName = AbstractC1564Pa2.p0(80, str2);
                                                    } else {
                                                        str = AbstractC2543Yl1.a(jSONObject3);
                                                        simpleName = "";
                                                        r9 = 0;
                                                        i = 0;
                                                        PZ2.s(f, r9);
                                                        c3403cm1.p = r9;
                                                        if (c3403cm1.q) {
                                                            long longValue4 = ((Number) c3403cm1.h.a()).longValue() - longValue3;
                                                            if (i == 0) {
                                                                c3403cm1.s = 0;
                                                                InterfaceC0543Ff0 interfaceC0543Ff0 = c3403cm1.f;
                                                                int length2 = bArr2.length / 32;
                                                                int length3 = str.length();
                                                                StringBuilder sb = new StringBuilder("STT openrouter clip_ms=");
                                                                sb.append(length2);
                                                                sb.append(" speech_ms=");
                                                                sb.append(j4);
                                                                sb.append(" cut=");
                                                                sb.append(z3);
                                                                sb.append(" chars=");
                                                                sb.append(length3);
                                                                YK1.f(sb, " ms=", longValue4, " waited_ms=");
                                                                sb.append(longValue3 - j3);
                                                                sb.append(" try=");
                                                                sb.append(i5 + 1);
                                                                interfaceC0543Ff0.l(sb.toString());
                                                                if (str.length() > 0) {
                                                                    c3403cm1.e.h(str);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            boolean z4 = z3;
                                                            long j5 = j4;
                                                            int i7 = i5 + 1;
                                                            String str4 = jSONObject2;
                                                            c3403cm1.f.l("STT openrouter fault=" + AbstractC1815Rl1.n(i) + " " + ((Object) simpleName) + " ms=" + longValue4 + " try=" + i7);
                                                            if (i != 1) {
                                                                i2 = 2;
                                                                i3 = 4;
                                                                if (i != 2 && i != 4 && i5 == 0 && ((Number) c3403cm1.h.a()).longValue() - j3 < 6000) {
                                                                    try {
                                                                        Thread.sleep(700L);
                                                                    } catch (Throwable unused) {
                                                                    }
                                                                    if (c3403cm1.q) {
                                                                        return;
                                                                    }
                                                                    j4 = j5;
                                                                    i5 = i7;
                                                                    jSONObject2 = str4;
                                                                    z3 = z4;
                                                                    c3403cm12 = c3403cm1;
                                                                }
                                                            } else {
                                                                i2 = 2;
                                                                i3 = 4;
                                                            }
                                                            int i8 = c3403cm1.s + 1;
                                                            c3403cm1.s = i8;
                                                            List list4 = AbstractC2543Yl1.a;
                                                            switch (AbstractC8195vw.C(i)) {
                                                                case 0:
                                                                case 3:
                                                                    if (i2 == 0) {
                                                                        c3403cm1.g(i2, "openrouter " + AbstractC1815Rl1.n(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 1:
                                                                    i2 = 3;
                                                                    if (i2 == 0) {
                                                                    }
                                                                    break;
                                                                case 2:
                                                                case 4:
                                                                    if (i8 >= 3) {
                                                                        i2 = 1;
                                                                        if (i2 == 0) {
                                                                        }
                                                                    }
                                                                    i2 = 0;
                                                                    if (i2 == 0) {
                                                                    }
                                                                    break;
                                                                case 5:
                                                                case 6:
                                                                    if (i8 >= 3) {
                                                                        i2 = i3;
                                                                        if (i2 == 0) {
                                                                        }
                                                                    }
                                                                    i2 = 0;
                                                                    if (i2 == 0) {
                                                                    }
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException();
                                                            }
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            str2 = null;
                                            if (jSONObject3 != null) {
                                            }
                                        } else {
                                            List list5 = AbstractC2543Yl1.a;
                                            int i9 = f.Q;
                                            if (i9 != 415 && i9 != 422) {
                                                if (i9 != 429) {
                                                    switch (i9) {
                                                        case 401:
                                                        case 403:
                                                            i4 = 1;
                                                            break;
                                                        case 402:
                                                            i4 = 2;
                                                            break;
                                                    }
                                                } else {
                                                    i4 = 3;
                                                }
                                                simpleName = "http " + i9;
                                            }
                                            i4 = 4;
                                            simpleName = "http " + i9;
                                        }
                                        i = i4;
                                        str = "";
                                        r9 = 0;
                                        PZ2.s(f, r9);
                                        c3403cm1.p = r9;
                                        if (c3403cm1.q) {
                                        }
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void c() {
        this.q = false;
        this.r = false;
        this.s = 0;
        if (this.n.isShutdown()) {
            this.n = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("openrouter-ears", 2));
        }
        if (this.o.isShutdown()) {
            this.o = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("openrouter-ears-signal", 2));
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.f;
        String str = this.b;
        String str2 = (String) SK.M(this.c);
        if (str2 == null) {
            str2 = "";
        }
        interfaceC0543Ff0.l("STT connect openrouter model=" + str + " lang=" + str2);
        UU1 uu1 = IW1.g;
        String str3 = this.a;
        uu1.getClass();
        if (!UU1.f(str3)) {
            this.n.execute(new RunnableC2647Zl1(this, 0));
            return;
        }
        this.t = true;
        this.f.l("STT ready (openrouter)");
        this.n.execute(new RunnableC2647Zl1(this, 1));
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void close() {
        this.q = true;
        this.t = false;
        try {
            TE1 te1 = this.p;
            if (te1 != null) {
                te1.d();
            }
        } catch (Throwable unused) {
        }
        try {
            this.n.shutdownNow();
        } catch (Throwable unused2) {
        }
        try {
            this.o.shutdownNow();
        } catch (Throwable unused3) {
        }
        C4184ft2 c4184ft2 = this.j;
        c4184ft2.a();
        C0336Df1 c0336Df1 = c4184ft2.e;
        if (c0336Df1 != null) {
            c0336Df1.b();
            c0336Df1.j = Float.NaN;
            c0336Df1.k = 0L;
        }
        c4184ft2.m = 0.005f;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean d() {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean e(String str, C3721e22 c3721e22) {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean f(int i) {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean flush() {
        return false;
    }

    public final void g(int i, String str) {
        if (this.q || this.r) {
            return;
        }
        this.r = true;
        this.t = false;
        this.f.l("STT lost (openrouter) cause=" + AbstractC2628Zg2.D(i) + " reason=" + str);
        this.e.j(i, str);
    }
}
