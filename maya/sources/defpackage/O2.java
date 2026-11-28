package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class O2 implements InterfaceC8849yY {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ O2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        C0589Fq2 c0589Fq2 = null;
        switch (this.a) {
            case 0:
                YQ2 yq2 = ((I2) this.b).a;
                if (yq2 != null) {
                    yq2.e();
                    c0589Fq2 = C0589Fq2.a;
                }
                if (c0589Fq2 == null) {
                    throw new IllegalStateException("Launcher has not been initialized".toString());
                }
                return;
            case 1:
                ((CY) this.b).a.a();
                return;
            case 2:
                DialogC4850iY dialogC4850iY = (DialogC4850iY) this.b;
                dialogC4850iY.dismiss();
                dialogC4850iY.T.d();
                return;
            case 3:
                YA1 ya1 = (YA1) this.b;
                ya1.d();
                ya1.getClass();
                AbstractC6829qS2.e(ya1, null);
                ya1.d0.removeViewImmediate(ya1);
                return;
            case 4:
                Iterator it = ((C8409wn) this.b).b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1657Py) it.next()).cancel();
                }
                return;
            case 5:
                ((C8900yk2) this.b).m();
                return;
            case 6:
                ViewOnAttachStateChangeListenerC8488x60 viewOnAttachStateChangeListenerC8488x60 = (ViewOnAttachStateChangeListenerC8488x60) this.b;
                boolean z = viewOnAttachStateChangeListenerC8488x60.N;
                View view = viewOnAttachStateChangeListenerC8488x60.O;
                if (z) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(viewOnAttachStateChangeListenerC8488x60);
                    viewOnAttachStateChangeListenerC8488x60.N = false;
                }
                view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC8488x60);
                return;
            case 7:
                AS as = AbstractC2102Uf0.a;
                AbstractC2102Uf0.a((Context) this.b);
                return;
            case 8:
                ((C3521dF0) this.b).d = null;
                return;
            case 9:
                ((C6525pF0) this.b).c = null;
                return;
            case 10:
                C5525lF0 c5525lF0 = (C5525lF0) this.b;
                int a = c5525lF0.a();
                for (int i = 0; i < a; i++) {
                    c5525lF0.c();
                }
                return;
            case 11:
                DialogC2291Wa1 dialogC2291Wa1 = (DialogC2291Wa1) this.b;
                dialogC2291Wa1.dismiss();
                dialogC2291Wa1.T.d();
                return;
            case 12:
                String str = (String) this.b;
                if (str != null) {
                    M92 m92 = OY1.c;
                    if (TX2.b(m92.getValue(), str)) {
                        m92.i(null);
                        return;
                    }
                    return;
                }
                return;
            case TYPE_UINT32_VALUE:
                C8190vu2 c8190vu2 = (C8190vu2) this.b;
                c8190vu2.f();
                c8190vu2.i();
                return;
            case TYPE_ENUM_VALUE:
                C8827yS1 c8827yS1 = (C8827yS1) this.b;
                c8827yS1.i();
                c8827yS1.i.setValue(Boolean.FALSE);
                return;
            case 15:
                JS1 js1 = JS1.a;
                JS1.c = false;
                JS1.d.i(null);
                if (((C4832iT1) this.b).g) {
                    return;
                }
                M92 m922 = JS1.e;
                FS1 fs1 = new FS1(4, SystemClock.elapsedRealtime(), "", "");
                m922.getClass();
                m922.j(null, fs1);
                return;
            default:
                ((C6207ny2) this.b).d();
                return;
        }
    }
}
