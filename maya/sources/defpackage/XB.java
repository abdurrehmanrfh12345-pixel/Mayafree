package defpackage;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class XB {
    public int a;
    public long b;
    public Object c;

    public XB(int i) {
        switch (i) {
            case 4:
                this.a = 6;
                this.b = 600000L;
                this.c = new LinkedHashMap();
                return;
            default:
                this.c = new C3886ei();
                return;
        }
    }

    public C0844Ic1 a(C4007fB1 c4007fB1, int i, int i2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        Object obj;
        List g = ((C3606da1) this.c).g(c4007fB1, new C3355ca1(this.a, 0L, this.b), 2000, interfaceC0439Ef0);
        ArrayList g2 = c4007fB1.g();
        C3105ba1 c3105ba1 = (C3105ba1) SK.M(g);
        int i3 = c3105ba1 != null ? c3105ba1.a : i;
        C3105ba1 c3105ba12 = (C3105ba1) SK.M(g);
        int a = AbstractC5042jJ2.a(c3105ba12 != null ? c3105ba12.b : 0);
        Iterator it = g.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C3105ba1) obj).a == i) {
                break;
            }
        }
        C3105ba1 c3105ba13 = (C3105ba1) obj;
        int a2 = a - AbstractC5042jJ2.a(c3105ba13 != null ? c3105ba13.b : a);
        int i4 = a2 < 0 ? 0 : a2;
        int i5 = c4007fB1.b;
        String p = C7363sb1.p(c4007fB1, i, g2);
        C3180bt0 c3180bt0 = EnumC0636Gc1.N;
        boolean z = i == i3;
        c3180bt0.getClass();
        EnumC0636Gc1 enumC0636Gc1 = (z || i4 <= 15) ? EnumC0636Gc1.O : i4 <= 50 ? EnumC0636Gc1.P : i4 <= 110 ? EnumC0636Gc1.Q : i4 <= 250 ? EnumC0636Gc1.R : EnumC0636Gc1.S;
        String p2 = C7363sb1.p(c4007fB1, i3, g2);
        String d = CJ2.d(i3);
        if (i5 != 0) {
            a = -a;
        }
        return new C0844Ic1(i2, i5, p, enumC0636Gc1, i4, p2, d, a);
    }

    public XB(C3606da1 c3606da1, int i, long j) {
        this.c = c3606da1;
        this.a = i;
        this.b = j;
    }

    public XB(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }
}
