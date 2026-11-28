package defpackage;

/* loaded from: classes.dex */
public final class SD1 {
    public final PD1 a;
    public final boolean b;
    public final InterfaceC4486h52 c;
    public final boolean d;
    public final Object e;
    public boolean f = true;

    public SD1(PD1 pd1, Object obj, boolean z, InterfaceC4486h52 interfaceC4486h52, boolean z2) {
        this.a = pd1;
        this.b = z;
        this.c = interfaceC4486h52;
        this.d = z2;
        this.e = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        ZE2.d("Unexpected form of a provided value");
        throw null;
    }
}
