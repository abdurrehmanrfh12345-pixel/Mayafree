package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* renamed from: xA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8504xA0 {
    public abstract AbstractC8504xA0 d();

    public boolean e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final C7254sA0 g() {
        if (this instanceof C7254sA0) {
            return (C7254sA0) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public final AA0 h() {
        if (this instanceof AA0) {
            return (AA0) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public final CA0 i() {
        if (this instanceof CA0) {
            return (CA0) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            KA0 ka0 = new KA0(stringWriter);
            ka0.R = true;
            C1209Lp2 c1209Lp2 = AbstractC1312Mp2.a;
            c1209Lp2.getClass();
            c1209Lp2.write(ka0, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
