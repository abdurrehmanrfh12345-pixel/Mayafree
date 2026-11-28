package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.UUID;

/* renamed from: Vw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2273Vw implements D60, InterfaceC6433os2 {
    public final /* synthetic */ int a;
    public final C0120Bd1 b;

    public C2273Vw(C0120Bd1 c0120Bd1) {
        Object obj;
        this.a = 3;
        this.b = c0120Bd1;
        Object obj2 = null;
        try {
            obj = c0120Bd1.h(InterfaceC5134jg2.A);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        Class cls = (Class) obj;
        if (cls != null && !cls.equals(C1045Ka2.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        C2641Zk c2641Zk = InterfaceC5134jg2.A;
        C0120Bd1 c0120Bd12 = this.b;
        c0120Bd12.p(c2641Zk, C1045Ka2.class);
        try {
            obj2 = c0120Bd12.h(InterfaceC5134jg2.z);
        } catch (IllegalArgumentException unused2) {
        }
        if (obj2 == null) {
            c0120Bd12.p(InterfaceC5134jg2.z, C1045Ka2.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    public static C2273Vw c(InterfaceC5814mP interfaceC5814mP) {
        C2273Vw c2273Vw = new C2273Vw(2);
        interfaceC5814mP.k(new C0922Iw(2, c2273Vw, interfaceC5814mP));
        return c2273Vw;
    }

    @Override // defpackage.D60
    public InterfaceC5622ld1 a() {
        switch (this.a) {
            case 0:
                throw null;
            case 1:
            default:
                return this.b;
            case 2:
                throw null;
        }
    }

    @Override // defpackage.InterfaceC6433os2
    public InterfaceC6683ps2 b() {
        return new C1149La2(C7411sn1.e(this.b));
    }

    public void d(CaptureRequest.Key key, Object obj) {
        this.b.p(C2377Ww.D(key), obj);
    }

    public C2273Vw(int i) {
        Object obj;
        this.a = i;
        switch (i) {
            case 1:
                C0120Bd1 g = C0120Bd1.g();
                this.b = g;
                Object obj2 = null;
                try {
                    obj = g.h(InterfaceC5134jg2.A);
                } catch (IllegalArgumentException unused) {
                    obj = null;
                }
                Class cls = (Class) obj;
                if (cls != null && !cls.equals(C0722Gy.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                C2641Zk c2641Zk = InterfaceC5134jg2.A;
                C0120Bd1 c0120Bd1 = this.b;
                c0120Bd1.p(c2641Zk, C0722Gy.class);
                try {
                    obj2 = c0120Bd1.h(InterfaceC5134jg2.z);
                } catch (IllegalArgumentException unused2) {
                }
                if (obj2 == null) {
                    c0120Bd1.p(InterfaceC5134jg2.z, C0722Gy.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.b = C0120Bd1.g();
                return;
            default:
                this.b = C0120Bd1.g();
                return;
        }
    }
}
