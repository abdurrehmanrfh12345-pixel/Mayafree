package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class PC1 implements InterfaceC5375ke0 {
    public final Context b;
    public final C7063rP c;
    public final C3773eF2 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    static {
        C7363sb1.t("Processor");
    }

    public PC1(Context context, C7063rP c7063rP, C3773eF2 c3773eF2, WorkDatabase workDatabase) {
        this.b = context;
        this.c = c7063rP;
        this.d = c3773eF2;
        this.e = workDatabase;
    }

    public static boolean d(RunnableC7776uF2 runnableC7776uF2, int i) {
        if (runnableC7776uF2 == null) {
            C7363sb1.m().getClass();
            return false;
        }
        runnableC7776uF2.d0 = i;
        runnableC7776uF2.h();
        runnableC7776uF2.c0.cancel(true);
        if (runnableC7776uF2.Q == null || !(runnableC7776uF2.c0.N instanceof Q)) {
            Objects.toString(runnableC7776uF2.P);
            C7363sb1.m().getClass();
        } else {
            runnableC7776uF2.Q.e(i);
        }
        C7363sb1.m().getClass();
        return true;
    }

    public final void a(T50 t50) {
        synchronized (this.k) {
            this.j.add(t50);
        }
    }

    public final RunnableC7776uF2 b(String str) {
        RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.f.remove(str);
        boolean z = runnableC7776uF2 != null;
        if (!z) {
            runnableC7776uF2 = (RunnableC7776uF2) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (!(true ^ this.f.isEmpty())) {
                        Context context = this.b;
                        int i = C0853Ie2.W;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable unused) {
                            C7363sb1.m().getClass();
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return runnableC7776uF2;
    }

    public final RunnableC7776uF2 c(String str) {
        RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.f.get(str);
        return runnableC7776uF2 == null ? (RunnableC7776uF2) this.g.get(str) : runnableC7776uF2;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(T50 t50) {
        synchronized (this.k) {
            this.j.remove(t50);
        }
    }

    public final void g(String str, C5124je0 c5124je0) {
        synchronized (this.k) {
            try {
                C7363sb1.m().getClass();
                RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.g.remove(str);
                if (runnableC7776uF2 != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock a = AbstractC6211nz2.a(this.b, "ProcessorForegroundLck");
                        this.a = a;
                        a.acquire();
                    }
                    this.f.put(str, runnableC7776uF2);
                    AbstractC4826iS.b(this.b, C0853Ie2.c(this.b, AbstractC9086zU2.d(runnableC7776uF2.P), c5124je0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, ol] */
    public final boolean h(C92 c92, WW ww) {
        final SE2 se2 = c92.a;
        final String str = se2.a;
        final ArrayList arrayList = new ArrayList();
        C5777mF2 c5777mF2 = (C5777mF2) this.e.o(new Callable() { // from class: NC1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = PC1.this.e;
                C6527pF2 v = workDatabase.v();
                String str2 = str;
                arrayList.addAll(v.g(str2));
                return workDatabase.u().o(str2);
            }
        });
        if (c5777mF2 == null) {
            C7363sb1 m = C7363sb1.m();
            se2.toString();
            m.getClass();
            this.d.d.execute(new Runnable() { // from class: OC1
                public final /* synthetic */ boolean P = false;

                @Override // java.lang.Runnable
                public final void run() {
                    PC1 pc1 = PC1.this;
                    SE2 se22 = se2;
                    boolean z = this.P;
                    synchronized (pc1.k) {
                        try {
                            Iterator it = pc1.j.iterator();
                            while (it.hasNext()) {
                                ((T50) it.next()).d(se22, z);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
            return false;
        }
        synchronized (this.k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.h.get(str);
                    if (((C92) set.iterator().next()).a.b == se2.b) {
                        set.add(c92);
                        C7363sb1 m2 = C7363sb1.m();
                        se2.toString();
                        m2.getClass();
                    } else {
                        this.d.d.execute(new Runnable() { // from class: OC1
                            public final /* synthetic */ boolean P = false;

                            @Override // java.lang.Runnable
                            public final void run() {
                                PC1 pc1 = PC1.this;
                                SE2 se22 = se2;
                                boolean z = this.P;
                                synchronized (pc1.k) {
                                    try {
                                        Iterator it = pc1.j.iterator();
                                        while (it.hasNext()) {
                                            ((T50) it.next()).d(se22, z);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        });
                    }
                    return false;
                }
                if (c5777mF2.t != se2.b) {
                    this.d.d.execute(new Runnable() { // from class: OC1
                        public final /* synthetic */ boolean P = false;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PC1 pc1 = PC1.this;
                            SE2 se22 = se2;
                            boolean z = this.P;
                            synchronized (pc1.k) {
                                try {
                                    Iterator it = pc1.j.iterator();
                                    while (it.hasNext()) {
                                        ((T50) it.next()).d(se22, z);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                    return false;
                }
                Context context = this.b;
                C7063rP c7063rP = this.c;
                C3773eF2 c3773eF2 = this.d;
                WorkDatabase workDatabase = this.e;
                ?? obj = new Object();
                new WW(20);
                obj.N = context.getApplicationContext();
                obj.P = c3773eF2;
                obj.O = this;
                obj.Q = c7063rP;
                obj.R = workDatabase;
                obj.S = c5777mF2;
                obj.T = arrayList;
                RunnableC7776uF2 runnableC7776uF2 = new RunnableC7776uF2(obj);
                C8085vU1 c8085vU1 = runnableC7776uF2.b0;
                c8085vU1.a(new RunnableC3221c3(this, c8085vU1, runnableC7776uF2, 17), this.d.d);
                this.g.put(str, runnableC7776uF2);
                HashSet hashSet = new HashSet();
                hashSet.add(c92);
                this.h.put(str, hashSet);
                this.d.a.execute(runnableC7776uF2);
                C7363sb1 m3 = C7363sb1.m();
                se2.toString();
                m3.getClass();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
