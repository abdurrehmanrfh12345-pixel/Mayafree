package defpackage;

import java.util.Map;

/* renamed from: Bq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0171Bq0 implements InterfaceC0275Cq0 {
    public final Map a;

    public C0171Bq0(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0171Bq0) && TX2.b(this.a, ((C0171Bq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(all=" + this.a + ")";
    }
}
