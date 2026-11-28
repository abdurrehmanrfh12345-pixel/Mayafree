package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: pY, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6600pY extends PO1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater R = AtomicIntegerFieldUpdater.newUpdater(C6600pY.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.PO1, defpackage.C5004jA0
    public final void u(Object obj) {
        w(obj);
    }

    @Override // defpackage.PO1, defpackage.C5004jA0
    public final void w(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = R;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                AbstractC5042jJ2.d(UX2.b(this.Q), AbstractC6966r03.b(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
