package defpackage;

/* renamed from: vO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8061vO1 extends AbstractC6603pY2 {
    public final String a;

    public C8061vO1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8061vO1) && TX2.b(this.a, ((C8061vO1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(why="), this.a, ")");
    }
}
