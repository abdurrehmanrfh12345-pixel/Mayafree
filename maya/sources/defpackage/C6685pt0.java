package defpackage;

/* renamed from: pt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6685pt0 extends XU2 {
    public final String a;

    public C6685pt0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6685pt0) && TX2.b(this.a, ((C6685pt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
