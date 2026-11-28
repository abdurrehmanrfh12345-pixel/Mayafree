package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Iz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0935Iz0 extends AbstractC2286Vz0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater S = AtomicIntegerFieldUpdater.newUpdater(C0935Iz0.class, "_invoked$volatile");
    public final InterfaceC2074Ty0 R;
    private volatile /* synthetic */ int _invoked$volatile;

    public C0935Iz0(InterfaceC2074Ty0 interfaceC2074Ty0) {
        this.R = interfaceC2074Ty0;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        if (S.compareAndSet(this, 0, 1)) {
            this.R.b(th);
        }
    }
}
