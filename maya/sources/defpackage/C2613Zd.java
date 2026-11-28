package defpackage;

import android.window.OnBackInvokedCallback;

/* renamed from: Zd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2613Zd implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2613Zd(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        switch (this.a) {
            case 0:
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.b;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                    return;
                }
                return;
            case 1:
                ((InterfaceC0439Ef0) this.b).a();
                return;
            case 2:
                ((InterfaceC0439Ef0) this.b).a();
                return;
            default:
                ((Runnable) this.b).run();
                return;
        }
    }
}
