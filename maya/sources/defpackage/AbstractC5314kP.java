package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: kP, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC5314kP {
    public static final /* synthetic */ AtomicReferenceFieldUpdater N = AtomicReferenceFieldUpdater.newUpdater(AbstractC5314kP.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(AbstractC5314kP.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC5314kP(AbstractC5314kP abstractC5314kP) {
        this._prev$volatile = abstractC5314kP;
    }

    public final void a() {
        O.set(this, null);
    }

    public final AbstractC5314kP c() {
        Object obj = N.get(this);
        if (obj == AbstractC5285kH2.a) {
            return null;
        }
        return (AbstractC5314kP) obj;
    }

    public abstract boolean d();

    public final void e() {
        AbstractC5314kP c;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
            AbstractC5314kP abstractC5314kP = (AbstractC5314kP) atomicReferenceFieldUpdater.get(this);
            while (abstractC5314kP != null && abstractC5314kP.d()) {
                abstractC5314kP = (AbstractC5314kP) atomicReferenceFieldUpdater.get(abstractC5314kP);
            }
            AbstractC5314kP c2 = c();
            while (c2.d() && (c = c2.c()) != null) {
                c2 = c;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c2);
                AbstractC5314kP abstractC5314kP2 = ((AbstractC5314kP) obj) == null ? null : abstractC5314kP;
                while (!atomicReferenceFieldUpdater.compareAndSet(c2, obj, abstractC5314kP2)) {
                    if (atomicReferenceFieldUpdater.get(c2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC5314kP != null) {
                N.set(abstractC5314kP, c2);
            }
            if (!c2.d() || c2.c() == null) {
                if (abstractC5314kP == null || !abstractC5314kP.d()) {
                    return;
                }
            }
        }
    }
}
