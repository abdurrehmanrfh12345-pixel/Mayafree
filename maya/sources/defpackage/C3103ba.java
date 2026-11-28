package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;

/* renamed from: ba, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3103ba extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4105fa P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3103ba(C4105fa c4105fa, int i) {
        super(0);
        this.O = i;
        this.P = c4105fa;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        int actionMasked;
        R9 r9;
        switch (this.O) {
            case 0:
                C4105fa c4105fa = this.P;
                MotionEvent motionEvent = c4105fa.a1;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c4105fa.b1 = SystemClock.uptimeMillis();
                    c4105fa.post(c4105fa.e1);
                }
                return C0589Fq2.a;
            default:
                r9 = this.P.get_viewTreeOwners();
                return r9;
        }
    }
}
