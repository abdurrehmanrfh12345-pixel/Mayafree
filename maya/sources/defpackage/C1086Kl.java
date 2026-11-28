package defpackage;

import android.util.Range;
import android.util.Size;

/* renamed from: Kl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1086Kl {
    public static final Range e = new Range(0, 0);
    public final Size a;
    public final V10 b;
    public final Range c;
    public final InterfaceC5814mP d;

    public C1086Kl(Size size, V10 v10, Range range, InterfaceC5814mP interfaceC5814mP) {
        this.a = size;
        this.b = v10;
        this.c = range;
        this.d = interfaceC5814mP;
    }

    public final C1476Oe2 a() {
        C1476Oe2 c1476Oe2 = new C1476Oe2(5);
        c1476Oe2.O = this.a;
        c1476Oe2.P = this.b;
        c1476Oe2.Q = this.c;
        c1476Oe2.R = this.d;
        return c1476Oe2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1086Kl)) {
            return false;
        }
        C1086Kl c1086Kl = (C1086Kl) obj;
        if (this.a.equals(c1086Kl.a) && this.b.equals(c1086Kl.b) && this.c.equals(c1086Kl.c)) {
            InterfaceC5814mP interfaceC5814mP = c1086Kl.d;
            InterfaceC5814mP interfaceC5814mP2 = this.d;
            if (interfaceC5814mP2 == null) {
                if (interfaceC5814mP == null) {
                    return true;
                }
            } else if (interfaceC5814mP2.equals(interfaceC5814mP)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        InterfaceC5814mP interfaceC5814mP = this.d;
        return hashCode ^ (interfaceC5814mP == null ? 0 : interfaceC5814mP.hashCode());
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.a + ", dynamicRange=" + this.b + ", expectedFrameRateRange=" + this.c + ", implementationOptions=" + this.d + "}";
    }
}
