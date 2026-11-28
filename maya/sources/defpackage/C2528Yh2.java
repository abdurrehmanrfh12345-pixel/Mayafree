package defpackage;

/* renamed from: Yh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2528Yh2 extends AbstractC2632Zh2 {
    public final String b;

    public C2528Yh2(String str) {
        super("FAILED");
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2528Yh2) && TX2.b(this.b, ((C2528Yh2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.b, ")");
    }
}
