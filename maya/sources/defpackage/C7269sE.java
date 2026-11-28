package defpackage;

/* renamed from: sE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7269sE extends AbstractC7769uE {
    public final C6770qE a;

    public C7269sE(C6770qE c6770qE) {
        this.a = c6770qE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7269sE) && TX2.b(this.a, ((C7269sE) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Played(result=" + this.a + ")";
    }
}
