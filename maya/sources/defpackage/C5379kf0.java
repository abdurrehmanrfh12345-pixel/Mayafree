package defpackage;

/* renamed from: kf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5379kf0 extends AbstractC7074rR2 {
    public final C4628hf0 a;

    public C5379kf0(C4628hf0 c4628hf0) {
        this.a = c4628hf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5379kf0) && TX2.b(this.a, ((C5379kf0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(friend=" + this.a + ")";
    }
}
