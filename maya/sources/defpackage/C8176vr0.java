package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: vr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8176vr0 implements InterfaceC8166vo2 {
    public final C0123Be0 A;
    public ByteArrayOutputStream B;
    public final C3136bi0 C;
    public long D;
    public int E;
    public boolean F;
    public long G;
    public volatile ExecutorService H;
    public volatile ExecutorService I;
    public final AtomicBoolean J;
    public final EnumC6267oD0 K;
    public final C4275gF2 L;
    public C6517pD0 M;
    public final C3907en0 N;
    public long O;
    public int P;
    public List Q;
    public boolean R;
    public GE2 S;
    public final C4526hF2 T;
    public int U;
    public volatile boolean V;
    public volatile boolean W;
    public volatile boolean X;
    public final InterfaceC7666to2 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0439Ef0 c;
    public final C3923er0 d;
    public final Context e;
    public final C4184ft2 f;
    public final C6022nE1 g;
    public long h;
    public final C8518xD2 i;
    public long j;
    public long k;
    public C1727Qp1 l;
    public volatile int m;
    public int n;
    public int o;
    public final C6664po p;
    public volatile int q;
    public volatile String r;
    public volatile int s;
    public volatile long t;
    public volatile float u;
    public volatile int v;
    public volatile int w;
    public volatile long x;
    public volatile int y;
    public volatile int z;

    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, po] */
    public C8176vr0(Context context, InterfaceC7666to2 interfaceC7666to2, InterfaceC0543Ff0 interfaceC0543Ff0, List list) {
        C7676tr0 c7676tr0 = C7676tr0.V;
        H30 h30 = H30.N;
        C0995Jo0 c0995Jo0 = C0995Jo0.S;
        C0995Jo0 c0995Jo02 = C0995Jo0.T;
        C0995Jo0 c0995Jo03 = C0995Jo0.U;
        C0995Jo0 c0995Jo04 = C0995Jo0.V;
        this.a = interfaceC7666to2;
        this.b = interfaceC0543Ff0;
        this.c = c7676tr0;
        this.d = C3923er0.o;
        this.e = context.getApplicationContext();
        this.f = new C4184ft2(new C0336Df1(), 15);
        this.g = new C6022nE1(c0995Jo0, c0995Jo02);
        this.i = new C8518xD2(c0995Jo03, c0995Jo04);
        this.p = new Object();
        this.r = "";
        this.u = Float.NaN;
        this.z = -1;
        C0123Be0 c0123Be0 = new C0123Be0(this, 3);
        this.A = c0123Be0;
        C0123Be0 c0123Be02 = AbstractC6914qo.a;
        AbstractC6914qo.a = c0123Be0;
        this.B = new ByteArrayOutputStream();
        this.C = new C3136bi0();
        this.H = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("hunter-stt", 1));
        this.I = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("hunter-stt-signal", 1));
        this.J = new AtomicBoolean(false);
        String str = (String) SK.M(list);
        EnumC6267oD0 enumC6267oD0 = (str == null || !AbstractC2396Xa2.u(str.toLowerCase(Locale.ROOT), "bn", false)) ? EnumC6267oD0.N : EnumC6267oD0.O;
        this.K = enumC6267oD0;
        this.L = new C4275gF2(context.getApplicationContext(), enumC6267oD0);
        this.M = new C6517pD0(null, null, 0, 15, 0);
        this.N = new C3907en0(1, false);
        this.P = -1;
        this.Q = h30;
        this.T = new C4526hF2(c7676tr0);
    }

    public static String i(float f, long j, long j2) {
        String format = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        StringBuilder f2 = AbstractC8232w42.f(j, "room_ms=", " his_ms=");
        f2.append(j2);
        f2.append(" own_db=");
        f2.append(format);
        return f2.toString();
    }

    public static C2130Um0 m(C6495p72 c6495p72, EnumC2234Vm0 enumC2234Vm0, boolean z) {
        if (!z) {
            return null;
        }
        float f = c6495p72.d;
        Float valueOf = Float.isNaN(f) ^ true ? Float.valueOf(f) : null;
        return new C2130Um0(1, enumC2234Vm0, valueOf != null ? valueOf.floatValue() : 0.0f, 0, true, 0, 0.0f, 96);
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean a() {
        return this.X;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean b(byte[] bArr) {
        final C6495p72 c6495p72;
        final String str;
        Object obj;
        long j;
        C6495p72 c6495p722;
        int size;
        Object rk1;
        boolean z;
        if (!this.X || this.V) {
            return false;
        }
        int i = this.q;
        if (i != 0) {
            this.q = 0;
            if (this.o == i) {
                C4184ft2 c4184ft2 = this.f;
                if (c4184ft2.f) {
                    c4184ft2.a();
                    this.B = new ByteArrayOutputStream();
                    this.C.e();
                    this.g.a();
                    this.F = false;
                    this.E = 0;
                    this.o = 0;
                    this.h = 0L;
                    this.s = 0;
                    this.b.l("STT hunter clip dropped why=" + this.r + " seq=" + i);
                }
            }
        }
        int i2 = this.m;
        if (i2 != 0) {
            this.m = 0;
            C4184ft2 c4184ft22 = this.f;
            boolean z2 = c4184ft22.f;
            c4184ft22.a();
            this.B = new ByteArrayOutputStream();
            this.C.e();
            this.g.a();
            this.F = false;
            this.E = 0;
            this.n = i2;
            this.o = 0;
            this.s = 0;
            C8518xD2 c8518xD2 = this.i;
            synchronized (c8518xD2) {
                c8518xD2.f.clear();
                c8518xD2.h = 0L;
            }
            this.b.l("STT hunter fresh clip for a barge-in seq=" + i2 + " dropped_open=" + z2);
        }
        AbstractC5825mR2 b = this.f.b(bArr);
        if (!b.equals(C3432ct2.a)) {
            if (!(b instanceof C3682dt2)) {
                if (!(b instanceof C3182bt2)) {
                    if (b instanceof C2931at2) {
                        this.s = 0;
                        C2931at2 c2931at2 = (C2931at2) b;
                        this.B.write(c2931at2.a);
                        final byte[] byteArray = this.B.toByteArray();
                        this.B = new ByteArrayOutputStream();
                        C3136bi0 c3136bi0 = this.C;
                        byte[] bArr2 = c2931at2.a;
                        c3136bi0.getClass();
                        try {
                            c6495p72 = c3136bi0.c(bArr2);
                        } catch (Throwable unused) {
                            c3136bi0.e();
                            c6495p72 = null;
                        }
                        C6022nE1 c6022nE1 = this.g;
                        synchronized (c6022nE1) {
                            String str2 = c6022nE1.g;
                            if (str2 != null && c6022nE1.d) {
                                if (!c6022nE1.f) {
                                    str = str2;
                                }
                            }
                            str = null;
                        }
                        this.g.a();
                        final int i3 = this.o;
                        this.o = 0;
                        final String i4 = i(c2931at2.f, c2931at2.e, this.h);
                        this.h = 0L;
                        long j2 = c2931at2.b;
                        if (j2 >= 250) {
                            try {
                                this.a.g(((C2931at2) b).d);
                            } catch (Throwable unused2) {
                            }
                            C8518xD2 c8518xD22 = this.i;
                            long j3 = this.j;
                            long longValue = ((Number) this.c.a()).longValue();
                            long j4 = c2931at2.d;
                            final int c = c8518xD22.c(byteArray, j3, longValue - j4, this.k, j4);
                            if (str != null) {
                                final long j5 = c2931at2.b;
                                final boolean z3 = false;
                                final C6495p72 c6495p723 = c6495p72;
                                this.H.execute(new Runnable() { // from class: sr0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C7926ur0 c7926ur0;
                                        C7926ur0 c7926ur02;
                                        C8176vr0 c8176vr0 = C8176vr0.this;
                                        byte[] bArr3 = byteArray;
                                        long j6 = j5;
                                        String str3 = str;
                                        boolean z4 = z3;
                                        String str4 = i4;
                                        int i5 = i3;
                                        C6495p72 c6495p724 = c6495p723;
                                        int i6 = c;
                                        if (c8176vr0.V || c8176vr0.W) {
                                            return;
                                        }
                                        C1727Qp1 c1727Qp1 = c8176vr0.l;
                                        float f = (c1727Qp1 == null || (c7926ur02 = (C7926ur0) c1727Qp1.O) == null) ? Float.NaN : c7926ur02.c;
                                        if (c1727Qp1 != null && (c7926ur0 = (C7926ur0) c1727Qp1.O) != null) {
                                            c8176vr0.g(c7926ur0);
                                            c8176vr0.N.a(c7926ur0.c, c7926ur0.a, c7926ur0.b);
                                        }
                                        c8176vr0.l = null;
                                        c8176vr0.b.l("STT hunter clip_ms=" + (bArr3.length / 32) + " speech_ms=" + j6 + " cut=false chars=" + str3.length() + " verdict=keep ms=0 waited_ms=0 end=" + (z4 ? "early" : "quiet") + " reused=true " + str4);
                                        C7562tO2.H(bArr3);
                                        if (AbstractC6914qo.a(i5, true, str3, new C6414oo(j6, Float.NaN, -1, bArr3))) {
                                            C6664po c6664po = c8176vr0.p;
                                            if (i5 > 0) {
                                                c6664po.N = i5;
                                            } else {
                                                c6664po.getClass();
                                            }
                                        }
                                        if (c8176vr0.p.e(i5, str3)) {
                                            c8176vr0.o(c6495p724, str3);
                                            c8176vr0.T.D(str3);
                                            c8176vr0.i.e(i6, str3, f);
                                            c8176vr0.a.h(str3);
                                            return;
                                        }
                                        c8176vr0.i.b(i6);
                                        c8176vr0.b.l("STT hunter backchannel dropped seq=" + i5);
                                        if (c6495p724 != null) {
                                            c8176vr0.k(c6495p724, false);
                                        }
                                    }
                                });
                            } else {
                                final long j6 = c2931at2.b;
                                final boolean z4 = c2931at2.c;
                                final long longValue2 = ((Number) this.c.a()).longValue();
                                this.H.execute(new Runnable() { // from class: rr0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str3;
                                        String str4;
                                        int i5;
                                        C8176vr0 c8176vr0 = C8176vr0.this;
                                        byte[] bArr3 = byteArray;
                                        int i6 = c;
                                        long j7 = j6;
                                        boolean z5 = z4;
                                        long j8 = longValue2;
                                        String str5 = i4;
                                        int i7 = i3;
                                        C6495p72 c6495p724 = c6495p72;
                                        if (c8176vr0.V || c8176vr0.W) {
                                            return;
                                        }
                                        long longValue3 = ((Number) c8176vr0.c.a()).longValue();
                                        C7926ur0 l = c8176vr0.l(bArr3, true, null);
                                        if (l == null) {
                                            c8176vr0.i.b(i6);
                                            return;
                                        }
                                        if (c8176vr0.V) {
                                            return;
                                        }
                                        int b2 = DU2.b(l.a, l.b, l.c, c8176vr0.N.e());
                                        InterfaceC0543Ff0 interfaceC0543Ff0 = c8176vr0.b;
                                        int length = bArr3.length / 32;
                                        int length2 = l.a.length();
                                        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(l.b)}, 1));
                                        String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(l.c)}, 1));
                                        String format3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(l.d)}, 1));
                                        Float e = c8176vr0.N.e();
                                        if (e != null) {
                                            str3 = format3;
                                            str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(e.floatValue())}, 1));
                                        } else {
                                            str3 = format3;
                                            str4 = "-";
                                        }
                                        int i8 = l.e;
                                        boolean z6 = l.f;
                                        String str6 = str4;
                                        String format4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(l.g)}, 1));
                                        int i9 = l.h;
                                        Object obj2 = c8176vr0.M.a;
                                        if (obj2 == null) {
                                            obj2 = "open";
                                        }
                                        Object obj3 = obj2;
                                        boolean z7 = l.i;
                                        int i10 = l.j;
                                        String h = AbstractC3637di0.h(b2);
                                        long longValue4 = ((Number) c8176vr0.c.a()).longValue() - longValue3;
                                        long j9 = longValue3 - j8;
                                        StringBuilder sb = new StringBuilder("STT hunter clip_ms=");
                                        sb.append(length);
                                        sb.append(" speech_ms=");
                                        sb.append(j7);
                                        sb.append(" cut=");
                                        sb.append(z5);
                                        sb.append(" chars=");
                                        sb.append(length2);
                                        AbstractC3637di0.o(sb, " conf=", format, " level_db=", format2);
                                        AbstractC3637di0.o(sb, " gain_db=", str3, " typical_db=", str6);
                                        sb.append(" respelled=");
                                        sb.append(i8);
                                        sb.append(" bangla=");
                                        sb.append(z6);
                                        sb.append(" share=");
                                        sb.append(format4);
                                        sb.append(" tokens=");
                                        sb.append(i9);
                                        sb.append(" habit=");
                                        sb.append(obj3);
                                        sb.append(" lm=");
                                        sb.append(z7);
                                        sb.append(" names=");
                                        sb.append(i10);
                                        sb.append(" verdict=");
                                        sb.append(h);
                                        YK1.f(sb, " ms=", longValue4, " waited_ms=");
                                        sb.append(j9);
                                        sb.append(" end=quiet reused=false ");
                                        sb.append(str5);
                                        interfaceC0543Ff0.l(sb.toString());
                                        c8176vr0.g(l);
                                        boolean z8 = false;
                                        boolean z9 = b2 == 1;
                                        float f = l.b;
                                        String str7 = l.a;
                                        int i11 = 0;
                                        for (int i12 = 0; i12 < str7.length(); i12++) {
                                            if (!AbstractC5857mZ2.c(str7.charAt(i12))) {
                                                i11++;
                                            }
                                        }
                                        C6414oo c6414oo = new C6414oo(j7, f, i11, bArr3);
                                        C0123Be0 c0123Be0 = AbstractC6914qo.a;
                                        if (AbstractC6914qo.a(i7, z9, z9 ? l.a : "", c6414oo)) {
                                            C6664po c6664po = c8176vr0.p;
                                            if (i7 > 0) {
                                                c6664po.N = i7;
                                            } else {
                                                c6664po.getClass();
                                            }
                                        }
                                        if (z9) {
                                            C7562tO2.H(bArr3);
                                            c8176vr0.N.a(l.c, l.a, l.b);
                                            if (c8176vr0.p.e(i7, l.a)) {
                                                c8176vr0.o(c6495p724, l.a);
                                                c8176vr0.T.D(l.a);
                                                c8176vr0.i.e(i6, l.a, l.c);
                                                c8176vr0.a.h(l.a);
                                                return;
                                            }
                                            c8176vr0.i.b(i6);
                                            c8176vr0.b.l("STT hunter backchannel dropped seq=" + i7);
                                            if (c6495p724 != null) {
                                                c8176vr0.k(c6495p724, false);
                                                return;
                                            }
                                            return;
                                        }
                                        C8518xD2 c8518xD23 = c8176vr0.i;
                                        boolean z10 = b2 == 3 || !c8176vr0.R;
                                        float f2 = l.c;
                                        Float e2 = c8176vr0.N.e();
                                        synchronized (c8518xD23) {
                                            Iterator it = c8518xD23.f.iterator();
                                            int i13 = 0;
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    i5 = -1;
                                                    break;
                                                } else {
                                                    if (((C7018rD2) it.next()).a == i6) {
                                                        i5 = i13;
                                                        break;
                                                    }
                                                    i13++;
                                                }
                                            }
                                            if (i5 >= 0) {
                                                C7018rD2 c7018rD2 = (C7018rD2) c8518xD23.f.get(i5);
                                                if (c8518xD23.a(i5, c7018rD2, z10, f2, e2)) {
                                                    c7018rD2.g = 3;
                                                    c7018rD2.i = f2;
                                                    c8176vr0.b.l("STT hunter unsure piece kept for the turn clip_ms=" + (bArr3.length / 32));
                                                } else {
                                                    c8518xD23.h = c8518xD23.h - (((C7018rD2) c8518xD23.f.remove(i5)).b != null ? r7.length : 0);
                                                }
                                            }
                                        }
                                        if (c6495p724 != null) {
                                            InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                                            String str8 = l.a;
                                            int i14 = c8176vr0.R ? l.h : -1;
                                            List d0 = AbstractC1564Pa2.d0(str8.toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', ',', '.', '!', '?'}, 0, 6);
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj4 : d0) {
                                                if (((String) obj4).length() > 0) {
                                                    arrayList.add(obj4);
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it2 = arrayList.iterator();
                                                    while (it2.hasNext()) {
                                                        if (!AbstractC2442Xm0.c.e((String) it2.next())) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                Iterator it3 = arrayList.iterator();
                                                int i15 = 0;
                                                while (it3.hasNext()) {
                                                    i15 += Math.max(1, XT1.e(C6534pH1.c(AbstractC2442Xm0.d, (String) it3.next())));
                                                }
                                                z8 = i15 >= (i14 == 0 ? 1 : 3);
                                            }
                                            InterfaceC0543Ff0 interfaceC0543Ff03 = AbstractC2442Xm0.a;
                                            try {
                                                c8176vr0.j(c6495p724, i7, z8);
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                    }
                                });
                            }
                        } else {
                            AbstractC6914qo.a(i3, false, "", new C6414oo(j2, Float.NaN, 0, null));
                            if (c6495p72 != null) {
                                this.H.execute(new RunnableC0594Fs(this, c6495p72, i3, 7));
                            }
                        }
                    }
                    return true;
                }
                C3182bt2 c3182bt2 = (C3182bt2) b;
                this.B.write(c3182bt2.a);
                C3136bi0 c3136bi02 = this.C;
                byte[] bArr3 = c3182bt2.a;
                c3136bi02.getClass();
                try {
                    if (c3136bi02.d) {
                        c3136bi02.a(bArr3);
                        c3136bi02.d();
                    }
                } catch (Throwable unused3) {
                    c3136bi02.e();
                }
                long j7 = c3182bt2.c;
                this.h = j7;
                if (this.o != 0) {
                    this.t = j7;
                    this.u = this.f.c();
                }
                if (c3182bt2.c >= 350) {
                    long longValue3 = ((Number) this.c.a()).longValue();
                    if (!this.F || longValue3 - this.G >= 200) {
                        this.F = true;
                        this.G = longValue3;
                        try {
                            this.I.execute(new RunnableC6677pr0(this, 3));
                        } catch (Throwable unused4) {
                        }
                    }
                }
                if (this.y != 0) {
                    if (this.y == this.o) {
                        this.E = 0;
                        this.z = this.B.size();
                    }
                    this.y = 0;
                }
                C4184ft2 c4184ft23 = this.f;
                if ((c4184ft23.f ? c4184ft23.h : 0L) < 200 && (size = this.B.size()) >= 22400 && size <= 384000 && size - this.E >= 28800 && this.J.compareAndSet(false, true)) {
                    this.E = size;
                    try {
                        this.H.execute(new RunnableC0594Fs(this, this.B.toByteArray(), this.o, 8));
                        rk1 = C0589Fq2.a;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (SK1.a(rk1) != null) {
                        this.J.set(false);
                    }
                }
                C6022nE1 c6022nE12 = this.g;
                C4184ft2 c4184ft24 = this.f;
                boolean z5 = c4184ft24.f;
                long j8 = z5 ? c4184ft24.i : 0L;
                long j9 = z5 ? c4184ft24.h : 0L;
                synchronized (c6022nE12) {
                    if (c6022nE12.d) {
                        long j10 = c6022nE12.e;
                        if (j8 > j10) {
                            c6022nE12.f = true;
                            if (j8 - j10 >= 200) {
                                int i5 = c6022nE12.c;
                                boolean z6 = c6022nE12.h;
                                c6022nE12.d = false;
                                c6022nE12.g = null;
                                c6022nE12.h = false;
                                c6022nE12.i = 0;
                                if (z6) {
                                    obj = new C5522lE1(i5);
                                }
                            }
                            obj = C5272kE1.a;
                        }
                    }
                    long longValue4 = ((Number) c6022nE12.a.a()).longValue();
                    boolean z7 = c6022nE12.d;
                    if (z7 || longValue4 <= 0 || j9 < longValue4 || j8 < 250) {
                        String str3 = c6022nE12.g;
                        if (!z7 || c6022nE12.f || str3 == null || c6022nE12.i != c6022nE12.c || j9 < ((Number) c6022nE12.b.a()).longValue()) {
                            obj = C5272kE1.a;
                        } else {
                            c6022nE12.d = false;
                            obj = new C5021jE1(c6022nE12.c, str3);
                        }
                    } else {
                        int i6 = c6022nE12.c + 1;
                        c6022nE12.c = i6;
                        c6022nE12.d = true;
                        c6022nE12.f = false;
                        c6022nE12.g = null;
                        c6022nE12.h = false;
                        c6022nE12.i = 0;
                        c6022nE12.e = j8;
                        obj = new C5772mE1(i6);
                    }
                }
                if (!obj.equals(C5272kE1.a)) {
                    try {
                        if (obj instanceof C5772mE1) {
                            final int i7 = ((C5772mE1) obj).a;
                            final byte[] byteArray2 = this.B.toByteArray();
                            final int i8 = this.o;
                            final long longValue5 = ((Number) this.c.a()).longValue();
                            this.H.execute(new Runnable() { // from class: qr0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z8;
                                    int i9;
                                    C8176vr0 c8176vr0;
                                    C8176vr0 c8176vr02 = C8176vr0.this;
                                    byte[] bArr4 = byteArray2;
                                    int i10 = i7;
                                    long j11 = longValue5;
                                    int i11 = i8;
                                    if (c8176vr02.V || c8176vr02.W) {
                                        return;
                                    }
                                    long longValue6 = ((Number) c8176vr02.c.a()).longValue();
                                    C7926ur0 l = c8176vr02.l(bArr4, true, null);
                                    if (l == null || c8176vr02.V) {
                                        return;
                                    }
                                    int b2 = DU2.b(l.a, l.b, l.c, c8176vr02.N.e());
                                    C6022nE1 c6022nE13 = c8176vr02.g;
                                    String str4 = b2 == 1 ? l.a : null;
                                    synchronized (c6022nE13) {
                                        try {
                                            if (i10 == c6022nE13.c && c6022nE13.d && !c6022nE13.f) {
                                                String obj2 = str4 != null ? AbstractC1564Pa2.s0(str4).toString() : null;
                                                if (obj2 == null) {
                                                    obj2 = "";
                                                }
                                                if (obj2.length() == 0) {
                                                    z8 = false;
                                                } else {
                                                    c6022nE13.g = obj2;
                                                    c6022nE13.h = true;
                                                    z8 = true;
                                                }
                                            }
                                            z8 = false;
                                        } finally {
                                        }
                                    }
                                    if (z8) {
                                        c8176vr02.l = new C1727Qp1(Integer.valueOf(i10), l);
                                    }
                                    if (z8) {
                                        c8176vr02.T.getClass();
                                    }
                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8176vr02.b;
                                    int length = bArr4.length / 32;
                                    int length2 = l.a.length();
                                    boolean z9 = l.i;
                                    String h = AbstractC3637di0.h(b2);
                                    long longValue7 = ((Number) c8176vr02.c.a()).longValue() - longValue6;
                                    StringBuilder p = AbstractC5894mj.p(i10, length, "STT hunter quiet id=", " clip_ms=", " chars=");
                                    p.append(length2);
                                    p.append(" lm=");
                                    p.append(z9);
                                    p.append(" verdict=");
                                    p.append(h);
                                    p.append(" told=");
                                    p.append(z8);
                                    p.append(" ms=");
                                    p.append(longValue7);
                                    p.append(" waited_ms=");
                                    p.append(longValue6 - j11);
                                    interfaceC0543Ff0.l(p.toString());
                                    if (z8 && b2 == 1) {
                                        C7562tO2.H(bArr4);
                                        C0123Be0 c0123Be0 = AbstractC6914qo.a;
                                        i9 = i11;
                                        if (AbstractC6914qo.a(i9, true, l.a, new C6414oo(-1L, Float.NaN, -1, bArr4))) {
                                            c8176vr0 = c8176vr02;
                                            C6664po c6664po = c8176vr0.p;
                                            if (i9 > 0) {
                                                c6664po.N = i9;
                                            } else {
                                                c6664po.getClass();
                                            }
                                            if (z8 || c8176vr0.W || !c8176vr0.p.e(i9, l.a)) {
                                                return;
                                            }
                                            c8176vr0.a.c(i10, l.a);
                                            return;
                                        }
                                    } else {
                                        i9 = i11;
                                    }
                                    c8176vr0 = c8176vr02;
                                    if (z8) {
                                    }
                                }
                            });
                        } else if (obj instanceof C5522lE1) {
                            this.H.execute(new RunnableC6677pr0(this, 0));
                        } else if (obj instanceof C5021jE1) {
                            C5021jE1 c5021jE1 = (C5021jE1) obj;
                            int i9 = c5021jE1.a;
                            final String str4 = c5021jE1.b;
                            final int i10 = this.o;
                            C4184ft2 c4184ft25 = this.f;
                            boolean z8 = c4184ft25.f;
                            long j11 = z8 ? c4184ft25.h : 0L;
                            final String i11 = i(c4184ft25.c(), z8 ? c4184ft25.k : 0L, z8 ? c4184ft25.j : 0L);
                            C4184ft2 c4184ft26 = this.f;
                            if (c4184ft26.f) {
                                long j12 = c4184ft26.i;
                                c4184ft26.a();
                                j = j12;
                            } else {
                                j = 0;
                            }
                            this.o = 0;
                            this.s = 0;
                            final byte[] byteArray3 = this.B.toByteArray();
                            this.B = new ByteArrayOutputStream();
                            C3136bi0 c3136bi03 = this.C;
                            c3136bi03.getClass();
                            try {
                                c6495p722 = c3136bi03.c(null);
                            } catch (Throwable unused5) {
                                c3136bi03.e();
                                c6495p722 = null;
                            }
                            this.h = 0L;
                            this.g.a();
                            try {
                                this.a.g(j11);
                            } catch (Throwable unused6) {
                            }
                            InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
                            StringBuilder sb = new StringBuilder("STT hunter early end id=");
                            sb.append(i9);
                            sb.append(" quiet_ms=");
                            sb.append(j11);
                            YK1.f(sb, " speech_ms=", j, " ");
                            sb.append(i11);
                            interfaceC0543Ff0.l(sb.toString());
                            final int c2 = this.i.c(byteArray3, this.j, ((Number) this.c.a()).longValue() - j11, this.k, j11);
                            final boolean z9 = true;
                            final long j13 = j;
                            final C6495p72 c6495p724 = c6495p722;
                            this.H.execute(new Runnable() { // from class: sr0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C7926ur0 c7926ur0;
                                    C7926ur0 c7926ur02;
                                    C8176vr0 c8176vr0 = C8176vr0.this;
                                    byte[] bArr32 = byteArray3;
                                    long j62 = j13;
                                    String str32 = str4;
                                    boolean z42 = z9;
                                    String str42 = i11;
                                    int i52 = i10;
                                    C6495p72 c6495p7242 = c6495p724;
                                    int i62 = c2;
                                    if (c8176vr0.V || c8176vr0.W) {
                                        return;
                                    }
                                    C1727Qp1 c1727Qp1 = c8176vr0.l;
                                    float f = (c1727Qp1 == null || (c7926ur02 = (C7926ur0) c1727Qp1.O) == null) ? Float.NaN : c7926ur02.c;
                                    if (c1727Qp1 != null && (c7926ur0 = (C7926ur0) c1727Qp1.O) != null) {
                                        c8176vr0.g(c7926ur0);
                                        c8176vr0.N.a(c7926ur0.c, c7926ur0.a, c7926ur0.b);
                                    }
                                    c8176vr0.l = null;
                                    c8176vr0.b.l("STT hunter clip_ms=" + (bArr32.length / 32) + " speech_ms=" + j62 + " cut=false chars=" + str32.length() + " verdict=keep ms=0 waited_ms=0 end=" + (z42 ? "early" : "quiet") + " reused=true " + str42);
                                    C7562tO2.H(bArr32);
                                    if (AbstractC6914qo.a(i52, true, str32, new C6414oo(j62, Float.NaN, -1, bArr32))) {
                                        C6664po c6664po = c8176vr0.p;
                                        if (i52 > 0) {
                                            c6664po.N = i52;
                                        } else {
                                            c6664po.getClass();
                                        }
                                    }
                                    if (c8176vr0.p.e(i52, str32)) {
                                        c8176vr0.o(c6495p7242, str32);
                                        c8176vr0.T.D(str32);
                                        c8176vr0.i.e(i62, str32, f);
                                        c8176vr0.a.h(str32);
                                        return;
                                    }
                                    c8176vr0.i.b(i62);
                                    c8176vr0.b.l("STT hunter backchannel dropped seq=" + i52);
                                    if (c6495p7242 != null) {
                                        c8176vr0.k(c6495p7242, false);
                                    }
                                }
                            });
                        }
                    } catch (Throwable unused7) {
                    }
                }
                return true;
            }
            int i12 = this.n;
            this.o = i12;
            this.n = 0;
            if (i12 != 0) {
                C0123Be0 c0123Be0 = AbstractC6914qo.a;
                if (i12 > 0) {
                    AbstractC6914qo.f = i12;
                }
            }
            this.v = 0;
            this.w = 0;
            this.z = -1;
            C4184ft2 c4184ft27 = this.f;
            this.t = c4184ft27.f ? c4184ft27.j : 0L;
            this.u = this.f.c();
            this.s = this.o;
            this.B = new ByteArrayOutputStream();
            C3682dt2 c3682dt2 = (C3682dt2) b;
            Iterator it = c3682dt2.a.iterator();
            while (it.hasNext()) {
                this.B.write((byte[]) it.next());
            }
            C3136bi0 c3136bi04 = this.C;
            List list = c3682dt2.a;
            c3136bi04.getClass();
            try {
                c3136bi04.e();
                C6745q72 c6745q72 = C6745q72.a;
                if (C6745q72.f != null) {
                    InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c3136bi04.d = true;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c3136bi04.a((byte[]) it2.next());
                    }
                    c3136bi04.d();
                }
            } catch (Throwable unused8) {
                c3136bi04.e();
            }
            long longValue6 = ((Number) this.c.a()).longValue();
            C4184ft2 c4184ft28 = this.f;
            this.j = longValue6 - (c4184ft28.f ? c4184ft28.i : 0L);
            long size2 = this.B.size() / 32;
            C4184ft2 c4184ft29 = this.f;
            boolean z10 = c4184ft29.f;
            this.k = size2 - (z10 ? c4184ft29.i : 0L);
            this.E = 0;
            this.F = false;
            this.h = z10 ? c4184ft29.j : 0L;
            this.g.a();
        }
        return true;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void c() {
        this.V = false;
        this.W = false;
        this.U = 0;
        if (this.H.isShutdown()) {
            this.H = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("hunter-stt", 1));
        }
        if (this.I.isShutdown()) {
            this.I = Executors.newSingleThreadExecutor(new ThreadFactoryC4563hP("hunter-stt-signal", 1));
        }
        this.H.execute(new RunnableC6677pr0(this, 2));
    }

    @Override // defpackage.InterfaceC8166vo2
    public final void close() {
        int i = 1;
        this.V = true;
        this.X = false;
        C0123Be0 c0123Be0 = AbstractC6914qo.a;
        if (AbstractC6914qo.a == this.A) {
            AbstractC6914qo.a = null;
        }
        try {
            this.H.execute(new RunnableC6677pr0(this, i));
        } catch (Throwable unused) {
        }
        try {
            this.H.shutdown();
        } catch (Throwable unused2) {
        }
        try {
            this.I.shutdownNow();
        } catch (Throwable unused3) {
        }
        C4184ft2 c4184ft2 = this.f;
        c4184ft2.a();
        C0336Df1 c0336Df1 = c4184ft2.e;
        if (c0336Df1 != null) {
            c0336Df1.b();
            c0336Df1.j = Float.NaN;
            c0336Df1.k = 0L;
        }
        c4184ft2.m = 0.005f;
        this.C.e();
        C8518xD2 c8518xD2 = this.i;
        synchronized (c8518xD2) {
            c8518xD2.f.clear();
            c8518xD2.h = 0L;
        }
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean d() {
        return false;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean e(String str, C3721e22 c3721e22) {
        int i;
        int i2;
        Object c8268wD2;
        int i3;
        C7018rD2 c7018rD2;
        int i4;
        long min;
        Object rk1;
        C8268wD2 c8268wD22;
        int i5;
        C8518xD2 c8518xD2 = this.i;
        synchronized (c8518xD2) {
            try {
                ArrayList arrayList = c8518xD2.f;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (true) {
                    i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C7018rD2) next).g != 1) {
                        arrayList2.add(next);
                    }
                }
                YK.y(c8518xD2.f, C4514hC2.U);
                Iterator it2 = c8518xD2.f.iterator();
                long j = 0;
                long j2 = 0;
                while (it2.hasNext()) {
                    j2 += ((C7018rD2) it2.next()).b != null ? r7.length : 0;
                }
                c8518xD2.h = j2;
                if (arrayList2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it3 = arrayList2.iterator();
                    int i6 = 0;
                    while (it3.hasNext()) {
                        if (((C7018rD2) it3.next()).g == 3 && (i6 = i6 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                    i2 = i6;
                }
                if (((Boolean) c8518xD2.a.a()).booleanValue()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        if (((C7018rD2) next2).g == 2) {
                            arrayList3.add(next2);
                        }
                    }
                    if (arrayList2.size() >= 2) {
                        try {
                            if (!arrayList3.isEmpty()) {
                                if (SK.R(arrayList3, " ", null, null, C4514hC2.V, 30).equals(AbstractC1564Pa2.s0(str).toString())) {
                                    if (!arrayList2.isEmpty()) {
                                        Iterator it5 = arrayList2.iterator();
                                        while (it5.hasNext()) {
                                            if (((C7018rD2) it5.next()).b == null) {
                                                c8268wD2 = new C8268wD2("cap", arrayList2.size(), i2);
                                                break;
                                            }
                                        }
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                    Iterator it6 = arrayList2.iterator();
                                    int i7 = 0;
                                    while (it6.hasNext()) {
                                        int i8 = i7 + i;
                                        C7018rD2 c7018rD22 = (C7018rD2) it6.next();
                                        byte[] bArr = c7018rD22.b;
                                        if (bArr == null) {
                                            i3 = i8;
                                            i4 = i2;
                                        } else {
                                            C7018rD2 c7018rD23 = (C7018rD2) SK.N(i8, arrayList2);
                                            if (c7018rD23 == null) {
                                                i3 = i8;
                                                c7018rD2 = c7018rD22;
                                                i4 = i2;
                                                min = j;
                                            } else {
                                                i3 = i8;
                                                long j3 = c7018rD22.f;
                                                c7018rD2 = c7018rD22;
                                                i4 = i2;
                                                min = j3 - Math.min(BU2.f(j3, j), Math.max(100L, c8518xD2.d - c7018rD23.e));
                                            }
                                            arrayList4.add(new C7518tD2(BU2.l((int) (bArr.length - (min * 32)), 0, bArr.length), c7018rD2.g == 3, bArr));
                                        }
                                        j = 0;
                                        i7 = i3;
                                        i2 = i4;
                                        i = 1;
                                    }
                                    int i9 = i2;
                                    long j4 = 0;
                                    while (arrayList4.iterator().hasNext()) {
                                        j4 += ((C7518tD2) r0.next()).b;
                                    }
                                    long j5 = j4 / 32;
                                    long d = c8518xD2.d(j5);
                                    c8268wD2 = d > c8518xD2.e ? new C8268wD2("slow", arrayList2.size(), i9) : new C8018vD2(new C7768uD2(arrayList4, arrayList2.size(), i9, AbstractC1564Pa2.s0(str).toString(), j5, d));
                                } else {
                                    c8268wD2 = new C8268wD2("mismatch", arrayList2.size(), i2);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                    c8268wD2 = new C8268wD2("single", arrayList2.size(), i2);
                } else {
                    c8518xD2.f.clear();
                    c8518xD2.h = 0L;
                    c8268wD2 = new C8268wD2("off", arrayList2.size(), i2);
                }
                if (!(c8268wD2 instanceof C8268wD2)) {
                    if (!(c8268wD2 instanceof C8018vD2)) {
                        throw new RuntimeException();
                    }
                    C7768uD2 c7768uD2 = ((C8018vD2) c8268wD2).a;
                    if (c3721e22 == null) {
                        return false;
                    }
                    try {
                        this.H.execute(new RunnableC0618Fy(1, ((Number) this.c.a()).longValue(), this, c7768uD2, c3721e22));
                        rk1 = C0589Fq2.a;
                    } catch (Throwable th2) {
                        rk1 = new RK1(th2);
                    }
                    return !(rk1 instanceof RK1);
                }
                if (c3721e22 == null || (i5 = (c8268wD22 = (C8268wD2) c8268wD2).b) < 2) {
                    return false;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
                int i10 = c8268wD22.c;
                String str2 = c8268wD22.a;
                StringBuilder p = AbstractC5894mj.p(i5, i10, "STT turn=joined frags=", " unsure=", " why=");
                p.append(str2);
                p.append(" ms=0");
                interfaceC0543Ff0.l(p.toString());
                return false;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean f(int i) {
        C6022nE1 c6022nE1 = this.g;
        synchronized (c6022nE1) {
            if (i == c6022nE1.c && c6022nE1.d) {
                c6022nE1.i = i;
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC8166vo2
    public final boolean flush() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(C7926ur0 c7926ur0) {
        EnumC6267oD0 enumC6267oD0;
        EnumC6267oD0 enumC6267oD02;
        C6517pD0 c6517pD0;
        Float e = this.N.e();
        boolean z = e == null || c7926ur0.c >= e.floatValue() - 14.0f;
        C6517pD0 c6517pD02 = this.M;
        float f = c7926ur0.g;
        if (c7926ur0.h >= 12 && z) {
            EnumC6267oD0 enumC6267oD03 = c6517pD02.a;
            if (enumC6267oD03 != null) {
                EnumC6267oD0 enumC6267oD04 = EnumC6267oD0.O;
                if ((enumC6267oD03 == enumC6267oD04 ? EnumC6267oD0.N : enumC6267oD04) != enumC6267oD04 ? f >= 0.1f : f <= 0.92f) {
                    if (f <= 0.7f) {
                        enumC6267oD04 = f < 0.3f ? EnumC6267oD0.N : null;
                    }
                    if (enumC6267oD04 == enumC6267oD03) {
                        c6517pD02 = C6517pD0.a(c6517pD02, 0);
                    }
                } else {
                    int i = c6517pD02.d + 1;
                    if (i >= 3) {
                        if (enumC6267oD03 == enumC6267oD04) {
                            enumC6267oD04 = EnumC6267oD0.N;
                        }
                        c6517pD02 = new C6517pD0(enumC6267oD04, null, 0, 14, 0);
                    } else {
                        c6517pD0 = C6517pD0.a(c6517pD02, i);
                        c6517pD02 = c6517pD0;
                    }
                }
            } else {
                if (f > 0.7f) {
                    enumC6267oD02 = EnumC6267oD0.O;
                } else if (f < 0.3f) {
                    enumC6267oD02 = EnumC6267oD0.N;
                } else {
                    enumC6267oD0 = null;
                    if (enumC6267oD0 != null) {
                        int i2 = c6517pD02.b == enumC6267oD0 ? 1 + c6517pD02.c : 1;
                        c6517pD0 = i2 >= (enumC6267oD0 != EnumC6267oD0.O ? 5 : 3) ? new C6517pD0(enumC6267oD0, null, 0, 14, 0) : new C6517pD0(null, enumC6267oD0, i2, 9, 0);
                        c6517pD02 = c6517pD0;
                    }
                }
                enumC6267oD0 = enumC6267oD02;
                if (enumC6267oD0 != null) {
                }
            }
        }
        if (c6517pD02.equals(this.M)) {
            return;
        }
        Object obj = this.M.a;
        EnumC6267oD0 enumC6267oD05 = c6517pD02.a;
        if (enumC6267oD05 != obj) {
            if (obj == null) {
                obj = "open";
            }
            this.b.l("STT language habit " + obj + " -> " + (enumC6267oD05 != null ? enumC6267oD05 : "open"));
        }
        this.M = c6517pD02;
        C4275gF2 c4275gF2 = this.L;
        SharedPreferences.Editor putString = ((SharedPreferences) c4275gF2.P).edit().putString("session", ((EnumC6267oD0) c4275gF2.O).name()).putString("habit", enumC6267oD05 != null ? enumC6267oD05.name() : null);
        EnumC6267oD0 enumC6267oD06 = c6517pD02.b;
        putString.putString("seen", enumC6267oD06 != null ? enumC6267oD06.name() : null).putInt("agree", c6517pD02.c).putInt("against", c6517pD02.d).apply();
    }

    public final void h(String str) {
        if (this.V || this.W) {
            return;
        }
        this.W = true;
        this.X = false;
        C8518xD2 c8518xD2 = this.i;
        synchronized (c8518xD2) {
            c8518xD2.f.clear();
            c8518xD2.h = 0L;
        }
        this.b.l("STT lost (hunter) cause=REFUSED reason=" + str);
        this.a.j(2, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x009a, code lost:
    
        if (r2 < r3.d) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x014b, code lost:
    
        if (r3.length() == 0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(C6495p72 c6495p72, int i, boolean z) {
        Object rk1;
        C2026Tm0 c2026Tm0;
        char c;
        String str;
        Boolean bool;
        String str2;
        Object obj;
        C7700tx0 c7700tx0;
        ArrayList arrayList;
        if (i != 0) {
            k(c6495p72, z);
            return;
        }
        C2130Um0 a = C6495p72.a(c6495p72, false, false);
        if (a == null) {
            a = m(c6495p72, EnumC2234Vm0.Q, z);
        }
        n("no_words", c6495p72, a, z);
        if (a == null) {
            return;
        }
        try {
            rk1 = this.a.f();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C7916uo2 c7916uo2 = (C7916uo2) rk1;
        long longValue = ((Number) this.c.a()).longValue();
        if (c7916uo2 != null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
            boolean z2 = c7916uo2.a;
            long j = c7916uo2.b;
            long j2 = this.D;
            long j3 = j2 == 0 ? -1L : longValue - j2;
            boolean z3 = c7916uo2.c;
            C6745q72 c6745q72 = C6745q72.a;
            AD0 ad0 = C6745q72.g;
            if (ad0 == null || (c2026Tm0 = ad0.g) == null) {
                c2026Tm0 = AbstractC2442Xm0.b;
            }
            if (a.b != EnumC2234Vm0.R && !z2 && !z3) {
                int C = AbstractC8195vw.C(a.a);
                if (C != 0) {
                    if (C != 1) {
                        throw new RuntimeException();
                    }
                } else if (!a.e) {
                    int i2 = a.d;
                    if (i2 >= c2026Tm0.c) {
                        if (a.c < c2026Tm0.b) {
                        }
                    }
                }
                if (j >= 0 && j <= c2026Tm0.m && (0 > j3 || j3 >= c2026Tm0.n)) {
                    c = 1;
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    boolean z4 = C6909qm2.c("heardSoundsTurn", new C1727Qp1[0]) != null;
                    if (c == 1 && !z4) {
                        c7700tx0 = AbstractC2442Xm0.e;
                        synchronized (c7700tx0) {
                            try {
                                c7700tx0.B(longValue);
                                ArrayList arrayList2 = (ArrayList) c7700tx0.P;
                                arrayList = new ArrayList(UK.t(arrayList2, 10));
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C1818Rm0) it.next()).a);
                                }
                                ((ArrayList) c7700tx0.P).clear();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        String R = SK.R(SK.E(SK.e0(a.a(), arrayList)), " ", null, null, null, 62);
                        C6909qm2 c6909qm22 = C6909qm2.a;
                        String c2 = C6909qm2.c("heardSoundsTurn", new C1727Qp1("sounds", R));
                        str = SK.R(AbstractC6140ni.v(new String[]{c2, c2 != null ? AbstractC1775Rb1.a.a(R, "", true, this.b) : null}), "\n\n", null, null, null, 62);
                    }
                    str = null;
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.b;
                    if (c != 1) {
                        bool = null;
                        str2 = "TURN";
                    } else if (c == 2) {
                        bool = null;
                        str2 = "CARRY";
                    } else {
                        if (c != 3) {
                            throw null;
                        }
                        str2 = "DROP";
                        bool = null;
                    }
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    long j4 = c7916uo2 == null ? c7916uo2.b : -2L;
                    Boolean valueOf = c7916uo2 == null ? Boolean.valueOf(c7916uo2.a) : bool;
                    Boolean valueOf2 = c7916uo2 == null ? Boolean.valueOf(c7916uo2.c) : bool;
                    if (c != 1) {
                        obj = Boolean.valueOf(str != null);
                    } else {
                        obj = "-";
                    }
                    StringBuilder n = AbstractC8195vw.n("HASI only decision=", lowerCase, " her_ms=", j4);
                    n.append(" speaking=");
                    n.append(valueOf);
                    n.append(" waiting=");
                    n.append(valueOf2);
                    n.append(" bundle=");
                    n.append(obj);
                    interfaceC0543Ff02.l(n.toString());
                    if (str == null) {
                        this.D = longValue;
                        this.a.i(str);
                        return;
                    } else {
                        if (c != 3) {
                            AbstractC2442Xm0.e.y(a, longValue);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        c = 2;
        C6909qm2 c6909qm23 = C6909qm2.a;
        if (C6909qm2.c("heardSoundsTurn", new C1727Qp1[0]) != null) {
        }
        if (c == 1) {
            c7700tx0 = AbstractC2442Xm0.e;
            synchronized (c7700tx0) {
            }
        }
        str = null;
        InterfaceC0543Ff0 interfaceC0543Ff022 = this.b;
        if (c != 1) {
        }
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        if (c7916uo2 == null) {
        }
        if (c7916uo2 == null) {
        }
        if (c7916uo2 == null) {
        }
        if (c != 1) {
        }
        StringBuilder n2 = AbstractC8195vw.n("HASI only decision=", lowerCase2, " her_ms=", j4);
        n2.append(" speaking=");
        n2.append(valueOf);
        n2.append(" waiting=");
        n2.append(valueOf2);
        n2.append(" bundle=");
        n2.append(obj);
        interfaceC0543Ff022.l(n2.toString());
        if (str == null) {
        }
    }

    public final Object k(C6495p72 c6495p72, boolean z) {
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
            C2130Um0 a = C6495p72.a(c6495p72, false, true);
            if (a == null) {
                a = m(c6495p72, EnumC2234Vm0.R, z);
            }
            n("over_her", c6495p72, a, z);
            if (a != null) {
                AbstractC2442Xm0.e.y(a, ((Number) this.c.a()).longValue());
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            return new RK1(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04b7 A[LOOP:11: B:226:0x04b1->B:228:0x04b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x057c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7926ur0 l(byte[] bArr, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        float f;
        float f2;
        long j;
        float[] fArr;
        C1727Qp1 c1727Qp1;
        C8176vr0 c8176vr0;
        int[] nativeRun;
        C5677lr0 c5677lr0;
        C1727Qp1 c1727Qp12;
        C1727Qp1 c1727Qp13;
        C5677lr0 c5677lr02;
        int i;
        int i2;
        C6017nD0 c6017nD0;
        float f3;
        int i3;
        C5677lr0 c5677lr03;
        C0332De1 c0332De1;
        ArrayList arrayList;
        int i4;
        List list;
        Iterator it;
        Iterator it2;
        C0883Im0 c0883Im0;
        LE0 le0;
        float[] fArr2;
        ArrayList arrayList2;
        float f4;
        int i5;
        ArrayList arrayList3;
        float f5;
        boolean z2;
        int i6 = 1;
        if (this.O == 0) {
            return null;
        }
        long longValue = ((Number) this.c.a()).longValue();
        int length = bArr.length / 2;
        float[] fArr3 = new float[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            fArr3[i7] = ((short) ((bArr[i8] & 255) | (bArr[i8 + 1] << 8))) / 32768.0f;
        }
        float e = DU2.e(fArr3);
        float a = DU2.a(fArr3, e);
        if (a != 1.0f) {
            for (int i9 = 0; i9 < length; i9++) {
                fArr3[i9] = fArr3[i9] * a;
            }
        }
        if (this.R) {
            f = e;
            float[] nativeRunLogprobs = HunterSttNative.nativeRunLogprobs(this.O, fArr3);
            if (nativeRunLogprobs != null) {
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(nativeRunLogprobs);
                }
                long length2 = bArr.length / 32;
                byte[] bArr2 = AbstractC6177nr0.a;
                float b = AbstractC6177nr0.b(nativeRunLogprobs, this.P, this.Q);
                int i10 = this.P;
                List list2 = this.Q;
                int i11 = i10 + 1;
                if (i10 <= 0 || nativeRunLogprobs.length % i11 != 0) {
                    i = 1;
                    i2 = 0;
                } else {
                    int length3 = nativeRunLogprobs.length / i11;
                    int i12 = -1;
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < length3) {
                        int i15 = 0;
                        while (i6 < i11) {
                            int i16 = i13 * i11;
                            if (nativeRunLogprobs[i16 + i6] > nativeRunLogprobs[i16 + i15]) {
                                i15 = i6;
                            }
                            i6++;
                            length3 = length3;
                        }
                        int i17 = length3;
                        if (i15 != i10 && i15 != i12 && !AbstractC6177nr0.h((String) SK.N(i15, list2))) {
                            i14++;
                        }
                        i13++;
                        i6 = 1;
                        i12 = i15;
                        length3 = i17;
                    }
                    i = i6;
                    i2 = i14;
                }
                C6517pD0 c6517pD0 = this.M;
                EnumC6267oD0 enumC6267oD0 = c6517pD0.a;
                if (enumC6267oD0 != null) {
                    if (c6517pD0.d >= i && i2 >= 12) {
                        EnumC6267oD0 enumC6267oD02 = EnumC6267oD0.O;
                        if ((enumC6267oD0 == enumC6267oD02 ? EnumC6267oD0.N : enumC6267oD02) != enumC6267oD02 ? b < 0.1f : b > 0.92f) {
                            z2 = true;
                            if (z2) {
                                EnumC6267oD0 enumC6267oD03 = EnumC6267oD0.O;
                                if (enumC6267oD0 == enumC6267oD03) {
                                    enumC6267oD03 = EnumC6267oD0.N;
                                }
                                enumC6267oD0 = enumC6267oD03;
                            }
                            c6017nD0 = new C6017nD0(enumC6267oD0, true);
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                    c6017nD0 = new C6017nD0(enumC6267oD0, true);
                } else if (i2 < 12) {
                    c6017nD0 = new C6017nD0(this.K, false);
                } else {
                    c6017nD0 = new C6017nD0(b > 0.7f ? EnumC6267oD0.O : EnumC6267oD0.N, false);
                }
                byte[] bArr3 = AbstractC6177nr0.a;
                int i18 = this.P;
                List list3 = this.Q;
                GE2 ge2 = z ? this.S : null;
                C0123Be0 c0123Be0 = z ? new C0123Be0((C0332De1) ((InterfaceC0439Ef0) this.T.P).a(), 2) : null;
                boolean z3 = c6017nD0.a == EnumC6267oD0.O;
                C5927mr0 c5927mr0 = new C5927mr0(z3 ? (byte) 2 : (byte) 3, c6017nD0.b ? 20.0f : 3.0f);
                C5677lr0 d = AbstractC6177nr0.d(nativeRunLogprobs, i18, list3, c5927mr0);
                if (d != null) {
                    C5677lr0 a2 = C5677lr0.a(d, null, z3, null, 0, 55);
                    if (ge2 == null) {
                        f2 = a;
                        f3 = b;
                        i3 = i2;
                        j = longValue;
                        fArr = fArr3;
                    } else {
                        int i19 = i18 + 1;
                        float[] fArr4 = new float[i19];
                        f2 = a;
                        int i20 = 0;
                        while (true) {
                            byte[] bArr4 = AbstractC6177nr0.a;
                            if (i20 >= i19) {
                                break;
                            }
                            int i21 = i19;
                            long j2 = longValue;
                            fArr4[i20] = AbstractC6177nr0.f((String) SK.N(i20, list3)) == c5927mr0.a ? c5927mr0.b : 0.0f;
                            i20++;
                            i19 = i21;
                            longValue = j2;
                        }
                        j = longValue;
                        RT e2 = WT.e(nativeRunLogprobs, i18, list3, ge2, fArr4, new UT(null, null, 1, false, 1));
                        if (e2 == null) {
                            f3 = b;
                            i3 = i2;
                            fArr = fArr3;
                            c0883Im0 = null;
                        } else {
                            ST st = (ST) SK.M(e2.a);
                            String str = st != null ? st.a : null;
                            if (str == null) {
                                str = "";
                            }
                            ArrayList N = q13.N(str);
                            if (c0123Be0 == null || (c0332De1 = (C0332De1) c0123Be0.O) == null || c0332De1.d <= 0) {
                                c0332De1 = null;
                            }
                            if (c0332De1 != null && !N.isEmpty()) {
                                Iterator it3 = N.iterator();
                                while (it3.hasNext()) {
                                    String str2 = (String) it3.next();
                                    int i22 = GE2.l;
                                    if (!(ge2.c(AbstractC4084fU2.c(str2)) != null)) {
                                        RT e3 = WT.e(nativeRunLogprobs, i18, list3, ge2, fArr4, new UT(c0332De1, null, 0, false, 12));
                                        if (e3 != null) {
                                            ST st2 = (ST) SK.M(e3.a);
                                            String str3 = st2 != null ? st2.a : null;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            ArrayList N2 = q13.N(str3);
                                            if (N.equals(N2) || N.isEmpty() || N2.isEmpty()) {
                                                f3 = b;
                                                i3 = i2;
                                                fArr = fArr3;
                                                le0 = new LE0(N, 0);
                                            } else if (N.size() > 400 || N2.size() > 400) {
                                                f3 = b;
                                                i3 = i2;
                                                fArr = fArr3;
                                                le0 = new LE0(N, 0);
                                            } else {
                                                int size = N.size();
                                                int size2 = N2.size();
                                                int i23 = size + 1;
                                                int[][] iArr = new int[i23];
                                                for (int i24 = 0; i24 < i23; i24++) {
                                                    iArr[i24] = new int[size2 + 1];
                                                }
                                                int i25 = -1;
                                                for (int i26 = size - 1; i25 < i26; i26--) {
                                                    int i27 = size2 - 1;
                                                    while (i25 < i27) {
                                                        iArr[i26][i27] = TX2.b(N.get(i26), N2.get(i27)) ? iArr[i26 + 1][i27 + 1] + 1 : Math.max(iArr[i26 + 1][i27], iArr[i26][i27 + 1]);
                                                        i27--;
                                                        i25 = -1;
                                                    }
                                                }
                                                ArrayList arrayList4 = new ArrayList(size);
                                                int i28 = 0;
                                                int i29 = 0;
                                                int i30 = 0;
                                                while (true) {
                                                    if (i28 >= size && i29 >= size2) {
                                                        break;
                                                    }
                                                    if (i28 >= size || i29 >= size2) {
                                                        fArr2 = fArr3;
                                                    } else {
                                                        fArr2 = fArr3;
                                                        if (TX2.b(N.get(i28), N2.get(i29))) {
                                                            arrayList4.add(N.get(i28));
                                                            i28++;
                                                            i29++;
                                                            fArr3 = fArr2;
                                                        }
                                                    }
                                                    int i31 = i28;
                                                    int i32 = i29;
                                                    ArrayList arrayList5 = N;
                                                    while (true) {
                                                        if (i31 >= size && i32 >= size2) {
                                                            i5 = i2;
                                                            break;
                                                        }
                                                        if (i31 < size && i32 < size2) {
                                                            i5 = i2;
                                                            if (TX2.b(arrayList5.get(i31), N2.get(i32))) {
                                                                break;
                                                            }
                                                            arrayList2 = arrayList5;
                                                            f4 = b;
                                                        } else {
                                                            arrayList2 = arrayList5;
                                                            f4 = b;
                                                            i5 = i2;
                                                        }
                                                        if (i32 >= size2 || (i31 < size && iArr[i31 + 1][i32] >= iArr[i31][i32 + 1])) {
                                                            i31++;
                                                        } else {
                                                            i32++;
                                                        }
                                                        b = f4;
                                                        i2 = i5;
                                                        arrayList5 = arrayList2;
                                                    }
                                                    List<String> subList = arrayList5.subList(i28, i31);
                                                    List subList2 = N2.subList(i29, i32);
                                                    String R = SK.R(subList2, "", null, null, null, 62);
                                                    if (!(!subList.isEmpty())) {
                                                        arrayList3 = arrayList5;
                                                        f5 = b;
                                                    } else if (!subList2.isEmpty()) {
                                                        if (!subList.isEmpty()) {
                                                            arrayList5 = arrayList5;
                                                            for (String str4 : subList) {
                                                                int i33 = GE2.l;
                                                                arrayList3 = arrayList5;
                                                                f5 = b;
                                                                if (ge2.c(AbstractC4084fU2.c(str4)) != null) {
                                                                    break;
                                                                }
                                                                b = f5;
                                                                arrayList5 = arrayList3;
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        f5 = b;
                                                        if (!subList2.isEmpty()) {
                                                            Iterator it4 = subList2.iterator();
                                                            while (it4.hasNext()) {
                                                                int a3 = c0332De1.a(0, (String) it4.next());
                                                                if (!Boolean.valueOf(a3 > 0 && c0332De1.c[a3]).booleanValue()) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        if (Float.valueOf(AbstractC8824yR2.n(AbstractC8824yR2.j(AbstractC8824yR2.h(SK.R(subList, "", null, null, null, 62))), AbstractC8824yR2.j(AbstractC8824yR2.h(R)))).floatValue() >= (R.length() <= 4 ? 0.75f : 0.6f)) {
                                                            arrayList4.addAll(subList2);
                                                            i30++;
                                                            b = f5;
                                                            i28 = i31;
                                                            i29 = i32;
                                                            fArr3 = fArr2;
                                                            i2 = i5;
                                                            N = arrayList3;
                                                        }
                                                    } else {
                                                        arrayList3 = arrayList5;
                                                        f5 = b;
                                                    }
                                                    arrayList4.addAll(subList);
                                                    b = f5;
                                                    i28 = i31;
                                                    i29 = i32;
                                                    fArr3 = fArr2;
                                                    i2 = i5;
                                                    N = arrayList3;
                                                }
                                                le0 = new LE0(arrayList4, i30);
                                                f3 = b;
                                                i3 = i2;
                                                fArr = fArr3;
                                            }
                                            List list4 = le0.a;
                                            i4 = le0.b;
                                            list = list4;
                                            ArrayList arrayList6 = new ArrayList(UK.t(list, 10));
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                arrayList6.add(AbstractC6177nr0.i((String) it.next()));
                                            }
                                            ArrayList arrayList7 = new ArrayList();
                                            it2 = arrayList6.iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                if (((String) next).length() > 0) {
                                                    arrayList7.add(next);
                                                }
                                            }
                                            c0883Im0 = new C0883Im0(SK.R(arrayList7, " ", null, null, null, 62), null, i4);
                                        } else {
                                            f3 = b;
                                            i3 = i2;
                                            fArr = fArr3;
                                            arrayList = N;
                                            i4 = 0;
                                            list = arrayList;
                                            ArrayList arrayList62 = new ArrayList(UK.t(list, 10));
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                            }
                                            ArrayList arrayList72 = new ArrayList();
                                            it2 = arrayList62.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            c0883Im0 = new C0883Im0(SK.R(arrayList72, " ", null, null, null, 62), null, i4);
                                        }
                                    }
                                }
                            }
                            f3 = b;
                            i3 = i2;
                            fArr = fArr3;
                            arrayList = N;
                            i4 = 0;
                            list = arrayList;
                            ArrayList arrayList622 = new ArrayList(UK.t(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList722 = new ArrayList();
                            it2 = arrayList622.iterator();
                            while (it2.hasNext()) {
                            }
                            c0883Im0 = new C0883Im0(SK.R(arrayList722, " ", null, null, null, 62), null, i4);
                        }
                        if (c0883Im0 != null) {
                            c0883Im0.getClass();
                            c5677lr03 = C5677lr0.a(a2, c0883Im0.b, false, null, c0883Im0.a, 14);
                        }
                    }
                    c5677lr03 = a2;
                } else {
                    f2 = a;
                    f3 = b;
                    i3 = i2;
                    j = longValue;
                    fArr = fArr3;
                    c5677lr03 = null;
                }
                c1727Qp1 = c5677lr03 != null ? new C1727Qp1(c5677lr03, new C1727Qp1(Float.valueOf(f3), Integer.valueOf(i3))) : null;
                if (c1727Qp1 != null || (c5677lr02 = (C5677lr0) c1727Qp1.N) == null) {
                    c8176vr0 = this;
                    nativeRun = HunterSttNative.nativeRun(c8176vr0.O, fArr, c8176vr0.P);
                    if (nativeRun == null) {
                        byte[] bArr5 = AbstractC6177nr0.a;
                        c5677lr0 = new C5677lr0(AbstractC6177nr0.c(nativeRun, c8176vr0.Q), HunterSttNative.nativeLastConfidence(c8176vr0.O), 0, 60);
                    } else {
                        c5677lr0 = null;
                    }
                } else {
                    c8176vr0 = this;
                    c5677lr0 = c5677lr02;
                }
                if (c5677lr0 != null) {
                    int i34 = c8176vr0.U + 1;
                    c8176vr0.U = i34;
                    c8176vr0.b.l("STT hunter run failed (" + i34 + " in a row)");
                    if (c8176vr0.U < 3) {
                        return null;
                    }
                    c8176vr0.h("model runs keep failing");
                    return null;
                }
                c8176vr0.U = 0;
                C8518xD2 c8518xD2 = c8176vr0.i;
                long length4 = bArr.length / 32;
                long longValue2 = ((Number) c8176vr0.c.a()).longValue() - j;
                synchronized (c8518xD2) {
                    if (length4 >= 1000 && longValue2 > 0) {
                        c8518xD2.i.h(Double.valueOf(longValue2 / length4));
                        while (true) {
                            C3886ei c3886ei = c8518xD2.i;
                            if (c3886ei.P <= 5) {
                                break;
                            }
                            c3886ei.o();
                        }
                    }
                }
                String str5 = c5677lr0.a;
                float f6 = c5677lr0.b;
                float log10 = (float) (Math.log10(Math.max(f2, 1.0E-6f)) * 20);
                int i35 = c5677lr0.c;
                boolean z4 = c5677lr0.d;
                float floatValue = (c1727Qp1 == null || (c1727Qp13 = (C1727Qp1) c1727Qp1.O) == null) ? 0.0f : ((Number) c1727Qp13.N).floatValue();
                int intValue = (c1727Qp1 == null || (c1727Qp12 = (C1727Qp1) c1727Qp1.O) == null) ? 0 : ((Number) c1727Qp12.O).intValue();
                boolean z5 = (!z || c1727Qp1 == null || c8176vr0.S == null) ? false : true;
                c5677lr0.getClass();
                return new C7926ur0(str5, f6, f, log10, i35, z4, floatValue, intValue, z5, null, c5677lr0.e);
            }
        } else {
            f = e;
        }
        f2 = a;
        j = longValue;
        fArr = fArr3;
        c1727Qp1 = null;
        if (c1727Qp1 != null) {
        }
        c8176vr0 = this;
        nativeRun = HunterSttNative.nativeRun(c8176vr0.O, fArr, c8176vr0.P);
        if (nativeRun == null) {
        }
        if (c5677lr0 != null) {
        }
    }

    public final void n(String str, C6495p72 c6495p72, C2130Um0 c2130Um0, boolean z) {
        String format = Float.isNaN(c6495p72.d) ? "-" : String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6495p72.d)}, 1));
        String format2 = Float.isNaN(c6495p72.e) ? "-" : String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(c6495p72.e)}, 1));
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
        long j = c6495p72.b;
        int size = c6495p72.a.size();
        int i = c6495p72.c;
        C6745q72 c6745q72 = C6745q72.a;
        int i2 = C6745q72.i;
        Object obj = c2130Um0 == null ? "none" : c2130Um0;
        StringBuilder n = AbstractC8195vw.n("HASI ", str, " clip_ms=", j);
        n.append(" windows=");
        n.append(size);
        n.append(" late=");
        n.append(i);
        n.append(" skipped=");
        n.append(i2);
        n.append(" best=");
        n.append(format);
        n.append(" head=");
        n.append(format2);
        n.append(" stt_laugh=");
        n.append(z);
        n.append(" sound=");
        n.append(obj);
        interfaceC0543Ff0.l(n.toString());
        if ((c2130Um0 != null ? c2130Um0.a : 0) == 1) {
            try {
                InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                InterfaceC0543Ff0 interfaceC0543Ff03 = AbstractC2442Xm0.a;
                if (interfaceC0543Ff03 != null) {
                    interfaceC0543Ff03.l(c2130Um0.b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void o(C6495p72 c6495p72, String str) {
        if (c6495p72 != null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
            try {
                C2130Um0 a = C6495p72.a(c6495p72, true, false);
                if (a != null) {
                    AbstractC2442Xm0.e.H(str, a, ((Number) this.c.a()).longValue());
                }
                n("words", c6495p72, a, false);
            } catch (Throwable unused) {
            }
        }
    }
}
