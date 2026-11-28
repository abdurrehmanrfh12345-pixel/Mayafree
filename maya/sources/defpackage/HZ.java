package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class HZ extends JZ {
    public final File a;

    public HZ(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HZ) && TX2.b(this.a, ((HZ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(apk=" + this.a + ")";
    }
}
