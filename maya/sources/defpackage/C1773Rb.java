package defpackage;

import android.os.Handler;
import android.os.Looper;

/* renamed from: Rb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1773Rb extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ YA1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1773Rb(YA1 ya1, int i) {
        super(1);
        this.O = i;
        this.P = ya1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.m(((GD0) obj).k());
                return C0589Fq2.a;
            case 1:
                C0411Dy0 c0411Dy0 = new C0411Dy0(((C0411Dy0) obj).a);
                YA1 ya1 = this.P;
                ya1.m1x4a670db2(c0411Dy0);
                ya1.n();
                return C0589Fq2.a;
            default:
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj;
                YA1 ya12 = this.P;
                Handler handler = ya12.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC0439Ef0.a();
                } else {
                    Handler handler2 = ya12.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC3604da(interfaceC0439Ef0, 5));
                    }
                }
                return C0589Fq2.a;
        }
    }
}
