package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Xs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2466Xs0 extends AbstractC7624te0 {
    public final /* synthetic */ int Q = 1;
    public final Object R;

    public C2466Xs0(InterfaceC7188ru0 interfaceC7188ru0) {
        super(interfaceC7188ru0);
        this.R = new AtomicBoolean(false);
    }

    @Override // defpackage.AbstractC7624te0, java.lang.AutoCloseable
    public void close() {
        switch (this.Q) {
            case 1:
                if (((AtomicBoolean) this.R).getAndSet(true)) {
                    return;
                }
                super.close();
                return;
            default:
                super.close();
                return;
        }
    }

    public C2466Xs0(InterfaceC7188ru0 interfaceC7188ru0, C2570Ys0 c2570Ys0) {
        super(interfaceC7188ru0);
        this.R = new WeakReference(c2570Ys0);
        c(new C2362Ws0(this, 0));
    }
}
