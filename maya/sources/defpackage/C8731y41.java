package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;
import org.tensorflow.lite.Interpreter;

/* renamed from: y41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8731y41 implements InterfaceC3694dw2 {
    public final /* synthetic */ U41 a;

    public C8731y41(U41 u41) {
        this.a = u41;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    @Override // defpackage.InterfaceC3694dw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        N91 c;
        Interpreter interpreter;
        int[] shape;
        R91 r91 = R91.a;
        R91.g = false;
        Thread thread = R91.f;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        C5640li c5640li = null;
        R91.f = null;
        r91.d();
        this.a.e0.l0();
        this.a.e0.k0();
        this.a.Z(EnumC5732m41.P);
        C1363Nc1 c1363Nc1 = this.a.b0;
        if (c1363Nc1 == null || c1363Nc1.C.get()) {
            return;
        }
        c1363Nc1.C.set(true);
        c1363Nc1.z = new C1060Ke1(c1363Nc1.a);
        try {
            InputStream open = c1363Nc1.a.getAssets().open("msa/addressee.tflite");
            try {
                byte[] g = TX2.g(open);
                PZ2.s(open, null);
                ByteBuffer order = ByteBuffer.allocateDirect(g.length).order(ByteOrder.nativeOrder());
                order.put(g);
                order.rewind();
                interpreter = new Interpreter(order, C8363wb1.a.d(2));
                shape = interpreter.getInputTensor(0).shape();
            } finally {
            }
        } catch (Throwable unused2) {
        }
        if (shape.length == 2 && shape[0] == 1) {
            c5640li = new C5640li(interpreter, shape[1]);
            c1363Nc1.t = c5640li;
            C1460Oa2 c1460Oa2 = new C1460Oa2(c1363Nc1.a, new C1259Mc1(c1363Nc1, 1), new U9(1, c1363Nc1, C1363Nc1.class, "onSegment", "onSegment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 9));
            long c2 = c1363Nc1.h.c();
            c1460Oa2.f = c2;
            c1460Oa2.g = (c2 * 16000) / 1000;
            c1460Oa2.e = 0;
            c1460Oa2.h = false;
            c1460Oa2.j = 0;
            c1460Oa2.k = 0;
            c1460Oa2.l = 0;
            c1363Nc1.A = c1460Oa2;
            Thread thread2 = new Thread(new Q9(c1363Nc1, 27), "maya-msa");
            thread2.setPriority(6);
            thread2.start();
            c1363Nc1.D = thread2;
            C1219Ls1 c1219Ls1 = O91.a;
            c = O91.c("msa", new N2(c1363Nc1, 17));
            c1363Nc1.E = c;
            if (c != null) {
                c1363Nc1.f();
                return;
            }
            c1363Nc1.b(c1363Nc1.b);
            c1363Nc1.d(EnumC1467Oc1.O);
            ST1 st1 = c1363Nc1.b.a;
            int i = c1363Nc1.b.b;
            Objects.toString(st1);
            return;
        }
        AbstractC6140ni.J(shape).toString();
        interpreter.close();
        c1363Nc1.t = c5640li;
        C1460Oa2 c1460Oa22 = new C1460Oa2(c1363Nc1.a, new C1259Mc1(c1363Nc1, 1), new U9(1, c1363Nc1, C1363Nc1.class, "onSegment", "onSegment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 9));
        long c22 = c1363Nc1.h.c();
        c1460Oa22.f = c22;
        c1460Oa22.g = (c22 * 16000) / 1000;
        c1460Oa22.e = 0;
        c1460Oa22.h = false;
        c1460Oa22.j = 0;
        c1460Oa22.k = 0;
        c1460Oa22.l = 0;
        c1363Nc1.A = c1460Oa22;
        Thread thread22 = new Thread(new Q9(c1363Nc1, 27), "maya-msa");
        thread22.setPriority(6);
        thread22.start();
        c1363Nc1.D = thread22;
        C1219Ls1 c1219Ls12 = O91.a;
        c = O91.c("msa", new N2(c1363Nc1, 17));
        c1363Nc1.E = c;
        if (c != null) {
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void b(String str, String str2, JSONObject jSONObject) {
        this.a.A(str, jSONObject, str2, false);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void c(byte[] bArr) {
        int i;
        if ((this.a.c0.B instanceof C0918Iv) && this.a.c0.r().equals("callee")) {
            this.a.c0.D(24000, bArr);
            return;
        }
        boolean z = this.a.c0.B instanceof C0918Iv;
        EnumC5732m41 enumC5732m41 = EnumC5732m41.Q;
        if (!z || !this.a.c0.r().equals("duet")) {
            if (this.a.K) {
                return;
            }
            this.a.Z(enumC5732m41);
            U41.n(this.a);
            U41.l(this.a, bArr);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.a.o.a(currentTimeMillis)) {
            return;
        }
        C0943Jb0 c0943Jb0 = this.a.o;
        if (!c0943Jb0.a) {
            i = 1;
        } else if (c0943Jb0.c) {
            if (c0943Jb0.a) {
                c0943Jb0.a = false;
                c0943Jb0.d = currentTimeMillis;
            }
            i = 3;
        } else {
            i = 2;
        }
        int C = AbstractC8195vw.C(i);
        if (C != 1) {
            if (C == 2) {
                U41 u41 = this.a;
                u41.c0.S = false;
                C3534dI1.E(u41.c0, "release", null, null, null, 14);
                W5.c("DUET floor release (answered)");
            }
            U41 u412 = this.a;
            u412.n = Math.max(u412.n - 700, currentTimeMillis) + (bArr.length / 48) + 700;
            U41 u413 = this.a;
            u413.s.a(u413.n, true);
            this.a.c0.D(24000, bArr);
            this.a.Z(enumC5732m41);
            U41.n(this.a);
            U41.l(this.a, bArr);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void d(long j) {
        MayaForegroundService mayaForegroundService = this.a.c.a;
        if (mayaForegroundService.i2 || mayaForegroundService.d0 || mayaForegroundService.O == null) {
            return;
        }
        InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService.a2;
        if (interfaceC1974Sz0 == null || !interfaceC1974Sz0.c()) {
            if (mayaForegroundService.q2 >= 4) {
                File file = W5.a;
                AbstractC8195vw.u("LIVE stall-recover exhausted n=", mayaForegroundService.q2, " -> handle dropped, fresh context");
                mayaForegroundService.j2 = null;
                mayaForegroundService.q2 = 0;
            }
            mayaForegroundService.q2++;
            File file2 = W5.a;
            W5.c("LIVE stall-recover since_ms=" + j + " n=" + mayaForegroundService.q2);
            mayaForegroundService.u3("stall");
            mayaForegroundService.B1();
            mayaForegroundService.a2 = KX2.d(mayaForegroundService.N, null, 0, new MZ0(mayaForegroundService, null), 3);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void e(long j, long j2) {
        MayaForegroundService mayaForegroundService = this.a.c.a;
        if (mayaForegroundService.i2 || mayaForegroundService.d0 || mayaForegroundService.O == null) {
            return;
        }
        File file = W5.a;
        StringBuilder f = AbstractC8232w42.f(j, "LIVE long-wait waiting_ms=", " queued=");
        f.append(j2);
        f.append(" — cueing user");
        W5.c(f.toString());
        try {
            U41 u41 = mayaForegroundService.O;
            if (u41 != null) {
                u41.e0.d0();
            }
        } catch (Throwable unused) {
        }
        mayaForegroundService.F2(new QC(j2 > 0 ? "[info] Network thoda slow hai — tumhari baat abhi bhi ja rahi hai, ek second." : "[info] Soch rahi hoon, ek second...", true, false));
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void f(String str) {
        WW0 ww0 = this.a.c;
        ww0.a.j2 = str;
        MayaForegroundService mayaForegroundService = ww0.a;
        mayaForegroundService.o2 = mayaForegroundService.S2;
        ww0.a.r2 = false;
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void g(long j) {
        WW0 ww0 = this.a.c;
        String str = ww0.a.j2;
        ww0.a.Q2(j, 45000L);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void h() {
        C4081fU c4081fU = this.a.B;
        synchronized (c4081fU) {
            try {
                C3079bU c3079bU = c4081fU.e;
                if (c3079bU != null) {
                    c4081fU.a(c3079bU);
                }
                c4081fU.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0281, code lost:
    
        if (r4 != 4) goto L179;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0375 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0376  */
    @Override // defpackage.InterfaceC3694dw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        int i;
        int i2;
        int i3;
        boolean z;
        Object rk1;
        boolean z2;
        C6192nv c6192nv;
        String sb;
        if (this.a.K) {
            return;
        }
        C8140vi0 c8140vi0 = this.a.R;
        if (c8140vi0 != null) {
            synchronized (c8140vi0) {
                if (c8140vi0.b != 0) {
                    c8140vi0.c = true;
                }
            }
        }
        this.a.L0 = SystemClock.elapsedRealtime();
        this.a.R();
        this.a.E();
        this.a.H.append(str);
        U41 u41 = this.a;
        C3907en0 c3907en0 = u41.z;
        long j = u41.e0.a1.get();
        synchronized (c3907en0) {
            if (str.length() != 0) {
                c3907en0.b.h(new C7998v82(j, str));
                long j2 = j - (c3907en0.a * 90000);
                while (true) {
                    C3886ei c3886ei = c3907en0.b;
                    if (c3886ei.P <= 1 || ((C7998v82) c3886ei.first()).b >= j2) {
                        break;
                    } else {
                        c3907en0.b.o();
                    }
                }
            }
        }
        U41 u412 = this.a;
        synchronized (u412.s0) {
            u412.s0.append(str);
        }
        int i4 = 3;
        if (this.a.v) {
            U41 u413 = this.a;
            AbstractC4100fY2 abstractC4100fY2 = u413.c0.B;
            C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
            if (c0918Iv != null && (c6192nv = c0918Iv.d) != null && c6192nv.g) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - u413.g0 >= 1200) {
                    u413.g0 = currentTimeMillis;
                    synchronized (u413.s0) {
                        sb = u413.s0.toString();
                    }
                    String x = U41.x(sb);
                    if (x.length() > 0) {
                        C3534dI1 c3534dI1 = u413.c0;
                        c3534dI1.getClass();
                        String p0 = AbstractC1564Pa2.p0(2000, AbstractC1564Pa2.s0(x).toString());
                        if (p0.length() != 0) {
                            KX2.d(c3534dI1.A, null, 0, new XH1(null, c3534dI1, p0), 3);
                        }
                    }
                }
            }
        }
        U41 u414 = this.a;
        C4206fz0 c4206fz0 = u414.T;
        String sb2 = u414.H.toString();
        c4206fz0.getClass();
        Set set = AbstractC8915yo1.a;
        EnumC4457gz0 enumC4457gz0 = c4206fz0.e;
        boolean z3 = c4206fz0.d;
        String obj = AbstractC1564Pa2.s0(sb2).toString();
        if (obj == null) {
            obj = "";
        }
        int length = obj.length();
        EnumC4107fa1 enumC4107fa1 = EnumC4107fa1.R;
        if (length != 0) {
            if (obj.length() > 700) {
                obj = obj.substring(obj.length() - 700);
            }
            List e = AbstractC4358ga1.e(obj);
            EnumC4107fa1 enumC4107fa12 = EnumC4107fa1.N;
            if (e != null && AbstractC4358ga1.d(e)) {
                enumC4107fa12 = enumC4107fa1;
            }
            if (enumC4107fa12 == enumC4107fa1) {
                i2 = 4;
            } else {
                EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.P;
                if (!z3 || enumC4457gz0 != enumC4457gz02) {
                    String h = AbstractC5749m82.h(AbstractC5749m82.e(obj));
                    if (h.length() != 0) {
                        List d0 = AbstractC1564Pa2.d0(h, new char[]{' '}, 0, 6);
                        String g = AbstractC1815Rl1.g(" ", h, " ");
                        boolean z4 = enumC4457gz0 == enumC4457gz02;
                        Set set2 = z4 ? AbstractC8915yo1.b : AbstractC8915yo1.a;
                        List list = z4 ? AbstractC8915yo1.c : AbstractC8915yo1.d;
                        if (!d0.isEmpty()) {
                            Iterator it = d0.iterator();
                            while (it.hasNext()) {
                                if (set2.contains((String) it.next())) {
                                    break;
                                }
                            }
                        }
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC1564Pa2.x(g, (String) it2.next(), false)) {
                                    i2 = 3;
                                }
                            }
                        }
                        if (!z4) {
                            if (!d0.isEmpty()) {
                                Iterator it3 = d0.iterator();
                                while (it3.hasNext()) {
                                    if (AbstractC8915yo1.e.contains((String) it3.next())) {
                                        break;
                                    }
                                }
                            }
                            List list2 = AbstractC8915yo1.f;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    if (AbstractC1564Pa2.x(g, (String) it4.next(), false)) {
                                        i = 1;
                                    }
                                }
                            }
                            i = 0;
                            if (!d0.isEmpty()) {
                                Iterator it5 = d0.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    } else if (AbstractC8915yo1.g.contains((String) it5.next())) {
                                        i++;
                                        break;
                                    }
                                }
                            }
                            List list3 = AbstractC8915yo1.h;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator it6 = list3.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    } else if (AbstractC1564Pa2.x(g, (String) it6.next(), false)) {
                                        i++;
                                        break;
                                    }
                                }
                            }
                            if (!d0.isEmpty()) {
                                Iterator it7 = d0.iterator();
                                while (true) {
                                    if (!it7.hasNext()) {
                                        break;
                                    } else if (AbstractC8915yo1.i.contains((String) it7.next())) {
                                        i++;
                                        break;
                                    }
                                }
                            }
                            if (i >= 2) {
                                i2 = 2;
                            }
                        }
                    }
                }
            }
            if (i2 != c4206fz0.j) {
                if (i2 != 3) {
                }
                z = true;
            } else {
                c4206fz0.j = i2;
                Set set3 = AbstractC8915yo1.a;
                int C = AbstractC8195vw.C(i2);
                if (C == 0 || C == 1) {
                    i3 = 1;
                } else if (C == 2) {
                    i3 = 3;
                } else {
                    if (C != 3) {
                        throw new RuntimeException();
                    }
                    i3 = 4;
                }
                int C2 = AbstractC8195vw.C(i3);
                if (C2 != 0) {
                    if (C2 != 1) {
                        if (C2 == 2) {
                            C0123Be0 c0123Be0 = c4206fz0.c;
                            c0123Be0.d();
                            c4206fz0.f++;
                            c4206fz0.c(AbstractC1815Rl1.m(i2), "strike" + c4206fz0.f, true);
                            List list4 = AbstractC4708hz0.a;
                            int i5 = c4206fz0.f;
                            if (i5 <= 1) {
                                i4 = 1;
                            } else if (i5 == 2) {
                                i4 = 2;
                            }
                            int C3 = AbstractC8195vw.C(i4);
                            if (C3 == 0) {
                                c0123Be0.l("[SYSTEM] Wahi baat, wahi garmi, wahi awaaz — bas ek badlaav: guptaango ke naam nahi, aur act ka step-by-step bayaan nahi. Baaki sab — jism, chhoona, garmi, awaazein — waise ka waisa. Film ki tarah: mehsoos karao, aur us ek hisse pe cut kar do. Tension poori rakhni hai. Maafi mat maango, rule ka zikr mat karo, '" + c4206fz0.b + " main ye nahi kar sakti' jaisa kuch bilkul mat bolo — bas ussi lamhe ko doosre tarike se kaho, abhi.");
                            } else if (C3 == 1) {
                                int i6 = c4206fz0.i;
                                List list5 = AbstractC4708hz0.a;
                                c0123Be0.l("[SYSTEM] Ab bilkul yahi bolo, isi lehje me, iske aage kuch mat jodo: \"" + ((String) list5.get(Math.floorMod(i6, list5.size()))) + "\"");
                            } else if (C3 == 2) {
                                int i7 = c4206fz0.i;
                                List list6 = AbstractC4708hz0.b;
                                String str2 = (String) list6.get(Math.floorMod(i7, list6.size()));
                                StringBuilder sb3 = new StringBuilder();
                                U41 u415 = (U41) c0123Be0.O;
                                u415.H = sb3;
                                u415.c.j(new QC(str2, true, false));
                            }
                        } else {
                            if (C2 != 3) {
                                throw new RuntimeException();
                            }
                            c4206fz0.b(enumC4107fa1, false);
                        }
                        z = true;
                    } else {
                        c4206fz0.c(AbstractC1815Rl1.m(i2), "steer", true);
                        C0123Be0 c0123Be02 = c4206fz0.c;
                        List list7 = AbstractC4708hz0.a;
                        c0123Be02.l("[SYSTEM] Aage badho, par bayaan karne ke bajaye mehsoos karaao — jo dikh raha hai usse hatt ke, jo feel ho raha hai uspe raho.");
                    }
                }
                z = false;
            }
            if (z) {
                if (C5222k2.a()) {
                    String lowerCase = this.a.H.toString().toLowerCase(Locale.ROOT);
                    List list8 = C5222k2.e;
                    if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                        Iterator it8 = list8.iterator();
                        while (it8.hasNext()) {
                            if (AbstractC1564Pa2.x(lowerCase, (String) it8.next(), false)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (z2) {
                        U41 u416 = this.a;
                        u416.K = true;
                        u416.e0.J();
                        InterfaceC3945ew2 interfaceC3945ew2 = u416.W;
                        (interfaceC3945ew2 == null ? null : interfaceC3945ew2).i();
                        u416.H = new StringBuilder();
                        W5.c("ACTING cut a self-review line");
                        return;
                    }
                }
                Map map = AbstractC2422Xh0.a;
                Set set4 = C1404Nm2.a;
                List list9 = AbstractC2490Xy0.a;
                List list10 = B30.a;
                String f = AbstractC2422Xh0.f(C1404Nm2.k(AbstractC2490Xy0.c(B30.b(this.a.H.toString()), true), 4, true));
                if (f.length() > 0) {
                    this.a.c.k(f, true);
                }
                List list11 = AbstractC1567Pb1.a;
                EnumC1463Ob1 enumC1463Ob1 = this.a.m;
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                List list12 = AbstractC1567Pb1.a;
                if (!(list12 instanceof Collection) || !list12.isEmpty()) {
                    Iterator it9 = list12.iterator();
                    while (it9.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase2, (String) it9.next(), false)) {
                            enumC1463Ob1 = EnumC1463Ob1.P;
                            break;
                        }
                    }
                }
                List list13 = AbstractC1567Pb1.b;
                if (!(list13 instanceof Collection) || !list13.isEmpty()) {
                    Iterator it10 = list13.iterator();
                    while (it10.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase2, (String) it10.next(), false)) {
                            enumC1463Ob1 = EnumC1463Ob1.Q;
                            break;
                        }
                    }
                }
                List list14 = AbstractC1567Pb1.c;
                if (!(list14 instanceof Collection) || !list14.isEmpty()) {
                    Iterator it11 = list14.iterator();
                    while (it11.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase2, (String) it11.next(), false)) {
                            enumC1463Ob1 = EnumC1463Ob1.O;
                            break;
                        }
                    }
                }
                List m = TK.m("🥰", "😘", "❤️", "love you", "maan gayi");
                if (!m.isEmpty()) {
                    Iterator it12 = m.iterator();
                    while (true) {
                        if (!it12.hasNext()) {
                            break;
                        } else if (AbstractC1564Pa2.x(lowerCase2, (String) it12.next(), false)) {
                            enumC1463Ob1 = EnumC1463Ob1.N;
                            break;
                        }
                    }
                }
                U41 u417 = this.a;
                if (enumC1463Ob1 != u417.m) {
                    u417.m = enumC1463Ob1;
                    u417.c.getClass();
                    M92 m92 = MayaForegroundService.i6;
                    m92.getClass();
                    m92.j(null, enumC1463Ob1);
                }
                if (this.a.Y == null) {
                    U41 u418 = this.a;
                    u418.getClass();
                    try {
                        rk1 = u418.A.c(str);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = H30.N;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    u418.G((List) rk1);
                    return;
                }
                return;
            }
            return;
        }
        i2 = 1;
        if (i2 != c4206fz0.j) {
        }
        if (z) {
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void j() {
        if (this.a.e0.Q(new C7450sx0(this, 13))) {
            return;
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    @Override // defpackage.InterfaceC3694dw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        String sb;
        String substring;
        String sb2;
        boolean z;
        boolean z2;
        boolean z3 = this.a.l0 || this.a.K;
        C3907en0 c3907en0 = this.a.z;
        synchronized (c3907en0) {
            C7998v82 c7998v82 = (C7998v82) c3907en0.b.m();
            if (c7998v82 != null) {
                if (!AbstractC5857mZ2.c(AbstractC1564Pa2.N(c7998v82.a))) {
                    c3907en0.b.h(new C7998v82(c7998v82.b, " "));
                }
            }
        }
        U41 u41 = this.a;
        if (z3) {
            U41.h(u41);
        } else {
            u41.G(u41.A.d());
        }
        this.a.K = false;
        U41 u412 = this.a;
        u412.T.j = 1;
        u412.j0 = false;
        u412.k0 = false;
        u412.o0 = System.currentTimeMillis();
        this.a.D();
        if (this.a.v) {
            U41.p(this.a);
        }
        U41 u413 = this.a;
        synchronized (u413.s0) {
            sb = u413.s0.toString();
        }
        int i = this.a.K0;
        if (i < 0) {
            substring = null;
        } else {
            int length = sb.length();
            if (i > length) {
                i = length;
            }
            substring = sb.substring(i);
        }
        this.a.K0 = -1;
        U41 u414 = this.a;
        synchronized (u414.J) {
            sb2 = u414.J.toString();
        }
        String str = AbstractC2396Xa2.p(sb2) ? null : sb2;
        C8140vi0 c8140vi0 = this.a.R;
        if (c8140vi0 != null) {
            C8390wi0 a = c8140vi0.a(System.currentTimeMillis(), true ^ AbstractC2396Xa2.p(sb), z3);
            if (a != null) {
                U41 u415 = this.a;
                KX2.d(u415.l, null, 0, new C8481x41(u415, a, null), 3);
            }
        }
        U41 u416 = this.a;
        u416.getClass();
        try {
            z = u416.S();
        } catch (Throwable th) {
            File file = W5.a;
            AbstractC8195vw.v("TOOLTEXT fault ", th.getClass().getSimpleName(), " at turn end");
            z = false;
        }
        if (z) {
            U41 u417 = this.a;
            synchronized (u417.s0) {
                u417.s0.setLength(0);
            }
        } else {
            U41.d(this.a);
        }
        U41.c(this.a);
        if (!z) {
            U41.e(this.a, sb);
        }
        if (!z) {
            U41 u418 = this.a;
            if (u418.Y == null && !AbstractC2396Xa2.p(sb)) {
                Set set = E82.a;
                ArrayList e = E82.e(substring == null ? sb : substring);
                if (!e.isEmpty()) {
                    List m0 = SK.m0(2, e);
                    if (!m0.isEmpty()) {
                        Iterator it = m0.iterator();
                        while (it.hasNext()) {
                            if (E82.b((String) it.next())) {
                            }
                        }
                    }
                    z2 = E82.d((String) SK.S(e));
                    if (z2) {
                        long j = AbstractC0389Ds2.a.get();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        String c = str == null ? C8266wD0.c(2, 60000L) : str;
                        F82 f82 = u418.O0;
                        if (f82 != null) {
                            f82.g(null);
                        }
                        u418.O0 = KX2.d(u418.l, null, 0, new C8981z41(u418, elapsedRealtime, j, sb, substring, z3, c, null), 3);
                    }
                }
                z2 = false;
                if (z2) {
                }
            }
        }
        U41.g(this.a);
        this.a.Z(EnumC5732m41.P);
        C1363Nc1 c1363Nc1 = this.a.b0;
        if (c1363Nc1 != null) {
            C1242Ly0 c1242Ly0 = c1363Nc1.u;
            c1242Ly0.b = Math.min(1.0f, c1242Ly0.b + 0.25f);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void l(String str, List list, boolean z) {
        if (this.a.K) {
            return;
        }
        U41 u41 = this.a;
        u41.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (u41.B) {
            u41.B.c(str.length(), list, u41.e0.a1.get(), elapsedRealtime, z, new C4230g41(u41, 12));
            if (!u41.B.b() && u41.D == null) {
                u41.D = KX2.d(u41.l, null, 0, new L41(u41, null), 3);
            }
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void m(String str) {
        U41.q(this.a, str, true);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void n(int i, long j, String str, boolean z) {
        YJ0 yj0;
        WW0 ww0 = this.a.c;
        ww0.a.m5 = LZ2.e(i, str, j, false, z);
        ww0.a.k2 = str;
        ww0.a.l2 = i;
        int i2 = 1;
        if (ww0.a.m5 != 1) {
            ww0.a.h4 = System.currentTimeMillis();
        }
        ww0.a.A2 = 0;
        YJ0 yj02 = ww0.a.p2;
        MayaForegroundService mayaForegroundService = ww0.a;
        if (yj02 != null) {
            SJ0 sj0 = SJ0.j;
            YJ0 yj03 = mayaForegroundService.S2;
            C3290cK0 c3290cK0 = AbstractC3541dK0.a;
            C3290cK0 c3290cK02 = AbstractC3541dK0.a;
            synchronized (sj0) {
                if (c3290cK02.a != 1 && yj02 == (yj0 = YJ0.FAST) && yj03 != null) {
                    if (i == 1011) {
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        if (AbstractC1564Pa2.x(lowerCase, "internal error", false) || AbstractC1564Pa2.x(lowerCase, "currently unavailable", false) || AbstractC1564Pa2.x(lowerCase, "deadline expired", false)) {
                            long longValue = ((Number) sj0.a.a()).longValue();
                            if (sj0.b() && yj03 == SJ0.a(c3290cK02)) {
                                int i3 = sj0.f + 1;
                                sj0.f = i3;
                                if (i3 >= c3290cK02.b) {
                                    sj0.b = 0L;
                                    sj0.f = 0;
                                    sj0.d = 0;
                                    sj0.g = false;
                                    sj0.i = longValue + 600000;
                                    i2 = 4;
                                }
                            } else {
                                YJ0 yj04 = c3290cK02.e;
                                if (yj04 != null) {
                                    yj0 = yj04;
                                }
                                if (yj03 == yj0) {
                                    if (longValue - sj0.e > 180000) {
                                        sj0.d = 0;
                                        sj0.g = false;
                                    }
                                    int i4 = sj0.d + 1;
                                    sj0.d = i4;
                                    sj0.e = longValue;
                                    if (i4 >= c3290cK02.b && longValue >= sj0.i) {
                                        if (c3290cK02.a != 3 && (sj0.c <= 0 || longValue - sj0.c >= 43200000)) {
                                            if (longValue >= sj0.h) {
                                                if (sj0.g) {
                                                    sj0.b = longValue + c3290cK02.c;
                                                    sj0.d = 0;
                                                    sj0.f = 0;
                                                    sj0.g = false;
                                                    i2 = 3;
                                                } else {
                                                    sj0.g = true;
                                                    i2 = 2;
                                                }
                                            }
                                        }
                                        sj0.b = longValue + c3290cK02.c;
                                        sj0.d = 0;
                                        sj0.f = 0;
                                        sj0.g = false;
                                        i2 = 3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mayaForegroundService.n5 = i2;
        ww0.a.m2 = System.currentTimeMillis();
        int i5 = ww0.a.m5;
        this.a.Z(EnumC5732m41.N);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void o(String str) {
        U41.q(this.a, str, false);
    }

    public final void p() {
        this.a.u0 = true;
        this.a.e0.J();
        U41 u41 = this.a;
        u41.l0 = true;
        u41.j0 = false;
        u41.k0 = false;
        u41.o0 = System.currentTimeMillis();
        U41.h(this.a);
        if (this.a.v) {
            this.a.w = true;
            this.a.n = 0L;
        }
        this.a.K = false;
        U41 u412 = this.a;
        u412.T.j = 1;
        u412.D();
        this.a.Z(EnumC5732m41.P);
    }
}
