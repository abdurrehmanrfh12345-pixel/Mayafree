package defpackage;

/* renamed from: oA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6255oA0 extends AbstractC4100fY2 {
    public final String a;

    public C6255oA0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6255oA0) && TX2.b(this.a, ((C6255oA0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(why="), this.a, ")");
    }
}
