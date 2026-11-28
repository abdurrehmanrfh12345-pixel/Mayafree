package defpackage;

/* renamed from: iB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4761iB2 extends AbstractC5761mB2 {
    public final String a;

    public C4761iB2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4761iB2) && TX2.b(this.a, ((C4761iB2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
