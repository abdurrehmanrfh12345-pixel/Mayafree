package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* renamed from: qg2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6885qg2 {
    public static final C6885qg2 h = new C6885qg2(new C2258Vs0(new ThreadFactoryC0909Is2(AbstractC6454oy.g(new StringBuilder(), AbstractC1013Js2.g, " TaskRunner"), true)));
    public static final Logger i = Logger.getLogger(C6885qg2.class.getName());
    public final C2258Vs0 a;
    public boolean c;
    public long d;
    public int b = ModuleDescriptor.MODULE_VERSION;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final RunnableC3353ca g = new RunnableC3353ca(this, 12);

    public C6885qg2(C2258Vs0 c2258Vs0) {
        this.a = c2258Vs0;
    }

    public static final void a(C6885qg2 c6885qg2, AbstractC5385kg2 abstractC5385kg2) {
        c6885qg2.getClass();
        byte[] bArr = AbstractC1013Js2.a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(abstractC5385kg2.a);
        try {
            long a = abstractC5385kg2.a();
            synchronized (c6885qg2) {
                c6885qg2.b(abstractC5385kg2, a);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (c6885qg2) {
                c6885qg2.b(abstractC5385kg2, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(AbstractC5385kg2 abstractC5385kg2, long j) {
        byte[] bArr = AbstractC1013Js2.a;
        C6635pg2 c6635pg2 = abstractC5385kg2.c;
        if (c6635pg2.d != abstractC5385kg2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = c6635pg2.f;
        c6635pg2.f = false;
        c6635pg2.d = null;
        this.e.remove(c6635pg2);
        if (j != -1 && !z && !c6635pg2.c) {
            c6635pg2.d(abstractC5385kg2, j, true);
        }
        if (!c6635pg2.e.isEmpty()) {
            this.f.add(c6635pg2);
        }
    }

    public final AbstractC5385kg2 c() {
        boolean z;
        boolean z2;
        long j;
        long j2;
        byte[] bArr = AbstractC1013Js2.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            C2258Vs0 c2258Vs0 = this.a;
            c2258Vs0.getClass();
            long nanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long j3 = Long.MAX_VALUE;
            AbstractC5385kg2 abstractC5385kg2 = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC5385kg2 abstractC5385kg22 = (AbstractC5385kg2) ((C6635pg2) it.next()).e.get(0);
                long max = Math.max(0L, abstractC5385kg22.d - nanoTime);
                if (max > 0) {
                    j3 = Math.min(max, j3);
                } else {
                    if (abstractC5385kg2 != null) {
                        z = true;
                        break;
                    }
                    abstractC5385kg2 = abstractC5385kg22;
                }
            }
            if (abstractC5385kg2 != null) {
                byte[] bArr2 = AbstractC1013Js2.a;
                abstractC5385kg2.d = -1L;
                C6635pg2 c6635pg2 = abstractC5385kg2.c;
                c6635pg2.e.remove(abstractC5385kg2);
                arrayList.remove(c6635pg2);
                c6635pg2.d = abstractC5385kg2;
                this.e.add(c6635pg2);
                if (z || (!this.c && (!arrayList.isEmpty()))) {
                    ((ThreadPoolExecutor) c2258Vs0.O).execute(this.g);
                }
                return abstractC5385kg2;
            }
            if (this.c) {
                if (j3 < this.d - nanoTime) {
                    notify();
                }
                return null;
            }
            this.c = true;
            this.d = nanoTime + j3;
            try {
                try {
                    j = j3 / 1000000;
                    j2 = j3 - (1000000 * j);
                } catch (InterruptedException unused) {
                    d();
                    z2 = false;
                }
                if (j <= 0) {
                    if (j3 > 0) {
                    }
                    z2 = false;
                    this.c = z2;
                }
                wait(j, (int) j2);
                z2 = false;
                this.c = z2;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((C6635pg2) arrayList.get(size)).b();
            }
        }
        ArrayList arrayList2 = this.f;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            C6635pg2 c6635pg2 = (C6635pg2) arrayList2.get(size2);
            c6635pg2.b();
            if (c6635pg2.e.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(C6635pg2 c6635pg2) {
        byte[] bArr = AbstractC1013Js2.a;
        if (c6635pg2.d == null) {
            boolean z = !c6635pg2.e.isEmpty();
            ArrayList arrayList = this.f;
            if (!z) {
                arrayList.remove(c6635pg2);
            } else if (!arrayList.contains(c6635pg2)) {
                arrayList.add(c6635pg2);
            }
        }
        boolean z2 = this.c;
        C2258Vs0 c2258Vs0 = this.a;
        if (!z2) {
            ((ThreadPoolExecutor) c2258Vs0.O).execute(this.g);
        } else {
            c2258Vs0.getClass();
            notify();
        }
    }

    public final C6635pg2 f() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new C6635pg2(this, AbstractC4244g8.j("Q", i2));
    }
}
