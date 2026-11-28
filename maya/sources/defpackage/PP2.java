package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PP2 {
    public static final R50 a = new R50("NO_THREAD_ELEMENTS", 2);

    public static final long a(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = C0269Co2.c;
        return floatToRawIntBits;
    }

    public static String b(String str, List list, boolean z) {
        boolean z2;
        String sb;
        String str2;
        String str3 = str.equals("front") ? "front camera" : "back camera";
        if (list.isEmpty()) {
            return str3.concat(" me koi chehra nahi dikha. User ko bolo camera chehre ki taraf kare, roshni me, aur phir poochhe. Kisi ka naam mat lo.");
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                M80 m80 = ((C70) it.next()).b.a;
                if (m80 == M80.N || m80 == M80.O) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        if (str.equals("front") && z && z2) {
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((C70) it2.next()).b.a != M80.Q) {
                        str2 = "Agar ye user khud hai to seedha bolo: 'abhi pehchan nahi paayi — roshni chehre pe rakho, phone seedha saamne, phir dobara bolo mujhe pehchano'. ";
                        break;
                    }
                }
            }
            str2 = "Chehra bahut door/chhota hai — user ko paas aane ko bolo. ";
            return AbstractC2628Zg2.l(str3, " me chehra dikha par saved logon me se koi nahi mila (score bar se neeche). ", str2, "Do baar bhi na ho to Settings → Advanced → Faces me 'Mera face dobara scan karo' batao. Kisi ka naam guess mat karo, aur 'anjaan aadmi' mat kaho.");
        }
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            O80 o80 = ((C70) it3.next()).b;
            N80 n80 = o80.b;
            int ordinal = o80.a.ordinal();
            if (ordinal == 0) {
                String h = h(n80.c);
                String d = d(n80.a);
                StringBuilder sb2 = new StringBuilder();
                AbstractC3637di0.o(sb2, n80.b, " (", h, ") — pakka");
                sb2.append(d);
                sb = sb2.toString();
            } else if (ordinal == 1) {
                sb = AbstractC6454oy.g(new StringBuilder("shayad "), n80.b, " — pakka nahi");
            } else if (ordinal == 2) {
                sb = "ek anjaan chehra (saved nahi hai)";
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                sb = "ek chehra bahut door/chhota hai — paas aane ko bolo";
            }
            arrayList.add(sb);
        }
        int size = list.size();
        String str4 = size == 1 ? "a" : "e";
        String R = SK.R(arrayList, "; ", null, null, null, 62);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str3);
        sb3.append(" me ");
        sb3.append(size);
        sb3.append(" chehr");
        sb3.append(str4);
        return AbstractC5894mj.k(": ", R, ". Sirf 'pakka' waale ka naam seedha lo; 'shayad' waale ke liye bolo ki pakka nahi; anjaan ka naam kabhi guess mat karo.", sb3);
    }

    public static void c(Context context) {
        Object rk1;
        int i;
        int i2;
        Collection collection;
        File file = new File(context.getExternalFilesDir(null), "agent_trace.log");
        if (file.exists()) {
            long length = file.length();
            if (length == 0) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_rawlog", 0);
            long j = sharedPreferences.getLong("sent_to", 0L);
            long j2 = j <= length ? j : 0L;
            if (j2 == length) {
                return;
            }
            long max = Math.max(j2, length - 100000);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.skip(max);
                    rk1 = new String(TX2.g(fileInputStream), GC.a);
                    PZ2.s(fileInputStream, null);
                } finally {
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            String str = (String) rk1;
            if (str == null) {
                return;
            }
            if (AbstractC2396Xa2.p(str)) {
                sharedPreferences.edit().putLong("sent_to", length).apply();
                return;
            }
            C4911in1 f = C4911in1.g.f(context);
            long currentTimeMillis = System.currentTimeMillis();
            if (str.length() <= 20000) {
                i2 = 0;
                collection = Collections.singletonList(str);
            } else {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder(20256);
                C0893Io2 R = AbstractC1564Pa2.R(str);
                Iterator it = R.a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = 6;
                        i2 = 0;
                        break;
                    }
                    String str2 = (String) R.b.l(it.next());
                    Iterator it2 = it;
                    if (str2.length() + sb.length() + 1 <= 20000 || sb.length() <= 0) {
                        i2 = 0;
                    } else {
                        arrayList.add(sb.toString());
                        i2 = 0;
                        sb.setLength(0);
                    }
                    sb.append(str2);
                    sb.append('\n');
                    i = 6;
                    if (arrayList.size() >= 6) {
                        break;
                    } else {
                        it = it2;
                    }
                }
                collection = arrayList;
                if (sb.length() > 0) {
                    int size = arrayList.size();
                    collection = arrayList;
                    if (size < i) {
                        arrayList.add(sb.toString());
                        collection = arrayList;
                    }
                }
            }
            int i3 = i2;
            for (Object obj : collection) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    TK.s();
                    throw null;
                }
                f.a(new C3658dn1(currentTimeMillis + i3, "rawlog", "trace", (Boolean) null, Collections.singletonMap("chunk", (String) obj), 24));
                i3 = i4;
                max = max;
            }
            sharedPreferences.edit().putLong("sent_to", length).apply();
            File file2 = W5.a;
            W5.c("OPS rawlog spooled " + str.length() + "B from=" + max + " len=" + length);
        }
    }

    public static String d(String str) {
        Object rk1;
        try {
            C5751m90 c5751m90 = C5751m90.a;
            rk1 = C5751m90.a(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C8610xa2 c8610xa2 = (C8610xa2) rk1;
        if (c8610xa2 == null) {
            return "";
        }
        String str2 = c8610xa2.g;
        return AbstractC2396Xa2.p(str2) ? "" : AbstractC1815Rl1.g(" [phone contact: '", str2, "' — user bole to isi naam se call/WhatsApp kar sakti ho]");
    }

    public static String e(List list) {
        String sb;
        if (list.isEmpty()) {
            return "Saved chehron me se koi is photo me nahi mila (koi chehra dikha hi nahi).";
        }
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O80 o80 = ((C70) it.next()).b;
            N80 n80 = o80.b;
            int ordinal = o80.a.ordinal();
            if (ordinal == 0) {
                String h = h(n80.c);
                String d = d(n80.a);
                StringBuilder sb2 = new StringBuilder();
                AbstractC3637di0.o(sb2, n80.b, " (", h, ") — pakka");
                sb2.append(d);
                sb = sb2.toString();
            } else if (ordinal == 1) {
                sb = AbstractC6454oy.g(new StringBuilder("shayad "), n80.b, " — pakka nahi");
            } else if (ordinal == 2) {
                sb = "ek anjaan chehra (saved nahi hai)";
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                sb = "ek chehra bahut chhota hai, pehchana nahi ja sakta";
            }
            arrayList.add(sb);
        }
        return AbstractC6454oy.g(AbstractC8195vw.l("Is photo me ", list.size(), " chehr", list.size() == 1 ? "a" : "e", ": "), SK.R(arrayList, "; ", null, null, null, 62), ". Sirf 'pakka' waalon ka naam lo; anjaan ka naam guess mat karo.");
    }

    public static String f(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O80 o80 = ((C70) it.next()).b;
            N80 n80 = o80.b;
            String str = null;
            if (n80 != null) {
                int ordinal = o80.a.ordinal();
                String str2 = n80.a;
                if (ordinal == 0) {
                    str = str2;
                } else if (ordinal == 1) {
                    str = AbstractC5894mj.s("?", str2);
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return SK.R(SK.j0(arrayList), ",", null, null, null, 62);
    }

    public static final void g(InterfaceC5580lT interfaceC5580lT, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof C0777Hl2)) {
            AbstractC8232w42.l(interfaceC5580lT.D(null, C8807yN1.q0));
            throw null;
        }
        C0777Hl2 c0777Hl2 = (C0777Hl2) obj;
        InterfaceC0361Dl2[] interfaceC0361Dl2Arr = c0777Hl2.b;
        int length = interfaceC0361Dl2Arr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC0361Dl2 interfaceC0361Dl2 = interfaceC0361Dl2Arr[length];
        Object obj2 = c0777Hl2.a[length];
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(String str) {
        switch (str.hashCode()) {
            case -1266283874:
                return !str.equals("friend") ? "family" : "dost";
            case -792929080:
                if (str.equals("partner")) {
                    return "partner";
                }
            case 3029869:
                if (str.equals("boss")) {
                    return "owner";
                }
                break;
            case 94631196:
                if (str.equals("child")) {
                    return "bachcha";
                }
                break;
            case 106069776:
                if (str.equals("other")) {
                    return "jaan-pehchaan";
                }
                break;
            case 1883419567:
                if (str.equals("colleague")) {
                    return "office wale";
                }
                break;
        }
    }

    public static final Object i(InterfaceC5580lT interfaceC5580lT, Object obj) {
        if (obj == null) {
            obj = interfaceC5580lT.D(0, C8807yN1.p0);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return interfaceC5580lT.D(new C0777Hl2(((Number) obj).intValue(), interfaceC5580lT), C8807yN1.r0);
        }
        AbstractC8232w42.l(obj);
        throw null;
    }
}
