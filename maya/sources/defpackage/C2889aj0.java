package defpackage;

/* renamed from: aj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2889aj0 extends MS2 {
    public final String b;

    public C2889aj0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2889aj0) && TX2.b(this.b, ((C2889aj0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.b, ")");
    }
}
