package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* renamed from: xg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8631xg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2313Wg S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C2918aq1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8631xg(C2313Wg c2313Wg, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2918aq1 c2918aq1, CS cs) {
        super(2, cs);
        this.S = c2313Wg;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = c2918aq1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8631xg c8631xg = (C8631xg) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8631xg.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8631xg c8631xg = new C8631xg(this.S, this.T, this.U, this.V, this.W, cs);
        c8631xg.R = obj;
        return c8631xg;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C2313Wg c2313Wg = this.S;
        boolean z = false;
        boolean z2 = c2313Wg.a.getBoolean("fingerprint", false);
        Context context = this.T;
        this.U.setValue(Boolean.valueOf(z2 && AbstractC4068fQ2.c(context) == EnumC4110fb0.N));
        if (c2313Wg.a.getBoolean("face_unlock", false)) {
            try {
                C5751m90 c5751m90 = C5751m90.a;
                C5751m90.e(context);
                rk1 = Boolean.valueOf(C5751m90.d());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue()) {
                z = true;
            }
        }
        this.V.setValue(Boolean.valueOf(z));
        C4625he1 c4625he1 = C6444ov1.a;
        List list = AbstractC7943uv1.a;
        this.W.i(AbstractC7943uv1.a(C6444ov1.f(context), System.currentTimeMillis(), SystemClock.elapsedRealtime()));
        return C0589Fq2.a;
    }
}
