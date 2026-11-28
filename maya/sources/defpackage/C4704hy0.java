package defpackage;

/* renamed from: hy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4704hy0 extends AbstractC6455oy0 {
    public final boolean a;

    public C4704hy0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4704hy0) && this.a == ((C4704hy0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "ConfirmFirst(shown=" + this.a + ")";
    }
}
