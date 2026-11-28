package defpackage;

/* renamed from: iq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4922iq0 {
    public final String a;

    public C4922iq0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4922iq0) && TX2.b(this.a, ((C4922iq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Denied(id="), this.a, ")");
    }
}
