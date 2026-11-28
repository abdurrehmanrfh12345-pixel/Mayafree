package defpackage;

/* loaded from: classes.dex */
public final class I2 {
    public YQ2 a;

    public final void a(Object obj) {
        C0589Fq2 c0589Fq2;
        YQ2 yq2 = this.a;
        if (yq2 != null) {
            yq2.b(obj);
            c0589Fq2 = C0589Fq2.a;
        } else {
            c0589Fq2 = null;
        }
        if (c0589Fq2 == null) {
            throw new IllegalStateException("Launcher has not been initialized".toString());
        }
    }
}
