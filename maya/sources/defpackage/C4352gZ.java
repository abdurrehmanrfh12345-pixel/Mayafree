package defpackage;

/* renamed from: gZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4352gZ extends AbstractC6104nZ {
    public final String c;

    public C4352gZ(String str) {
        super(false, "error");
        this.c = str;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC6454oy.g(new StringBuilder("Is phone pe document badalne ka tareeka abhi load nahi hua (app band karke dobara kholo). '"), this.c, "' waisa hi hai. Boss poora naya text bolein to content me bhejo, main seedha likh dungi.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4352gZ) && TX2.b(this.c, ((C4352gZ) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoWriter(fileName="), this.c, ")");
    }
}
