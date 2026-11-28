package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: dQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3564dQ extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ WP P;
    public final /* synthetic */ YP Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3564dQ(WP wp, YP yp, Context context, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = wp;
        this.Q = yp;
        this.R = context;
        this.S = interfaceC0439Ef0;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                WP wp = this.P;
                YP yp = this.Q;
                String d = wp.d(yp);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
                Context context = this.R;
                if (d == null) {
                    interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.shell_conn_no_oauth_app, yp.b));
                } else if (AbstractC3599dY2.h(context, d)) {
                    this.S.a();
                } else {
                    interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.shell_conn_no_browser, new Object[0]));
                }
                return C0589Fq2.a;
            default:
                WP wp2 = this.P;
                YP yp2 = this.Q;
                String d2 = wp2.d(yp2);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
                Context context2 = this.R;
                if (d2 == null) {
                    interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context2, R.string.shell_conn_no_oauth_app, yp2.b));
                } else if (AbstractC3599dY2.h(context2, d2)) {
                    this.S.a();
                } else {
                    interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context2, R.string.shell_conn_no_browser, new Object[0]));
                }
                return C0589Fq2.a;
        }
    }
}
