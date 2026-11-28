package defpackage;

/* renamed from: tn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7661tn1 extends UP2 {
    public final String d;

    public C7661tn1(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7661tn1) && TX2.b(this.d, ((C7661tn1) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.d, ")");
    }
}
