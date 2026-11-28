package defpackage;

import android.content.Context;
import java.util.Iterator;

/* renamed from: y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8717y1 implements InterfaceC8286wI0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ C8717y1(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        Object obj = this.O;
        switch (this.N) {
            case 0:
                ((InterfaceC0543Ff0) obj).l(enumC5787mI0);
                return;
            case 1:
                C5129jf1 c5129jf1 = (C5129jf1) obj;
                c5129jf1.r = enumC5787mI0.a();
                if (c5129jf1.c != null) {
                    Iterator<E> it = c5129jf1.g.iterator();
                    while (it.hasNext()) {
                        C1995Te1 c1995Te1 = (C1995Te1) it.next();
                        c1995Te1.getClass();
                        c1995Te1.Q = enumC5787mI0.a();
                        c1995Te1.i();
                    }
                    return;
                }
                return;
            case 2:
                int i = AbstractC1927Sn1.a[enumC5787mI0.ordinal()];
                C2903am2 c2903am2 = (C2903am2) obj;
                if (i == 1) {
                    c2903am2.a();
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    c2903am2.b();
                    return;
                }
            case 3:
                H50 h50 = (H50) obj;
                if (enumC5787mI0 == EnumC5787mI0.ON_START) {
                    h50.c = true;
                    return;
                } else {
                    if (enumC5787mI0 == EnumC5787mI0.ON_STOP) {
                        h50.c = false;
                        return;
                    }
                    return;
                }
            case 4:
                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                    ((InterfaceC0439Ef0) obj).a();
                    return;
                }
                return;
            default:
                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                    C7892ui2 c7892ui2 = C7892ui2.a;
                    KX2.d(C7892ui2.b, null, 0, new C6643pi2(((Context) obj).getApplicationContext(), null), 3);
                    return;
                }
                return;
        }
    }
}
