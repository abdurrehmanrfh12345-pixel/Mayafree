package defpackage;

import java.io.Serializable;

/* renamed from: ur2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7928ur2 implements InterfaceC6021nE0, Serializable {
    public InterfaceC0439Ef0 N;
    public Object O;

    @Override // defpackage.InterfaceC6021nE0
    public final Object getValue() {
        if (this.O == q13.c0) {
            this.O = this.N.a();
            this.N = null;
        }
        return this.O;
    }

    public final String toString() {
        return this.O != q13.c0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
