package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Aq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0066Aq {
    public static final C8356wZ2 g = new C8356wZ2(20);
    public static volatile C0066Aq h;
    public final Context a;
    public final M92 b;
    public final ME1 c;
    public final C4181ft d;
    public volatile VA1 e;
    public volatile String f;

    public C0066Aq(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        M92 b = AbstractC8066vP2.b(I30.N);
        this.b = b;
        this.c = new ME1(b);
        this.d = AbstractC5607lZ2.a(Reader.READ_DONE, 0, 6);
        this.e = new VA1(applicationContext, "");
        this.f = "";
        KX2.d(a, null, 0, new C8421wq(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r2v8, types: [uq] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a3 -> B:26:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0100 -> B:12:0x0108). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0066Aq c0066Aq, CS cs) {
        C9171zq c9171zq;
        int i;
        C2928at c2928at;
        long j;
        C8671xq c8671xq;
        Object h2;
        C0066Aq c0066Aq2;
        C8671xq c8671xq2;
        C7421sq c7421sq;
        C7421sq c7921uq;
        M92 m92;
        Object value;
        Map map;
        Map map2;
        C0066Aq c0066Aq3 = c0066Aq;
        c0066Aq.getClass();
        if (cs instanceof C9171zq) {
            c9171zq = (C9171zq) cs;
            int i2 = c9171zq.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9171zq.W = i2 - Integer.MIN_VALUE;
                Object obj = c9171zq.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9171zq.W;
                int i3 = 1;
                long j2 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    C4181ft c4181ft = c0066Aq3.d;
                    c4181ft.getClass();
                    c2928at = new C2928at(c4181ft);
                    j = 0;
                    c9171zq.Q = c0066Aq3;
                    c9171zq.R = c2928at;
                    c9171zq.S = null;
                    c9171zq.T = j;
                    c9171zq.W = i3;
                    obj = c2928at.b(c9171zq);
                    if (obj == enumC7579tT) {
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else if (i == 1) {
                    j = c9171zq.T;
                    C2928at c2928at2 = c9171zq.R;
                    C0066Aq c0066Aq4 = c9171zq.Q;
                    LX2.c(obj);
                    c2928at = c2928at2;
                    c0066Aq3 = c0066Aq4;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else if (i == 2) {
                    c8671xq2 = c9171zq.S;
                    c2928at = c9171zq.R;
                    c0066Aq2 = c9171zq.Q;
                    LX2.c(obj);
                    c8671xq = c8671xq2;
                    c0066Aq3 = c0066Aq2;
                    VA1 va1 = c0066Aq3.e;
                    String str = c8671xq.b;
                    c9171zq.Q = c0066Aq3;
                    c9171zq.R = c2928at;
                    c9171zq.S = c8671xq;
                    c9171zq.W = 3;
                    va1.getClass();
                    h2 = KX2.h(AbstractC7349sY.b, new UA1(str, va1, 1024, 1024, 0, null), c9171zq);
                    if (h2 != enumC7579tT) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8671xq c8671xq3 = c9171zq.S;
                    C2928at c2928at3 = c9171zq.R;
                    C0066Aq c0066Aq5 = c9171zq.Q;
                    LX2.c(obj);
                    C8671xq c8671xq4 = c8671xq3;
                    Object obj2 = obj;
                    C9171zq c9171zq2 = c9171zq;
                    C2928at c2928at4 = c2928at3;
                    C0066Aq c0066Aq6 = c0066Aq5;
                    byte[] bArr = (byte[]) obj2;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (bArr == null) {
                        c0066Aq6.getClass();
                        C4109fb b = b(bArr);
                        if (b != null) {
                            c7921uq = new C7921uq(b);
                            m92 = c0066Aq6.b;
                            do {
                                value = m92.getValue();
                                map = (Map) value;
                                String str2 = c8671xq4.a;
                                if (map.isEmpty()) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                                    linkedHashMap.put(str2, c7921uq);
                                    map2 = linkedHashMap;
                                } else {
                                    map2 = Collections.singletonMap(str2, c7921uq);
                                }
                            } while (!m92.h(value, map2));
                            c0066Aq3 = c0066Aq6;
                            c9171zq = c9171zq2;
                            c2928at = c2928at4;
                            j = currentTimeMillis;
                            i3 = 1;
                            j2 = 0;
                            c9171zq.Q = c0066Aq3;
                            c9171zq.R = c2928at;
                            c9171zq.S = null;
                            c9171zq.T = j;
                            c9171zq.W = i3;
                            obj = c2928at.b(c9171zq);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                c8671xq = (C8671xq) c2928at.c();
                                if (((Map) c0066Aq3.b.getValue()).get(c8671xq.a) instanceof C7671tq) {
                                    long currentTimeMillis2 = (((AbstractC2396Xa2.p(c0066Aq3.e.a) ? 1 : 0) ^ i3) != 0 ? 1000L : 15000L) - (System.currentTimeMillis() - j);
                                    if (currentTimeMillis2 > j2) {
                                        c9171zq.Q = c0066Aq3;
                                        c9171zq.R = c2928at;
                                        c9171zq.S = c8671xq;
                                        c9171zq.W = 2;
                                        if (AbstractC4040fJ2.d(currentTimeMillis2, c9171zq) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c0066Aq2 = c0066Aq3;
                                        c8671xq2 = c8671xq;
                                        c8671xq = c8671xq2;
                                        c0066Aq3 = c0066Aq2;
                                    }
                                    VA1 va12 = c0066Aq3.e;
                                    String str3 = c8671xq.b;
                                    c9171zq.Q = c0066Aq3;
                                    c9171zq.R = c2928at;
                                    c9171zq.S = c8671xq;
                                    c9171zq.W = 3;
                                    va12.getClass();
                                    h2 = KX2.h(AbstractC7349sY.b, new UA1(str3, va12, 1024, 1024, 0, null), c9171zq);
                                    if (h2 != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c9171zq2 = c9171zq;
                                    c2928at4 = c2928at;
                                    C8671xq c8671xq5 = c8671xq;
                                    c0066Aq6 = c0066Aq3;
                                    obj2 = h2;
                                    c8671xq4 = c8671xq5;
                                    byte[] bArr2 = (byte[]) obj2;
                                    long currentTimeMillis3 = System.currentTimeMillis();
                                    if (bArr2 == null) {
                                        String str4 = c0066Aq6.e.e;
                                        if (str4 == null) {
                                            str4 = "image nahi bani";
                                        }
                                        c7421sq = new C7421sq(str4);
                                    }
                                }
                                c9171zq.Q = c0066Aq3;
                                c9171zq.R = c2928at;
                                c9171zq.S = null;
                                c9171zq.T = j;
                                c9171zq.W = i3;
                                obj = c2928at.b(c9171zq);
                                if (obj == enumC7579tT) {
                                }
                                if (((Boolean) obj).booleanValue()) {
                                    return C0589Fq2.a;
                                }
                            }
                        } else {
                            c7421sq = new C7421sq("image kharab aayi");
                        }
                    }
                    c7921uq = c7421sq;
                    m92 = c0066Aq6.b;
                    do {
                        value = m92.getValue();
                        map = (Map) value;
                        String str22 = c8671xq4.a;
                        if (map.isEmpty()) {
                        }
                    } while (!m92.h(value, map2));
                    c0066Aq3 = c0066Aq6;
                    c9171zq = c9171zq2;
                    c2928at = c2928at4;
                    j = currentTimeMillis3;
                    i3 = 1;
                    j2 = 0;
                    c9171zq.Q = c0066Aq3;
                    c9171zq.R = c2928at;
                    c9171zq.S = null;
                    c9171zq.T = j;
                    c9171zq.W = i3;
                    obj = c2928at.b(c9171zq);
                    if (obj == enumC7579tT) {
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
        }
        c9171zq = new C9171zq(c0066Aq3, cs);
        Object obj3 = c9171zq.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9171zq.W;
        int i32 = 1;
        long j22 = 0;
        if (i != 0) {
        }
    }

    public static C4109fb b(byte[] bArr) {
        Object rk1;
        try {
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            rk1 = decodeByteArray != null ? new C4109fb(decodeByteArray) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (C4109fb) (rk1 instanceof RK1 ? null : rk1);
    }

    public final void c(String str) {
        if (str.equals(this.f)) {
            return;
        }
        this.f = str;
        this.e = new VA1(this.a, str);
    }
}
