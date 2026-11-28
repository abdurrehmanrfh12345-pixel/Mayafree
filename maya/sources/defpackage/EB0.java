package defpackage;

import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class EB0 extends AbstractC0112Bb1 implements DB0 {
    public InterfaceC0543Ff0 a0;
    public InterfaceC0543Ff0 b0;

    @Override // defpackage.DB0
    public final boolean W(KeyEvent keyEvent) {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.a0;
        if (interfaceC0543Ff0 != null) {
            return ((Boolean) interfaceC0543Ff0.l(new C4257gB0(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.DB0
    public final boolean m(KeyEvent keyEvent) {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b0;
        if (interfaceC0543Ff0 != null) {
            return ((Boolean) interfaceC0543Ff0.l(new C4257gB0(keyEvent))).booleanValue();
        }
        return false;
    }
}
