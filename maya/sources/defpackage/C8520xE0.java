package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: xE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8520xE0 implements InterfaceC4022fF0 {
    public final QE0 a;
    public final C8270wE0 b;
    public final InterfaceC4273gF0 c;

    public C8520xE0(QE0 qe0, C8270wE0 c8270wE0, C3874ef c3874ef) {
        this.a = qe0;
        this.b = c8270wE0;
        this.c = c3874ef;
    }

    @Override // defpackage.InterfaceC4022fF0
    public final int a(Object obj) {
        return this.c.a(obj);
    }

    @Override // defpackage.InterfaceC4022fF0
    public final int b() {
        return this.b.h().O;
    }

    @Override // defpackage.InterfaceC4022fF0
    public final void c(int i, Object obj, TO to, int i2) {
        int i3;
        to.d0(1493551140);
        if ((i2 & 6) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= to.i(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.g(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 147) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC4857iZ2.a(obj, i, this.a.o, AbstractC1416Np2.o(726189336, to, new C5234k5(this, i, 10)), to, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2237Vn(this, i, obj, i2, 3);
        }
    }

    @Override // defpackage.InterfaceC4022fF0
    public final Object d(int i) {
        return this.b.g(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8520xE0)) {
            return false;
        }
        return TX2.b(this.b, ((C8520xE0) obj).b);
    }

    @Override // defpackage.InterfaceC4022fF0
    public final Object getKey(int i) {
        Object key = this.c.getKey(i);
        return key == null ? this.b.i(i) : key;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
