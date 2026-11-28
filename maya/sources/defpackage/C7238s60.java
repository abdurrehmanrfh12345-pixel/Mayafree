package defpackage;

import androidx.compose.foundation.layout.a;
import java.util.ArrayList;

/* renamed from: s60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7238s60 {
    public static final C7238s60 a = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s60] */
    static {
        a.a(B60.a, 0);
    }

    public final void a(int i, TO to, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1987096744);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 19) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            C1854Rv0 c1854Rv0 = TT2.a;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new C7173rq1(7.0f, 10.0f));
                arrayList.add(new C8923yq1(5.0f, 5.0f));
                arrayList.add(new C8923yq1(5.0f, -5.0f));
                arrayList.add(C6174nq1.c);
                C1750Qv0.a(c1750Qv0, arrayList, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                TT2.a = c1854Rv0;
            }
            AbstractC0699Gs0.a(c1854Rv0, null, RX2.f(interfaceC0216Cb12, z ? 180.0f : 0.0f), 0L, to, 48, 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(this, z, interfaceC0216Cb12, i);
        }
    }
}
