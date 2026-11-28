package defpackage;

import android.view.MotionEvent;

/* renamed from: Ac, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010Ac extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC0530Fc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0010Ac(C6445ov2 c6445ov2, int i) {
        super(1);
        this.O = i;
        this.P = c6445ov2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean dispatchTouchEvent;
        switch (this.O) {
            case 0:
                InterfaceC1723Qo1 interfaceC1723Qo1 = (InterfaceC1723Qo1) obj;
                C4105fa c4105fa = interfaceC1723Qo1 instanceof C4105fa ? (C4105fa) interfaceC1723Qo1 : null;
                AbstractC0530Fc abstractC0530Fc = this.P;
                if (c4105fa != null) {
                    D1 d1 = new D1(2, c4105fa, (C6445ov2) abstractC0530Fc);
                    C2199Vd1 c2199Vd1 = c4105fa.d1;
                    if (!c2199Vd1.i(d1)) {
                        c2199Vd1.c(d1);
                    }
                }
                abstractC0530Fc.removeAllViewsInLayout();
                return C0589Fq2.a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                AbstractC0530Fc abstractC0530Fc2 = this.P;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        dispatchTouchEvent = abstractC0530Fc2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = abstractC0530Fc2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
        }
    }
}
