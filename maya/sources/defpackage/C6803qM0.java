package defpackage;

/* renamed from: qM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6803qM0 extends AbstractC7552tM0 {
    public final String a;

    public C6803qM0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6803qM0) && TX2.b(this.a, ((C6803qM0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Missed(detail="), this.a, ")");
    }
}
