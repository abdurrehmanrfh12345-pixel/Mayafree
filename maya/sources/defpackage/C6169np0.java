package defpackage;

import android.util.Range;
import android.util.Size;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: np0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6169np0 implements InterfaceC2296Wb2 {
    public int N;
    public final Object O;
    public Object P;
    public Object Q;
    public Object R;
    public Object S;
    public Object T;

    public C6169np0(W2 w2, C2258Vs0 c2258Vs0, TE1 te1, C3841eW2 c3841eW2) {
        List l;
        this.O = w2;
        this.P = c2258Vs0;
        this.Q = c3841eW2;
        H30 h30 = H30.N;
        this.R = h30;
        this.S = h30;
        this.T = new ArrayList();
        Proxy proxy = w2.g;
        if (proxy != null) {
            l = Collections.singletonList(proxy);
        } else {
            URI g = w2.i.g();
            if (g.getHost() == null) {
                l = AbstractC1013Js2.l(Proxy.NO_PROXY);
            } else {
                List<Proxy> select = w2.h.select(g);
                if (select != null && !select.isEmpty()) {
                    l = AbstractC1013Js2.x(select);
                } else {
                    l = AbstractC1013Js2.l(Proxy.NO_PROXY);
                }
            }
        }
        this.R = l;
        this.N = 0;
    }

    public boolean a() {
        return (this.N < ((List) this.R).size()) || (((ArrayList) this.T).isEmpty() ^ true);
    }

    @Override // defpackage.InterfaceC2296Wb2
    public Object get() {
        C3898el c3898el = (C3898el) this.R;
        int i = c3898el.d;
        Range range = C5373kd2.o;
        Range range2 = (Range) this.T;
        int intValue = !Objects.equals(range2, range) ? ((Integer) range2.clamp(Integer.valueOf(i))).intValue() : i;
        Integer valueOf = Integer.valueOf(intValue);
        Integer valueOf2 = Integer.valueOf(i);
        boolean equals = Objects.equals(range2, range);
        Object obj = range2;
        if (!equals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", valueOf, valueOf2, obj);
        Range range3 = ((C2645Zl) this.O).c;
        int i2 = ((V10) this.S).b;
        Size size = (Size) this.P;
        int i3 = intValue;
        int c = AbstractC0605Fu2.c(c3898el.c, i2, c3898el.h, i3, c3898el.d, size.getWidth(), c3898el.e, size.getHeight(), c3898el.f, range3);
        String str = (String) this.Q;
        int i4 = c3898el.g;
        C2437Xl a = AbstractC0605Fu2.a(i4, str);
        C2229Vl d = C2333Wl.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        d.a = str;
        int i5 = this.N;
        if (i5 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        d.c = i5;
        d.d = size;
        d.i = Integer.valueOf(c);
        d.g = Integer.valueOf(intValue);
        d.b = Integer.valueOf(i4);
        d.f = a;
        return d.a();
    }

    public C6169np0(String str, int i, C2645Zl c2645Zl, Size size, C3898el c3898el, V10 v10, Range range) {
        this.Q = str;
        this.N = i;
        this.O = c2645Zl;
        this.P = size;
        this.R = c3898el;
        this.S = v10;
        this.T = range;
    }

    public C6169np0(C6885qg2 c6885qg2) {
        this.O = c6885qg2;
        this.T = AbstractC6669pp0.a;
    }
}
