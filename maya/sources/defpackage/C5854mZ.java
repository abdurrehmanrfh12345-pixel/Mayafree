package defpackage;

/* renamed from: mZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5854mZ extends AbstractC6104nZ {
    public final String c;

    public C5854mZ(String str) {
        super(false, "unreachable");
        this.c = str;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC6454oy.g(new StringBuilder("Badlav likhne wala model abhi jawab nahi de paaya, isliye '"), this.c, "' waisa ka waisa hai, kuch nahi badla. Thodi der baad dobara try karo, ya Boss poora naya text bolein to content me bhejo.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5854mZ) && TX2.b(this.c, ((C5854mZ) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("WriterFailed(fileName="), this.c, ")");
    }
}
