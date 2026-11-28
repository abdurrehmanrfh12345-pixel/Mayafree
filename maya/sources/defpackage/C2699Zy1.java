package defpackage;

/* renamed from: Zy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2699Zy1 extends OS2 {
    public final String a;

    public C2699Zy1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2699Zy1) && TX2.b(this.a, ((C2699Zy1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unknown(type="), this.a, ")");
    }
}
