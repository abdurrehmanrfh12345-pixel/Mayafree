package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: iL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4798iL {
    public static final C3356ca2 a = new PD1(C8429ws.g0);
    public static final C3356ca2 b = new PD1(C8429ws.h0);

    public static final long a(C4547hL c4547hL, long j) {
        if (ZK.c(j, c4547hL.a)) {
            return c4547hL.b;
        }
        if (ZK.c(j, c4547hL.f)) {
            return c4547hL.g;
        }
        if (ZK.c(j, c4547hL.j)) {
            return c4547hL.k;
        }
        if (ZK.c(j, c4547hL.n)) {
            return c4547hL.o;
        }
        if (ZK.c(j, c4547hL.w)) {
            return c4547hL.x;
        }
        if (ZK.c(j, c4547hL.c)) {
            return c4547hL.d;
        }
        if (ZK.c(j, c4547hL.h)) {
            return c4547hL.i;
        }
        if (ZK.c(j, c4547hL.l)) {
            return c4547hL.m;
        }
        if (ZK.c(j, c4547hL.y)) {
            return c4547hL.z;
        }
        if (ZK.c(j, c4547hL.u)) {
            return c4547hL.v;
        }
        boolean c = ZK.c(j, c4547hL.p);
        long j2 = c4547hL.q;
        if (!c) {
            if (ZK.c(j, c4547hL.r)) {
                return c4547hL.s;
            }
            if (!ZK.c(j, c4547hL.D) && !ZK.c(j, c4547hL.F) && !ZK.c(j, c4547hL.G) && !ZK.c(j, c4547hL.H) && !ZK.c(j, c4547hL.I) && !ZK.c(j, c4547hL.J)) {
                int i = ZK.i;
                return ZK.h;
            }
        }
        return j2;
    }

    public static final long b(long j, TO to) {
        to.b0(-1680936624);
        long a2 = a((C4547hL) to.l(a), j);
        if (a2 == 16) {
            a2 = ((ZK) to.l(AbstractC6072nR.a)).a;
        }
        to.r(false);
        return a2;
    }

    public static final long c(C4547hL c4547hL, int i) {
        switch (AbstractC8195vw.C(i)) {
            case 0:
                return c4547hL.n;
            case 1:
                return c4547hL.w;
            case 2:
                return c4547hL.y;
            case 3:
                return c4547hL.v;
            case 4:
                return c4547hL.e;
            case 5:
                return c4547hL.u;
            case 6:
                return c4547hL.o;
            case 7:
                return c4547hL.x;
            case 8:
                return c4547hL.z;
            case 9:
                return c4547hL.b;
            case 10:
                return c4547hL.d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return ZK.h;
            case TYPE_UINT32_VALUE:
                return c4547hL.g;
            case TYPE_ENUM_VALUE:
                return c4547hL.i;
            case TYPE_SINT32_VALUE:
                return c4547hL.q;
            case TYPE_SINT64_VALUE:
                return c4547hL.s;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return c4547hL.k;
            case 20:
                return c4547hL.m;
            case 23:
                return c4547hL.A;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return c4547hL.B;
            case 25:
                return c4547hL.a;
            case 26:
                return c4547hL.c;
            case 29:
                return c4547hL.C;
            case 30:
                return c4547hL.f;
            case 31:
                return c4547hL.h;
            case 34:
                return c4547hL.p;
            case 35:
                return c4547hL.D;
            case 36:
                return c4547hL.F;
            case 37:
                return c4547hL.G;
            case 38:
                return c4547hL.H;
            case 39:
                return c4547hL.I;
            case 40:
                return c4547hL.J;
            case 41:
                return c4547hL.E;
            case 42:
                return c4547hL.t;
            case 43:
                return c4547hL.r;
            case 44:
                return c4547hL.j;
            case 45:
                return c4547hL.l;
        }
    }

    public static final long d(int i, TO to) {
        return c((C4547hL) to.l(a), i);
    }

    public static C4547hL e() {
        long j = AbstractC3293cL.t;
        return new C4547hL(j, AbstractC3293cL.j, AbstractC3293cL.u, AbstractC3293cL.k, AbstractC3293cL.e, AbstractC3293cL.w, AbstractC3293cL.l, AbstractC3293cL.x, AbstractC3293cL.m, AbstractC3293cL.H, AbstractC3293cL.p, AbstractC3293cL.I, AbstractC3293cL.q, AbstractC3293cL.a, AbstractC3293cL.g, AbstractC3293cL.y, AbstractC3293cL.n, AbstractC3293cL.G, AbstractC3293cL.o, j, AbstractC3293cL.f, AbstractC3293cL.d, AbstractC3293cL.b, AbstractC3293cL.h, AbstractC3293cL.c, AbstractC3293cL.i, AbstractC3293cL.r, AbstractC3293cL.s, AbstractC3293cL.v, AbstractC3293cL.z, AbstractC3293cL.F, AbstractC3293cL.A, AbstractC3293cL.B, AbstractC3293cL.C, AbstractC3293cL.D, AbstractC3293cL.E);
    }
}
