package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: mC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5765mC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C9014zC2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5765mC2(C9014zC2 c9014zC2, String str, CS cs) {
        super(2, cs);
        this.S = c9014zC2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5765mC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5765mC2 c5765mC2 = new C5765mC2(this.S, this.T, cs);
        c5765mC2.R = obj;
        return c5765mC2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C9014zC2 c9014zC2 = this.S;
        String str = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (RQ2.b(c9014zC2.a, "android.permission.READ_CONTACTS") == 0) {
            List list = SQ.a;
            ArrayList o = L03.o(c9014zC2.a);
            rk1 = SQ.d(str, o);
            if (rk1 == null) {
                ArrayList g = SQ.g(str);
                if (g.size() >= 2 && SQ.a.contains(SK.S(g))) {
                    rk1 = SQ.d(SK.R(SK.G(g), " ", null, null, null, 62), o);
                }
            }
            if (rk1 instanceof RK1) {
                return rk1;
            }
            return null;
        }
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
    }
}
