package defpackage;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
public final class JV0 implements ValueCallback {
    public final /* synthetic */ InterfaceC1761Qy a;

    public JV0(C1865Ry c1865Ry) {
        this.a = c1865Ry;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        InterfaceC1761Qy interfaceC1761Qy = this.a;
        if (interfaceC1761Qy.c()) {
            interfaceC1761Qy.k(str);
        }
    }
}
