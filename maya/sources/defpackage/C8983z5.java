package defpackage;

/* renamed from: z5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8983z5 implements C5 {
    public final String a;

    public C8983z5(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8983z5) && TX2.b(this.a, ((C8983z5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("GiveUp(message="), this.a, ")");
    }
}
