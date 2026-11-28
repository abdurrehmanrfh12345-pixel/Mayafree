package defpackage;

/* renamed from: mc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5869mc2 extends AbstractC4078fT0 {
    public final String e;

    public C5869mc2(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5869mc2) && TX2.b(this.e, ((C5869mc2) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Personal(note="), this.e, ")");
    }
}
