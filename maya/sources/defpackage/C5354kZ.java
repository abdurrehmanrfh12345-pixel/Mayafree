package defpackage;

/* renamed from: kZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5354kZ extends AbstractC6104nZ {
    public final String c;

    public C5354kZ(String str) {
        super(false, "needs_input");
        this.c = str;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC6454oy.g(new StringBuilder("'"), this.c, "' khula par uska text main padh nahi paayi (file kharab hai ya kisi aur app ne aise save ki hai). Kuch nahi badla. Boss se poochho: poori baat bata dein to create_document se naya bana doon?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5354kZ) && TX2.b(this.c, ((C5354kZ) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreadable(fileName="), this.c, ")");
    }
}
