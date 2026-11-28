package defpackage;

/* renamed from: u42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7732u42 extends AbstractC4465h03 {
    public final C3857ea2 a;

    public C7732u42(C3857ea2 c3857ea2) {
        this.a = c3857ea2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7732u42) && TX2.b(this.a, ((C7732u42) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Played(step=" + this.a + ")";
    }
}
