package defpackage;

/* renamed from: rN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7056rN0 extends AbstractC7806uN0 {
    public final C6807qN0 a;

    public C7056rN0(C6807qN0 c6807qN0) {
        this.a = c6807qN0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7056rN0) && TX2.b(this.a, ((C7056rN0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
