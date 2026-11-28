package defpackage;

import android.view.View;
import java.util.List;

/* renamed from: xE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8522xE2 implements InterfaceC8286wI0 {
    public final /* synthetic */ InterfaceC7329sT N;
    public final /* synthetic */ C7865uc O;
    public final /* synthetic */ C7025rF1 P;
    public final /* synthetic */ UG1 Q;
    public final /* synthetic */ View R;

    public C8522xE2(AS as, C7865uc c7865uc, C7025rF1 c7025rF1, UG1 ug1, View view) {
        this.N = as;
        this.O = c7865uc;
        this.P = c7025rF1;
        this.Q = ug1;
        this.R = view;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        boolean z;
        int i = AbstractC7772uE2.a[enumC5787mI0.ordinal()];
        InterfaceC1761Qy interfaceC1761Qy = null;
        if (i == 1) {
            KX2.d(this.N, null, 4, new C8272wE2(this.Q, this.P, interfaceC9036zI0, this, this.R, null), 1);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.P.t();
                return;
            } else {
                C7025rF1 c7025rF1 = this.P;
                synchronized (c7025rF1.b) {
                    c7025rF1.q = true;
                }
                return;
            }
        }
        C7865uc c7865uc = this.O;
        if (c7865uc != null) {
            C0311Cz0 c0311Cz0 = (C0311Cz0) c7865uc.P;
            synchronized (c0311Cz0.b) {
                try {
                    synchronized (c0311Cz0.b) {
                        z = c0311Cz0.a;
                    }
                    if (!z) {
                        List list = (List) c0311Cz0.c;
                        c0311Cz0.c = (List) c0311Cz0.d;
                        c0311Cz0.d = list;
                        c0311Cz0.a = true;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((CS) list.get(i2)).k(C0589Fq2.a);
                        }
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C7025rF1 c7025rF12 = this.P;
        synchronized (c7025rF12.b) {
            if (c7025rF12.q) {
                c7025rF12.q = false;
                interfaceC1761Qy = c7025rF12.u();
            }
        }
        if (interfaceC1761Qy != null) {
            interfaceC1761Qy.k(C0589Fq2.a);
        }
    }
}
