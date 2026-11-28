package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.Collection;
import java.util.List;

/* renamed from: Yq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2562Yq0 {
    public final Context a;
    public volatile Messenger c;
    public volatile NL d;
    public volatile ML e;
    public volatile NL f;
    public final Messenger b = new Messenger(new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: Lq0
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            C2562Yq0 c2562Yq0 = C2562Yq0.this;
            Bundle data = message.getData();
            if (data == null) {
                data = new Bundle();
            }
            switch (message.what) {
                case 101:
                    String string = data.getString("text");
                    String str = string == null ? "" : string;
                    String string2 = data.getString("summary");
                    c2562Yq0.e(new C1314Mq0(str, string2 == null ? "" : string2, data.getString("url"), null, true));
                    return true;
                case 102:
                    String string3 = data.getString("text");
                    if (string3 == null) {
                        string3 = "";
                    }
                    String string4 = data.getString("message");
                    if (string4 == null) {
                        string4 = "unknown error";
                    }
                    c2562Yq0.e(new C1314Mq0(string3, "", null, string4, false));
                    return true;
                case 103:
                    NL nl = c2562Yq0.f;
                    if (nl != null) {
                        String[] stringArray = data.getStringArray("projects");
                        nl.h0(stringArray != null ? AbstractC6140ni.K(stringArray) : H30.N);
                    }
                    c2562Yq0.f = null;
                    return true;
                default:
                    return true;
            }
        }
    }));
    public volatile String g = "";
    public final Object h = new Object();
    public final ServiceConnectionC1418Nq0 i = new ServiceConnectionC1418Nq0(this);

    public C2562Yq0(Context context) {
        this.a = context;
    }

    public final C1314Mq0 a() {
        String str = this.g;
        if (AbstractC2396Xa2.p(str)) {
            str = "pehle wala";
        }
        return new C1314Mq0("", "", null, "HunterCode pe ek kaam (" + ((Object) str) + ") abhi chal raha hai, aur wo ek baar me ek hi cheez karta hai. Usse poora hone do — main bata dungi — phir ye bolo.", false);
    }

    public final boolean b(String str, NL nl) {
        boolean z;
        synchronized (this.h) {
            InterfaceC1974Sz0 interfaceC1974Sz0 = this.e;
            z = true;
            if (interfaceC1974Sz0 == null || !((C5004jA0) interfaceC1974Sz0).c()) {
                this.e = nl;
                this.g = str;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b9 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:13:0x00b5, B:15:0x00b9), top: B:11:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, CS cs) {
        C1522Oq0 c1522Oq0;
        Object obj;
        int i;
        C2562Yq0 c2562Yq0;
        C2562Yq0 c2562Yq02;
        Throwable th;
        ML ml;
        C1314Mq0 c1314Mq0;
        if (cs instanceof C1522Oq0) {
            c1522Oq0 = (C1522Oq0) cs;
            int i2 = c1522Oq0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1522Oq0.U = i2 - Integer.MIN_VALUE;
                obj = c1522Oq0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1522Oq0.U;
                if (i != 0) {
                    LX2.c(obj);
                    c1522Oq0.Q = this;
                    c1522Oq0.R = str;
                    c1522Oq0.U = 1;
                    obj = d(c1522Oq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2562Yq0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ml = (ML) c1522Oq0.R;
                        c2562Yq02 = c1522Oq0.Q;
                        try {
                            LX2.c(obj);
                            c1314Mq0 = (C1314Mq0) obj;
                            if (c1314Mq0 == null) {
                                c1314Mq0 = new C1314Mq0("", "", null, "Deploy ka jawab time pe nahi aaya.", false);
                            }
                            c2562Yq02.j(ml);
                            return c1314Mq0;
                        } catch (Throwable th2) {
                            th = th2;
                            c2562Yq02.j(ml);
                            throw th;
                        }
                    }
                    str = (String) c1522Oq0.R;
                    c2562Yq0 = c1522Oq0.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return c2562Yq0.h();
                }
                NL a = AbstractC6717q03.a();
                if (!c2562Yq0.b("Vercel deploy", a)) {
                    return c2562Yq0.a();
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("secret", "maya-huntercode-bridge-v1");
                    bundle.putString("name", str);
                    if (!c2562Yq0.l(4, bundle)) {
                        C1314Mq0 h = c2562Yq0.h();
                        c2562Yq0.j(a);
                        return h;
                    }
                    C1626Pq0 c1626Pq0 = new C1626Pq0(a, null);
                    c1522Oq0.Q = c2562Yq0;
                    c1522Oq0.R = a;
                    c1522Oq0.U = 2;
                    Object e = AbstractC6067nP2.e(360000L, c1626Pq0, c1522Oq0);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2562Yq02 = c2562Yq0;
                    obj = e;
                    ml = a;
                    c1314Mq0 = (C1314Mq0) obj;
                    if (c1314Mq0 == null) {
                    }
                    c2562Yq02.j(ml);
                    return c1314Mq0;
                } catch (Throwable th3) {
                    c2562Yq02 = c2562Yq0;
                    th = th3;
                    ml = a;
                    c2562Yq02.j(ml);
                    throw th;
                }
            }
        }
        c1522Oq0 = new C1522Oq0(this, cs);
        obj = c1522Oq0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1522Oq0.U;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        C1730Qq0 c1730Qq0;
        int i;
        boolean z;
        if (cs instanceof C1730Qq0) {
            c1730Qq0 = (C1730Qq0) cs;
            int i2 = c1730Qq0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1730Qq0.S = i2 - Integer.MIN_VALUE;
                Object obj = c1730Qq0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1730Qq0.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.c != null) {
                        return Boolean.TRUE;
                    }
                    if (!f()) {
                        return Boolean.FALSE;
                    }
                    NL a = AbstractC6717q03.a();
                    this.d = a;
                    try {
                        z = this.a.bindService(new Intent("com.huntercode.mobile.action.MAYA_BRIDGE").setPackage("com.huntercode.mobile"), this.i, 1);
                    } catch (Exception unused) {
                        z = false;
                    }
                    if (!z) {
                        return Boolean.FALSE;
                    }
                    C1834Rq0 c1834Rq0 = new C1834Rq0(a, null);
                    c1730Qq0.S = 1;
                    obj = AbstractC6067nP2.e(8000L, c1834Rq0, c1730Qq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Boolean bool = (Boolean) obj;
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            }
        }
        c1730Qq0 = new C1730Qq0(this, cs);
        Object obj2 = c1730Qq0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1730Qq0.S;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
    }

    public final void e(C1314Mq0 c1314Mq0) {
        synchronized (this.h) {
            ML ml = this.e;
            if (ml != null) {
                ((NL) ml).h0(c1314Mq0);
            }
            this.e = null;
            this.g = "";
        }
    }

    public final boolean f() {
        Object rk1;
        try {
            rk1 = this.a.getPackageManager().getPackageInfo("com.huntercode.mobile", 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C1938Sq0 c1938Sq0;
        Object obj;
        int i;
        C2562Yq0 c2562Yq0;
        NL nl;
        Throwable th;
        C2562Yq0 c2562Yq02;
        Collection collection;
        if (cs instanceof C1938Sq0) {
            c1938Sq0 = (C1938Sq0) cs;
            int i2 = c1938Sq0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1938Sq0.U = i2 - Integer.MIN_VALUE;
                obj = c1938Sq0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1938Sq0.U;
                Collection collection2 = H30.N;
                if (i != 0) {
                    LX2.c(obj);
                    c1938Sq0.Q = this;
                    c1938Sq0.U = 1;
                    obj = d(c1938Sq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2562Yq0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        nl = c1938Sq0.R;
                        c2562Yq02 = c1938Sq0.Q;
                        try {
                            LX2.c(obj);
                            collection = (List) obj;
                            if (collection != null) {
                                collection2 = collection;
                            }
                            if (c2562Yq02.f == nl) {
                                c2562Yq02.f = null;
                            }
                            return collection2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (c2562Yq02.f == nl) {
                                c2562Yq02.f = null;
                            }
                            throw th;
                        }
                    }
                    c2562Yq0 = c1938Sq0.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return collection2;
                }
                NL nl2 = c2562Yq0.f;
                if (nl2 != null && nl2.c()) {
                    return collection2;
                }
                NL a = AbstractC6717q03.a();
                c2562Yq0.f = a;
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("secret", "maya-huntercode-bridge-v1");
                    if (!c2562Yq0.l(2, bundle)) {
                        if (c2562Yq0.f == a) {
                            c2562Yq0.f = null;
                        }
                        return collection2;
                    }
                    C2042Tq0 c2042Tq0 = new C2042Tq0(a, null);
                    c1938Sq0.Q = c2562Yq0;
                    c1938Sq0.R = a;
                    c1938Sq0.U = 2;
                    Object e = AbstractC6067nP2.e(10000L, c2042Tq0, c1938Sq0);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    nl = a;
                    obj = e;
                    c2562Yq02 = c2562Yq0;
                    collection = (List) obj;
                    if (collection != null) {
                    }
                    if (c2562Yq02.f == nl) {
                    }
                    return collection2;
                } catch (Throwable th3) {
                    nl = a;
                    th = th3;
                    c2562Yq02 = c2562Yq0;
                    if (c2562Yq02.f == nl) {
                    }
                    throw th;
                }
            }
        }
        c1938Sq0 = new C1938Sq0(this, cs);
        obj = c1938Sq0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1938Sq0.U;
        Collection collection22 = H30.N;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final C1314Mq0 h() {
        return new C1314Mq0("", "", null, f() ? "HunterCode app se connect nahi ho payi. Koi baat nahi - `create_website` / `create_code_project` se main khud bana deti hoon, wo yahin phone par chalta hai." : "HunterCode ek OPTIONAL extra app hai aur wo install nahi hai - par iski zaroorat nahi. Coding main khud karti hoon: website ke liye `create_website`, baaki kisi bhi language ke liye `create_code_project`, aur badalne ke liye `update_website`. Wahi use karo.", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00e9 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:13:0x00e5, B:15:0x00e9), top: B:11:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, String str3, String str4, boolean z, CS cs) {
        C2146Uq0 c2146Uq0;
        int i;
        Object obj;
        boolean z2;
        String str5;
        String str6;
        String str7;
        C2562Yq0 c2562Yq0;
        ML ml;
        C1314Mq0 c1314Mq0;
        if (cs instanceof C2146Uq0) {
            c2146Uq0 = (C2146Uq0) cs;
            int i2 = c2146Uq0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2146Uq0.Y = i2 - Integer.MIN_VALUE;
                Object obj2 = c2146Uq0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2146Uq0.Y;
                if (i != 0) {
                    LX2.c(obj2);
                    c2146Uq0.Q = this;
                    c2146Uq0.R = str;
                    c2146Uq0.S = str2;
                    c2146Uq0.T = str3;
                    c2146Uq0.U = str4;
                    c2146Uq0.V = z;
                    c2146Uq0.Y = 1;
                    Object d = d(c2146Uq0);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = d;
                    z2 = z;
                    str5 = str4;
                    str6 = str3;
                    str7 = str2;
                    c2562Yq0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ml = (ML) c2146Uq0.R;
                        c2562Yq0 = c2146Uq0.Q;
                        try {
                            LX2.c(obj2);
                            c1314Mq0 = (C1314Mq0) obj2;
                            if (c1314Mq0 == null) {
                                c1314Mq0 = new C1314Mq0("", "", null, "Push ka jawab time pe nahi aaya.", false);
                            }
                            c2562Yq0.j(ml);
                            return c1314Mq0;
                        } catch (Throwable th) {
                            th = th;
                            c2562Yq0.j(ml);
                            throw th;
                        }
                    }
                    boolean z3 = c2146Uq0.V;
                    String str8 = c2146Uq0.U;
                    String str9 = c2146Uq0.T;
                    String str10 = c2146Uq0.S;
                    str = (String) c2146Uq0.R;
                    C2562Yq0 c2562Yq02 = c2146Uq0.Q;
                    LX2.c(obj2);
                    str7 = str10;
                    c2562Yq0 = c2562Yq02;
                    obj = obj2;
                    z2 = z3;
                    str5 = str8;
                    str6 = str9;
                }
                if (((Boolean) obj).booleanValue()) {
                    return c2562Yq0.h();
                }
                NL a = AbstractC6717q03.a();
                if (!c2562Yq0.b("GitHub push", a)) {
                    return c2562Yq0.a();
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("secret", "maya-huntercode-bridge-v1");
                    bundle.putString("owner", str);
                    bundle.putString("repo", str7);
                    bundle.putString("branch", str6);
                    bundle.putString("message", str5);
                    bundle.putBoolean("createIfMissing", z2);
                    if (!c2562Yq0.l(3, bundle)) {
                        C1314Mq0 h = c2562Yq0.h();
                        c2562Yq0.j(a);
                        return h;
                    }
                    C2250Vq0 c2250Vq0 = new C2250Vq0(a, null);
                    c2146Uq0.Q = c2562Yq0;
                    c2146Uq0.R = a;
                    c2146Uq0.S = null;
                    c2146Uq0.T = null;
                    c2146Uq0.U = null;
                    c2146Uq0.Y = 2;
                    obj2 = AbstractC6067nP2.e(360000L, c2250Vq0, c2146Uq0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ml = a;
                    c1314Mq0 = (C1314Mq0) obj2;
                    if (c1314Mq0 == null) {
                    }
                    c2562Yq0.j(ml);
                    return c1314Mq0;
                } catch (Throwable th2) {
                    th = th2;
                    ml = a;
                    c2562Yq0.j(ml);
                    throw th;
                }
            }
        }
        c2146Uq0 = new C2146Uq0(this, cs);
        Object obj22 = c2146Uq0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2146Uq0.Y;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final void j(ML ml) {
        synchronized (this.h) {
            if (this.e == ml) {
                this.e = null;
                this.g = "";
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00e3 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:13:0x00df, B:15:0x00e3), top: B:11:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, String str2, String str3, CS cs) {
        C2354Wq0 c2354Wq0;
        int i;
        Object obj;
        String str4;
        String str5;
        C2562Yq0 c2562Yq0;
        ML ml;
        C1314Mq0 c1314Mq0;
        if (cs instanceof C2354Wq0) {
            c2354Wq0 = (C2354Wq0) cs;
            int i2 = c2354Wq0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2354Wq0.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c2354Wq0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2354Wq0.W;
                if (i != 0) {
                    LX2.c(obj2);
                    c2354Wq0.Q = this;
                    c2354Wq0.R = str;
                    c2354Wq0.S = str2;
                    c2354Wq0.T = str3;
                    c2354Wq0.W = 1;
                    Object d = d(c2354Wq0);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = d;
                    str4 = str3;
                    str5 = str2;
                    c2562Yq0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ml = (ML) c2354Wq0.R;
                        c2562Yq0 = c2354Wq0.Q;
                        try {
                            LX2.c(obj2);
                            c1314Mq0 = (C1314Mq0) obj2;
                            if (c1314Mq0 == null) {
                                c1314Mq0 = new C1314Mq0("", "", null, "HunterCode ne time pe jawab nahi diya (kaam abhi bhi chal raha ho sakta hai).", false);
                            }
                            c2562Yq0.j(ml);
                            return c1314Mq0;
                        } catch (Throwable th) {
                            th = th;
                            c2562Yq0.j(ml);
                            throw th;
                        }
                    }
                    String str6 = c2354Wq0.T;
                    String str7 = c2354Wq0.S;
                    str = (String) c2354Wq0.R;
                    C2562Yq0 c2562Yq02 = c2354Wq0.Q;
                    LX2.c(obj2);
                    str5 = str7;
                    c2562Yq0 = c2562Yq02;
                    obj = obj2;
                    str4 = str6;
                }
                if (((Boolean) obj).booleanValue()) {
                    return c2562Yq0.h();
                }
                NL a = AbstractC6717q03.a();
                if (!c2562Yq0.b("coding task", a)) {
                    return c2562Yq0.a();
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("secret", "maya-huntercode-bridge-v1");
                    bundle.putString("prompt", str);
                    if (str5 != null) {
                        if (!(!AbstractC2396Xa2.p(str5))) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            bundle.putString("project", str5);
                        }
                    }
                    bundle.putString("mode", str4);
                    bundle.putBoolean("autoRun", true);
                    if (!c2562Yq0.l(1, bundle)) {
                        C1314Mq0 h = c2562Yq0.h();
                        c2562Yq0.j(a);
                        return h;
                    }
                    C2458Xq0 c2458Xq0 = new C2458Xq0(a, null);
                    c2354Wq0.Q = c2562Yq0;
                    c2354Wq0.R = a;
                    c2354Wq0.S = null;
                    c2354Wq0.T = null;
                    c2354Wq0.W = 2;
                    obj2 = AbstractC6067nP2.e(360000L, c2458Xq0, c2354Wq0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ml = a;
                    c1314Mq0 = (C1314Mq0) obj2;
                    if (c1314Mq0 == null) {
                    }
                    c2562Yq0.j(ml);
                    return c1314Mq0;
                } catch (Throwable th2) {
                    th = th2;
                    ml = a;
                    c2562Yq0.j(ml);
                    throw th;
                }
            }
        }
        c2354Wq0 = new C2354Wq0(this, cs);
        Object obj22 = c2354Wq0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2354Wq0.W;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final boolean l(int i, Bundle bundle) {
        Messenger messenger = this.c;
        if (messenger == null) {
            return false;
        }
        try {
            Message obtain = Message.obtain((Handler) null, i);
            obtain.setData(bundle);
            obtain.replyTo = this.b;
            messenger.send(obtain);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
