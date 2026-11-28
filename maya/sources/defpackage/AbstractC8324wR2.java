package defpackage;

import android.content.Context;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;

/* renamed from: wR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8324wR2 {
    public static C1854Rv0 a;

    public static final void a(EnumC7733u5 enumC7733u5, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3 = 1;
        int i4 = 4;
        to.d0(1319610535);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC7733u5) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if ((i5 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            boolean z = enumC7733u5 != null;
            W40 a2 = S40.a(null, 3);
            G1 g1 = G1.U;
            Map map = AbstractC2168Uv2.a;
            a.c(z, interfaceC0216Cb12, a2.a(new W40(new C1724Qo2(null, new Q02(new C3683du(i4, g1), AbstractC4833iT2.o(0.0f, 400.0f, new C8454wy0(MX2.a(1, 1)), 1)), null, null, false, null, 61))), S40.b(null, 3).a(new C6489p60(new C1724Qo2(null, new Q02(new C3683du(5, G1.V), AbstractC4833iT2.o(0.0f, 400.0f, new C8454wy0(MX2.a(1, 1)), 1)), null, null, false, null, 61))), null, AbstractC1416Np2.o(-607857457, to, new C3726e4(i3, enumC7733u5, context)), to, (i5 & 112) | 200064, 16);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(enumC7733u5, interfaceC0216Cb12, i, 2);
        }
    }

    public static final void b(EnumC7733u5 enumC7733u5, TO to, int i) {
        int i2;
        to.d0(1452447377);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC7733u5) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(d.d(C9113zb1.b, 1.0f), 0.0f, 4, 1);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            a(enumC7733u5, null, to, i2 & 14);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(enumC7733u5, i, 0);
        }
    }

    public static final void c(EnumC4655hm enumC4655hm, float f, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        boolean z2;
        C2945ax0 c2945ax0;
        C2945ax0 c2945ax02;
        C0767Hj0 c0767Hj0;
        TO to2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1098485223);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC4655hm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C3696dx0 e = BX2.e(0, to, "liveAvatar");
            int i4 = z ? 1300 : 2600;
            XT xt = AbstractC5473l20.a;
            C2945ax0 a2 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(i4, 0, xt, 2), 2, 4), "bob", to, 29112, 0);
            C2945ax0 a3 = BX2.a(e, -1.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q((i4 * 13) / 10, 0, xt, 2), 2, 4), "sway", to, 29112, 0);
            C3229c5 c3229c5 = AbstractC5473l20.d;
            C2945ax0 a4 = BX2.a(e, 0.0f, 360.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1600, 0, c3229c5, 2), 0, 6), "spin", to, 29112, 0);
            C2945ax0 a5 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1200, 0, c3229c5, 2), 0, 6), "twinkle", to, 29112, 0);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, l);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            FillElement fillElement = d.c;
            to.b0(-567317862);
            int i6 = i3 & 112;
            if (i6 == 32) {
                c2945ax0 = a2;
                z2 = true;
            } else {
                z2 = false;
                c2945ax0 = a2;
            }
            boolean g = ((i3 & 896) == 256) | z2 | to.g(c2945ax0) | to.g(a4) | to.g(a5);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (g || Q == c0767Hj02) {
                c2945ax02 = a3;
                c0767Hj0 = c0767Hj02;
                to2 = to;
                C5484l5 c5484l5 = new C5484l5(f, z, c2945ax0, a4, a5);
                to2.l0(c5484l5);
                Q = c5484l5;
            } else {
                c2945ax02 = a3;
                c0767Hj0 = c0767Hj02;
                to2 = to;
            }
            to2.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to2, 6);
            AbstractC1519Op1 d = NQ2.d(f(enumC4655hm), to2);
            InterfaceC0216Cb1 l2 = d.l(c9113zb1, 0.72f * f);
            to2.b0(-567268936);
            boolean g2 = to2.g(c2945ax0) | (i6 == 32) | to2.g(c2945ax02);
            Object Q2 = to.Q();
            if (g2 || Q2 == c0767Hj0) {
                Q2 = new C5734m5(f, c2945ax0, c2945ax02, 0);
                to2.l0(Q2);
            }
            to2.r(false);
            AbstractC4088fV2.a(d, null, androidx.compose.ui.graphics.a.a(l2, (InterfaceC0543Ff0) Q2), null, null, 0.0f, null, to, 56, 120);
            to2.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5984n5(enumC4655hm, f, z, interfaceC0216Cb12, i);
        }
    }

    public static final void d(EnumC0392Dt1 enumC0392Dt1, EnumC5732m41 enumC5732m41, EnumC1463Ob1 enumC1463Ob1, float f, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-635829202);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0392Dt1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC5732m41) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(enumC1463Ob1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.d(f) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.h(z) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= to.g(str) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i2 |= to.i(c5802mM) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if ((i3 & 191739611) == 38347922 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC1367Nd1 m = AbstractC6217o03.m(new C1817Rm(f, enumC1463Ob1, enumC5732m41), to);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C4536hI0.w.r(context).p, to);
            Set set = AbstractC1508Om2.a;
            boolean z2 = !AbstractC1508Om2.a((EnumC2336Wl2) d.getValue(), EnumC8263wC1.P);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(C1994Te0.g, to);
            AbstractC6793qJ2.f(Boolean.valueOf(z2), enumC0392Dt1, new C8185vt1(z2, context, enumC0392Dt1, null), to);
            to.b0(-335440126);
            if (z) {
                M92 m92 = AbstractC0466Em.a;
                Boolean bool = Boolean.TRUE;
                M92 m922 = AbstractC0466Em.a;
                m922.getClass();
                m922.j(null, bool);
                c5802mM.j(to, Integer.valueOf((i3 >> 24) & 14));
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8435wt1(enumC0392Dt1, enumC5732m41, enumC1463Ob1, f, interfaceC0216Cb1, z, str, interfaceC0439Ef0, c5802mM, i, 0);
                    return;
                }
                return;
            }
            to.r(false);
            to.b0(-335436889);
            to.r(false);
            InterfaceC1367Nd1 l = AbstractC6217o03.l(null, new Object[]{context, str, enumC0392Dt1, Boolean.valueOf(z2), Integer.valueOf(((Number) d2.getValue()).intValue())}, new C0080At1(context, str, enumC0392Dt1, z2, d, null), to);
            to.b0(-335274364);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            C1727Qp1 c1727Qp1 = (C1727Qp1) l.getValue();
            if (c1727Qp1 == null) {
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C8435wt1(enumC0392Dt1, enumC5732m41, enumC1463Ob1, f, interfaceC0216Cb1, z, str, interfaceC0439Ef0, c5802mM, i, 1);
                    return;
                }
                return;
            }
            C6906qm c6906qm = (C6906qm) c1727Qp1.N;
            Set set2 = (Set) c1727Qp1.O;
            Boolean bool2 = (Boolean) interfaceC1367Nd1.getValue();
            bool2.getClass();
            AbstractC6793qJ2.f(bool2, c6906qm.a, new C8935yt1(c6906qm, null, interfaceC1367Nd1, context), to);
            to.b0(-335212972);
            if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !AbstractC1713Qm.b.contains(c6906qm.a) && AbstractC0570Fm.e(set2)) {
                e(c6906qm, set2, m, interfaceC0216Cb1, interfaceC0439Ef0, new GR0(c6906qm, set2, interfaceC1367Nd1, 16), to, ((i3 >> 3) & 7168) | 72 | ((i3 >> 9) & 57344));
                to.r(false);
                C5276kF1 v3 = to.v();
                if (v3 != null) {
                    v3.d = new C8435wt1(enumC0392Dt1, enumC5732m41, enumC1463Ob1, f, interfaceC0216Cb1, z, str, interfaceC0439Ef0, c5802mM, i, 2);
                    return;
                }
                return;
            }
            to.r(false);
            M92 m923 = AbstractC0466Em.a;
            Boolean bool3 = Boolean.TRUE;
            M92 m924 = AbstractC0466Em.a;
            m924.getClass();
            m924.j(null, bool3);
            c5802mM.j(to, Integer.valueOf((i3 >> 24) & 14));
        }
        C5276kF1 v4 = to.v();
        if (v4 != null) {
            v4.d = new C8435wt1(enumC0392Dt1, enumC5732m41, enumC1463Ob1, f, interfaceC0216Cb1, z, str, interfaceC0439Ef0, c5802mM, i, 3);
        }
    }

    public static final void e(C6906qm c6906qm, Set set, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, GR0 gr0, TO to, int i) {
        to.d0(1105030066);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1240817922);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = new C8190vu2(context);
            to.l0(Q);
        }
        C8190vu2 c8190vu2 = (C8190vu2) Q;
        to.r(false);
        Object obj2 = c6906qm.a;
        to.b0(-1240815993);
        boolean g = to.g(obj2) | to.g(set);
        Object Q2 = to.Q();
        if (g || Q2 == obj) {
            Q2 = new RG(set, 0L, 0L, C0892Io1.p0, "home", 30);
            to.l0(Q2);
        }
        RG rg = (RG) Q2;
        Object k = AbstractC2628Zg2.k(-1240804797, to, false);
        if (k == obj) {
            C7655tm c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
            long[] jArr = {c7655tm != null ? c7655tm.a : 0L};
            to.l0(jArr);
            k = jArr;
        }
        long[] jArr2 = (long[]) k;
        Object k2 = AbstractC2628Zg2.k(-1240801865, to, false);
        if (k2 == obj) {
            k2 = new C0264Cn1();
            to.l0(k2);
        }
        C0264Cn1 c0264Cn1 = (C0264Cn1) k2;
        to.r(false);
        AbstractC6793qJ2.b(c8190vu2, new C8036vI0(c8190vu2, gr0, rg, 19), to);
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
        to.b0(-1240751798);
        Object Q3 = to.Q();
        if (Q3 == obj) {
            Q3 = AbstractC6217o03.g(Boolean.valueOf(interfaceC9036zI0.f().d.a(EnumC6037nI0.Q)), C7562tO2.d0);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        AbstractC6793qJ2.b(interfaceC9036zI0, new C8036vI0(interfaceC9036zI0, c8190vu2, interfaceC1367Nd12, 20), to);
        to.b0(-1240731626);
        Object Q4 = to.Q();
        if (Q4 == obj) {
            Q4 = new C1941Sr();
            to.l0(Q4);
        }
        to.r(false);
        AbstractC6793qJ2.f(c8190vu2, rg, new C0288Ct1(interfaceC1367Nd1, (C1941Sr) Q4, c8190vu2, c0264Cn1, rg, gr0, context, c6906qm, interfaceC1367Nd12, jArr2, null), to);
        C6428or1 c6428or1 = new C6428or1(c8190vu2, 2);
        to.b0(-1240663840);
        Object Q5 = to.Q();
        if (Q5 == obj) {
            Q5 = AbstractC6454oy.b(to);
        }
        to.r(false);
        androidx.compose.ui.viewinterop.a.a(c6428or1, androidx.compose.foundation.a.d(interfaceC0216Cb1, (C7121rd1) Q5, null, false, null, null, new C5982n41(17, rg, interfaceC0439Ef0), 28), null, to, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c6906qm, set, interfaceC1367Nd1, interfaceC0216Cb1, interfaceC0439Ef0, gr0, i, 8);
        }
    }

    public static final int f(EnumC4655hm enumC4655hm) {
        switch (enumC4655hm.ordinal()) {
            case 0:
                return R.drawable.agent_scientist;
            case 1:
                return R.drawable.agent_man_detective;
            case 2:
                return R.drawable.agent_money_mouth_face;
            case 3:
                return R.drawable.agent_artist;
            case 4:
                return R.drawable.agent_woman_technologist;
            case 5:
                return R.drawable.agent_technologist;
            case 6:
                return R.drawable.agent_office_worker;
            case 7:
                return R.drawable.agent_singer;
            case 8:
                return R.drawable.agent_ninja;
            case 9:
                return R.drawable.agent_guard;
            case 10:
                return R.drawable.agent_pilot;
            case 11:
                return R.drawable.agent_mechanic;
            case 12:
                return R.drawable.agent_person_superhero;
            case TYPE_UINT32_VALUE:
                return R.drawable.agent_astronaut;
            case TYPE_ENUM_VALUE:
                return R.drawable.agent_teacher;
            case 15:
                return R.drawable.agent_student;
            case 16:
                return R.drawable.agent_nerd_face;
            case TYPE_SINT32_VALUE:
                return R.drawable.agent_person_mage;
            case TYPE_SINT64_VALUE:
                return R.drawable.agent_crystal_ball;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return R.drawable.agent_ghost;
            case 20:
                return R.drawable.agent_alien;
            case 21:
                return R.drawable.agent_robot;
            case 22:
                return R.drawable.agent_judge;
            case 23:
                return R.drawable.agent_person_genie;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return R.drawable.agent_brain;
            case 25:
                return R.drawable.agent_cat_with_wry_smile;
            case 26:
                return R.drawable.agent_cook;
            case 27:
                return R.drawable.agent_health_worker;
            default:
                throw new RuntimeException();
        }
    }

    public static byte[] g(int i, String str) {
        byte[] bytes = str.getBytes(GC.a);
        ByteBuffer order = ByteBuffer.allocate(bytes.length + 16).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(827545165).putInt(1).putInt(i).putInt(bytes.length).put(bytes);
        return order.array();
    }

    public static C0497Et2 h(File file, String str) {
        Object rk1;
        byte[] bArr;
        int i;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        C0497Et2 c0497Et2 = new C0497Et2(file, str);
        byte[] g = g(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, str);
        if (file.isFile()) {
            try {
                rk1 = AbstractC1250Ma0.i(file);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            bArr = (byte[]) rk1;
        } else {
            bArr = null;
        }
        if (bArr != null && bArr.length >= g.length && Arrays.equals(AbstractC6140ni.m(bArr, 0, g.length), g)) {
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            int length = g.length;
            byte[] bArr2 = new byte[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
            while (length < bArr.length) {
                byte b = bArr[length];
                int i2 = b != 1 ? b != 2 ? -1 : 13 : 281;
                if (i2 < 0 || (i = length + i2) > bArr.length) {
                    break;
                }
                CRC32 crc32 = new CRC32();
                crc32.update(bArr, length, i2 - 4);
                if (order.getInt(i - 4) != ((int) crc32.getValue())) {
                    break;
                }
                long j = order.getLong(length + 1);
                if (b == 1) {
                    long j2 = order.getLong(length + 9);
                    float f = order.getFloat(length + 17);
                    System.arraycopy(bArr, length + 21, bArr2, 0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                    c0497Et2.c(j, j2, f, bArr2);
                } else {
                    Integer num = (Integer) c0497Et2.k.remove(Long.valueOf(j));
                    if (num != null) {
                        c0497Et2.i[num.intValue()] = false;
                    }
                    c0497Et2.l++;
                }
                length = i;
            }
            if (length < bArr.length) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile.setLength(length);
                    PZ2.s(randomAccessFile, null);
                } finally {
                }
            }
            return c0497Et2;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(g);
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (Throwable unused) {
            }
            PZ2.s(fileOutputStream, null);
            return c0497Et2;
        } finally {
        }
    }

    public static final EnumC7733u5 i(TO to) {
        to.b0(1154688695);
        String str = (String) SK.T((List) AbstractC6571pQ2.d(MayaForegroundService.s6, to).getValue());
        EnumC7733u5 a2 = str != null ? AbstractC7983v5.a(str) : null;
        to.b0(1720494887);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = AbstractC6217o03.g(null, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        to.b0(1720497357);
        boolean g = to.g(a2);
        Object Q2 = to.Q();
        if (g || Q2 == obj) {
            Q2 = new C6234o5(a2, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, a2);
        EnumC7733u5 enumC7733u5 = (EnumC7733u5) interfaceC1367Nd1.getValue();
        to.r(false);
        return enumC7733u5;
    }
}
