package defpackage;

/* renamed from: rE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7019rE extends AbstractC7769uE {
    public final AbstractC6998r82 a;

    public C7019rE(AbstractC6998r82 abstractC6998r82) {
        this.a = abstractC6998r82;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7019rE) && TX2.b(this.a, ((C7019rE) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotUnderstood(outcome=" + this.a + ")";
    }
}
