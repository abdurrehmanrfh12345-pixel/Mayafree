package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* renamed from: dM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3548dM extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractActivityC3798eM P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3548dM(AbstractActivityC3798eM abstractActivityC3798eM, int i) {
        super(0);
        this.O = i;
        this.P = abstractActivityC3798eM;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractActivityC3798eM abstractActivityC3798eM = this.P;
                return new C7307sN1(abstractActivityC3798eM.getApplication(), abstractActivityC3798eM, abstractActivityC3798eM.getIntent() != null ? abstractActivityC3798eM.getIntent().getExtras() : null);
            case 1:
                this.P.reportFullyDrawn();
                return C0589Fq2.a;
            case 2:
                AbstractActivityC3798eM abstractActivityC3798eM2 = this.P;
                ViewTreeObserverOnDrawListenerC3047bM viewTreeObserverOnDrawListenerC3047bM = abstractActivityC3798eM2.S;
                return new C0335Df0(new C3548dM(abstractActivityC3798eM2, 1));
            default:
                AbstractActivityC3798eM abstractActivityC3798eM3 = this.P;
                C3642dj1 c3642dj1 = new C3642dj1(new Q9(abstractActivityC3798eM3, 14));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (TX2.b(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC3798eM3.getClass();
                        abstractActivityC3798eM3.N.a(new C2916aq(1, c3642dj1, abstractActivityC3798eM3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new D7(17, abstractActivityC3798eM3, c3642dj1));
                    }
                }
                return c3642dj1;
        }
    }
}
