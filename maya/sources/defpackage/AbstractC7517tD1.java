package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* renamed from: tD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7517tD1 {
    public static final float a;
    public static final InterfaceC0216Cb1 b;
    public static final float c = 240;
    public static final float d;
    public static final float e;
    public static final XT f;

    static {
        float f2 = 10;
        a = f2;
        b = a.o(AbstractC6832qT1.b(androidx.compose.ui.layout.a.b(C9113zb1.b, C7809uO.Z), true, C5690lu1.q0), 0.0f, f2, 1);
        float f3 = AbstractC7767uD1.c;
        d = f3;
        e = AbstractC7767uD1.d - (f3 * 2);
        new XT(0.2f, 0.0f, 0.8f, 1.0f);
        new XT(0.4f, 0.0f, 1.0f, 1.0f);
        new XT(0.0f, 0.0f, 0.65f, 1.0f);
        new XT(0.1f, 0.0f, 0.45f, 1.0f);
        f = new XT(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, long j, float f2, long j2, int i, TO to, int i2, int i3) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        float f3;
        long j3;
        int i5;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i6;
        int i7;
        long j4;
        float f4;
        C2500Ya2 c2500Ya2;
        int i8;
        long j5;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        InterfaceC0216Cb1 l;
        C2500Ya2 c2500Ya22;
        boolean z;
        boolean i9;
        Object Q;
        long j6;
        InterfaceC0216Cb1 interfaceC0216Cb15;
        InterfaceC0216Cb1 interfaceC0216Cb16;
        int i10;
        InterfaceC0216Cb1 interfaceC0216Cb17;
        long j7;
        int i11;
        C5276kF1 v;
        to.d0(-115871647);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i2 & 6) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i4 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i2;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.f(j) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            f3 = f2;
            i4 |= to.d(f3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i2 & 3072) != 0) {
                j3 = j2;
                i4 |= ((i3 & 8) == 0 && to.f(j3)) ? 2048 : 1024;
            } else {
                j3 = j2;
            }
            i5 = i4 | 24576;
            if ((i5 & 9363) == 9362 || !to.F()) {
                to.X();
                if ((i2 & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb18 = i12 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    float f5 = i13 == 0 ? AbstractC6018nD1.a : f3;
                    if ((i3 & 8) != 0) {
                        float f6 = AbstractC6018nD1.a;
                        i5 &= -7169;
                        j3 = ZK.g;
                    }
                    interfaceC0216Cb13 = interfaceC0216Cb18;
                    i6 = AbstractC6018nD1.c;
                    i7 = i5;
                    j4 = j3;
                    f4 = f5;
                } else {
                    to.V();
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                    }
                    i6 = i;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    j4 = j3;
                    f4 = f3;
                    i7 = i5;
                }
                to.s();
                c2500Ya2 = new C2500Ya2(((PW) to.l(AbstractC3560dP.f)).B(f4), 0.0f, i6, 0, null, 26);
                C3696dx0 e2 = BX2.e(1, to, null);
                C0897Ip2 c0897Ip2 = AbstractC7936ut2.b;
                C3229c5 c3229c5 = AbstractC5473l20.d;
                i8 = i7;
                j5 = j4;
                float f7 = f4;
                interfaceC0216Cb14 = interfaceC0216Cb13;
                C2945ax0 b2 = BX2.b(e2, 0, 5, c0897Ip2, AbstractC4833iT2.m(AbstractC4833iT2.q(6660, 0, c3229c5, 2), 0, 6), null, to, 33208, 16);
                C2945ax0 a2 = BX2.a(e2, 0.0f, 286.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1332, 0, c3229c5, 2), 0, 6), null, to, 4536, 8);
                C8155vm c8155vm = new C8155vm(6);
                c8155vm.a = 1332;
                C6763qC0 a3 = c8155vm.a(0, Float.valueOf(0.0f));
                XT xt = f;
                a3.b = xt;
                c8155vm.a(666, Float.valueOf(290.0f));
                C2945ax0 a4 = BX2.a(e2, 0.0f, 290.0f, AbstractC4833iT2.m(new C7012rC0(c8155vm), 0, 6), null, to, 4536, 8);
                C8155vm c8155vm2 = new C8155vm(6);
                c8155vm2.a = 1332;
                c8155vm2.a(666, Float.valueOf(0.0f)).b = xt;
                c8155vm2.a(c8155vm2.a, Float.valueOf(290.0f));
                C2945ax0 a5 = BX2.a(e2, 0.0f, 290.0f, AbstractC4833iT2.m(new C7012rC0(c8155vm2), 0, 6), null, to, 4536, 8);
                l = d.l(AbstractC6832qT1.b(interfaceC0216Cb14, true, C5690lu1.r0), e);
                if ((((i8 & 7168) ^ 3072) > 2048 || !to.f(j5)) && (i8 & 3072) != 2048) {
                    c2500Ya22 = c2500Ya2;
                    z = false;
                } else {
                    z = true;
                    c2500Ya22 = c2500Ya2;
                }
                C2500Ya2 c2500Ya23 = c2500Ya22;
                i9 = ((i8 & 896) != 256) | z | to.i(c2500Ya22) | to.g(b2) | to.g(a4) | to.g(a5) | to.g(a2) | ((((i8 & 112) ^ 48) <= 32 && to.f(j)) || (i8 & 48) == 32);
                Q = to.Q();
                if (!i9 || Q == OO.a) {
                    j6 = j5;
                    interfaceC0216Cb15 = l;
                    interfaceC0216Cb16 = interfaceC0216Cb14;
                    i10 = 0;
                    Object c6268oD1 = new C6268oD1(j5, c2500Ya23, b2, a4, a5, a2, f7, j);
                    to.l0(c6268oD1);
                    Q = c6268oD1;
                } else {
                    j6 = j5;
                    interfaceC0216Cb15 = l;
                    interfaceC0216Cb16 = interfaceC0216Cb14;
                    i10 = 0;
                }
                FY2.a(interfaceC0216Cb15, (InterfaceC0543Ff0) Q, to, i10);
                interfaceC0216Cb17 = interfaceC0216Cb16;
                f3 = f7;
                j7 = j6;
                i11 = i6;
            } else {
                to.V();
                interfaceC0216Cb17 = interfaceC0216Cb12;
                j7 = j3;
                i11 = i;
            }
            v = to.v();
            if (v == null) {
                v.d = new C6518pD1(interfaceC0216Cb17, j, f3, j7, i11, i2, i3);
                return;
            }
            return;
        }
        f3 = f2;
        if ((i2 & 3072) != 0) {
        }
        i5 = i4 | 24576;
        if ((i5 & 9363) == 9362) {
        }
        to.X();
        if ((i2 & 1) != 0) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        if ((i3 & 8) != 0) {
        }
        interfaceC0216Cb13 = interfaceC0216Cb18;
        i6 = AbstractC6018nD1.c;
        i7 = i5;
        j4 = j3;
        f4 = f5;
        to.s();
        c2500Ya2 = new C2500Ya2(((PW) to.l(AbstractC3560dP.f)).B(f4), 0.0f, i6, 0, null, 26);
        C3696dx0 e22 = BX2.e(1, to, null);
        C0897Ip2 c0897Ip22 = AbstractC7936ut2.b;
        C3229c5 c3229c52 = AbstractC5473l20.d;
        i8 = i7;
        j5 = j4;
        float f72 = f4;
        interfaceC0216Cb14 = interfaceC0216Cb13;
        C2945ax0 b22 = BX2.b(e22, 0, 5, c0897Ip22, AbstractC4833iT2.m(AbstractC4833iT2.q(6660, 0, c3229c52, 2), 0, 6), null, to, 33208, 16);
        C2945ax0 a22 = BX2.a(e22, 0.0f, 286.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1332, 0, c3229c52, 2), 0, 6), null, to, 4536, 8);
        C8155vm c8155vm3 = new C8155vm(6);
        c8155vm3.a = 1332;
        C6763qC0 a32 = c8155vm3.a(0, Float.valueOf(0.0f));
        XT xt2 = f;
        a32.b = xt2;
        c8155vm3.a(666, Float.valueOf(290.0f));
        C2945ax0 a42 = BX2.a(e22, 0.0f, 290.0f, AbstractC4833iT2.m(new C7012rC0(c8155vm3), 0, 6), null, to, 4536, 8);
        C8155vm c8155vm22 = new C8155vm(6);
        c8155vm22.a = 1332;
        c8155vm22.a(666, Float.valueOf(0.0f)).b = xt2;
        c8155vm22.a(c8155vm22.a, Float.valueOf(290.0f));
        C2945ax0 a52 = BX2.a(e22, 0.0f, 290.0f, AbstractC4833iT2.m(new C7012rC0(c8155vm22), 0, 6), null, to, 4536, 8);
        l = d.l(AbstractC6832qT1.b(interfaceC0216Cb14, true, C5690lu1.r0), e);
        if (((i8 & 7168) ^ 3072) > 2048) {
        }
        c2500Ya22 = c2500Ya2;
        z = false;
        C2500Ya2 c2500Ya232 = c2500Ya22;
        i9 = ((i8 & 896) != 256) | z | to.i(c2500Ya22) | to.g(b22) | to.g(a42) | to.g(a52) | to.g(a22) | ((((i8 & 112) ^ 48) <= 32 && to.f(j)) || (i8 & 48) == 32);
        Q = to.Q();
        if (i9) {
        }
        j6 = j5;
        interfaceC0216Cb15 = l;
        interfaceC0216Cb16 = interfaceC0216Cb14;
        i10 = 0;
        Object c6268oD12 = new C6268oD1(j5, c2500Ya232, b22, a42, a52, a22, f72, j);
        to.l0(c6268oD12);
        Q = c6268oD12;
        FY2.a(interfaceC0216Cb15, (InterfaceC0543Ff0) Q, to, i10);
        interfaceC0216Cb17 = interfaceC0216Cb16;
        f3 = f72;
        j7 = j6;
        i11 = i6;
        v = to.v();
        if (v == null) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
          (r1v9 ?? I:java.lang.Object) from 0x01af: INVOKE (r28v0 ?? I:TO), (r1v9 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void b(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
          (r1v9 ?? I:java.lang.Object) from 0x01af: INVOKE (r28v0 ?? I:TO), (r1v9 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void c(InterfaceC2712a10 interfaceC2712a10, float f2, float f3, long j, float f4, int i) {
        float d2 = C5716m02.d(interfaceC2712a10.d());
        float b2 = C5716m02.b(interfaceC2712a10.d());
        float f5 = 2;
        float f6 = b2 / f5;
        boolean z = interfaceC2712a10.getLayoutDirection() == HD0.N;
        float f7 = (z ? f2 : 1.0f - f3) * d2;
        float f8 = (z ? f3 : 1.0f - f2) * d2;
        if (AbstractC1417Nq.g(i, 0) || b2 > d2) {
            interfaceC2712a10.w(j, HO2.a(f7, f6), HO2.a(f8, f6), f4, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            return;
        }
        float f9 = f4 / f5;
        ZG zg = new ZG(f9, d2 - f9);
        float floatValue = ((Number) BU2.n(Float.valueOf(f7), zg)).floatValue();
        float floatValue2 = ((Number) BU2.n(Float.valueOf(f8), zg)).floatValue();
        if (Math.abs(f3 - f2) > 0.0f) {
            interfaceC2712a10.w(j, HO2.a(floatValue, f6), HO2.a(floatValue2, f6), f4, (r24 & 16) != 0 ? 0 : i, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
    }

    public static final void d(InterfaceC2712a10 interfaceC2712a10, float f2, float f3, long j, C2500Ya2 c2500Ya2) {
        float f4 = 2;
        float f5 = c2500Ya2.a / f4;
        float d2 = C5716m02.d(interfaceC2712a10.d()) - (f4 * f5);
        interfaceC2712a10.h0(j, f2, f3, HO2.a(f5, f5), KZ2.a(d2, d2), 1.0f, c2500Ya2, null, 3);
    }
}
