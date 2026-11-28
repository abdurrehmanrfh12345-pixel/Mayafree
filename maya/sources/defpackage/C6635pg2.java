package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* renamed from: pg2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6635pg2 {
    public final C6885qg2 a;
    public final String b;
    public boolean c;
    public AbstractC5385kg2 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public C6635pg2(C6885qg2 c6885qg2, String str) {
        this.a = c6885qg2;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (this.a) {
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final boolean b() {
        AbstractC5385kg2 abstractC5385kg2 = this.d;
        if (abstractC5385kg2 != null && abstractC5385kg2.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC5385kg2) arrayList.get(size)).b) {
                AbstractC5385kg2 abstractC5385kg22 = (AbstractC5385kg2) arrayList.get(size);
                if (C6885qg2.i.isLoggable(Level.FINE)) {
                    AbstractC7792uJ2.a(abstractC5385kg22, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(AbstractC5385kg2 abstractC5385kg2, long j) {
        synchronized (this.a) {
            if (!this.c) {
                if (d(abstractC5385kg2, j, false)) {
                    this.a.e(this);
                }
            } else if (abstractC5385kg2.b) {
                C6885qg2 c6885qg2 = C6885qg2.h;
                if (C6885qg2.i.isLoggable(Level.FINE)) {
                    AbstractC7792uJ2.a(abstractC5385kg2, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                C6885qg2 c6885qg22 = C6885qg2.h;
                if (C6885qg2.i.isLoggable(Level.FINE)) {
                    AbstractC7792uJ2.a(abstractC5385kg2, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(AbstractC5385kg2 abstractC5385kg2, long j, boolean z) {
        C6635pg2 c6635pg2 = abstractC5385kg2.c;
        if (c6635pg2 != this) {
            if (c6635pg2 != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            abstractC5385kg2.c = this;
        }
        this.a.a.getClass();
        long nanoTime = System.nanoTime();
        long j2 = nanoTime + j;
        ArrayList arrayList = this.e;
        int indexOf = arrayList.indexOf(abstractC5385kg2);
        if (indexOf != -1) {
            if (abstractC5385kg2.d <= j2) {
                if (C6885qg2.i.isLoggable(Level.FINE)) {
                    AbstractC7792uJ2.a(abstractC5385kg2, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        abstractC5385kg2.d = j2;
        if (C6885qg2.i.isLoggable(Level.FINE)) {
            AbstractC7792uJ2.a(abstractC5385kg2, this, z ? "run again after ".concat(AbstractC7792uJ2.b(j2 - nanoTime)) : "scheduled after ".concat(AbstractC7792uJ2.b(j2 - nanoTime)));
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((AbstractC5385kg2) it.next()).d - nanoTime > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = arrayList.size();
        }
        arrayList.add(i, abstractC5385kg2);
        return i == 0;
    }

    public final void e() {
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
