package defpackage;

/* renamed from: wV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8338wV0 extends AbstractC8588xV0 {
    public final boolean a;

    public C8338wV0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8338wV0) && this.a == ((C8338wV0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Shown(loaded=" + this.a + ")";
    }
}
