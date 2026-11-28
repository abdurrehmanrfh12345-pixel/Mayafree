package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: bw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3194bw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public C2313Wg S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C4009fC V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3194bw2(Context context, C4009fC c4009fC, CS cs) {
        super(2, cs);
        this.U = context;
        this.V = c4009fC;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3194bw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3194bw2(this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0175 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:22:0x009e, B:175:0x00db, B:178:0x00e0, B:181:0x00e5, B:184:0x0103, B:187:0x010e, B:190:0x012e, B:192:0x0134, B:194:0x013a, B:197:0x014a, B:200:0x0151, B:202:0x015c, B:204:0x016c, B:206:0x0175, B:208:0x017b, B:222:0x0122, B:224:0x0126, B:228:0x00d6, B:174:0x00af), top: B:21:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01aa  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Context applicationContext;
        C2313Wg s;
        Object h;
        Object rk1;
        Throwable a;
        String str;
        boolean z;
        char c;
        int size;
        Iterable iterable;
        int i;
        int i2;
        String str2;
        int i3;
        Context applicationContext2;
        C0767Hj0 c0767Hj0;
        C3923er0 c3923er0;
        Object rk12;
        float[] nativeRunLogprobs;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.T;
        if (i4 == 0) {
            LX2.c(obj);
            applicationContext = this.U.getApplicationContext();
            s = C2313Wg.b.s(applicationContext);
            if (s.a.getInt("voice_strikes", 0) >= 5) {
                return EnumC8456wy2.Y;
            }
            this.R = applicationContext;
            this.S = s;
            this.T = 1;
            h = KX2.h(AbstractC7349sY.b, new C3444cw2(applicationContext, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2313Wg c2313Wg = this.S;
            applicationContext = this.R;
            LX2.c(obj);
            h = obj;
            s = c2313Wg;
        }
        int ordinal = ((EnumC2943aw2) h).ordinal();
        EnumC8456wy2 enumC8456wy2 = EnumC8456wy2.R;
        if (ordinal == 1) {
            return enumC8456wy2;
        }
        if (ordinal == 2) {
            return EnumC8456wy2.O;
        }
        EnumC8456wy2 enumC8456wy22 = EnumC8456wy2.P;
        if (ordinal == 3) {
            return enumC8456wy22;
        }
        EnumC8456wy2 enumC8456wy23 = EnumC8456wy2.Q;
        if (ordinal == 4) {
            return enumC8456wy23;
        }
        float[] a2 = AbstractC8898yk0.a(applicationContext, 5);
        if (a2 == null) {
            return enumC8456wy2;
        }
        float[] b = C2994b82.d.p(applicationContext).b(a2);
        if (b.length < 16000) {
            File file = W5.a;
            YK1.d("APPLOCK voice ", "too_short voiced_s=" + (b.length / 16000.0f));
            return EnumC8456wy2.S;
        }
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        C1860Rw2 v = C2172Uw2.v(b);
        try {
            applicationContext2 = applicationContext.getApplicationContext();
            c0767Hj0 = C0767Hj0.W;
            c3923er0 = C3923er0.o;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (c3923er0.g(applicationContext2)) {
            try {
                JSONObject jSONObject = new JSONObject(AbstractC1250Ma0.k(new File(c3923er0.c(applicationContext2), c3923er0.c)));
                rk12 = new C3672dr0(jSONObject.optString("version"), jSONObject.getInt("blank"));
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            C3672dr0 c3672dr0 = (C3672dr0) rk12;
            if (c3672dr0 != null) {
                int i5 = c3672dr0.b;
                byte[] bArr = AbstractC6177nr0.a;
                ArrayList e = AbstractC6177nr0.e(AbstractC1250Ma0.k(new File(c3923er0.c(applicationContext2), "pieces.tsv")));
                if (!e.isEmpty()) {
                    long G = c0767Hj0.G(applicationContext2, c3923er0, c3672dr0);
                    if (G != 0) {
                        float[] copyOf = Arrays.copyOf(a2, a2.length);
                        float a3 = DU2.a(copyOf, DU2.e(copyOf));
                        if (a3 != 1.0f) {
                            int length = copyOf.length;
                            for (int i6 = 0; i6 < length; i6++) {
                                copyOf[i6] = copyOf[i6] * a3;
                            }
                        }
                        if (HunterSttNative.nativeHasLogprobs(G) && (nativeRunLogprobs = HunterSttNative.nativeRunLogprobs(G, copyOf)) != null) {
                            boolean z2 = AbstractC6177nr0.b(nativeRunLogprobs, i5, e) > 0.7f;
                            C5677lr0 d = AbstractC6177nr0.d(nativeRunLogprobs, i5, e, new C5927mr0(z2 ? (byte) 2 : (byte) 3, 3.0f));
                            C5677lr0 a4 = d != null ? C5677lr0.a(d, null, z2, null, 0, 55) : null;
                            if (a4 != null) {
                                rk1 = a4.a;
                                if (rk1 == null) {
                                    int[] nativeRun = HunterSttNative.nativeRun(G, copyOf, i5);
                                    rk1 = nativeRun != null ? AbstractC6177nr0.c(nativeRun, e) : null;
                                }
                                a = SK1.a(rk1);
                                if (a != null) {
                                    File file2 = W5.a;
                                    W5.c("APPLOCK ear failed ".concat(a.getClass().getSimpleName()));
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                str = (String) rk1;
                                if (str == null) {
                                    return enumC8456wy23;
                                }
                                String c2 = AbstractC4260gC.c(str);
                                StringBuilder sb = new StringBuilder();
                                int length2 = c2.length();
                                int i7 = 0;
                                while (true) {
                                    char c3 = ' ';
                                    if (i7 >= length2) {
                                        break;
                                    }
                                    char charAt = c2.charAt(i7);
                                    if ('0' > charAt || charAt >= ':') {
                                        if (2406 <= charAt && charAt < 2416) {
                                            i3 = charAt - 2358;
                                        } else if (2534 <= charAt && charAt < 2544) {
                                            i3 = charAt - 2486;
                                        } else if (!Character.isLetter(charAt) && Character.getType(charAt) != 6 && Character.getType(charAt) != 8) {
                                            sb.append(c3);
                                            i7++;
                                        }
                                        c3 = (char) i3;
                                        sb.append(c3);
                                        i7++;
                                    }
                                    c3 = charAt;
                                    sb.append(c3);
                                    i7++;
                                }
                                List d0 = AbstractC1564Pa2.d0(AbstractC1815Rl1.l("(?<=\\d)(?=\\D)|(?<=\\D)(?=\\d)", sb.toString(), " "), new char[]{' '}, 0, 6);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : d0) {
                                    if (!AbstractC2396Xa2.p((String) obj2)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    c = 2;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        for (int i8 = 0; i8 < str3.length(); i8++) {
                                            char charAt2 = str3.charAt(i8);
                                            if ('0' > charAt2 || charAt2 >= ':') {
                                                Integer num = (Integer) AbstractC4260gC.b.get(str3);
                                                iterable = num != null ? Collections.singletonList(Integer.valueOf(num.intValue())) : H30.N;
                                                YK.w(iterable, arrayList2);
                                            }
                                        }
                                        ArrayList arrayList3 = new ArrayList(str3.length());
                                        for (int i9 = 0; i9 < str3.length(); i9++) {
                                            arrayList3.add(Integer.valueOf(str3.charAt(i9) - '0'));
                                        }
                                        iterable = arrayList3;
                                        YK.w(iterable, arrayList2);
                                    }
                                    ArrayList arrayList4 = new ArrayList();
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        EnumC3758eC enumC3758eC = (EnumC3758eC) AbstractC4260gC.c.get((String) it2.next());
                                        if (enumC3758eC != null) {
                                            arrayList4.add(enumC3758eC);
                                        }
                                    }
                                    Set t0 = SK.t0(arrayList4);
                                    C4009fC c4009fC = this.V;
                                    List list = c4009fC.a;
                                    if (!list.isEmpty() && arrayList2.size() >= list.size() && (size = arrayList2.size() - list.size()) >= 0) {
                                        for (int i10 = 0; !TX2.b(arrayList2.subList(i10, list.size() + i10), list); i10++) {
                                            if (i10 != size) {
                                            }
                                        }
                                        z = true;
                                        c = (z || !t0.contains(c4009fC.b)) ? z ? (char) 3 : (char) 4 : (char) 1;
                                    }
                                    z = false;
                                    if (z) {
                                    }
                                }
                                EnumC8456wy2 enumC8456wy24 = EnumC8456wy2.U;
                                String str4 = v.b;
                                int i11 = v.h;
                                if (i11 != 5) {
                                    if (i11 != 3) {
                                        if (i11 != 1) {
                                            enumC8456wy22 = EnumC8456wy2.T;
                                        } else if (str4.equals("boss")) {
                                            enumC8456wy22 = c == 2 ? EnumC8456wy2.X : c == 3 ? EnumC8456wy2.V : c == 4 ? EnumC8456wy2.W : EnumC8456wy2.N;
                                        }
                                    }
                                    enumC8456wy22 = enumC8456wy24;
                                }
                                if (enumC8456wy22 == enumC8456wy24) {
                                    i = 0;
                                    i2 = s.a.getInt("voice_strikes", 0) + 1;
                                } else {
                                    i = 0;
                                    i2 = s.a.getInt("voice_strikes", 0);
                                }
                                if (i2 != s.a.getInt("voice_strikes", i)) {
                                    s.a.edit().putInt("voice_strikes", i2).commit();
                                }
                                String name = enumC8456wy22.name();
                                Locale locale = Locale.ROOT;
                                String lowerCase = name.toLowerCase(locale);
                                String format = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(v.c)}, 1));
                                if (c == 1) {
                                    str2 = "MATCH";
                                } else if (c == 2) {
                                    str2 = "NOTHING";
                                } else if (c == 3) {
                                    str2 = "WRONG_DIGITS";
                                } else {
                                    if (c != 4) {
                                        throw null;
                                    }
                                    str2 = "WRONG_COLOUR";
                                }
                                String lowerCase2 = str2.toLowerCase(locale);
                                StringBuilder g = AbstractC8232w42.g("outcome=", lowerCase, " conf=");
                                g.append(AbstractC2628Zg2.z(i11));
                                g.append(" role=");
                                g.append(str4);
                                g.append(" score=");
                                AbstractC3637di0.o(g, format, " heard=", lowerCase2, " strikes=");
                                g.append(i2);
                                String sb2 = g.toString();
                                File file3 = W5.a;
                                YK1.d("APPLOCK voice ", sb2);
                                return enumC8456wy22;
                            }
                        }
                        rk1 = null;
                        if (rk1 == null) {
                        }
                        a = SK1.a(rk1);
                        if (a != null) {
                        }
                        if (rk1 instanceof RK1) {
                        }
                        str = (String) rk1;
                        if (str == null) {
                        }
                    }
                }
            }
        }
        str = null;
        if (str == null) {
        }
    }
}
