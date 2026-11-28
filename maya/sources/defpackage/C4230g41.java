package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: g41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4230g41 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U41 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4230g41(U41 u41, int i) {
        super(1);
        this.O = i;
        this.P = u41;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026d A[LOOP:1: B:121:0x026d->B:123:0x0277, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0219  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        boolean z2;
        JSONArray optJSONArray;
        Iterator<String> keys;
        boolean z3;
        int i;
        int C;
        Object rk1;
        ArrayList arrayList;
        switch (this.O) {
            case 0:
                this.P.c.j(new QC("[app] ".concat((String) obj), true, false));
                return C0589Fq2.a;
            case 1:
                return Boolean.valueOf(U41.i(this.P, (String) obj, true));
            case 2:
                JSONObject jSONObject = (JSONObject) obj;
                U41 u41 = this.P;
                if (u41.c0.r().equals("duet")) {
                    long currentTimeMillis = System.currentTimeMillis();
                    C8741y7 c8741y7 = u41.Y;
                    String optString = jSONObject.optString("state");
                    if (optString != null) {
                        int hashCode = optString.hashCode();
                        if (hashCode != 3522537) {
                            if (hashCode != 3552391) {
                                if (hashCode == 1090594823 && optString.equals("release")) {
                                    u41.o.e = 0L;
                                }
                            } else if (optString.equals("take")) {
                                C0943Jb0 c0943Jb0 = u41.o;
                                if (c0943Jb0.a) {
                                    c0943Jb0.a = false;
                                    c0943Jb0.d = currentTimeMillis;
                                    u41.c0.S = false;
                                }
                                C0943Jb0 c0943Jb02 = u41.o;
                                int optInt = jSONObject.optInt("sec", 20);
                                c0943Jb02.getClass();
                                c0943Jb02.e = (BU2.l(optInt, 1, 30) * 1000) + currentTimeMillis;
                                synchronized (u41.u) {
                                    u41.u.clear();
                                }
                                u41.e0.J();
                                u41.n = 0L;
                                if (c8741y7 != null) {
                                    c8741y7.Y();
                                    InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
                                    (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).j("[DUET] Boss abhi dusre device pe bol rahe hain — turant chup ho jao aur suno. Unki baat tumhe text me milegi.");
                                } else {
                                    InterfaceC3945ew2 interfaceC3945ew22 = u41.W;
                                    (interfaceC3945ew22 != null ? interfaceC3945ew22 : null).h("[DUET] Boss abhi dusre device pe bol rahe hain — turant chup ho jao aur suno. Unki baat tumhe text me milegi.");
                                }
                                File file = W5.a;
                                AbstractC8195vw.v("DUET floor held by the PC (", jSONObject.optString("by", "-"), ")");
                            }
                        } else if (optString.equals("said")) {
                            String k = AbstractC8195vw.k("text", jSONObject);
                            if (k.length() != 0) {
                                u41.r.b(currentTimeMillis, k);
                                KX2.d(u41.l, null, 0, new N41(k, c8741y7, u41, null), 3);
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 3:
                this.P.c.j(new QC("[app] ".concat((String) obj), true, false));
                return C0589Fq2.a;
            case 4:
                MayaForegroundService mayaForegroundService = this.P.c.a;
                KX2.d(mayaForegroundService.N, AbstractC7349sY.b, 0, new C8719y11(null, mayaForegroundService.getApplicationContext(), ((EnumC4972j20) obj).N), 2);
                return C0589Fq2.a;
            case 5:
                this.P.c.j(new QC("[app] ".concat((String) obj), true, false));
                return C0589Fq2.a;
            case 6:
                this.P.a.getSharedPreferences("attend_mode", 0).edit().putLong("name_only_until", ((Number) obj).longValue()).apply();
                return C0589Fq2.a;
            case 7:
                AbstractC8195vw.e(0, this.P.a, "maya_agentic").putString("learned_tools_v2", SK.R(SK.m0(30, SK.E((List) obj)), ",", null, null, null, 62)).apply();
                return C0589Fq2.a;
            case 8:
                if (((Boolean) obj).booleanValue()) {
                    C5496l8 c5496l8 = C5496l8.a;
                    Context context = this.P.a;
                    if ((C5496l8.b.getValue() instanceof C3424cr2) && SystemClock.elapsedRealtime() >= C5496l8.l) {
                        KX2.d(C5496l8.g, null, 0, new C5246k8(context.getApplicationContext(), null), 3);
                    }
                    if (this.P.U.incrementAndGet() == 1) {
                        this.P.c.l(true);
                    }
                } else if (this.P.U.decrementAndGet() == 0) {
                    this.P.c.l(false);
                }
                return C0589Fq2.a;
            case 9:
                this.P.a.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit().putString("plan_sight", (String) obj).apply();
                return C0589Fq2.a;
            case 10:
                AbstractC8195vw.e(0, this.P.a, "maya_agentic").putString("plan_served_model", AbstractC1564Pa2.s0((String) obj).toString()).apply();
                return C0589Fq2.a;
            case 11:
                C1552Ox2 c1552Ox2 = this.P.e0;
                List list = AbstractC7163ro.a;
                ArrayList g = AbstractC6644pj.g((String) obj);
                if (!g.isEmpty()) {
                    Iterator it = g.iterator();
                    while (it.hasNext()) {
                        ArrayList h = AbstractC6644pj.h((String) it.next());
                        if (!h.isEmpty()) {
                            Iterator it2 = h.iterator();
                            while (it2.hasNext()) {
                                String str = (String) it2.next();
                                List list2 = AbstractC7163ro.a;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        if (AbstractC2396Xa2.u(str, (String) it3.next(), false)) {
                                            z = true;
                                            c1552Ox2.Z0.add(new C8702xx2(c1552Ox2.a1.get(), z));
                                            return C0589Fq2.a;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
                c1552Ox2.Z0.add(new C8702xx2(c1552Ox2.a1.get(), z));
                return C0589Fq2.a;
            case 12:
                return Long.valueOf(this.P.y((EnumC7405sm) obj));
            case TYPE_UINT32_VALUE:
                if (((EnumC2234Vm0) obj) != EnumC2234Vm0.R) {
                    this.P.O(EnumC7405sm.R, "cue_his_laugh");
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                byte[] bArr = (byte[]) obj;
                InterfaceC3945ew2 interfaceC3945ew23 = this.P.W;
                (interfaceC3945ew23 != null ? interfaceC3945ew23 : null).b(bArr);
                return C0589Fq2.a;
            case 15:
                byte[] bArr2 = (byte[]) obj;
                U41 u412 = this.P;
                u412.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                String r = u412.c0.r();
                if (r.equals("callee")) {
                    u412.t = currentTimeMillis2;
                    InterfaceC3945ew2 interfaceC3945ew24 = u412.W;
                    (interfaceC3945ew24 != null ? interfaceC3945ew24 : null).b(C1310Mp0.H(bArr2, u412.c0.N, 16000));
                } else if (r.equals("duet")) {
                    long length = (bArr2.length / 2) * 1000;
                    int i2 = u412.c0.N;
                    if (i2 < 8000) {
                        i2 = 8000;
                    }
                    long j = length / i2;
                    u412.h0 = currentTimeMillis2;
                    C0839Ib0 c0839Ib0 = u412.p;
                    c0839Ib0.f = currentTimeMillis2;
                    c0839Ib0.g = BU2.f(j, 0L) + Math.max(c0839Ib0.g, currentTimeMillis2);
                    long j2 = c0839Ib0.h;
                    if (j2 >= 0 && currentTimeMillis2 - j2 <= c0839Ib0.b) {
                        c0839Ib0.a();
                    }
                    if (U41.K(bArr2)) {
                        u412.s.a(currentTimeMillis2, false);
                    }
                    if (!u412.o.a && !u412.o.a(currentTimeMillis2)) {
                        if (currentTimeMillis2 >= u412.n) {
                            synchronized (u412.u) {
                                z2 = !u412.u.isEmpty();
                            }
                            if (!z2) {
                                u412.z(bArr2, currentTimeMillis2);
                            }
                        }
                        synchronized (u412.u) {
                            u412.u.addLast(bArr2);
                            while (u412.u.size() > 300) {
                                u412.u.removeFirst();
                            }
                        }
                    }
                } else {
                    u412.e0.H(C1310Mp0.H(bArr2, u412.c0.N, 24000));
                }
                return C0589Fq2.a;
            case 16:
                JSONObject c = this.P.b.c((String) obj);
                if (c == null) {
                    return null;
                }
                JSONObject optJSONObject = c.optJSONObject("parameters");
                JSONObject optJSONObject2 = optJSONObject != null ? optJSONObject.optJSONObject("properties") : null;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (optJSONObject2 != null && (keys = optJSONObject2.keys()) != null) {
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject optJSONObject3 = optJSONObject2.optJSONObject(next);
                        String optString2 = optJSONObject3 != null ? optJSONObject3.optString("type") : null;
                        if (optString2 == null) {
                            optString2 = "";
                        }
                        linkedHashMap.put(next, optString2.toUpperCase(Locale.ROOT));
                    }
                }
                HashSet hashSet = new HashSet();
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("required")) != null) {
                    int length2 = optJSONArray.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        hashSet.add(optJSONArray.optString(i3));
                    }
                }
                return new C1197Lm2(linkedHashMap, hashSet);
            case TYPE_SINT32_VALUE:
                byte[] bArr3 = (byte[]) obj;
                if (!this.P.e0.R()) {
                    this.P.h.l(bArr3);
                }
                U41 u413 = this.P;
                C4206fz0 c4206fz0 = u413.T;
                boolean R = u413.e0.R();
                C2584Yv2 c2584Yv2 = c4206fz0.k;
                if (c2584Yv2.e.get()) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    if (!c2584Yv2.h) {
                        if (c2584Yv2.j != 0 && currentTimeMillis3 >= c2584Yv2.j && (c2584Yv2.k || c2584Yv2.l)) {
                            c2584Yv2.l = false;
                            c2584Yv2.b(20000L);
                        }
                    }
                    if (currentTimeMillis3 >= c2584Yv2.i) {
                        c2584Yv2.h = false;
                        c2584Yv2.j = System.currentTimeMillis() + 240000;
                        synchronized (c2584Yv2) {
                            arrayList = new ArrayList(c2584Yv2.g);
                        }
                        try {
                            c2584Yv2.b.execute(new RunnableC3154bm2(5, arrayList, c2584Yv2));
                        } catch (Throwable unused) {
                        }
                    } else if (!R && c2584Yv2.c.size() < 64) {
                        c2584Yv2.c.add(Arrays.copyOf(bArr3, bArr3.length));
                        AtomicBoolean atomicBoolean = c2584Yv2.d;
                        if (atomicBoolean.compareAndSet(false, true)) {
                            try {
                                c2584Yv2.b.execute(new WB1(c2584Yv2, 19));
                                rk1 = C0589Fq2.a;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (SK1.a(rk1) != null) {
                                atomicBoolean.set(false);
                            }
                        }
                    }
                }
                if (!(this.P.c0.B instanceof C0918Iv)) {
                    this.P.getClass();
                }
                if (this.P.c0.B instanceof C0918Iv) {
                    U41.o(this.P, bArr3, false);
                } else {
                    Q91 q91 = this.P.d0;
                    q91.getClass();
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    boolean z4 = (C2172Uw2.z() && C2172Uw2.t() && !TX2.b(C2172Uw2.B(), "everyone")) ? false : true;
                    long currentTimeMillis4 = System.currentTimeMillis();
                    long currentTimeMillis5 = z4 ? 0L : C2172Uw2.v <= 0 ? Long.MAX_VALUE : System.currentTimeMillis() - C2172Uw2.v;
                    boolean z5 = z4 || (AbstractC2628Zg2.a(C2172Uw2.P) ^ true);
                    if (z4 || (z5 && currentTimeMillis5 <= 4000)) {
                        q91.d = 0L;
                    } else if (q91.d == 0) {
                        q91.d = currentTimeMillis4;
                    }
                    if (!z4) {
                        String str2 = C2172Uw2.t;
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = "unknown";
                        }
                        if (!(C2172Uw2.n(C2172Uw2.B()).equals("boss") ? str2.equals("boss") : true)) {
                            z3 = false;
                            long j3 = q91.d;
                            long j4 = j3 != 0 ? currentTimeMillis4 - j3 : 0L;
                            if (!z4) {
                                if (z5 && currentTimeMillis5 <= 4000) {
                                    i = z3 ? 1 : 2;
                                } else if (j4 < 2000) {
                                    i = 3;
                                }
                                C = AbstractC8195vw.C(i);
                                if (C == 0) {
                                    while (true) {
                                        C3886ei c3886ei = q91.b;
                                        if (!c3886ei.isEmpty()) {
                                            byte[] bArr4 = (byte[]) c3886ei.o();
                                            q91.c -= bArr4.length;
                                            q91.a.l(bArr4);
                                        } else {
                                            q91.a.l(bArr3);
                                        }
                                    }
                                } else if (C == 1) {
                                    q91.b.clear();
                                    q91.c = 0;
                                } else if (C == 2) {
                                    C3886ei c3886ei2 = q91.b;
                                    c3886ei2.h(bArr3);
                                    q91.c += bArr3.length;
                                    while (q91.c > 160000 && (!c3886ei2.isEmpty())) {
                                        q91.c -= ((byte[]) c3886ei2.o()).length;
                                    }
                                }
                            }
                            i = 1;
                            C = AbstractC8195vw.C(i);
                            if (C == 0) {
                            }
                        }
                    }
                    z3 = true;
                    long j32 = q91.d;
                    if (j32 != 0) {
                    }
                    if (!z4) {
                    }
                    i = 1;
                    C = AbstractC8195vw.C(i);
                    if (C == 0) {
                    }
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                int intValue = ((Number) obj).intValue();
                if (this.P.c0.B instanceof C0918Iv) {
                    U41.o(this.P, new byte[intValue], true);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P.c.i(((Number) obj).floatValue(), true);
                return C0589Fq2.a;
            case 20:
                this.P.c.i(((Number) obj).floatValue(), false);
                return C0589Fq2.a;
            case 21:
                U41 u414 = this.P;
                u414.c.j(new QC("[error] ".concat((String) obj), true, false));
                WW0 ww0 = u414.c;
                ww0.getClass();
                long currentTimeMillis6 = System.currentTimeMillis();
                MayaForegroundService mayaForegroundService2 = ww0.a;
                int i4 = currentTimeMillis6 - mayaForegroundService2.x0 < 180000 ? 1 + mayaForegroundService2.w0 : 1;
                mayaForegroundService2.w0 = i4;
                mayaForegroundService2.x0 = currentTimeMillis6;
                File file2 = W5.a;
                AbstractC8195vw.u("MIC failed lap=", i4, " of 2");
                u414.Z(EnumC5732m41.R);
                return C0589Fq2.a;
            default:
                this.P.c.j(new QC("[info] ".concat((String) obj), true, false));
                return C0589Fq2.a;
        }
    }
}
