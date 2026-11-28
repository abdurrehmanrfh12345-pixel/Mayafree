package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* renamed from: lH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5534lH1 {
    public final long a;
    public final InterfaceC0439Ef0 b;
    public final HashMap c;
    public volatile int d;

    public C5534lH1(int i) {
        long j = (i & 1) != 0 ? 3000L : 0L;
        C6864qb1 c6864qb1 = C6864qb1.p0;
        this.a = j;
        this.b = c6864qb1;
        this.c = new HashMap();
    }

    public static JSONObject a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONObject.length());
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            arrayList.add(keys.next());
        }
        return new JSONObject(jSONObject, (String[]) arrayList.toArray(new String[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00c8 -> B:18:0x00d1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C5033jH1 c5033jH1;
        C5534lH1 c5534lH1;
        int i;
        String str2;
        C5033jH1 c5033jH12;
        C5534lH1 c5534lH12;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C4533hH1 c4533hH1;
        C4533hH1 c4533hH12;
        C5534lH1 c5534lH13;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        C5534lH1 c5534lH14;
        String str3;
        if (cs instanceof C5033jH1) {
            c5033jH1 = (C5033jH1) cs;
            int i2 = c5033jH1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5033jH1.W = i2 - Integer.MIN_VALUE;
                c5534lH1 = this;
                Object obj = c5033jH1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5033jH1.W;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return obj;
                    }
                    c5534lH14 = c5033jH1.T;
                    interfaceC0543Ff03 = c5033jH1.S;
                    str3 = c5033jH1.R;
                    c5534lH13 = c5033jH1.Q;
                    try {
                        LX2.c(obj);
                    } catch (C4784iH1 unused) {
                        c5033jH12 = c5033jH1;
                        interfaceC0543Ff02 = interfaceC0543Ff03;
                        str2 = str3;
                        c5534lH12 = c5534lH13;
                    }
                    c5534lH14.getClass();
                    return a((JSONObject) obj);
                }
                LX2.c(obj);
                str2 = str;
                c5033jH12 = c5033jH1;
                c5534lH12 = c5534lH1;
                interfaceC0543Ff02 = interfaceC0543Ff0;
                while (true) {
                    synchronized (c5534lH12.c) {
                        long longValue = ((Number) c5534lH12.b.a()).longValue();
                        Iterator it = c5534lH12.c.values().iterator();
                        while (it.hasNext()) {
                            C4533hH1 c4533hH13 = (C4533hH1) it.next();
                            if (c4533hH13.b >= 0 && longValue - c4533hH13.b > c5534lH12.a) {
                                it.remove();
                            }
                        }
                        c4533hH1 = (C4533hH1) c5534lH12.c.get(str2);
                        if (c4533hH1 != null) {
                            c4533hH12 = c4533hH1;
                        } else {
                            c4533hH1 = new C4533hH1(AbstractC6717q03.a());
                            c5534lH12.c.put(str2, c4533hH1);
                            c4533hH12 = null;
                        }
                    }
                    if (c4533hH12 != null) {
                        c5534lH12.d++;
                        try {
                            ML ml = c4533hH12.a;
                            c5033jH12.Q = c5534lH12;
                            c5033jH12.R = str2;
                            c5033jH12.S = interfaceC0543Ff02;
                            c5033jH12.T = c5534lH12;
                            c5033jH12.W = 1;
                            Object x = ((NL) ml).x(c5033jH12);
                            if (x == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5534lH13 = c5534lH12;
                            interfaceC0543Ff03 = interfaceC0543Ff02;
                            c5033jH1 = c5033jH12;
                            c5534lH14 = c5534lH13;
                            str3 = str2;
                            obj = x;
                        } catch (C4784iH1 unused2) {
                        }
                    } else {
                        c5033jH12.Q = null;
                        c5033jH12.R = null;
                        c5033jH12.S = null;
                        c5033jH12.T = null;
                        c5033jH12.W = 2;
                        obj = c5534lH12.c(str2, c4533hH1, interfaceC0543Ff02, c5033jH12);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
                c5534lH14.getClass();
                return a((JSONObject) obj);
            }
        }
        c5534lH1 = this;
        c5033jH1 = new C5033jH1(c5534lH1, cs);
        Object obj2 = c5033jH1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5033jH1.W;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, C4533hH1 c4533hH1, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C5284kH1 c5284kH1;
        int i;
        C5534lH1 c5534lH1;
        if (cs instanceof C5284kH1) {
            c5284kH1 = (C5284kH1) cs;
            int i2 = c5284kH1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5284kH1.V = i2 - Integer.MIN_VALUE;
                Object obj = c5284kH1.T;
                Object obj2 = EnumC7579tT.N;
                i = c5284kH1.V;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        c5284kH1.Q = this;
                        c5284kH1.R = str;
                        c5284kH1.S = c4533hH1;
                        c5284kH1.V = 1;
                        obj = interfaceC0543Ff0.l(c5284kH1);
                        if (obj == obj2) {
                            return obj2;
                        }
                        c5534lH1 = this;
                    } catch (CancellationException e) {
                        e = e;
                        c5534lH1 = this;
                        synchronized (c5534lH1.c) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        c5534lH1 = this;
                        synchronized (c5534lH1.c) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4533hH1 = c5284kH1.S;
                    str = c5284kH1.R;
                    c5534lH1 = c5284kH1.Q;
                    try {
                        LX2.c(obj);
                    } catch (CancellationException e2) {
                        e = e2;
                        synchronized (c5534lH1.c) {
                            if (c5534lH1.c.get(str) == c4533hH1) {
                                c5534lH1.c.remove(str);
                            }
                        }
                        ((NL) c4533hH1.a).t0(new RuntimeException());
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        synchronized (c5534lH1.c) {
                            if (c5534lH1.c.get(str) == c4533hH1) {
                                c5534lH1.c.remove(str);
                            }
                        }
                        ((NL) c4533hH1.a).t0(th);
                        throw th;
                    }
                }
                JSONObject jSONObject = (JSONObject) obj;
                c5534lH1.getClass();
                JSONObject a = a(jSONObject);
                c4533hH1.b = ((Number) c5534lH1.b.a()).longValue();
                ((NL) c4533hH1.a).h0(a);
                return jSONObject;
            }
        }
        c5284kH1 = new C5284kH1(this, cs);
        Object obj3 = c5284kH1.T;
        Object obj22 = EnumC7579tT.N;
        i = c5284kH1.V;
        if (i != 0) {
        }
        JSONObject jSONObject2 = (JSONObject) obj3;
        c5534lH1.getClass();
        JSONObject a2 = a(jSONObject2);
        c4533hH1.b = ((Number) c5534lH1.b.a()).longValue();
        ((NL) c4533hH1.a).h0(a2);
        return jSONObject2;
    }
}
