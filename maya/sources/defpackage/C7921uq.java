package defpackage;

/* renamed from: uq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7921uq extends AbstractC8171vq {
    public final C4109fb a;

    public C7921uq(C4109fb c4109fb) {
        this.a = c4109fb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7921uq) && TX2.b(this.a, ((C7921uq) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(bitmap=" + this.a + ")";
    }
}
