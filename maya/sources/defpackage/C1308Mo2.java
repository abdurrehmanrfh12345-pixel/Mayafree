package defpackage;

/* renamed from: Mo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1308Mo2 implements InterfaceC1205Lo2 {
    public final Object a;
    public final Object b;

    public C1308Mo2(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.InterfaceC1205Lo2
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC1205Lo2
    public final Object c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof InterfaceC1205Lo2) {
            InterfaceC1205Lo2 interfaceC1205Lo2 = (InterfaceC1205Lo2) obj;
            if (TX2.b(this.a, interfaceC1205Lo2.a())) {
                if (TX2.b(this.b, interfaceC1205Lo2.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
