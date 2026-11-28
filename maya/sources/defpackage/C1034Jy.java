package defpackage;

import java.util.concurrent.Future;

/* renamed from: Jy, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1034Jy implements InterfaceC1138Ky {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C1034Jy(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC1138Ky
    public final void b(Throwable th) {
        switch (this.N) {
            case 0:
                if (th != null) {
                    ((Future) this.O).cancel(false);
                    return;
                }
                return;
            case 1:
                ((InterfaceC0543Ff0) this.O).l(th);
                return;
            default:
                ((BY) this.O).a();
                return;
        }
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                return "CancelFutureOnCancel[" + ((Future) this.O) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((InterfaceC0543Ff0) this.O).getClass().getSimpleName() + '@' + AbstractC6588pV.b(this) + ']';
            default:
                return "DisposeOnCancel[" + ((BY) this.O) + ']';
        }
    }
}
