package defpackage;

/* renamed from: yt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8933yt extends AbstractC0182Bt {
    public final C8683xt a;

    public C8933yt(C8683xt c8683xt) {
        this.a = c8683xt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8933yt) && TX2.b(this.a, ((C8933yt) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Existing(profile=" + this.a + ")";
    }
}
