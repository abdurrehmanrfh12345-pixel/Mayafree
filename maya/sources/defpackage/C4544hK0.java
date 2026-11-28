package defpackage;

/* renamed from: hK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4544hK0 extends MZ2 {
    public final boolean a;

    public C4544hK0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4544hK0) && this.a == ((C4544hK0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "UserStopped(forced=" + this.a + ")";
    }
}
