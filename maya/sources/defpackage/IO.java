package defpackage;

import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final /* synthetic */ class IO implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ IO(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.a) {
            case 0:
                ((InterfaceC1974Sz0) this.b).g(null);
                return;
            default:
                C8900yk2 c8900yk2 = (C8900yk2) this.b;
                if (c8900yk2 != null) {
                    C7032rH0 c7032rH0 = c8900yk2.d;
                    if (c7032rH0 != null) {
                        c7032rH0.f(C4904il2.b);
                    }
                    C7032rH0 c7032rH02 = c8900yk2.d;
                    if (c7032rH02 == null) {
                        return;
                    }
                    c7032rH02.g(C4904il2.b);
                    return;
                }
                return;
        }
    }
}
