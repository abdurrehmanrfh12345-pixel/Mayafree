package androidx.work.impl;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import defpackage.AW;
import defpackage.C0019Ae0;
import defpackage.C0519Ez0;
import defpackage.C1476Oe2;
import defpackage.C4275gF2;
import defpackage.C4526hF2;
import defpackage.C5087jV;
import defpackage.C6027nF2;
import defpackage.C6510pB1;
import defpackage.C6527pF2;
import defpackage.H30;
import defpackage.I30;
import defpackage.InterfaceC7618tc2;
import defpackage.InterfaceC8118vc2;
import defpackage.M30;
import defpackage.TX2;
import defpackage.WW;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public abstract class WorkDatabase {
    public volatile C0019Ae0 a;
    public Executor b;
    public InterfaceC7618tc2 c;
    public boolean e;
    public List f;
    public final LinkedHashMap j;
    public final C0519Ez0 d = d();
    public final LinkedHashMap g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal i = new ThreadLocal();

    public WorkDatabase() {
        Collections.synchronizedMap(new LinkedHashMap());
        this.j = new LinkedHashMap();
    }

    public static Object r(Class cls, InterfaceC7618tc2 interfaceC7618tc2) {
        if (cls.isInstance(interfaceC7618tc2)) {
            return interfaceC7618tc2;
        }
        if (interfaceC7618tc2 instanceof AW) {
            return r(cls, ((AW) interfaceC7618tc2).c());
        }
        return null;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public final void b() {
        if (!h().l0().z() && this.i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        a();
        C0019Ae0 l0 = h().l0();
        this.d.c(l0);
        if (l0.D()) {
            l0.d();
        } else {
            l0.c();
        }
    }

    public abstract C0519Ez0 d();

    public abstract InterfaceC7618tc2 e(C5087jV c5087jV);

    public abstract WW f();

    public List g() {
        return H30.N;
    }

    public final InterfaceC7618tc2 h() {
        InterfaceC7618tc2 interfaceC7618tc2 = this.c;
        if (interfaceC7618tc2 == null) {
            return null;
        }
        return interfaceC7618tc2;
    }

    public Set i() {
        return M30.N;
    }

    public Map j() {
        return I30.N;
    }

    public final void k() {
        h().l0().m();
        if (h().l0().z()) {
            return;
        }
        C0519Ez0 c0519Ez0 = this.d;
        if (c0519Ez0.e.compareAndSet(false, true)) {
            Executor executor = c0519Ez0.a.b;
            if (executor == null) {
                executor = null;
            }
            executor.execute(c0519Ez0.l);
        }
    }

    public final boolean l() {
        C0019Ae0 c0019Ae0 = this.a;
        return TX2.b(c0019Ae0 != null ? Boolean.valueOf(c0019Ae0.isOpen()) : null, Boolean.TRUE);
    }

    public abstract C6510pB1 m();

    public final Cursor n(InterfaceC8118vc2 interfaceC8118vc2, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? h().l0().I(interfaceC8118vc2, cancellationSignal) : h().l0().G(interfaceC8118vc2);
    }

    public final Object o(Callable callable) {
        c();
        try {
            Object call = callable.call();
            p();
            return call;
        } finally {
            k();
        }
    }

    public final void p() {
        h().l0().P();
    }

    public abstract C1476Oe2 q();

    public abstract C4275gF2 s();

    public abstract C4526hF2 t();

    public abstract C6027nF2 u();

    public abstract C6527pF2 v();
}
