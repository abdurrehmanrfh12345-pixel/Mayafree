package defpackage;

/* renamed from: k12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5220k12 implements InterfaceC5721m12 {
    public final String a;

    public C5220k12(String str) {
        this.a = str;
    }

    @Override // defpackage.InterfaceC5721m12
    public final String a() {
        return NZ2.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5220k12) && TX2.b(this.a, ((C5220k12) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Text(text="), this.a, ")");
    }
}
