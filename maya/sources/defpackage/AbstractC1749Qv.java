package defpackage;

import java.io.Serializable;

/* renamed from: Qv, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1749Qv implements NA0, Serializable {
    public transient NA0 N;
    public final Object O;
    public final Class P;
    public final String Q;
    public final String R;
    public final boolean S;

    public AbstractC1749Qv(Object obj, Class cls, String str, String str2, boolean z) {
        this.O = obj;
        this.P = cls;
        this.Q = str;
        this.R = str2;
        this.S = z;
    }

    public abstract NA0 c();

    public final VF e() {
        Class cls = this.P;
        if (cls == null) {
            return null;
        }
        if (!this.S) {
            return AbstractC5784mH1.a(cls);
        }
        AbstractC5784mH1.a.getClass();
        return new C8169vp1(cls);
    }
}
