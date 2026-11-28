package defpackage;

/* renamed from: sd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C7371sd1 extends OJ0 {
    @Override // defpackage.OJ0
    public final void h(Object obj) {
        OJ0.a("setValue");
        this.g++;
        this.e = obj;
        b(null);
    }

    public final void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == OJ0.k;
            this.f = obj;
        }
        if (z) {
            C2213Vh.m().n(this.j);
        }
    }
}
