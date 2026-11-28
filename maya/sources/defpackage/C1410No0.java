package defpackage;

/* renamed from: No0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1410No0 extends AbstractC1930So0 {
    public final String a;

    public C1410No0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1410No0) && TX2.b(this.a, ((C1410No0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Malformed(why="), this.a, ")");
    }
}
