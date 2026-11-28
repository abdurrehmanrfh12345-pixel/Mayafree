package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: he1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4625he1 extends ET1 implements InterfaceC3872ee1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C4625he1.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C4625he1(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : SN2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        r6 = defpackage.C4625he1.h;
        r2 = r0.O;
        r3 = r0.P;
        r6.set(r3, r2);
        r0.N.v(r1, new defpackage.C4123fe1(r3, r0, 0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs, Object obj) {
        boolean e = e(obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (e) {
            return c0589Fq2;
        }
        C1865Ry a = AbstractC7602tY2.a(UX2.b(cs));
        try {
            C4374ge1 c4374ge1 = new C4374ge1(this, a, obj);
            while (true) {
                int andDecrement = ET1.g.getAndDecrement(this);
                if (andDecrement <= this.a) {
                    if (andDecrement > 0) {
                        break;
                    }
                    if (b(c4374ge1)) {
                        break;
                    }
                }
            }
            Object u = a.u();
            EnumC7579tT enumC7579tT = EnumC7579tT.N;
            if (u != enumC7579tT) {
                u = c0589Fq2;
            }
            return u == enumC7579tT ? u : c0589Fq2;
        } catch (Throwable th) {
            a.E();
            throw th;
        }
    }

    public final boolean e(Object obj) {
        int i;
        char c;
        char c2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ET1.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                if (i2 <= 0) {
                    if (obj == null) {
                        break;
                    }
                    while (true) {
                        if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                            c2 = 0;
                            break;
                        }
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 != SN2.a) {
                            c2 = obj2 == obj ? (char) 1 : (char) 2;
                        }
                    }
                    if (c2 == 1) {
                        c = 2;
                        break;
                    }
                    if (c2 == 2) {
                        break;
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c = 0;
                    break;
                }
            }
        }
        c = 1;
        if (c == 0) {
            return true;
        }
        if (c == 1) {
            return false;
        }
        if (c != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final void f(Object obj) {
        while (Math.max(ET1.g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            R50 r50 = SN2.a;
            if (obj2 != r50) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, r50)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    c();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC6588pV.b(this));
        sb.append("[isLocked=");
        sb.append(Math.max(ET1.g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
