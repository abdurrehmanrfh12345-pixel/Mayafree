package defpackage;

import android.os.Looper;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class OJ0 {
    public static final Object k = new Object();
    public final Object a;
    public final XM1 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final RunnableC3353ca j;

    public OJ0(Object obj) {
        this.a = new Object();
        this.b = new XM1();
        this.c = 0;
        this.f = k;
        this.j = new RunnableC3353ca(this, 9);
        this.e = obj;
        this.g = 0;
    }

    public static void a(String str) {
        C2213Vh.m().b.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC1815Rl1.g("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(NJ0 nj0) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (nj0 != null) {
                if (nj0.b) {
                    int i = nj0.c;
                    int i2 = this.g;
                    if (i < i2) {
                        nj0.c = i2;
                        nj0.a.n(this.e);
                    }
                }
                nj0 = null;
            } else {
                XM1 xm1 = this.b;
                xm1.getClass();
                VM1 vm1 = new VM1(xm1);
                xm1.P.put(vm1, Boolean.FALSE);
                while (vm1.hasNext()) {
                    NJ0 nj02 = (NJ0) ((Map.Entry) vm1.next()).getValue();
                    if (nj02.b) {
                        int i3 = nj02.c;
                        int i4 = this.g;
                        if (i3 < i4) {
                            nj02.c = i4;
                            nj02.a.n(this.e);
                        }
                    }
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object c() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void d(InterfaceC4139fi1 interfaceC4139fi1) {
        Object obj;
        a("observeForever");
        NJ0 nj0 = new NJ0(this, interfaceC4139fi1);
        XM1 xm1 = this.b;
        UM1 d = xm1.d(interfaceC4139fi1);
        if (d != null) {
            obj = d.O;
        } else {
            UM1 um1 = new UM1(interfaceC4139fi1, nj0);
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
        if (((NJ0) obj) != null) {
            return;
        }
        nj0.a(true);
    }

    public void e() {
    }

    public void f() {
    }

    public final void g(InterfaceC4139fi1 interfaceC4139fi1) {
        a("removeObserver");
        NJ0 nj0 = (NJ0) this.b.e(interfaceC4139fi1);
        if (nj0 == null) {
            return;
        }
        nj0.a(false);
    }

    public abstract void h(Object obj);

    public OJ0() {
        this.a = new Object();
        this.b = new XM1();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new RunnableC3353ca(this, 9);
        this.e = obj;
        this.g = -1;
    }
}
