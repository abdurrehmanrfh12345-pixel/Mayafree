package defpackage;

/* renamed from: Ud2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2096Ud2 extends AbstractC2871ae2 {
    public final String a;

    public C2096Ud2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2096Ud2) && TX2.b(this.a, ((C2096Ud2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Done(via="), this.a, ")");
    }
}
