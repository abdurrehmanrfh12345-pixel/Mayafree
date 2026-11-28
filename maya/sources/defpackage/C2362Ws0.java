package defpackage;

import java.lang.ref.WeakReference;

/* renamed from: Ws0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2362Ws0 implements InterfaceC7374se0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ C2362Ws0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC7374se0
    public final void c(InterfaceC7188ru0 interfaceC7188ru0) {
        InterfaceC7374se0 interfaceC7374se0;
        switch (this.N) {
            case 0:
                C2570Ys0 c2570Ys0 = (C2570Ys0) ((WeakReference) ((C2466Xs0) this.O).R).get();
                if (c2570Ys0 != null) {
                    c2570Ys0.g0.execute(new Q9(c2570Ys0, 25));
                    return;
                }
                return;
            default:
                NM1 nm1 = (NM1) this.O;
                synchronized (nm1.N) {
                    try {
                        int i = nm1.O - 1;
                        nm1.O = i;
                        if (nm1.P && i == 0) {
                            nm1.close();
                        }
                        interfaceC7374se0 = nm1.S;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (interfaceC7374se0 != null) {
                    interfaceC7374se0.c(interfaceC7188ru0);
                    return;
                }
                return;
        }
    }
}
