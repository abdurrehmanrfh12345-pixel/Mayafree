package defpackage;

import java.util.Map;

/* renamed from: On0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1510On0 implements InterfaceC1614Pn0 {
    public final Map a;

    public C1510On0(C7314sP0 c7314sP0) {
        this.a = c7314sP0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1510On0) && TX2.b(this.a, ((C1510On0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(all=" + this.a + ")";
    }
}
