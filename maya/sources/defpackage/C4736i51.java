package defpackage;

/* renamed from: i51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4736i51 extends W03 {
    public final String a;

    public C4736i51(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4736i51) && TX2.b(this.a, ((C4736i51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("OtherTool(tool="), this.a, ")");
    }
}
