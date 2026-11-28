package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: yw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8945yw implements InterfaceC1030Jx {
    public final C0454Ej N;
    public final C4452gy O;
    public final ExecutorC3081bU1 P;
    public final C4275gF2 Q;
    public final C4275gF2 R;
    public final C6446ow S;
    public final C8695xw T;
    public final C0090Aw U;
    public CameraDevice V;
    public int W;
    public C7707tz X;
    public final LinkedHashMap Y;
    public final C7945uw Z;
    public final C8861yb a0;
    public final C7203ry b0;
    public final HashSet c0;
    public C6484p5 d0;
    public final C4911in1 e0;
    public final TO0 f0;
    public final HashSet g0;
    public InterfaceC7449sx h0;
    public final Object i0;
    public boolean j0;
    public final C8349wY k0;
    public final C4804iM1 l0;
    public volatile int m0 = 1;

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, in1] */
    public C8945yw(C4452gy c4452gy, String str, C0090Aw c0090Aw, C8861yb c8861yb, C7203ry c7203ry, Executor executor, Handler handler, C8349wY c8349wY) {
        Object obj;
        C5994n71 c5994n71;
        C4275gF2 c4275gF2 = new C4275gF2(10);
        this.Q = c4275gF2;
        this.W = 0;
        new AtomicInteger(0);
        this.Y = new LinkedHashMap();
        this.c0 = new HashSet();
        this.g0 = new HashSet();
        this.h0 = AbstractC7699tx.a;
        this.i0 = new Object();
        this.j0 = false;
        this.O = c4452gy;
        this.a0 = c8861yb;
        this.b0 = c7203ry;
        ScheduledExecutorServiceC3653dm0 scheduledExecutorServiceC3653dm0 = new ScheduledExecutorServiceC3653dm0(handler);
        ExecutorC3081bU1 executorC3081bU1 = new ExecutorC3081bU1(executor);
        this.P = executorC3081bU1;
        this.T = new C8695xw(this, executorC3081bU1, scheduledExecutorServiceC3653dm0);
        this.N = new C0454Ej(str);
        ((C7371sd1) c4275gF2.O).i(new QJ0(EnumC0926Ix.CLOSED));
        C4275gF2 c4275gF22 = new C4275gF2(c7203ry);
        this.R = c4275gF22;
        ?? obj2 = new Object();
        obj2.b = new Object();
        obj2.c = new LinkedHashSet();
        obj2.d = new LinkedHashSet();
        obj2.e = new LinkedHashSet();
        obj2.f = new C0302Cx((C4911in1) obj2);
        obj2.a = executorC3081bU1;
        this.e0 = obj2;
        this.k0 = c8349wY;
        try {
            C7199rx b = c4452gy.b(str);
            C6446ow c6446ow = new C6446ow(b, executorC3081bU1, new C7695tw(this), c0090Aw.h);
            this.S = c6446ow;
            this.U = c0090Aw;
            c0090Aw.o(c6446ow);
            C7371sd1 c7371sd1 = (C7371sd1) c4275gF22.P;
            C9195zw c9195zw = c0090Aw.f;
            OJ0 oj0 = c9195zw.m;
            XM1 xm1 = c9195zw.l;
            if (oj0 != null && (c5994n71 = (C5994n71) xm1.e(oj0)) != null) {
                c5994n71.N.g(c5994n71);
            }
            c9195zw.m = c7371sd1;
            N2 n2 = new N2(c9195zw, 4);
            if (c7371sd1 == null) {
                throw new NullPointerException("source cannot be null");
            }
            C5994n71 c5994n712 = new C5994n71(c7371sd1, n2);
            UM1 d = xm1.d(c7371sd1);
            if (d != null) {
                obj = d.O;
            } else {
                UM1 um1 = new UM1(c7371sd1, c5994n712);
                xm1.Q++;
                UM1 um12 = xm1.O;
                if (um12 == null) {
                    xm1.N = um1;
                    xm1.O = um1;
                } else {
                    um12.P = um1;
                    um1.Q = um12;
                    xm1.O = um1;
                }
                obj = null;
            }
            C5994n71 c5994n713 = (C5994n71) obj;
            if (c5994n713 != null && c5994n713.O != n2) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (c9195zw.c > 0) {
                c7371sd1.d(c5994n712);
            }
            this.l0 = C4804iM1.x(b);
            this.X = w();
            this.f0 = new TO0(executorC3081bU1, scheduledExecutorServiceC3653dm0, handler, obj2, c0090Aw.h, MX.a);
            C7945uw c7945uw = new C7945uw(this, str);
            this.Z = c7945uw;
            C4804iM1 c4804iM1 = new C4804iM1(this, 10);
            synchronized (c7203ry.b) {
                AbstractC9082zT2.h("Camera is already registered: " + this, !c7203ry.e.containsKey(this));
                c7203ry.e.put(this, new C6704py(executorC3081bU1, c4804iM1, c7945uw));
            }
            c4452gy.a.v(executorC3081bU1, c7945uw);
        } catch (C2944ax e) {
            throw new Exception(e);
        }
    }

    public static ArrayList E(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            String u = u(abstractC5933ms2);
            Class<?> cls = abstractC5933ms2.getClass();
            C4836iU1 c4836iU1 = abstractC5933ms2.l;
            InterfaceC6683ps2 interfaceC6683ps2 = abstractC5933ms2.f;
            C1086Kl c1086Kl = abstractC5933ms2.g;
            arrayList2.add(new C1913Sk(u, cls, c4836iU1, interfaceC6683ps2, c1086Kl != null ? c1086Kl.a : null));
        }
        return arrayList2;
    }

    public static String s(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    public static String t(C6484p5 c6484p5) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        c6484p5.getClass();
        sb.append(c6484p5.hashCode());
        return sb.toString();
    }

    public static String u(AbstractC5933ms2 abstractC5933ms2) {
        return abstractC5933ms2.g() + abstractC5933ms2.hashCode();
    }

    public final void A() {
        if (this.d0 != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.d0.getClass();
            sb.append(this.d0.hashCode());
            String sb2 = sb.toString();
            C0454Ej c0454Ej = this.N;
            LinkedHashMap linkedHashMap = c0454Ej.a;
            if (linkedHashMap.containsKey(sb2)) {
                C6183ns2 c6183ns2 = (C6183ns2) linkedHashMap.get(sb2);
                c6183ns2.c = false;
                if (!c6183ns2.d) {
                    linkedHashMap.remove(sb2);
                }
            }
            StringBuilder sb3 = new StringBuilder("MeteringRepeating");
            this.d0.getClass();
            sb3.append(this.d0.hashCode());
            String sb4 = sb3.toString();
            LinkedHashMap linkedHashMap2 = c0454Ej.a;
            if (linkedHashMap2.containsKey(sb4)) {
                C6183ns2 c6183ns22 = (C6183ns2) linkedHashMap2.get(sb4);
                c6183ns22.d = false;
                if (!c6183ns22.c) {
                    linkedHashMap2.remove(sb4);
                }
            }
            C6484p5 c6484p5 = this.d0;
            C5447kw0 c5447kw0 = (C5447kw0) c6484p5.b;
            if (c5447kw0 != null) {
                c5447kw0.a();
            }
            c6484p5.b = null;
            this.d0 = null;
        }
    }

    public final void B() {
        C4836iU1 c4836iU1;
        List unmodifiableList;
        AbstractC9082zT2.h(null, this.X != null);
        toString();
        C7707tz c7707tz = this.X;
        synchronized (c7707tz.a) {
            c4836iU1 = c7707tz.g;
        }
        synchronized (c7707tz.a) {
            unmodifiableList = Collections.unmodifiableList(c7707tz.b);
        }
        C7707tz w = w();
        this.X = w;
        w.j(c4836iU1);
        this.X.f(unmodifiableList);
        z(c7707tz);
    }

    public final void C(int i) {
        D(i, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(int i, C2121Uk c2121Uk, boolean z) {
        EnumC0926Ix enumC0926Ix;
        EnumC0926Ix enumC0926Ix2;
        boolean z2;
        C6704py c6704py;
        HashMap hashMap;
        C2017Tk c2017Tk;
        toString();
        this.m0 = i;
        switch (AbstractC8195vw.C(i)) {
            case 0:
                enumC0926Ix = EnumC0926Ix.CLOSED;
                break;
            case 1:
                enumC0926Ix = EnumC0926Ix.PENDING_OPEN;
                break;
            case 2:
            case 6:
                enumC0926Ix = EnumC0926Ix.OPENING;
                break;
            case 3:
                enumC0926Ix = EnumC0926Ix.OPEN;
                break;
            case 4:
                enumC0926Ix = EnumC0926Ix.CONFIGURED;
                break;
            case 5:
                enumC0926Ix = EnumC0926Ix.CLOSING;
                break;
            case 7:
                enumC0926Ix = EnumC0926Ix.RELEASING;
                break;
            case 8:
                enumC0926Ix = EnumC0926Ix.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: ".concat(AbstractC5894mj.x(i)));
        }
        C7203ry c7203ry = this.b0;
        synchronized (c7203ry.b) {
            try {
                int i2 = c7203ry.f;
                if (enumC0926Ix == EnumC0926Ix.RELEASED) {
                    C6704py c6704py2 = (C6704py) c7203ry.e.remove(this);
                    if (c6704py2 != null) {
                        c7203ry.b();
                        enumC0926Ix2 = c6704py2.a;
                    } else {
                        enumC0926Ix2 = null;
                    }
                } else {
                    C6704py c6704py3 = (C6704py) c7203ry.e.get(this);
                    AbstractC9082zT2.g(c6704py3, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
                    EnumC0926Ix enumC0926Ix3 = c6704py3.a;
                    c6704py3.a = enumC0926Ix;
                    EnumC0926Ix enumC0926Ix4 = EnumC0926Ix.OPENING;
                    if (enumC0926Ix == enumC0926Ix4) {
                        if (!enumC0926Ix.N && enumC0926Ix3 != enumC0926Ix4) {
                            z2 = false;
                            AbstractC9082zT2.h("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", z2);
                        }
                        z2 = true;
                        AbstractC9082zT2.h("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", z2);
                    }
                    if (enumC0926Ix3 != enumC0926Ix) {
                        c7203ry.b();
                    }
                    enumC0926Ix2 = enumC0926Ix3;
                }
                if (enumC0926Ix2 != enumC0926Ix) {
                    if (c7203ry.d.N == 2 && enumC0926Ix == EnumC0926Ix.CONFIGURED) {
                        String f = c7203ry.d.f(((C0090Aw) h()).a);
                        if (f != null) {
                            c6704py = c7203ry.a(f);
                            if (i2 >= 1 && c7203ry.f > 0) {
                                hashMap = new HashMap();
                                for (Map.Entry entry : c7203ry.e.entrySet()) {
                                    if (((C6704py) entry.getValue()).a == EnumC0926Ix.PENDING_OPEN) {
                                        hashMap.put((InterfaceC2689Zw) entry.getKey(), (C6704py) entry.getValue());
                                    }
                                }
                            } else if (enumC0926Ix == EnumC0926Ix.PENDING_OPEN || c7203ry.f <= 0) {
                                hashMap = null;
                            } else {
                                hashMap = new HashMap();
                                hashMap.put(this, (C6704py) c7203ry.e.get(this));
                            }
                            if (hashMap != null && !z) {
                                hashMap.remove(this);
                            }
                            if (hashMap != null) {
                                for (C6704py c6704py4 : hashMap.values()) {
                                    c6704py4.getClass();
                                    try {
                                        Executor executor = c6704py4.b;
                                        InterfaceC6954qy interfaceC6954qy = c6704py4.d;
                                        Objects.requireNonNull(interfaceC6954qy);
                                        executor.execute(new Q9((C7945uw) interfaceC6954qy, 10));
                                    } catch (RejectedExecutionException unused) {
                                    }
                                }
                            }
                            if (c6704py != null) {
                                try {
                                    Executor executor2 = c6704py.b;
                                    C4804iM1 c4804iM1 = c6704py.c;
                                    Objects.requireNonNull(c4804iM1);
                                    executor2.execute(new Q9(c4804iM1, 11));
                                } catch (RejectedExecutionException unused2) {
                                }
                            }
                        }
                    }
                    c6704py = null;
                    if (i2 >= 1) {
                    }
                    if (enumC0926Ix == EnumC0926Ix.PENDING_OPEN) {
                    }
                    hashMap = null;
                    if (hashMap != null) {
                        hashMap.remove(this);
                    }
                    if (hashMap != null) {
                    }
                    if (c6704py != null) {
                    }
                }
            } finally {
            }
        }
        ((C7371sd1) this.Q.O).i(new QJ0(enumC0926Ix));
        C4275gF2 c4275gF2 = this.R;
        c4275gF2.getClass();
        switch (enumC0926Ix.ordinal()) {
            case 0:
                C7203ry c7203ry2 = (C7203ry) c4275gF2.O;
                synchronized (c7203ry2.b) {
                    Iterator it = c7203ry2.e.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c2017Tk = new C2017Tk(1, null);
                        } else if (((C6704py) ((Map.Entry) it.next()).getValue()).a == EnumC0926Ix.CLOSING) {
                            c2017Tk = new C2017Tk(2, null);
                        }
                    }
                }
                break;
            case 1:
                c2017Tk = new C2017Tk(2, c2121Uk);
                break;
            case 2:
            case 3:
                c2017Tk = new C2017Tk(3, c2121Uk);
                break;
            case 4:
            case 6:
                c2017Tk = new C2017Tk(4, c2121Uk);
                break;
            case 5:
            case 7:
                c2017Tk = new C2017Tk(5, c2121Uk);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + enumC0926Ix);
        }
        c2017Tk.toString();
        enumC0926Ix.toString();
        Objects.toString(c2121Uk);
        if (Objects.equals((C2017Tk) ((C7371sd1) c4275gF2.P).c(), c2017Tk)) {
            return;
        }
        c2017Tk.toString();
        ((C7371sd1) c4275gF2.P).i(c2017Tk);
    }

    public final void F(ArrayList arrayList) {
        Size size;
        boolean isEmpty = this.N.b().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1913Sk c1913Sk = (C1913Sk) it.next();
            if (!this.N.d(c1913Sk.a)) {
                C0454Ej c0454Ej = this.N;
                String str = c1913Sk.a;
                C4836iU1 c4836iU1 = c1913Sk.c;
                InterfaceC6683ps2 interfaceC6683ps2 = c1913Sk.d;
                LinkedHashMap linkedHashMap = c0454Ej.a;
                C6183ns2 c6183ns2 = (C6183ns2) linkedHashMap.get(str);
                if (c6183ns2 == null) {
                    c6183ns2 = new C6183ns2(c4836iU1, interfaceC6683ps2);
                    linkedHashMap.put(str, c6183ns2);
                }
                c6183ns2.c = true;
                arrayList2.add(c1913Sk.a);
                if (c1913Sk.b == ZB1.class && (size = c1913Sk.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        TextUtils.join(", ", arrayList2);
        toString();
        if (isEmpty) {
            this.S.o(true);
            C6446ow c6446ow = this.S;
            synchronized (c6446ow.P) {
                c6446ow.a0++;
            }
        }
        o();
        J();
        I();
        B();
        if (this.m0 == 4) {
            y();
        } else {
            int C = AbstractC8195vw.C(this.m0);
            if (C == 0 || C == 1) {
                G(false);
            } else if (C != 5) {
                toString();
            } else {
                C(7);
                if (!v() && this.W == 0) {
                    AbstractC9082zT2.h("Camera Device should be open if session close is not complete", this.V != null);
                    C(4);
                    y();
                }
            }
        }
        if (rational != null) {
            this.S.T.getClass();
        }
    }

    public final void G(boolean z) {
        toString();
        if (this.b0.c(this)) {
            x(z);
        } else {
            toString();
            C(2);
        }
    }

    public final void H(boolean z) {
        toString();
        if (this.Z.b && this.b0.c(this)) {
            x(z);
        } else {
            toString();
            C(2);
        }
    }

    public final void I() {
        C0454Ej c0454Ej = this.N;
        c0454Ej.getClass();
        C4585hU1 c4585hU1 = new C4585hU1();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : c0454Ej.a.entrySet()) {
            C6183ns2 c6183ns2 = (C6183ns2) entry.getValue();
            if (c6183ns2.d && c6183ns2.c) {
                String str = (String) entry.getKey();
                c4585hU1.a(c6183ns2.a);
                arrayList.add(str);
            }
        }
        arrayList.toString();
        boolean z = c4585hU1.j && c4585hU1.i;
        C6446ow c6446ow = this.S;
        if (!z) {
            c6446ow.h0 = 1;
            c6446ow.T.c = 1;
            c6446ow.Z.g = 1;
            this.X.j(c6446ow.e());
            return;
        }
        int i = c4585hU1.b().f.c;
        c6446ow.h0 = i;
        c6446ow.T.c = i;
        c6446ow.Z.g = i;
        c4585hU1.a(c6446ow.e());
        this.X.j(c4585hU1.b());
    }

    public final void J() {
        Iterator it = this.N.c().iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= ((Boolean) ((InterfaceC6683ps2) it.next()).d(InterfaceC6683ps2.J, Boolean.FALSE)).booleanValue();
        }
        this.S.X.c = z;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void b(boolean z) {
        this.P.execute(new RunnableC3890ej(this, z, 3));
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void c(InterfaceC7449sx interfaceC7449sx) {
        if (interfaceC7449sx == null) {
            interfaceC7449sx = AbstractC7699tx.a;
        }
        AbstractC8232w42.l(interfaceC7449sx.d(InterfaceC7449sx.c, null));
        this.h0 = interfaceC7449sx;
        synchronized (this.i0) {
        }
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void d(AbstractC5933ms2 abstractC5933ms2) {
        abstractC5933ms2.getClass();
        this.P.execute(new RunnableC7445sw(this, u(abstractC5933ms2), abstractC5933ms2.l, abstractC5933ms2.f, 0));
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void e(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        C6446ow c6446ow = this.S;
        synchronized (c6446ow.P) {
            c6446ow.a0++;
        }
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            String u = u(abstractC5933ms2);
            HashSet hashSet = this.g0;
            if (!hashSet.contains(u)) {
                hashSet.add(u);
                abstractC5933ms2.t();
                abstractC5933ms2.r();
            }
        }
        try {
            this.P.execute(new RunnableC7195rw(this, new ArrayList(E(arrayList)), 0));
        } catch (RejectedExecutionException unused) {
            toString();
            c6446ow.b();
        }
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(E(arrayList2));
        Iterator it = new ArrayList(arrayList2).iterator();
        while (it.hasNext()) {
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            String u = u(abstractC5933ms2);
            HashSet hashSet = this.g0;
            if (hashSet.contains(u)) {
                abstractC5933ms2.u();
                hashSet.remove(u);
            }
        }
        this.P.execute(new RunnableC7195rw(this, arrayList3, 1));
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC0822Hx h() {
        return this.U;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void i(AbstractC5933ms2 abstractC5933ms2) {
        abstractC5933ms2.getClass();
        this.P.execute(new RunnableC7445sw(this, u(abstractC5933ms2), abstractC5933ms2.l, abstractC5933ms2.f, 2));
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC3888ei1 j() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC8199vx k() {
        return this.S;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void l(AbstractC5933ms2 abstractC5933ms2) {
        abstractC5933ms2.getClass();
        this.P.execute(new D7(16, this, u(abstractC5933ms2)));
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC7449sx m() {
        return this.h0;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void n(AbstractC5933ms2 abstractC5933ms2) {
        abstractC5933ms2.getClass();
        this.P.execute(new RunnableC7445sw(this, u(abstractC5933ms2), abstractC5933ms2.l, abstractC5933ms2.f, 1));
    }

    public final void o() {
        C0454Ej c0454Ej = this.N;
        C4836iU1 b = c0454Ej.a().b();
        C5458kz c5458kz = b.f;
        int size = Collections.unmodifiableList(c5458kz.a).size();
        int size2 = b.b().size();
        if (b.b().isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(c5458kz.a).isEmpty()) {
            if (size2 == 1 && size == 1) {
                A();
                return;
            } else {
                if (size >= 2) {
                    A();
                    return;
                }
                return;
            }
        }
        if (this.d0 == null) {
            this.d0 = new C6484p5(this.U.b, this.k0, new C6696pw(this));
        }
        C6484p5 c6484p5 = this.d0;
        if (c6484p5 != null) {
            String t = t(c6484p5);
            C6484p5 c6484p52 = this.d0;
            C4836iU1 c4836iU1 = (C4836iU1) c6484p52.c;
            LinkedHashMap linkedHashMap = c0454Ej.a;
            C6183ns2 c6183ns2 = (C6183ns2) linkedHashMap.get(t);
            if (c6183ns2 == null) {
                c6183ns2 = new C6183ns2(c4836iU1, (J91) c6484p52.d);
                linkedHashMap.put(t, c6183ns2);
            }
            c6183ns2.c = true;
            C6484p5 c6484p53 = this.d0;
            C4836iU1 c4836iU12 = (C4836iU1) c6484p53.c;
            C6183ns2 c6183ns22 = (C6183ns2) linkedHashMap.get(t);
            if (c6183ns22 == null) {
                c6183ns22 = new C6183ns2(c4836iU12, (J91) c6484p53.d);
                linkedHashMap.put(t, c6183ns22);
            }
            c6183ns22.d = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        C7707tz c7707tz;
        ArrayList arrayList;
        AbstractC9082zT2.h("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + AbstractC5894mj.x(this.m0) + " (error: " + s(this.W) + ")", this.m0 == 6 || this.m0 == 8 || (this.m0 == 7 && this.W != 0));
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) this.U.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            num.getClass();
            if (num.intValue() == 2 && this.W == 0) {
                C7707tz c7707tz2 = new C7707tz(this.l0);
                this.c0.add(c7707tz2);
                B();
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                D7 d7 = new D7(15, surface, surfaceTexture);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                C0120Bd1 g = C0120Bd1.g();
                Range range = C1086Kl.e;
                ArrayList arrayList2 = new ArrayList();
                C1679Qd1 a = C1679Qd1.a();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                C5447kw0 c5447kw0 = new C5447kw0(surface);
                V10 v10 = V10.d;
                C6484p5 a2 = C0774Hl.a(c5447kw0);
                a2.f = v10;
                linkedHashSet.add(a2.h());
                toString();
                ArrayList arrayList7 = new ArrayList(linkedHashSet);
                ArrayList arrayList8 = new ArrayList(arrayList3);
                ArrayList arrayList9 = new ArrayList(arrayList4);
                ArrayList arrayList10 = new ArrayList(arrayList6);
                ArrayList arrayList11 = new ArrayList(arrayList5);
                ArrayList arrayList12 = new ArrayList(hashSet);
                C7411sn1 e = C7411sn1.e(g);
                ArrayList arrayList13 = new ArrayList(arrayList2);
                C8380wf2 c8380wf2 = C8380wf2.b;
                ArrayMap arrayMap = new ArrayMap();
                Iterator it = a.a.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str = (String) it.next();
                    arrayMap.put(str, a.a.get(str));
                    arrayList10 = arrayList10;
                    it = it2;
                }
                C4836iU1 c4836iU1 = new C4836iU1(arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, new C5458kz(arrayList12, e, 1, range, arrayList13, false, new C8380wf2(arrayMap), null), null);
                CameraDevice cameraDevice = this.V;
                cameraDevice.getClass();
                c7707tz2.i(c4836iU1, cameraDevice, this.f0.b()).a(new RunnableC6946qw(this, c7707tz2, c5447kw0, d7, 0), this.P);
                c7707tz = this.X;
                synchronized (c7707tz.a) {
                    try {
                        if (c7707tz.b.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(c7707tz.b);
                            c7707tz.b.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (arrayList != null) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Iterator it4 = ((C5458kz) it3.next()).e.iterator();
                        while (it4.hasNext()) {
                            ((AbstractC3195bx) it4.next()).a();
                        }
                    }
                    return;
                }
                return;
            }
        }
        B();
        c7707tz = this.X;
        synchronized (c7707tz.a) {
        }
    }

    public final CameraDevice.StateCallback q() {
        ArrayList arrayList = new ArrayList(this.N.a().b().b);
        arrayList.add((C0302Cx) this.e0.f);
        arrayList.add(this.T);
        return arrayList.isEmpty() ? new CameraDevice.StateCallback() : arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new C0302Cx(arrayList);
    }

    public final void r() {
        AbstractC9082zT2.h(null, this.m0 == 8 || this.m0 == 6);
        AbstractC9082zT2.h(null, this.Y.isEmpty());
        this.V = null;
        if (this.m0 == 6) {
            C(1);
            return;
        }
        this.O.a.x(this.Z);
        C(9);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.U.a);
    }

    public final boolean v() {
        return this.Y.isEmpty() && this.c0.isEmpty();
    }

    public final C7707tz w() {
        C7707tz c7707tz;
        synchronized (this.i0) {
            c7707tz = new C7707tz(this.l0);
        }
        return c7707tz;
    }

    public final void x(boolean z) {
        C8695xw c8695xw = this.T;
        if (!z) {
            c8695xw.e.N = -1L;
        }
        c8695xw.a();
        toString();
        C(3);
        try {
            C4452gy c4452gy = this.O;
            c4452gy.a.t(this.U.a, this.P, q());
        } catch (C2944ax e) {
            e.getMessage();
            toString();
            if (e.N != 10001) {
                return;
            }
            D(1, new C2121Uk(7, e), true);
        } catch (SecurityException e2) {
            e2.getMessage();
            toString();
            C(7);
            c8695xw.b();
        }
    }

    public final void y() {
        AbstractC9082zT2.h(null, this.m0 == 4);
        C4585hU1 a = this.N.a();
        if (!a.j || !a.i) {
            toString();
            return;
        }
        if (!this.b0.d(this.V.getId(), this.a0.f(this.V.getId()))) {
            int i = this.a0.N;
            toString();
            return;
        }
        HashMap hashMap = new HashMap();
        Collection<C4836iU1> b = this.N.b();
        Collection c = this.N.c();
        C2641Zk c2641Zk = AbstractC1356Na2.a;
        ArrayList arrayList = new ArrayList(c);
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C4836iU1 c4836iU1 = (C4836iU1) it.next();
            InterfaceC5814mP interfaceC5814mP = c4836iU1.f.b;
            C2641Zk c2641Zk2 = AbstractC1356Na2.a;
            if (interfaceC5814mP.a(c2641Zk2) && c4836iU1.b().size() != 1) {
                String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(c4836iU1.b().size()));
                break;
            }
            if (c4836iU1.f.b.a(c2641Zk2)) {
                int i2 = 0;
                for (C4836iU1 c4836iU12 : b) {
                    if (((InterfaceC6683ps2) arrayList.get(i2)).l() == EnumC7182rs2.S) {
                        hashMap.put((AbstractC4842iW) c4836iU12.b().get(0), 1L);
                    } else if (c4836iU12.f.b.a(c2641Zk2)) {
                        hashMap.put((AbstractC4842iW) c4836iU12.b().get(0), (Long) c4836iU12.f.b.h(c2641Zk2));
                    }
                    i2++;
                }
            }
        }
        C7707tz c7707tz = this.X;
        synchronized (c7707tz.a) {
            c7707tz.o = hashMap;
        }
        C7707tz c7707tz2 = this.X;
        C4836iU1 b2 = a.b();
        CameraDevice cameraDevice = this.V;
        cameraDevice.getClass();
        OJ2.a(c7707tz2.i(b2, cameraDevice, this.f0.b()), new C7695tw(this), this.P);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x00c0. Please report as an issue. */
    public final InterfaceFutureC8790yJ0 z(C7707tz c7707tz) {
        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0;
        synchronized (c7707tz.a) {
            int C = AbstractC8195vw.C(c7707tz.l);
            if (C == 0) {
                throw new IllegalStateException("close() should not be possible in state: ".concat(AbstractC6454oy.l(c7707tz.l)));
            }
            if (C != 1) {
                if (C != 2) {
                    if (C != 3) {
                        if (C == 4) {
                            if (c7707tz.g != null) {
                                C0510Ex c0510Ex = c7707tz.i;
                                c0510Ex.getClass();
                                List unmodifiableList = Collections.unmodifiableList(new ArrayList(c0510Ex.a));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = unmodifiableList.iterator();
                                while (it.hasNext()) {
                                    AbstractC8232w42.l(it.next());
                                    arrayList.add(null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = arrayList.iterator();
                                if (it2.hasNext()) {
                                    AbstractC8232w42.l(it2.next());
                                    throw null;
                                }
                                if (!arrayList2.isEmpty()) {
                                    try {
                                        c7707tz.f(c7707tz.k(arrayList2));
                                    } catch (IllegalStateException unused) {
                                    }
                                }
                            }
                        }
                    }
                    AbstractC9082zT2.g(c7707tz.e, "The Opener shouldn't null in state:".concat(AbstractC6454oy.l(c7707tz.l)));
                    ((C8626xe2) c7707tz.e.O).p();
                    c7707tz.l = 6;
                    c7707tz.g = null;
                } else {
                    AbstractC9082zT2.g(c7707tz.e, "The Opener shouldn't null in state:".concat(AbstractC6454oy.l(c7707tz.l)));
                    ((C8626xe2) c7707tz.e.O).p();
                }
            }
            c7707tz.l = 8;
        }
        synchronized (c7707tz.a) {
            try {
                switch (AbstractC8195vw.C(c7707tz.l)) {
                    case 0:
                        throw new IllegalStateException("release() should not be possible in state: ".concat(AbstractC6454oy.l(c7707tz.l)));
                    case 2:
                        AbstractC9082zT2.g(c7707tz.e, "The Opener shouldn't null in state:".concat(AbstractC6454oy.l(c7707tz.l)));
                        ((C8626xe2) c7707tz.e.O).p();
                    case 1:
                        c7707tz.l = 8;
                        interfaceFutureC8790yJ0 = C5196jw0.P;
                        break;
                    case 4:
                    case 5:
                        C8626xe2 c8626xe2 = c7707tz.f;
                        if (c8626xe2 != null) {
                            c8626xe2.i();
                        }
                    case 3:
                        C0510Ex c0510Ex2 = c7707tz.i;
                        c0510Ex2.getClass();
                        List unmodifiableList2 = Collections.unmodifiableList(new ArrayList(c0510Ex2.a));
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = unmodifiableList2.iterator();
                        while (it3.hasNext()) {
                            AbstractC8232w42.l(it3.next());
                            arrayList3.add(null);
                        }
                        Iterator it4 = arrayList3.iterator();
                        if (!it4.hasNext()) {
                            c7707tz.l = 7;
                            AbstractC9082zT2.g(c7707tz.e, "The Opener shouldn't null in state:".concat(AbstractC6454oy.l(7)));
                            if (((C8626xe2) c7707tz.e.O).p()) {
                                c7707tz.b();
                                interfaceFutureC8790yJ0 = C5196jw0.P;
                                break;
                            }
                        } else {
                            AbstractC8232w42.l(it4.next());
                            throw null;
                        }
                    case 6:
                        if (c7707tz.m == null) {
                            c7707tz.m = AbstractC4853iY2.b(new C6708pz(c7707tz));
                        }
                        interfaceFutureC8790yJ0 = c7707tz.m;
                        break;
                    default:
                        interfaceFutureC8790yJ0 = C5196jw0.P;
                        break;
                }
            } finally {
            }
        }
        AbstractC5894mj.u(this.m0);
        toString();
        this.Y.put(c7707tz, interfaceFutureC8790yJ0);
        OJ2.a(interfaceFutureC8790yJ0, new C6510pB1(this, c7707tz, false, 3), AbstractC7102rY2.k());
        return interfaceFutureC8790yJ0;
    }
}
