package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* renamed from: xK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8545xK1 {
    public final Resources a;
    public final Resources.Theme b;

    public C8545xK1(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8545xK1.class != obj.getClass()) {
            return false;
        }
        C8545xK1 c8545xK1 = (C8545xK1) obj;
        return this.a.equals(c8545xK1.a) && Objects.equals(this.b, c8545xK1.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
