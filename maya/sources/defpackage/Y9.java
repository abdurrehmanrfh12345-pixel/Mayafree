package defpackage;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.focus.b;

/* loaded from: classes.dex */
public final class Y9 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4105fa P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y9(C4105fa c4105fa, int i) {
        super(1);
        this.O = i;
        this.P = c4105fa;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C8866yc0 c8866yc0;
        switch (this.O) {
            case 0:
                KeyEvent keyEvent = ((C4257gB0) obj).a;
                C4105fa c4105fa = this.P;
                c4105fa.getClass();
                long k = AbstractC4508hB0.k(keyEvent);
                if (ZA0.a(k, ZA0.h)) {
                    c8866yc0 = new C8866yc0(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (ZA0.a(k, ZA0.f)) {
                    c8866yc0 = new C8866yc0(4);
                } else if (ZA0.a(k, ZA0.e)) {
                    c8866yc0 = new C8866yc0(3);
                } else {
                    c8866yc0 = ZA0.a(k, ZA0.c) ? true : ZA0.a(k, ZA0.k) ? new C8866yc0(5) : ZA0.a(k, ZA0.d) ? true : ZA0.a(k, ZA0.l) ? new C8866yc0(6) : ZA0.a(k, ZA0.g) ? true : ZA0.a(k, ZA0.i) ? true : ZA0.a(k, ZA0.m) ? new C8866yc0(7) : ZA0.a(k, ZA0.b) ? true : ZA0.a(k, ZA0.j) ? new C8866yc0(8) : null;
                }
                if (c8866yc0 == null || !AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                WF1 t = c4105fa.t();
                InterfaceC0843Ic0 focusOwner = c4105fa.getFocusOwner();
                X9 x9 = new X9(c8866yc0, 1);
                int i = c8866yc0.a;
                Boolean c = ((b) focusOwner).c(i, t, x9);
                if (c != null ? c.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(C8866yc0.a(i, 1) ? true : C8866yc0.a(i, 2))) {
                    return Boolean.FALSE;
                }
                Integer d = IQ2.d(i);
                if (d == null) {
                    throw new IllegalStateException("Invalid focus direction".toString());
                }
                int intValue = d.intValue();
                Rect f = t != null ? VU2.f(t) : null;
                if (f == null) {
                    throw new IllegalStateException("Invalid rect".toString());
                }
                View view = c4105fa;
                while (true) {
                    if (view == null) {
                        view = null;
                    } else {
                        view = FocusFinder.getInstance().findNextFocus((ViewGroup) c4105fa.getRootView(), view, intValue);
                        if (view != null) {
                            if (!view.equals(c4105fa)) {
                                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                    if (parent == c4105fa) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (!(!TX2.b(view, c4105fa))) {
                    view = null;
                }
                if ((view == null || !IQ2.c(view, Integer.valueOf(intValue), f)) && ((b) c4105fa.getFocusOwner()).a(i, false, false)) {
                    Boolean c2 = ((b) c4105fa.getFocusOwner()).c(i, null, new X9(c8866yc0, 0));
                    return Boolean.valueOf(c2 != null ? c2.booleanValue() : true);
                }
                return Boolean.TRUE;
            case 1:
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj;
                C4105fa c4105fa2 = this.P;
                Handler handler = c4105fa2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC0439Ef0.a();
                } else {
                    Handler handler2 = c4105fa2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC3604da(interfaceC0439Ef0, 0));
                    }
                }
                return C0589Fq2.a;
            default:
                C4105fa c4105fa3 = this.P;
                return new C1253Mb(c4105fa3, c4105fa3.getTextInputService(), (InterfaceC7329sT) obj);
        }
    }
}
