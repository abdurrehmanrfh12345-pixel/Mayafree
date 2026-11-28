package defpackage;

/* renamed from: sB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7259sB1 {
    public final String a;

    public C7259sB1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7259sB1)) {
            return false;
        }
        return TX2.b(this.a, ((C7259sB1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
