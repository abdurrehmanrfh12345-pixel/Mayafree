package defpackage;

/* renamed from: x82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8498x82 implements InterfaceC6113nb0 {
    public final float a;
    public final float b;
    public final Object c;

    public C8498x82(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.InterfaceC6370od
    public final InterfaceC0601Ft2 a(C0897Ip2 c0897Ip2) {
        Object obj = this.c;
        return new C1121Kt2(this.a, this.b, obj == null ? null : (AbstractC7869ud) c0897Ip2.a.l(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8498x82)) {
            return false;
        }
        C8498x82 c8498x82 = (C8498x82) obj;
        return c8498x82.a == this.a && c8498x82.b == this.b && TX2.b(c8498x82.c, this.c);
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + AbstractC3830eU.g(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C8498x82(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
