package defpackage;

/* renamed from: Kv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1128Kv1 extends AbstractC6329oS2 {
    public final AbstractC6829qS2 a;

    public C1128Kv1(AbstractC6829qS2 abstractC6829qS2) {
        this.a = abstractC6829qS2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1128Kv1) && TX2.b(this.a, ((C1128Kv1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "None(outcome=" + this.a + ")";
    }
}
