package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class ML0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater N = AtomicReferenceFieldUpdater.newUpdater(ML0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(ML0.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(ML0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r6 = ((defpackage.TI1) r6).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ML0 f() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
            ML0 ml0 = (ML0) atomicReferenceFieldUpdater.get(this);
            ML0 ml02 = ml0;
            while (true) {
                ML0 ml03 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = N;
                    Object obj = atomicReferenceFieldUpdater2.get(ml02);
                    if (obj == this) {
                        if (ml0 == ml02) {
                            return ml02;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, ml0, ml02)) {
                            if (atomicReferenceFieldUpdater.get(this) != ml0) {
                                break;
                            }
                        }
                        return ml02;
                    }
                    if (j()) {
                        return null;
                    }
                    if (obj == null) {
                        return ml02;
                    }
                    if (obj instanceof AbstractC1607Pl1) {
                        ((AbstractC1607Pl1) obj).a(ml02);
                        break;
                    }
                    if (!(obj instanceof TI1)) {
                        ml03 = ml02;
                        ml02 = (ML0) obj;
                    } else {
                        if (ml03 != null) {
                            break;
                        }
                        ml02 = (ML0) atomicReferenceFieldUpdater.get(ml02);
                    }
                }
                ml02 = ml03;
            }
        }
    }

    public final void g(ML0 ml0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
            ML0 ml02 = (ML0) atomicReferenceFieldUpdater.get(ml0);
            if (h() != ml0) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(ml0, ml02, this)) {
                if (atomicReferenceFieldUpdater.get(ml0) != ml02) {
                    break;
                }
            }
            if (j()) {
                ml0.f();
                return;
            }
            return;
        }
    }

    public final Object h() {
        while (true) {
            Object obj = N.get(this);
            if (!(obj instanceof AbstractC1607Pl1)) {
                return obj;
            }
            ((AbstractC1607Pl1) obj).a(this);
        }
    }

    public final ML0 i() {
        ML0 ml0;
        Object h = h();
        TI1 ti1 = h instanceof TI1 ? (TI1) h : null;
        return (ti1 == null || (ml0 = ti1.a) == null) ? (ML0) h : ml0;
    }

    public boolean j() {
        return h() instanceof TI1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 2;
        sb.append(new C8770yE0(1, i, AbstractC6588pV.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        sb.append('@');
        sb.append(AbstractC6588pV.b(this));
        return sb.toString();
    }
}
