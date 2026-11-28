package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: dN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3554dN1 implements InterfaceC3053bN1 {
    public static final C4275gF2 d;
    public final Map a;
    public final LinkedHashMap b = new LinkedHashMap();
    public InterfaceC4055fN1 c;

    static {
        MF0 mf0 = MF0.f0;
        XD1 xd1 = XD1.m0;
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        d = new C4275gF2(15, mf0, xd1);
    }

    public C3554dN1(Map map) {
        this.a = map;
    }

    @Override // defpackage.InterfaceC3053bN1
    public final void e(Object obj, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-1198538093);
        if ((i & 6) == 0) {
            i2 = (to.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            to.e0(obj);
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (Q == obj2) {
                InterfaceC4055fN1 interfaceC4055fN1 = this.c;
                if (!(interfaceC4055fN1 != null ? interfaceC4055fN1.b(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                Q = new C3303cN1(this, obj);
                to.l0(Q);
            }
            C3303cN1 c3303cN1 = (C3303cN1) Q;
            AbstractC8466x03.a(AbstractC4557hN1.a.a(c3303cN1.c), c5802mM, to, (i2 & 112) | 8);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            boolean i3 = to.i(this) | to.i(obj) | to.i(c3303cN1);
            Object Q2 = to.Q();
            if (i3 || Q2 == obj2) {
                Q2 = new C8036vI0(this, obj, c3303cN1, 24);
                to.l0(Q2);
            }
            AbstractC6793qJ2.b(c0589Fq2, (InterfaceC0543Ff0) Q2, to);
            to.w();
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(this, obj, c5802mM, i, 12);
        }
    }

    @Override // defpackage.InterfaceC3053bN1
    public final void f(Object obj) {
        C3303cN1 c3303cN1 = (C3303cN1) this.b.get(obj);
        if (c3303cN1 != null) {
            c3303cN1.b = false;
        } else {
            this.a.remove(obj);
        }
    }
}
