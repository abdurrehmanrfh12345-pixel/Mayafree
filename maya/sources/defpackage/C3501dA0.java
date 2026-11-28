package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: dA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3501dA0 implements InterfaceC7446sw0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater O = AtomicIntegerFieldUpdater.newUpdater(C3501dA0.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(C3501dA0.class, Object.class, "_rootCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Q = AtomicReferenceFieldUpdater.newUpdater(C3501dA0.class, Object.class, "_exceptionsHolder$volatile");
    public final C0028Ag1 N;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    public C3501dA0(C0028Ag1 c0028Ag1, Throwable th) {
        this.N = c0028Ag1;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable b = b();
        if (b == null) {
            P.set(this, th);
            return;
        }
        if (th == b) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    public final Throwable b() {
        return (Throwable) P.get(this);
    }

    @Override // defpackage.InterfaceC7446sw0
    public final boolean c() {
        return b() == null;
    }

    public final boolean d() {
        return b() != null;
    }

    @Override // defpackage.InterfaceC7446sw0
    public final C0028Ag1 e() {
        return this.N;
    }

    public final boolean f() {
        return O.get(this) != 0;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable b = b();
        if (b != null) {
            arrayList.add(0, b);
        }
        if (th != null && !th.equals(b)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, WJ2.e);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + f() + ", rootCause=" + b() + ", exceptions=" + Q.get(this) + ", list=" + this.N + ']';
    }
}
