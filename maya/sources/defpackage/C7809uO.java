package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.WeakHashMap;

/* renamed from: uO, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7809uO extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public static final C7809uO P = new C7809uO(3, 0);
    public static final C7809uO Q = new C7809uO(3, 1);
    public static final C7809uO R = new C7809uO(3, 2);
    public static final C7809uO S = new C7809uO(3, 3);
    public static final C7809uO T = new C7809uO(3, 4);
    public static final C7809uO U = new C7809uO(3, 5);
    public static final C7809uO V = new C7809uO(3, 6);
    public static final C7809uO W = new C7809uO(3, 7);
    public static final C7809uO X = new C7809uO(3, 8);
    public static final C7809uO Y = new C7809uO(3, 9);
    public static final C7809uO Z = new C7809uO(3, 10);
    public static final C7809uO a0 = new C7809uO(3, 11);
    public static final C7809uO b0 = new C7809uO(3, 12);
    public static final C7809uO c0 = new C7809uO(3, 13);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7809uO(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0767Hj0 c0767Hj0 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC2127Ul1.f(AT0.g(c9113zb1, 4, to, R.string.shell_yaad_docs_title, to), null, to, 0);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 4));
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g = p13.g(R.string.shell_yaad_trained_tasks, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, a.q(C9113zb1.b, 0.0f, 0.0f, 0.0f, 4, 7), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to3, 48, 0, 65528);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC8216w03.a(to4, d.f(c9113zb1, 4));
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    String g2 = p13.g(R.string.shell_yaad_remembers, to5);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, a.q(C9113zb1.b, 0.0f, 0.0f, 0.0f, 4, 7), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to5, 48, 0, 65528);
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC6588pV.a(0, to6);
                }
                return c0589Fq2;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_common_cancel, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return c0589Fq2;
            case 7:
                ((Number) obj2).intValue();
                return Integer.valueOf(((F61) obj).d0(((Number) obj3).intValue()));
            case 8:
                ((Number) obj2).intValue();
                return Integer.valueOf(((F61) obj).i0(((Number) obj3).intValue()));
            case 9:
                ((Number) obj2).intValue();
                return Integer.valueOf(((F61) obj).X(((Number) obj3).intValue()));
            case 10:
                K61 k61 = (K61) obj;
                long j = ((JQ) obj3).a;
                int T2 = k61.T(AbstractC7517tD1.a);
                int i = 2 * T2;
                AbstractC8693xv1 b = ((F61) obj2).b(I03.m(j, 0, i));
                return k61.o(b.N, b.O - i, I30.N, new E1(T2, 1, b));
            case 11:
                return null;
            case 12:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                interfaceC2712a10.D(((ZK) obj3).a, interfaceC2712a10.B(W02.c) / 2.0f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : ((C7891ui1) obj2).a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                InterfaceC1205Lo2 interfaceC1205Lo2 = (InterfaceC1205Lo2) obj;
                TO to8 = (TO) obj2;
                ((Number) obj3).intValue();
                to8.b0(-1154662212);
                EnumC8950yx0 enumC8950yx0 = EnumC8950yx0.N;
                EnumC8950yx0 enumC8950yx02 = EnumC8950yx0.O;
                Object q = interfaceC1205Lo2.b(enumC8950yx0, enumC8950yx02) ? AbstractC4833iT2.q(67, 0, AbstractC5473l20.d, 2) : (interfaceC1205Lo2.b(enumC8950yx02, enumC8950yx0) || interfaceC1205Lo2.b(EnumC8950yx0.P, enumC8950yx02)) ? new C0793Hp2(83, 67, AbstractC5473l20.d) : AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
                to8.r(false);
                return q;
            case TYPE_ENUM_VALUE:
                TO to9 = (TO) obj2;
                ((Number) obj3).intValue();
                to9.b0(359872873);
                WeakHashMap weakHashMap = C6273oE2.v;
                C6273oE2 h = C0555Fi0.h(to9);
                boolean g3 = to9.g(h);
                Object Q2 = to9.Q();
                if (g3 || Q2 == c0767Hj0) {
                    Q2 = new C0407Dx0(h.c);
                    to9.l0(Q2);
                }
                C0407Dx0 c0407Dx0 = (C0407Dx0) Q2;
                to9.r(false);
                return c0407Dx0;
            case 15:
                TO to10 = (TO) obj2;
                ((Number) obj3).intValue();
                to10.b0(359872873);
                WeakHashMap weakHashMap2 = C6273oE2.v;
                C6273oE2 h2 = C0555Fi0.h(to10);
                boolean g4 = to10.g(h2);
                Object Q3 = to10.Q();
                if (g4 || Q3 == c0767Hj0) {
                    Q3 = new C0407Dx0(h2.e);
                    to10.l0(Q3);
                }
                C0407Dx0 c0407Dx02 = (C0407Dx0) Q3;
                to10.r(false);
                return c0407Dx02;
            case 16:
                TO to11 = (TO) obj2;
                ((Number) obj3).intValue();
                to11.b0(359872873);
                WeakHashMap weakHashMap3 = C6273oE2.v;
                C6273oE2 h3 = C0555Fi0.h(to11);
                boolean g5 = to11.g(h3);
                Object Q4 = to11.Q();
                if (g5 || Q4 == c0767Hj0) {
                    Q4 = new C0407Dx0(h3.f);
                    to11.l0(Q4);
                }
                C0407Dx0 c0407Dx03 = (C0407Dx0) Q4;
                to11.r(false);
                return c0407Dx03;
            default:
                TO to12 = (TO) obj2;
                ((Number) obj3).intValue();
                to12.b0(359872873);
                WeakHashMap weakHashMap4 = C6273oE2.v;
                C6273oE2 h4 = C0555Fi0.h(to12);
                boolean g6 = to12.g(h4);
                Object Q5 = to12.Q();
                if (g6 || Q5 == c0767Hj0) {
                    Q5 = new C0407Dx0(h4.g);
                    to12.l0(Q5);
                }
                C0407Dx0 c0407Dx04 = (C0407Dx0) Q5;
                to12.r(false);
                return c0407Dx04;
        }
    }
}
