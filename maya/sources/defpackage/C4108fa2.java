package defpackage;

/* renamed from: fa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4108fa2 extends AbstractC4861ia2 {
    public final String a;

    public C4108fa2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4108fa2) && TX2.b(this.a, ((C4108fa2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Done(note="), this.a, ")");
    }
}
