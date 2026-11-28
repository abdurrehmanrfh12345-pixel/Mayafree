package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class SK0 implements UK0 {
    public final File a;

    public SK0(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SK0) && TX2.b(this.a, ((SK0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(file=" + this.a + ")";
    }
}
