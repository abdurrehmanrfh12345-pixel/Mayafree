package defpackage;

/* renamed from: Bn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0159Bn0 {
    public final String a;

    public C0159Bn0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0159Bn0) && TX2.b(this.a, ((C0159Bn0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("TooLong(why="), this.a, ")");
    }
}
