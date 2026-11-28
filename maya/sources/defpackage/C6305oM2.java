package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6305oM2 {
    public static final C6305oM2 d = new C6305oM2(0);
    public final NO2 a = new NO2();
    public boolean b;
    public boolean c;

    public C6305oM2() {
    }

    public static int a(DM2 dm2, Object obj) {
        dm2.getClass();
        dm2.getClass();
        PL2.l(0 << 3);
        if (XP2.O == null) {
            Charset charset = XM2.a;
        }
        EnumC2815aQ2 enumC2815aQ2 = EnumC2815aQ2.N;
        throw null;
    }

    public static boolean h(Map.Entry entry) {
        ((DM2) entry.getKey()).getClass();
        throw null;
    }

    public static final int i(Map.Entry entry) {
        DM2 dm2 = (DM2) entry.getKey();
        entry.getValue();
        dm2.getClass();
        throw null;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C6305oM2 clone() {
        C6305oM2 c6305oM2 = new C6305oM2();
        NO2 no2 = this.a;
        int i = no2.O;
        for (int i2 = 0; i2 < i; i2++) {
            QO2 d2 = no2.d(i2);
            c6305oM2.e((DM2) d2.N, d2.O);
        }
        for (Map.Entry entry : no2.b()) {
            c6305oM2.e((DM2) entry.getKey(), entry.getValue());
        }
        c6305oM2.c = this.c;
        return c6305oM2;
    }

    public final Iterator c() {
        NO2 no2 = this.a;
        return no2.isEmpty() ? Collections.emptyIterator() : this.c ? new C6429or2(((C4137fi) no2.entrySet()).iterator(), 2) : ((C4137fi) no2.entrySet()).iterator();
    }

    public final void d() {
        if (this.b) {
            return;
        }
        NO2 no2 = this.a;
        int i = no2.O;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = no2.d(i2).O;
            if (obj instanceof IM2) {
                IM2 im2 = (IM2) obj;
                im2.getClass();
                C3809eO2.c.a(im2.getClass()).a(im2);
                im2.g();
            }
        }
        if (!no2.Q) {
            for (int i3 = 0; i3 < no2.O; i3++) {
                ((DM2) no2.d(i3).N).getClass();
            }
            Iterator it = no2.b().iterator();
            while (it.hasNext()) {
                ((DM2) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        if (!no2.Q) {
            no2.P = no2.P.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(no2.P);
            no2.S = no2.S.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(no2.S);
            no2.Q = true;
        }
        this.b = true;
    }

    public final void e(DM2 dm2, Object obj) {
        dm2.getClass();
        Charset charset = XM2.a;
        obj.getClass();
        XP2 xp2 = XP2.O;
        EnumC2815aQ2 enumC2815aQ2 = EnumC2815aQ2.N;
        dm2.getClass();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6305oM2) {
            return this.a.equals(((C6305oM2) obj).a);
        }
        return false;
    }

    public final boolean f() {
        NO2 no2 = this.a;
        int i = no2.O;
        for (int i2 = 0; i2 < i; i2++) {
            if (!h(no2.d(i2))) {
                return false;
            }
        }
        Iterator it = no2.b().iterator();
        while (it.hasNext()) {
            if (!h((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g(Map.Entry entry) {
        DM2 dm2 = (DM2) entry.getKey();
        entry.getValue();
        dm2.getClass();
        dm2.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C6305oM2(int i) {
        d();
        d();
    }
}
