package defpackage;

import java.io.Serializable;

/* renamed from: Ae2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0021Ae2 implements InterfaceC6021nE0, Serializable {
    public InterfaceC0439Ef0 N;
    public volatile Object O = q13.c0;
    public final Object P = this;

    public C0021Ae2(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC6021nE0
    public final Object getValue() {
        Object obj;
        Object obj2 = this.O;
        q13 q13Var = q13.c0;
        if (obj2 != q13Var) {
            return obj2;
        }
        synchronized (this.P) {
            obj = this.O;
            if (obj == q13Var) {
                obj = this.N.a();
                this.O = obj;
                this.N = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.O != q13.c0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
