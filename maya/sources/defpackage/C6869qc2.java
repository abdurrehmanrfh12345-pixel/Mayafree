package defpackage;

/* renamed from: qc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6869qc2 extends AbstractC1675Qc1 {
    public final String b;

    public C6869qc2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6869qc2) && TX2.b(this.b, ((C6869qc2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Silent(note="), this.b, ")");
    }
}
