package defpackage;

/* renamed from: lN2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5559lN2 implements InterfaceC8808yN2 {
    public final int a;

    public C5559lN2(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC8808yN2.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC8808yN2)) {
            return false;
        }
        C5559lN2 c5559lN2 = (C5559lN2) ((InterfaceC8808yN2) obj);
        if (this.a == c5559lN2.a) {
            Object obj2 = EnumC8308wN2.N;
            c5559lN2.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (EnumC8308wN2.N.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + EnumC8308wN2.N + ')';
    }
}
