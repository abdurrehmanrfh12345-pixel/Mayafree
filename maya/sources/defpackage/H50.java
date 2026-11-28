package defpackage;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class H50 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final Object d;
    public Object e;
    public Object f;

    public H50(I i) {
        this.d = i;
        this.e = new HashMap();
    }

    public Bundle a(String str) {
        if (!this.b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = (Bundle) this.e;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = (Bundle) this.e;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.e;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.e = null;
        }
        return bundle2;
    }

    public void b(C2165Uv c2165Uv, boolean z) {
        if (!this.a) {
            if (c2165Uv != null) {
                c2165Uv.c(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z2 = this.b;
        C7371sd1 c7371sd1 = (C7371sd1) this.e;
        if (!z2) {
            if (AbstractC2811aP2.d()) {
                c7371sd1.h(0);
            } else {
                c7371sd1.i(0);
            }
            if (c2165Uv != null) {
                c2165Uv.c(new Exception("Camera is not active."));
                return;
            }
            return;
        }
        this.c = z;
        ((C6446ow) this.d).d(z);
        Integer valueOf = Integer.valueOf(z ? 1 : 0);
        if (AbstractC2811aP2.d()) {
            c7371sd1.h(valueOf);
        } else {
            c7371sd1.i(valueOf);
        }
        C2165Uv c2165Uv2 = (C2165Uv) this.f;
        if (c2165Uv2 != null) {
            c2165Uv2.c(new Exception("There is a new enableTorch being set"));
        }
        this.f = c2165Uv;
    }

    public InterfaceC6808qN1 c() {
        String str;
        InterfaceC6808qN1 interfaceC6808qN1;
        Iterator it = ((XM1) this.d).iterator();
        do {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) tm1.next();
            str = (String) entry.getKey();
            interfaceC6808qN1 = (InterfaceC6808qN1) entry.getValue();
        } while (!TX2.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC6808qN1;
    }

    public void d(BI0 bi0) {
        if (!(!this.a)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        bi0.a(new C8717y1(this, 3));
        this.a = true;
    }

    public void e(String str, InterfaceC6808qN1 interfaceC6808qN1) {
        Object obj;
        XM1 xm1 = (XM1) this.d;
        UM1 d = xm1.d(str);
        if (d != null) {
            obj = d.O;
        } else {
            UM1 um1 = new UM1(str, interfaceC6808qN1);
            xm1.Q++;
            UM1 um12 = xm1.O;
            if (um12 == null) {
                xm1.N = um1;
                xm1.O = um1;
            } else {
                um12.P = um1;
                um1.Q = um12;
                xm1.O = um1;
            }
            obj = null;
        }
        if (((InterfaceC6808qN1) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public void f() {
        if (!this.c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        UF1 uf1 = (UF1) this.f;
        if (uf1 == null) {
            uf1 = new UF1(this);
        }
        this.f = uf1;
        try {
            C6783qH0.class.getDeclaredConstructor(null);
            UF1 uf12 = (UF1) this.f;
            if (uf12 != null) {
                uf12.a.add(C6783qH0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + C6783qH0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public H50() {
        this.d = new XM1();
        this.c = true;
    }

    public H50(C6446ow c6446ow, C7199rx c7199rx) {
        this.d = c6446ow;
        this.a = AbstractC5821mQ2.e(new N2(c7199rx, 5));
        this.e = new OJ0(0);
        c6446ow.a(new C3691dw(this, 1));
    }
}
