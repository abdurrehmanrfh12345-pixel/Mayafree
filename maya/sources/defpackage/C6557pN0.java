package defpackage;

/* renamed from: pN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6557pN0 extends AbstractC4716i03 {
    public final String a;

    public C6557pN0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6557pN0) && TX2.b(this.a, ((C6557pN0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Server(code="), this.a, ")");
    }
}
