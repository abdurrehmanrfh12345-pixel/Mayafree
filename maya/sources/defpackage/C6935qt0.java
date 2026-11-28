package defpackage;

/* renamed from: qt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6935qt0 extends XU2 {
    public final String a;

    public C6935qt0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6935qt0) && TX2.b(this.a, ((C6935qt0) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Empty(message="), this.a, ")");
    }
}
