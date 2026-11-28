package defpackage;

import java.io.File;
import java.util.List;

/* renamed from: sa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7358sa0 {
    public final File a;
    public final List b;

    public C7358sa0(File file, List list) {
        this.a = file;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7358sa0)) {
            return false;
        }
        C7358sa0 c7358sa0 = (C7358sa0) obj;
        return TX2.b(this.a, c7358sa0.a) && TX2.b(this.b, c7358sa0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.a + ", segments=" + this.b + ')';
    }
}
