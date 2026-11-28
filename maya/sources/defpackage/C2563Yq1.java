package defpackage;

/* renamed from: Yq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2563Yq1 extends AbstractC3173br1 {
    public final String a;

    public C2563Yq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2563Yq1) && TX2.b(this.a, ((C2563Yq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Stopped(text="), this.a, ")");
    }
}
