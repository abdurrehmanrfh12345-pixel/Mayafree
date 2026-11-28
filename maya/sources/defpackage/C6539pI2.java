package defpackage;

/* renamed from: pI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6539pI2 implements FI2 {
    public final int a;

    public C6539pI2(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return FI2.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FI2)) {
            return false;
        }
        C6539pI2 c6539pI2 = (C6539pI2) ((FI2) obj);
        if (this.a == c6539pI2.a) {
            Object obj2 = CI2.N;
            c6539pI2.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (CI2.N.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + CI2.N + ')';
    }
}
