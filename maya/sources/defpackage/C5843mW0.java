package defpackage;

import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: mW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5843mW0 {
    public final /* synthetic */ MayaForegroundService a;

    public /* synthetic */ C5843mW0(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(2:3|(13:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|(3:18|(1:20)|(2:22|23)(1:25))(1:26))(2:28|29))(1:30))(2:37|(1:39)(2:40|(1:42)(1:43)))|31|(1:33)|34|(1:36)|12|13|(0)|16|(0)(0)))|46|6|7|(0)(0)|31|(0)|34|(0)|12|13|(0)|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x002b, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r7 = new defpackage.RK1(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(CS cs) {
        Q21 q21;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        Object rk1;
        C1134Kx c1134Kx;
        C5843mW0 c5843mW0;
        C3699dy c3699dy;
        if (cs instanceof Q21) {
            q21 = (Q21) cs;
            int i2 = q21.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q21.T = i2 - Integer.MIN_VALUE;
                obj = q21.R;
                enumC7579tT = EnumC7579tT.N;
                i = q21.T;
                if (i != 0) {
                    LX2.c(obj);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = this.a;
                    if (!mayaForegroundService.f2()) {
                        return null;
                    }
                    q21.Q = this;
                    q21.T = 1;
                    if (mayaForegroundService.R1(q21) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5843mW0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        rk1 = (C1134Kx) obj;
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        c1134Kx = (C1134Kx) rk1;
                        if (c1134Kx == null) {
                            return null;
                        }
                        if (!c1134Kx.a) {
                            c1134Kx = null;
                        }
                        if (c1134Kx != null) {
                            return c1134Kx.c;
                        }
                        return null;
                    }
                    c5843mW0 = q21.Q;
                    LX2.c(obj);
                }
                MayaForegroundService mayaForegroundService2 = c5843mW0.a;
                c3699dy = mayaForegroundService2.S;
                if (c3699dy == null) {
                    c3699dy = new C3699dy(mayaForegroundService2.getApplicationContext());
                    c5843mW0.a.S = c3699dy;
                }
                q21.Q = null;
                q21.T = 2;
                RV rv = AbstractC7349sY.a;
                obj = KX2.h(AbstractC5315kP0.a, new C3449cy(c3699dy, "front", null), q21);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                rk1 = (C1134Kx) obj;
                if (rk1 instanceof RK1) {
                }
                c1134Kx = (C1134Kx) rk1;
                if (c1134Kx == null) {
                }
            }
        }
        q21 = new Q21(this, cs);
        obj = q21.R;
        enumC7579tT = EnumC7579tT.N;
        i = q21.T;
        if (i != 0) {
        }
        MayaForegroundService mayaForegroundService22 = c5843mW0.a;
        c3699dy = mayaForegroundService22.S;
        if (c3699dy == null) {
        }
        q21.Q = null;
        q21.T = 2;
        RV rv2 = AbstractC7349sY.a;
        obj = KX2.h(AbstractC5315kP0.a, new C3449cy(c3699dy, "front", null), q21);
        if (obj == enumC7579tT) {
        }
        rk1 = (C1134Kx) obj;
        if (rk1 instanceof RK1) {
        }
        c1134Kx = (C1134Kx) rk1;
        if (c1134Kx == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (r0.I() == true) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() {
        boolean z;
        U41 u41;
        if (!this.a.t1) {
            U41 u412 = this.a.O;
            if (u412 != null) {
                z = true;
            }
            z = false;
            this.a.P3 = z ? 60000L : 15000L;
            this.a.O3 = System.currentTimeMillis();
            MayaForegroundService mayaForegroundService = this.a;
            KX2.d(mayaForegroundService.N, null, 0, new B11(null, mayaForegroundService, z), 3);
            return;
        }
        MayaForegroundService.o2("go_to_sleep refused — training '" + this.a.u1 + "' still running");
        String r2 = MayaForegroundService.r2("serviceTrainingAsleep", new C1727Qp1("name", this.a.u1));
        if (r2 == null || (u41 = this.a.O) == null) {
            return;
        }
        U41.V(u41, r2, false, false, 6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:18|19))(3:20|21|(1:23))|11|12|(1:14)(1:16)))|26|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        r5 = new defpackage.RK1(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable c(CS cs) {
        T21 t21;
        int i;
        if (cs instanceof T21) {
            t21 = (T21) cs;
            int i2 = t21.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t21.S = i2 - Integer.MIN_VALUE;
                Object obj = t21.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = t21.S;
                if (i != 0) {
                    LX2.c(obj);
                    IW1 d = IW1.g.d(this.a.getApplicationContext());
                    t21.S = 1;
                    obj = AbstractC7070rQ2.i(d.f, t21);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Serializable rk1 = ((V41) obj).h;
                return !(rk1 instanceof RK1) ? "" : rk1;
            }
        }
        t21 = new T21(this, cs);
        Object obj2 = t21.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = t21.S;
        if (i != 0) {
        }
        Serializable rk12 = ((V41) obj2).h;
        if (!(rk12 instanceof RK1)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(String str, String str2, CS cs) {
        C7219s11 c7219s11;
        int i;
        boolean containsKey;
        C5843mW0 c5843mW0;
        HS1 hs1;
        String str3;
        JT1 jt1;
        boolean optBoolean;
        String optString;
        if (cs instanceof C7219s11) {
            c7219s11 = (C7219s11) cs;
            int i2 = c7219s11.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7219s11.W = i2 - Integer.MIN_VALUE;
                Object obj = c7219s11.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7219s11.W;
                if (i != 0) {
                    LX2.c(obj);
                    JS1 js1 = JS1.a;
                    HS1 hs12 = JS1.f;
                    if (hs12 == null || SystemClock.elapsedRealtime() - hs12.d > 600000) {
                        return new C5081jT1("Abhi koi selfie li nahi gayi — pehle take_selfie (bina confirmed) se selfie lo. Kuch bheja NAHI.", "nothing_to_do", false);
                    }
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (AbstractC2396Xa2.p(obj2)) {
                        obj2 = hs12.b;
                    }
                    if (AbstractC2396Xa2.p(obj2)) {
                        return new C5081jT1("Kisko bhejni hai, bataya nahi — user se naam poochho, phir send_to ke saath call karo. Kuch bheja NAHI.", "needs_input", false);
                    }
                    JT1 jt12 = JT1.a;
                    String g = AbstractC1815Rl1.g("CONFIRM_REQUIRED: pehle user se poochho — '", obj2, " ko ye selfie bhejun?' — aur unke saaf 'haan' ke BAAD hi dobara confirmed=true ke saath call karo. Kuch bheja NAHI.");
                    String str4 = hs12.a;
                    long currentTimeMillis = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = JT1.b;
                    synchronized (linkedHashMap) {
                        JT1.d(currentTimeMillis);
                        containsKey = linkedHashMap.containsKey(JT1.c(obj2, str4));
                    }
                    if (!containsKey) {
                        JT1.e(jt12, obj2, hs12.a);
                        return new C5081jT1(g, "needs_input", false);
                    }
                    if (JT1.a(obj2, hs12.a)) {
                        return new C5081jT1("User ne abhi 'haan' nahi bola — poochho aur unke jawab ka intezaar karo; 'haan' ke baad dobara call karna. Kuch bheja NAHI.", "needs_input", false);
                    }
                    if (!JT1.b(obj2, hs12.a)) {
                        JT1.e(jt12, obj2, hs12.a);
                        return new C5081jT1(g, "needs_input", false);
                    }
                    C0157Bm2 c0157Bm2 = this.a.l4;
                    if (c0157Bm2 == null) {
                        return new C5081jT1("Session band hai — selfie bheji NAHI gayi.", "error", false);
                    }
                    File file = W5.a;
                    W5.c("SELFIE send confirmed to=".concat(AbstractC1564Pa2.p0(24, obj2)));
                    JSONObject put = new JSONObject().put("name", obj2).put("path", hs12.a).put("type", "image");
                    String obj3 = AbstractC1564Pa2.s0(str2).toString();
                    if (AbstractC2396Xa2.p(obj3)) {
                        obj3 = hs12.c;
                    }
                    JSONObject put2 = put.put("caption", obj3);
                    c7219s11.Q = this;
                    c7219s11.R = hs12;
                    c7219s11.S = obj2;
                    c7219s11.T = jt12;
                    c7219s11.W = 1;
                    List list = C0157Bm2.n;
                    Object e = c0157Bm2.e("whatsapp_send_file", put2, false, c7219s11);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5843mW0 = this;
                    hs1 = hs12;
                    obj = e;
                    str3 = obj2;
                    jt1 = jt12;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jt1 = c7219s11.T;
                    str3 = c7219s11.S;
                    hs1 = c7219s11.R;
                    c5843mW0 = c7219s11.Q;
                    LX2.c(obj);
                }
                JSONObject jSONObject = (JSONObject) obj;
                optBoolean = jSONObject.optBoolean("success");
                if (!optBoolean) {
                    JT1.e(jt1, str3, hs1.a);
                }
                String optString2 = jSONObject.optString("message");
                optString = jSONObject.optString("_reason");
                if (AbstractC2396Xa2.p(optString)) {
                    optString = null;
                }
                c5843mW0.getClass();
                return new C5081jT1(optString2, optString, optBoolean);
            }
        }
        c7219s11 = new C7219s11(this, cs);
        Object obj4 = c7219s11.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7219s11.W;
        if (i != 0) {
        }
        JSONObject jSONObject2 = (JSONObject) obj4;
        optBoolean = jSONObject2.optBoolean("success");
        if (!optBoolean) {
        }
        String optString22 = jSONObject2.optString("message");
        optString = jSONObject2.optString("_reason");
        if (AbstractC2396Xa2.p(optString)) {
        }
        c5843mW0.getClass();
        return new C5081jT1(optString22, optString, optBoolean);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0158, code lost:
    
        if (r3 == null) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(String str, String str2, CS cs) {
        C7469t11 c7469t11;
        EnumC7579tT enumC7579tT;
        int i;
        long elapsedRealtime;
        String str3;
        C5843mW0 c5843mW0;
        JS1 js1;
        String str4;
        boolean z;
        String r2;
        if (cs instanceof C7469t11) {
            c7469t11 = (C7469t11) cs;
            int i2 = c7469t11.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7469t11.X = i2 - Integer.MIN_VALUE;
                Object obj = c7469t11.V;
                enumC7579tT = EnumC7579tT.N;
                i = c7469t11.X;
                if (i != 0) {
                    LX2.c(obj);
                    JS1 js12 = JS1.a;
                    if (JS1.c) {
                        C1310Mp0 c1310Mp0 = MainActivity.k0;
                        if (MainActivity.l0) {
                            return new C5081jT1("Selfie coach pehle se chal raha hai — DOBARA mat kholo, kuch mat bolo; system batayega jab selfie le li.", null, true);
                        }
                    }
                    M92 m92 = JS1.b;
                    GS1 gs1 = new GS1(AbstractC1564Pa2.s0(str).toString(), AbstractC1564Pa2.s0(str2).toString(), SystemClock.elapsedRealtime());
                    m92.getClass();
                    m92.j(null, gs1);
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0) {
                        M92 m922 = MainActivity.m0;
                        m922.getClass();
                        m922.j(null, "selfie_coach");
                    } else {
                        MayaForegroundService mayaForegroundService = this.a;
                        try {
                            Intent intent = new Intent(mayaForegroundService, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", "selfie_coach");
                            mayaForegroundService.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                    str3 = str2;
                    c5843mW0 = this;
                    js1 = js12;
                    str4 = str;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c7469t11.U;
                    js1 = c7469t11.T;
                    String str5 = c7469t11.S;
                    String str6 = c7469t11.R;
                    C5843mW0 c5843mW02 = c7469t11.Q;
                    LX2.c(obj);
                    str3 = str5;
                    str4 = str6;
                    c5843mW0 = c5843mW02;
                }
                do {
                    js1.getClass();
                    if (JS1.c) {
                        C1310Mp0 c1310Mp03 = MainActivity.k0;
                        if (MainActivity.l0) {
                            if (JS1.c) {
                                C1310Mp0 c1310Mp04 = MainActivity.k0;
                                if (MainActivity.l0) {
                                    z = true;
                                    MayaForegroundService mayaForegroundService2 = c5843mW0.a;
                                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                    boolean f2 = mayaForegroundService2.f2();
                                    File file = W5.a;
                                    boolean z2 = !AbstractC2396Xa2.p(str4);
                                    StringBuilder sb = new StringBuilder("SELFIE open shown=");
                                    sb.append(z);
                                    sb.append(" camera=");
                                    sb.append(f2);
                                    sb.append(" sendTo=");
                                    AbstractC8452wx2.k(sb, z2);
                                    if (!z) {
                                        JS1.b.i(null);
                                        return new C5081jT1("Selfie screen nahi khul payi — user ko bolo Maya app khole aur phir 'selfie lo' bole. Selfie NAHI li.", "blocked_by_os", false);
                                    }
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    InterfaceC1974Sz0 interfaceC1974Sz0 = c5843mW0.a.m4;
                                    if (interfaceC1974Sz0 != null) {
                                        interfaceC1974Sz0.g(null);
                                    }
                                    MayaForegroundService mayaForegroundService3 = c5843mW0.a;
                                    C5843mW0 c5843mW03 = c5843mW0;
                                    mayaForegroundService3.m4 = KX2.d(mayaForegroundService3.N, null, 0, new C7719u11(mayaForegroundService3, elapsedRealtime2, str4, str3, null), 3);
                                    MayaForegroundService mayaForegroundService4 = c5843mW03.a;
                                    String str7 = "";
                                    if (!f2) {
                                        mayaForegroundService4.getClass();
                                        r2 = MayaForegroundService.r2("serviceFaceEnrolNoCamera", new C1727Qp1[0]);
                                    }
                                    r2 = "";
                                    C1727Qp1 c1727Qp1 = new C1727Qp1("camera", r2);
                                    if (!AbstractC2396Xa2.p(str4)) {
                                        MayaForegroundService mayaForegroundService5 = c5843mW03.a;
                                        C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", AbstractC1564Pa2.s0(str4).toString())};
                                        mayaForegroundService5.getClass();
                                        String r22 = MayaForegroundService.r2("serviceSelfieSendLater", c1727Qp1Arr);
                                        if (r22 != null) {
                                            str7 = r22;
                                        }
                                    }
                                    C1727Qp1[] c1727Qp1Arr2 = {c1727Qp1, new C1727Qp1("send", str7)};
                                    mayaForegroundService4.getClass();
                                    String r23 = MayaForegroundService.r2("serviceSelfieOpened", c1727Qp1Arr2);
                                    if (r23 == null) {
                                        r23 = "Selfie coach screen khul gayi: screen user ko guide karegi aur sahi pose pe khud click karegi. Ek chhoti line bolo, bas. 'Selfie le li' tab tak mat bolna jab tak system na bole.";
                                    }
                                    return new C5081jT1(r23, null, true);
                                }
                            }
                            z = false;
                            MayaForegroundService mayaForegroundService22 = c5843mW0.a;
                            C3160bo0 c3160bo02 = MayaForegroundService.p5;
                            boolean f22 = mayaForegroundService22.f2();
                            File file2 = W5.a;
                            boolean z22 = !AbstractC2396Xa2.p(str4);
                            StringBuilder sb2 = new StringBuilder("SELFIE open shown=");
                            sb2.append(z);
                            sb2.append(" camera=");
                            sb2.append(f22);
                            sb2.append(" sendTo=");
                            AbstractC8452wx2.k(sb2, z22);
                            if (!z) {
                            }
                        }
                    }
                    if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        c7469t11.Q = c5843mW0;
                        c7469t11.R = str4;
                        c7469t11.S = str3;
                        c7469t11.T = js1;
                        c7469t11.U = elapsedRealtime;
                        c7469t11.X = 1;
                    } else {
                        if (JS1.c) {
                        }
                        z = false;
                        MayaForegroundService mayaForegroundService222 = c5843mW0.a;
                        C3160bo0 c3160bo022 = MayaForegroundService.p5;
                        boolean f222 = mayaForegroundService222.f2();
                        File file22 = W5.a;
                        boolean z222 = !AbstractC2396Xa2.p(str4);
                        StringBuilder sb22 = new StringBuilder("SELFIE open shown=");
                        sb22.append(z);
                        sb22.append(" camera=");
                        sb22.append(f222);
                        sb22.append(" sendTo=");
                        AbstractC8452wx2.k(sb22, z222);
                        if (!z) {
                        }
                    }
                } while (AbstractC4040fJ2.d(100L, c7469t11) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c7469t11 = new C7469t11(this, cs);
        Object obj2 = c7469t11.V;
        enumC7579tT = EnumC7579tT.N;
        i = c7469t11.X;
        if (i != 0) {
        }
        do {
            js1.getClass();
            if (JS1.c) {
            }
            if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
            }
        } while (AbstractC4040fJ2.d(100L, c7469t11) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(String str, boolean z, boolean z2, CS cs) {
        YW0 yw0;
        int i;
        C5843mW0 c5843mW0;
        String s;
        C5843mW0 c5843mW02;
        PB2 pb2;
        String g;
        if (cs instanceof YW0) {
            yw0 = (YW0) cs;
            int i2 = yw0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yw0.V = i2 - Integer.MIN_VALUE;
                Object obj = yw0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yw0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    if (C6909qm2.c("serviceChatDelegation", new C1727Qp1[0]) == null) {
                        return "Chat handling abhi shuru nahi ho sakti - iske instructions is phone pe nahi aaye. Boss ko sach batao, thodi der baad try karna.";
                    }
                    this.a.j1 = new C4090fW0(str, z, z2);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService.v6 = str;
                    this.a.k1.clear();
                    MayaForegroundService mayaForegroundService = this.a;
                    F82 f82 = mayaForegroundService.l1;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    mayaForegroundService.l1 = KX2.d(mayaForegroundService.N, null, 0, new F11(mayaForegroundService, null), 3);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                    C1310Mp0.r(this.a.getApplicationContext());
                    List D = C1310Mp0.D(10, str);
                    if (!D.isEmpty()) {
                        s = C1310Mp0.s(D);
                        c5843mW02 = this;
                        String str2 = z ? " (Business)" : "";
                        String str3 = z ? ", business=true" : "";
                        MayaForegroundService mayaForegroundService2 = c5843mW02.a;
                        C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", str), new C1727Qp1("appTag", str2), new C1727Qp1("recent", s), new C1727Qp1("bizArg", str3)};
                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                        mayaForegroundService2.getClass();
                        String r2 = MayaForegroundService.r2("serviceChatDelegation", c1727Qp1Arr);
                        return r2 == null ? "" : r2;
                    }
                    ((C9014zC2) this.a.p1.getValue()).b = z;
                    C9014zC2 c9014zC2 = (C9014zC2) this.a.p1.getValue();
                    yw0.Q = this;
                    yw0.R = str;
                    yw0.S = z;
                    yw0.V = 1;
                    obj = c9014zC2.H(str, yw0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5843mW0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = yw0.S;
                    str = yw0.R;
                    c5843mW0 = yw0.Q;
                    LX2.c(obj);
                }
                pb2 = (PB2) obj;
                if (!(pb2 instanceof OB2)) {
                    g = ((OB2) pb2).a;
                } else {
                    if (!(pb2 instanceof NB2)) {
                        throw new RuntimeException();
                    }
                    g = AbstractC1815Rl1.g("(Purani baat nahi padh payi: ", ((NB2) pb2).a, ")");
                }
                String str4 = g;
                c5843mW02 = c5843mW0;
                s = str4;
                if (z) {
                }
                if (z) {
                }
                MayaForegroundService mayaForegroundService22 = c5843mW02.a;
                C1727Qp1[] c1727Qp1Arr2 = {new C1727Qp1("name", str), new C1727Qp1("appTag", str2), new C1727Qp1("recent", s), new C1727Qp1("bizArg", str3)};
                C3160bo0 c3160bo022 = MayaForegroundService.p5;
                mayaForegroundService22.getClass();
                String r22 = MayaForegroundService.r2("serviceChatDelegation", c1727Qp1Arr2);
                if (r22 == null) {
                }
            }
        }
        yw0 = new YW0(this, cs);
        Object obj2 = yw0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yw0.V;
        if (i != 0) {
        }
        pb2 = (PB2) obj2;
        if (!(pb2 instanceof OB2)) {
        }
        String str42 = g;
        c5843mW02 = c5843mW0;
        s = str42;
        if (z) {
        }
        if (z) {
        }
        MayaForegroundService mayaForegroundService222 = c5843mW02.a;
        C1727Qp1[] c1727Qp1Arr22 = {new C1727Qp1("name", str), new C1727Qp1("appTag", str2), new C1727Qp1("recent", s), new C1727Qp1("bizArg", str3)};
        C3160bo0 c3160bo0222 = MayaForegroundService.p5;
        mayaForegroundService222.getClass();
        String r222 = MayaForegroundService.r2("serviceChatDelegation", c1727Qp1Arr22);
        if (r222 == null) {
        }
    }

    public C0469Em2 g(C6823qR0 c6823qR0, boolean z) {
        C4796iK1 c4796iK1;
        C5166jo2 c5166jo2;
        OP1 op1;
        C6323oR0 c6323oR0 = this.a.M1;
        if (c6323oR0 == null) {
            return new C0469Em2("Abhi session ready nahi hai — ek sec baad try karo.");
        }
        if (c6323oR0.j()) {
            return new C0469Em2(AbstractC5894mj.s("Marketing ka ek kaam pehle se chal raha hai — dobara start nahi kiya. ", C7822uR0.i.k(this.a.getApplicationContext()).e()), "nothing_to_do");
        }
        if ((!AbstractC3637di0.a(c6823qR0.a)) && (((c4796iK1 = this.a.E1) != null && c4796iK1.e()) || (((c5166jo2 = this.a.H1) != null && c5166jo2.f()) || ((op1 = this.a.F1) != null && op1.e())))) {
            return new C0469Em2("Abhi ek lamba kaam (research/analysis/script) chal raha hai — wo khatam ho jaaye phir ye chalati hoon.", "nothing_to_do");
        }
        if (!c6323oR0.b.l()) {
            return new C0469Em2("Iske liye sub-agent brain chahiye — Settings me Gemini key ya custom provider check karo.", "needs_permission");
        }
        this.a.N1 = z;
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = new T5(1, 48, "Marketing: ".concat(AbstractC1564Pa2.p0(44, c6823qR0.a())), "Shuru kar rahi hoon…", H30.N);
        m92.getClass();
        m92.j(null, t5);
        synchronized (c6323oR0) {
            try {
                if (!c6323oR0.j()) {
                    if (c6323oR0.b.l()) {
                        NL a = AbstractC6717q03.a();
                        c6323oR0.m = a;
                        c6323oR0.n.set(AbstractC3637di0.a(c6823qR0.a) ? EnumC2817aR0.N : EnumC2817aR0.P);
                        c6323oR0.k = KX2.d(c6323oR0.a, null, 0, new C6073nR0(c6323oR0, c6823qR0, a, null), 3);
                        return null;
                    }
                }
                m92.i(null);
                return new C0469Em2("Kaam shuru nahi ho paaya — ek baar phir try karo.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(String str, CS cs) {
        U21 u21;
        int i;
        C5843mW0 c5843mW0;
        U41 u41;
        C0589Fq2 c0589Fq2;
        if (cs instanceof U21) {
            u21 = (U21) cs;
            int i2 = u21.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u21.U = i2 - Integer.MIN_VALUE;
                Object obj = u21.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = u21.U;
                if (i != 0) {
                    LX2.c(obj);
                    u21.Q = this;
                    u21.R = str;
                    u21.U = 1;
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    if (this.a.w1(6000L, u21) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5843mW0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = u21.R;
                    c5843mW0 = u21.Q;
                    LX2.c(obj);
                }
                u41 = c5843mW0.a.O;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (u41 == null) {
                    U41.V(u41, str, false, false, 6);
                    c0589Fq2 = c0589Fq22;
                } else {
                    c0589Fq2 = null;
                }
                if (c0589Fq2 == null) {
                    return c0589Fq22;
                }
                throw new IllegalStateException("session gone");
            }
        }
        u21 = new U21(this, cs);
        Object obj2 = u21.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = u21.U;
        if (i != 0) {
        }
        u41 = c5843mW0.a.O;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        if (u41 == null) {
        }
        if (c0589Fq2 == null) {
        }
    }
}
