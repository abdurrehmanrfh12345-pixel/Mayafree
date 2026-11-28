package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: zQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9070zQ2 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C3233c6 c3233c6, C8758yB0 c8758yB0, TO to, int i) {
        int i2;
        boolean z;
        int i3;
        EnumC7174rq2 enumC7174rq2;
        int i4;
        int i5;
        C9113zb1 c9113zb1;
        TO to2;
        boolean z2;
        EnumC7174rq2 enumC7174rq22;
        int i6;
        C9113zb1 c9113zb12;
        Context context;
        EnumC7174rq2 enumC7174rq23;
        int i7;
        EnumC7174rq2[] enumC7174rq2Arr;
        String h;
        int i8 = 0;
        to.d0(570607500);
        if ((i & 14) == 0) {
            i2 = (to.g(c3233c6) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c8758yB0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            boolean b = TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c3233c6.b).toString(), '/'), "maya-plan://agentic");
            C4195fw1 c4195fw1 = ((C5197jw1) AbstractC6217o03.b(C1543Ov1.c, to).getValue()).b;
            if (b) {
                if (c4195fw1 != null ? c4195fw1.i : context2.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false)) {
                    z = true;
                    if (z) {
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C7924uq2(c3233c6, c8758yB0, i, i8);
                            return;
                        }
                        return;
                    }
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    float f = 8;
                    AbstractC8216w03.a(to, d.f(c9113zb13, f));
                    int[] D = AbstractC8195vw.D(6);
                    int length = D.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            i3 = 0;
                            break;
                        }
                        i3 = D[i9];
                        if (AbstractC4244g8.a(i3).equals(c3233c6.h)) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    if (i3 == 0) {
                        i3 = 1;
                    }
                    boolean z3 = i3 == 6;
                    EnumC7174rq2[] values = EnumC7174rq2.values();
                    int length2 = values.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            enumC7174rq2 = null;
                            break;
                        }
                        enumC7174rq2 = values[i10];
                        if (TX2.b(enumC7174rq2.N, c3233c6.k)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (enumC7174rq2 == null) {
                        enumC7174rq2 = EnumC7174rq2.CUTE;
                    }
                    EnumC7174rq2 enumC7174rq24 = enumC7174rq2;
                    AbstractC6793qJ2.e(to, new C8174vq2(null, context2, b), Boolean.valueOf(b));
                    to.b0(859143855);
                    Object Q = to.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    C7562tO2 c7562tO2 = C7562tO2.d0;
                    if (Q == c0767Hj0) {
                        Q = AbstractC6217o03.g(null, c7562tO2);
                        to.l0(Q);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
                    Object k = AbstractC2628Zg2.k(859146109, to, false);
                    if (k == c0767Hj0) {
                        k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                        to.l0(k);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
                    Object k2 = AbstractC2628Zg2.k(859147780, to, false);
                    if (k2 == c0767Hj0) {
                        k2 = new MediaPlayer[1];
                        to.l0(k2);
                    }
                    MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) k2;
                    to.r(false);
                    AbstractC6793qJ2.b(C0589Fq2.a, new C6401ok2(mediaPlayerArr, interfaceC1367Nd1), to);
                    if (z) {
                        i4 = 859189075;
                        i5 = R.string.settings_voice_ultra_note_limit;
                    } else {
                        i4 = 859186642;
                        i5 = R.string.settings_voice_ultra_note_soon;
                    }
                    String f2 = AT0.f(to, i4, i5, to, false);
                    C1854Rv0 d = NU2.d();
                    to.b0(859194533);
                    String g = z ? null : p13.g(R.string.settings_voice_coming_soon, to);
                    to.r(false);
                    Context context3 = context2;
                    EnumC7174rq2 enumC7174rq25 = enumC7174rq24;
                    AbstractC5106jZ2.f("Hunter TTS Ultra Premium", f2, z3, new C5746m8(context2, c8758yB0, 3), null, z, d, g, false, null, "voice_engine.mouth", to, 6, 6, 784);
                    TO to3 = to;
                    C9113zb1 c9113zb14 = c9113zb13;
                    InterfaceC0216Cb1 d2 = AbstractC4244g8.d(c9113zb14, f, to3, c9113zb14, 1.0f);
                    int i11 = 6;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(f), C7363sb1.a0, to3, 6);
                    int i12 = to3.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to3, d2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to3, JO.f, a);
                    YQ2.c(to3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to3.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to3, i12, c6060nO);
                    }
                    YQ2.c(to3, JO.d, h2);
                    to3.b0(258280200);
                    EnumC7174rq2[] values2 = EnumC7174rq2.values();
                    int length3 = values2.length;
                    int i13 = 0;
                    while (i13 < length3) {
                        EnumC7174rq2 enumC7174rq26 = values2[i13];
                        to3.b0(258280707);
                        if (z) {
                            EnumC7174rq2 enumC7174rq27 = enumC7174rq25;
                            Context context4 = context3;
                            context = context4;
                            enumC7174rq23 = enumC7174rq27;
                            enumC7174rq22 = enumC7174rq26;
                            i6 = i13;
                            i7 = length3;
                            enumC7174rq2Arr = values2;
                            c9113zb12 = c9113zb14;
                            AbstractC5106jZ2.f(enumC7174rq26.O, null, z3 && enumC7174rq27 == enumC7174rq26, new C5241k62(context4, (Enum) enumC7174rq26, (Object) c8758yB0, i11), null, false, null, null, false, null, "voice_engine.mouth", to, 48, 6, 1008);
                        } else {
                            enumC7174rq22 = enumC7174rq26;
                            i6 = i13;
                            c9113zb12 = c9113zb14;
                            context = context3;
                            enumC7174rq23 = enumC7174rq25;
                            i7 = length3;
                            enumC7174rq2Arr = values2;
                        }
                        to.r(false);
                        EnumC7174rq2 enumC7174rq28 = enumC7174rq22;
                        if (((EnumC7174rq2) interfaceC1367Nd1.getValue()) == enumC7174rq28) {
                            to.b0(-1606247244);
                            h = p13.h(R.string.settings_voice_ultra_stop, new Object[]{enumC7174rq28.O}, to);
                            to.r(false);
                        } else {
                            to.b0(-1606244652);
                            h = p13.h(R.string.settings_voice_ultra_play, new Object[]{enumC7174rq28.O}, to);
                            to.r(false);
                        }
                        c9113zb14 = c9113zb12;
                        OV0.c(h, new C6614pb1(enumC7174rq28, mediaPlayerArr, interfaceC1367Nd1, interfaceC1367Nd12, 15), d.d(c9113zb14, 1.0f), null, false, 0L, to, 384, 56);
                        i13 = i6 + 1;
                        to3 = to;
                        length3 = i7;
                        values2 = enumC7174rq2Arr;
                        context3 = context;
                        enumC7174rq25 = enumC7174rq23;
                        i11 = 6;
                    }
                    TO to4 = to3;
                    to4.r(false);
                    to4.r(true);
                    to4.b0(859234843);
                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                        String h3 = IB0.h(c9113zb14, 6, to4, R.string.settings_voice_ultra_preview_failed, to4);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        c9113zb1 = c9113zb14;
                        AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        to2 = to;
                        z2 = false;
                    } else {
                        c9113zb1 = c9113zb14;
                        to2 = to;
                        z2 = false;
                    }
                    to2.r(z2);
                    int i14 = c4195fw1 != null ? c4195fw1.j : -1;
                    if (z && i14 >= 0) {
                        AbstractC8216w03.a(to2, d.f(c9113zb1, 6));
                        String h4 = p13.h(R.string.settings_voice_ultra_left, new Object[]{String.valueOf(i14)}, to2);
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C7924uq2(c3233c6, c8758yB0, i, 1);
        }
    }

    public static final void b(MediaPlayer[] mediaPlayerArr, InterfaceC1367Nd1 interfaceC1367Nd1) {
        MediaPlayer mediaPlayer = mediaPlayerArr[0];
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            try {
                mediaPlayer.release();
            } catch (Throwable unused2) {
            }
        }
        mediaPlayerArr[0] = null;
        interfaceC1367Nd1.setValue(null);
    }

    public static void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder p = AbstractC5894mj.p(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            p.append(i3);
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static boolean d(String str, String str2) {
        if (TX2.b(str, str2) || AbstractC0054An.c(str, str2) || AbstractC0054An.c(str2, str)) {
            return true;
        }
        String g = g(str);
        return g.length() >= 2 && g.equals(g(str2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
    
        if (r6 == 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C7866uc0 e(InterfaceC1047Kb0 interfaceC1047Kb0, int i) {
        AbstractC6012nC abstractC6012nC;
        InterfaceC1047Kb0 e;
        InterfaceC5262kC.e.getClass();
        int i2 = C5011jC.b;
        if (i >= i2) {
            i2 = i;
        }
        int i3 = i2 - i;
        if (!(interfaceC1047Kb0 instanceof AbstractC6012nC) || (e = (abstractC6012nC = (AbstractC6012nC) interfaceC1047Kb0).e()) == null) {
            return new C7866uc0(i3, 1, F30.N, interfaceC1047Kb0);
        }
        int i4 = abstractC6012nC.P;
        int i5 = abstractC6012nC.O;
        if (i5 != -3 && i5 != -2 && i5 != 0) {
            i3 = i5;
        } else if (i4 != 1) {
            if (i == 0) {
                i3 = 1;
            }
            i3 = 0;
        }
        return new C7866uc0(i3, i4, abstractC6012nC.N, e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
    public static boolean f(String str, String str2, String str3) {
        int i;
        int size;
        ArrayList g = AbstractC0054An.g(str);
        if (g.isEmpty()) {
            return false;
        }
        if (g.size() > 2) {
            if (g.size() < 3) {
                return false;
            }
            ArrayList g2 = AbstractC0054An.g(str2);
            int size2 = g2.size();
            ArrayList arrayList = g2;
            if (size2 > 600) {
                arrayList = g2.subList(g2.size() - 600, g2.size());
            }
            if (h((int) Math.ceil(g.size() * 0.75d), g.size() + 2, g, arrayList)) {
                return true;
            }
            if (str3 == null || (i = AbstractC0054An.a(str).a) == 2 || i == 3) {
                return false;
            }
            return h((int) Math.ceil(g.size() * 0.6666666666666666d), g.size() + 3, g, AbstractC0054An.g(str3));
        }
        if (str3 == null || AbstractC0054An.a(str).a == 2) {
            return false;
        }
        ArrayList g3 = AbstractC0054An.g(str3);
        if (g.size() > g3.size() || (size = g3.size() - g.size()) < 0) {
            return false;
        }
        int i2 = 0;
        while (true) {
            int size3 = g.size();
            for (int i3 = 0; i3 < size3; i3++) {
                String str4 = (String) g.get(i3);
                String str5 = (String) g3.get(i2 + i3);
                if (!(TX2.b(str4, str5) ? true : (str4.length() < 4 || str5.length() < 4) ? false : d(str4, str5))) {
                    if (i2 == size) {
                        return false;
                    }
                    i2++;
                }
            }
            return true;
        }
    }

    public static String g(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (!AbstractC1564Pa2.y("aeiouhy", charAt) && (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h(int i, int i2, ArrayList arrayList, List list) {
        int min;
        if (list.size() < i) {
            return false;
        }
        for (int i3 = 0; i3 < list.size() && (min = Math.min(list.size(), i3 + i2) - i3) >= i; i3++) {
            int i4 = min + 1;
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int size = arrayList.size();
            if (1 <= size) {
                int i5 = 1;
                while (true) {
                    int[] iArr3 = iArr;
                    iArr = iArr2;
                    iArr2 = iArr3;
                    iArr[0] = 0;
                    if (1 <= min) {
                        int i6 = 1;
                        while (true) {
                            iArr[i6] = d((String) arrayList.get(i5 + (-1)), (String) list.get((i3 + i6) - 1)) ? iArr2[i6 - 1] + 1 : Math.max(iArr2[i6], iArr[i6 - 1]);
                            if (i6 == min) {
                                break;
                            }
                            i6++;
                        }
                    }
                    if ((arrayList.size() - i5) + iArr[min] >= i) {
                        if (i5 == size) {
                            break;
                        }
                        i5++;
                    }
                }
            }
            if (iArr[min] >= i) {
                return true;
            }
        }
        return false;
    }
}
