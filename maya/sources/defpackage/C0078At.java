package defpackage;

/* renamed from: At, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0078At extends AbstractC0182Bt {
    public final C8683xt a;

    public C0078At(C8683xt c8683xt) {
        this.a = c8683xt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0078At) && TX2.b(this.a, ((C0078At) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "New(profile=" + this.a + ")";
    }
}
