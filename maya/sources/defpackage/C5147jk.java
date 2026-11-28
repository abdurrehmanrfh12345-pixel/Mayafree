package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: jk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5147jk extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5147jk(Context context, long j, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5147jk) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5147jk c5147jk = new C5147jk(this.S, this.T, cs);
        c5147jk.R = obj;
        return c5147jk;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        List G;
        LX2.c(obj);
        Context context = this.S;
        long j = this.T;
        try {
            C2608Zb2 x = C2608Zb2.f.x(context);
            synchronized (x.d) {
                x.d();
                G = C1310Mp0.G((ArrayList) x.e, j);
            }
            rk1 = AbstractC2127Ul1.i(24, j, G);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
