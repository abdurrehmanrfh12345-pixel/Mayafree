package defpackage;

/* renamed from: fB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4008fB2 extends AbstractC5833mT2 {
    public final String a;

    public C4008fB2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4008fB2) && TX2.b(this.a, ((C4008fB2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(why="), this.a, ")");
    }
}
