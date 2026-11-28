package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: t50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC7484t50 implements Runnable, Comparable, BY {
    public long N;
    public int O = -1;
    private volatile Object _heap;

    public AbstractRunnableC7484t50(long j) {
        this.N = j;
    }

    @Override // defpackage.BY
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                R50 r50 = AbstractC7792uJ2.a;
                if (obj == r50) {
                    return;
                }
                C7734u50 c7734u50 = obj instanceof C7734u50 ? (C7734u50) obj : null;
                if (c7734u50 != null) {
                    synchronized (c7734u50) {
                        if (b() != null) {
                            c7734u50.b(this.O);
                        }
                    }
                }
                this._heap = r50;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0673Gl2 b() {
        Object obj = this._heap;
        if (obj instanceof C0673Gl2) {
            return (C0673Gl2) obj;
        }
        return null;
    }

    public final int c(long j, C7734u50 c7734u50, AbstractC7984v50 abstractC7984v50) {
        synchronized (this) {
            if (this._heap == AbstractC7792uJ2.a) {
                return 2;
            }
            synchronized (c7734u50) {
                try {
                    AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr = c7734u50.a;
                    AbstractRunnableC7484t50 abstractRunnableC7484t50 = abstractRunnableC7484t50Arr != null ? abstractRunnableC7484t50Arr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC7984v50.S;
                    abstractC7984v50.getClass();
                    if (AbstractC7984v50.U.get(abstractC7984v50) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC7484t50 == null) {
                        c7734u50.c = j;
                    } else {
                        long j2 = abstractRunnableC7484t50.N;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - c7734u50.c > 0) {
                            c7734u50.c = j;
                        }
                    }
                    long j3 = this.N;
                    long j4 = c7734u50.c;
                    if (j3 - j4 < 0) {
                        this.N = j4;
                    }
                    c7734u50.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.N - ((AbstractRunnableC7484t50) obj).N;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void e(C7734u50 c7734u50) {
        if (this._heap == AbstractC7792uJ2.a) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = c7734u50;
    }

    public String toString() {
        return "Delayed[nanos=" + this.N + ']';
    }
}
