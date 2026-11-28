package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class M92 extends AbstractC8462x0 implements InterfaceC1471Od1, InterfaceC1047Kb0, InterfaceC2206Vf0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater S = AtomicReferenceFieldUpdater.newUpdater(M92.class, Object.class, "_state$volatile");
    public int R;
    private volatile /* synthetic */ Object _state$volatile;

    public M92(Object obj) {
        this._state$volatile = obj;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007b, B:17:0x0083, B:20:0x008a, B:21:0x008e, B:25:0x0091, B:27:0x00b2, B:30:0x00bf, B:31:0x00d9, B:37:0x00eb, B:33:0x00e2, B:36:0x00e8, B:46:0x0097, B:49:0x009e, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007b, B:17:0x0083, B:20:0x008a, B:21:0x008e, B:25:0x0091, B:27:0x00b2, B:30:0x00bf, B:31:0x00d9, B:37:0x00eb, B:33:0x00e2, B:36:0x00e8, B:46:0x0097, B:49:0x009e, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00be -> B:15:0x007b). Please report as a decompilation issue!!! */
    @Override // defpackage.InterfaceC1047Kb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object a(defpackage.InterfaceC1151Lb0 r17, defpackage.CS r18) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.M92.a(Lb0, CS):java.lang.Object");
    }

    @Override // defpackage.InterfaceC2206Vf0
    public final InterfaceC1047Kb0 b(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? AbstractC4315gP2.g(this, interfaceC5580lT, i, i2) : this;
    }

    @Override // defpackage.AbstractC8462x0
    public final AbstractC8712y0 d() {
        return new N92();
    }

    @Override // defpackage.AbstractC8462x0
    public final AbstractC8712y0[] e() {
        return new N92[2];
    }

    @Override // defpackage.K92
    public final Object getValue() {
        R50 r50 = VN2.a;
        Object obj = S.get(this);
        if (obj == r50) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        R50 r50 = VN2.a;
        if (obj == null) {
            obj = r50;
        }
        if (obj2 == null) {
            obj2 = r50;
        }
        return j(obj, obj2);
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = VN2.a;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i;
        AbstractC8712y0[] abstractC8712y0Arr;
        R50 r50;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !TX2.b(obj3, obj)) {
                return false;
            }
            if (TX2.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.R;
            if ((i2 & 1) != 0) {
                this.R = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.R = i3;
            AbstractC8712y0[] abstractC8712y0Arr2 = this.N;
            while (true) {
                N92[] n92Arr = (N92[]) abstractC8712y0Arr2;
                if (n92Arr != null) {
                    for (N92 n92 : n92Arr) {
                        if (n92 != null) {
                            AtomicReference atomicReference = n92.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (r50 = AbstractC8066vP2.b)) {
                                    R50 r502 = AbstractC8066vP2.a;
                                    if (obj4 != r502) {
                                        while (!atomicReference.compareAndSet(obj4, r502)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C1865Ry) obj4).k(C0589Fq2.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, r50)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.R;
                    if (i == i3) {
                        this.R = i3 + 1;
                        return true;
                    }
                    abstractC8712y0Arr = this.N;
                }
                abstractC8712y0Arr2 = abstractC8712y0Arr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.InterfaceC1160Ld1
    public final void m() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        i(obj);
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1160Ld1
    public final boolean o(Object obj) {
        j(null, obj);
        return true;
    }
}
