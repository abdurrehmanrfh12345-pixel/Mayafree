package defpackage;

/* renamed from: Xy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2491Xy1 extends OS2 {
    public final String a;

    public C2491Xy1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2491Xy1) && TX2.b(this.a, ((C2491Xy1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Malformed(why="), this.a, ")");
    }
}
