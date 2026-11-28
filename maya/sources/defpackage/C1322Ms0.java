package defpackage;

import android.util.Rational;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import java.util.UUID;
import java.util.concurrent.Executor;

/* renamed from: Ms0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1322Ms0 implements InterfaceC6433os2 {
    public final /* synthetic */ int a;
    public final C0120Bd1 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1322Ms0(int i) {
        this(C0120Bd1.g(), 0);
        this.a = i;
        switch (i) {
            case 1:
                this(C0120Bd1.g(), 1);
                return;
            case 2:
                this(C0120Bd1.g(), 2);
                return;
            default:
                return;
        }
    }

    @Override // defpackage.D60
    public final InterfaceC5622ld1 a() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.InterfaceC6433os2
    public final InterfaceC6683ps2 b() {
        switch (this.a) {
            case 0:
                return new C2154Us0(C7411sn1.e(this.b));
            case 1:
                return new C3931et0(C7411sn1.e(this.b));
            case 2:
                return new C2758aC1(C7411sn1.e(this.b));
            default:
                return new C0501Eu2(C7411sn1.e(this.b));
        }
    }

    public C1634Ps0 c() {
        C2154Us0 c2154Us0 = new C2154Us0(C7411sn1.e(this.b));
        InterfaceC4186fu0.s(c2154Us0);
        return new C1634Ps0(c2154Us0);
    }

    public C3680dt0 d() {
        Object obj;
        Integer num;
        C2641Zk c2641Zk = C3931et0.R;
        C0120Bd1 c0120Bd1 = this.b;
        c0120Bd1.getClass();
        Object obj2 = null;
        try {
            obj = c0120Bd1.h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            c0120Bd1.p(InterfaceC3684du0.j, num2);
        } else {
            c0120Bd1.p(InterfaceC3684du0.j, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
        }
        C3931et0 c3931et0 = new C3931et0(C7411sn1.e(c0120Bd1));
        InterfaceC4186fu0.s(c3931et0);
        C3680dt0 c3680dt0 = new C3680dt0(c3931et0);
        try {
            obj2 = c0120Bd1.h(InterfaceC4186fu0.p);
        } catch (IllegalArgumentException unused2) {
        }
        Size size = (Size) obj2;
        if (size != null) {
            c3680dt0.q = new Rational(size.getWidth(), size.getHeight());
        }
        C2641Zk c2641Zk2 = InterfaceC1039Jz0.v;
        Object m = AbstractC7102rY2.m();
        try {
            m = c0120Bd1.h(c2641Zk2);
        } catch (IllegalArgumentException unused3) {
        }
        AbstractC9082zT2.g((Executor) m, "The IO executor can't be null");
        C2641Zk c2641Zk3 = C3931et0.P;
        if (!c0120Bd1.N.containsKey(c2641Zk3) || ((num = (Integer) c0120Bd1.h(c2641Zk3)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
            return c3680dt0;
        }
        throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ZB1, ms2] */
    public ZB1 e() {
        C2758aC1 c2758aC1 = new C2758aC1(C7411sn1.e(this.b));
        InterfaceC4186fu0.s(c2758aC1);
        ?? abstractC5933ms2 = new AbstractC5933ms2(c2758aC1);
        abstractC5933ms2.n = ZB1.t;
        return abstractC5933ms2;
    }

    public void f() {
        this.b.p(C2154Us0.O, 0);
    }

    public void g() {
        this.b.p(C2154Us0.R, 2);
    }

    public C1322Ms0(C0120Bd1 c0120Bd1, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        this.a = i;
        switch (i) {
            case 1:
                this.b = c0120Bd1;
                Object obj5 = null;
                try {
                    obj = c0120Bd1.h(InterfaceC5134jg2.A);
                } catch (IllegalArgumentException unused) {
                    obj = null;
                }
                Class cls = (Class) obj;
                if (cls != null && !cls.equals(C3680dt0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                C2641Zk c2641Zk = InterfaceC5134jg2.A;
                C0120Bd1 c0120Bd12 = this.b;
                c0120Bd12.p(c2641Zk, C3680dt0.class);
                try {
                    obj5 = c0120Bd12.h(InterfaceC5134jg2.z);
                } catch (IllegalArgumentException unused2) {
                }
                if (obj5 == null) {
                    this.b.p(InterfaceC5134jg2.z, C3680dt0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.b = c0120Bd1;
                Object obj6 = null;
                try {
                    obj2 = c0120Bd1.h(InterfaceC5134jg2.A);
                } catch (IllegalArgumentException unused3) {
                    obj2 = null;
                }
                Class cls2 = (Class) obj2;
                if (cls2 != null && !cls2.equals(ZB1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                C2641Zk c2641Zk2 = InterfaceC5134jg2.A;
                C0120Bd1 c0120Bd13 = this.b;
                c0120Bd13.p(c2641Zk2, ZB1.class);
                try {
                    obj6 = c0120Bd13.h(InterfaceC5134jg2.z);
                } catch (IllegalArgumentException unused4) {
                }
                if (obj6 == null) {
                    this.b.p(InterfaceC5134jg2.z, ZB1.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                c0120Bd1.p(InterfaceC4186fu0.o, 2);
                return;
            case 3:
                this.b = c0120Bd1;
                if (c0120Bd1.N.containsKey(C0501Eu2.O)) {
                    Object obj7 = null;
                    try {
                        obj3 = c0120Bd1.h(InterfaceC5134jg2.A);
                    } catch (IllegalArgumentException unused5) {
                        obj3 = null;
                    }
                    Class cls3 = (Class) obj3;
                    if (cls3 != null && !cls3.equals(C0397Du2.class)) {
                        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                    }
                    C2641Zk c2641Zk3 = InterfaceC5134jg2.A;
                    C0120Bd1 c0120Bd14 = this.b;
                    c0120Bd14.p(c2641Zk3, C0397Du2.class);
                    try {
                        obj7 = c0120Bd14.h(InterfaceC5134jg2.z);
                    } catch (IllegalArgumentException unused6) {
                    }
                    if (obj7 == null) {
                        c0120Bd14.p(InterfaceC5134jg2.z, C0397Du2.class.getCanonicalName() + "-" + UUID.randomUUID());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("VideoOutput is required");
            default:
                this.b = c0120Bd1;
                Object obj8 = null;
                try {
                    obj4 = c0120Bd1.h(InterfaceC5134jg2.A);
                } catch (IllegalArgumentException unused7) {
                    obj4 = null;
                }
                Class cls4 = (Class) obj4;
                if (cls4 != null && !cls4.equals(C1634Ps0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls4);
                }
                C2641Zk c2641Zk4 = InterfaceC5134jg2.A;
                C0120Bd1 c0120Bd15 = this.b;
                c0120Bd15.p(c2641Zk4, C1634Ps0.class);
                try {
                    obj8 = c0120Bd15.h(InterfaceC5134jg2.z);
                } catch (IllegalArgumentException unused8) {
                }
                if (obj8 == null) {
                    c0120Bd15.p(InterfaceC5134jg2.z, C1634Ps0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1322Ms0(InterfaceC1540Ou2 interfaceC1540Ou2) {
        this(r0, 3);
        this.a = 3;
        C0120Bd1 g = C0120Bd1.g();
        g.p(C0501Eu2.O, interfaceC1540Ou2);
    }
}
